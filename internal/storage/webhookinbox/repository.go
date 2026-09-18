package webhookinbox

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/irisdurable"
	"github.com/park285/shared-go/v2/pkg/irisdurable/pgstore"
	"github.com/park285/shared-go/v2/pkg/workercontract"
	"go.opentelemetry.io/otel/attribute"
	"go.opentelemetry.io/otel/trace"
)

type Item struct {
	ID          int64
	MessageID   string
	Message     webhook.Message
	Attempts    int
	CreatedAt   time.Time
	Traceparent string
	ClaimToken  string
}

type AdmissionRecorder interface {
	RecordAdmission(ctx context.Context, tx pgx.Tx, message *webhook.Message, admittedAt time.Time) (afterCommit func(), err error)
}

type RepositoryOption func(*Repository)

type OrderingPartitionKeyResolver func(*webhook.Message) string

type Repository struct {
	pool                        *pgxpool.Pool
	coreOptions                 pgstore.Options
	admissionRecorder           AdmissionRecorder
	resolveOrderingPartitionKey OrderingPartitionKeyResolver
}

var ErrClaimLost = errors.New("webhook inbox claim no longer owned")

var ErrMissingMessageIdentity = errors.New("webhook inbox message has no durable producer identity")

func WithAdmissionRecorder(recorder AdmissionRecorder) RepositoryOption {
	return func(repository *Repository) {
		repository.admissionRecorder = recorder
	}
}

func WithOrderingPartitionKeyResolver(resolve OrderingPartitionKeyResolver) RepositoryOption {
	return func(repository *Repository) {
		repository.resolveOrderingPartitionKey = resolve
	}
}

// NewRepository는 저장소와 보존·lease 계약을 검증한다. DB 변경이나 worker 기동은 하지 않는다.
func NewRepository(pool *pgxpool.Pool, options ...RepositoryOption) (*Repository, error) {
	repository := &Repository{pool: pool, coreOptions: pgstore.Options{
		Scope: "chatbotgo", InboxExplicitRecovery: true, DiscardInboxManualReviewPayload: true,
		InboxTerminalRetention:     irisdurable.IrisReplyAdmissionRetention,
		InboxManualReviewRetention: irisdurable.IrisReplyAdmissionRetention,
	}}

	for _, option := range options {
		if option != nil {
			option(repository)
		}
	}

	core, err := repository.core(pool)
	if err != nil {
		return nil, err
	}

	repository.coreOptions = core.Options()

	return repository, nil
}

func (r *Repository) Admit(ctx context.Context, message *webhook.Message) error {
	_, err := r.AdmitResult(ctx, message)
	if err != nil {
		return fmt.Errorf("admit webhook inbox message: %w", err)
	}

	return nil
}

func (r *Repository) AdmitResult(ctx context.Context, message *webhook.Message) (_ workercontract.AdmissionResult, err error) {
	if r == nil || r.pool == nil {
		return workercontract.AdmissionFailed, errors.New("webhook inbox repository unavailable")
	}

	if message == nil {
		return workercontract.AdmissionFailed, errors.New("webhook inbox message is nil")
	}

	row, err := r.admissionRow(ctx, message)
	if err != nil {
		return workercontract.AdmissionFailed, fmt.Errorf("build webhook inbox admission row: %w", err)
	}

	tx, beginErr := r.pool.Begin(ctx)
	if beginErr != nil {
		return workercontract.AdmissionFailed, fmt.Errorf("begin webhook inbox admission: %w", beginErr)
	}

	defer pgxdb.RollbackDeferred(context.WithoutCancel(ctx), tx, &err)

	core, coreErr := r.core(tx)
	if coreErr != nil {
		return workercontract.AdmissionFailed, coreErr
	}

	admission, admitErr := core.Admit(ctx, irisdurable.AdmissionInput{
		MessageID: row.messageID, OrderingKey: row.orderingKey + ":" + row.orderingPartition, Payload: []byte(row.payload),
	})
	if admitErr != nil {
		return workercontract.AdmissionFailed, fmt.Errorf("insert webhook inbox admission: %w", admitErr)
	}

	if admission != workercontract.AdmissionAccepted {
		return admission, nil
	}

	var admittedAt time.Time

	if err = tx.QueryRow(ctx, queryInsertMetadata, r.coreOptions.Scope, row.messageID, row.traceparent).Scan(&admittedAt); err != nil {
		return workercontract.AdmissionFailed, fmt.Errorf("insert webhook inbox metadata: %w", err)
	}

	var afterCommit func()

	if r.admissionRecorder != nil {
		afterCommit, err = r.admissionRecorder.RecordAdmission(ctx, tx, message, admittedAt.UTC())
		if err != nil {
			return workercontract.AdmissionFailed, fmt.Errorf("record webhook inbox admission side effects: %w", err)
		}
	}

	if err = tx.Commit(ctx); err != nil {
		return workercontract.AdmissionOutcomeUnknown, fmt.Errorf("commit webhook inbox admission: %w", err)
	}

	if afterCommit != nil {
		afterCommit()
	}

	return workercontract.AdmissionAccepted, nil
}

type admissionRow struct {
	messageID         string
	orderingKey       string
	orderingPartition string
	payload           string
	traceparent       *string
}

func (r *Repository) admissionRow(ctx context.Context, message *webhook.Message) (admissionRow, error) {
	messageID, err := StableMessageID(message)
	if err != nil {
		return admissionRow{}, fmt.Errorf("resolve webhook inbox message identity: %w", err)
	}

	payload, err := jsonv2.Marshal(message)
	if err != nil {
		return admissionRow{}, fmt.Errorf("marshal webhook inbox message: %w", err)
	}

	orderingKey := StableOrderingKey(message)
	row := admissionRow{
		messageID:         messageID,
		orderingKey:       orderingKey,
		orderingPartition: orderingKey,
		payload:           string(payload),
	}

	if r.resolveOrderingPartitionKey != nil {
		if partitionKey := strings.TrimSpace(r.resolveOrderingPartitionKey(message)); partitionKey != "" {
			row.orderingPartition = orderingDigest(partitionKey)
		}
	}

	if carrier := traceparentFromContext(ctx); carrier != "" {
		row.traceparent = &carrier
	}

	if id := strings.TrimSpace(message.JSON.MessageID); id != "" {
		trace.SpanFromContext(ctx).SetAttributes(attribute.String("iris.message_id", id))
	}

	return row, nil
}

// StableOrderingKey는 raw room/thread 식별자를 남기지 않는 bounded claim digest다.
func StableOrderingKey(message *webhook.Message) string {
	room := ""
	thread := ""

	if message != nil {
		room = strings.TrimSpace(message.Room)
		if message.JSON != nil && message.JSON.ThreadID != nil {
			thread = strings.TrimSpace(*message.JSON.ThreadID)
		}
	}

	canonical := room
	if room != "" && thread != "" {
		canonical = room + "\x1f" + thread
	}

	return orderingDigest(canonical)
}

func orderingDigest(value string) string {
	sum := sha256.Sum256([]byte(value))

	return "sha256:" + hex.EncodeToString(sum[:])
}

// webhook.MessageContext.StableMessageIdentity로 대체하면 안 된다: 이 값은 webhook_inbox PK라
// 업그레이드 간 불변이어야 하는데, 라이브러리 쪽은 반환 format을 안정 계약으로 보장하지 않는다.
func StableMessageID(message *webhook.Message) (string, error) {
	if message == nil || message.JSON == nil {
		return "", ErrMissingMessageIdentity
	}

	if id := strings.TrimSpace(message.JSON.MessageID); id != "" {
		return "message:" + id, nil
	}

	if id, room := strings.TrimSpace(message.JSON.ChatLogID), strings.TrimSpace(message.Room); id != "" && room != "" {
		return "chatlog:" + room + ":" + id, nil
	}

	messageID, err := stableSourceMessageID(message)
	if err != nil {
		return "", fmt.Errorf("resolve source webhook identity: %w", err)
	}

	return messageID, nil
}

func stableSourceMessageID(message *webhook.Message) (string, error) {
	payload := message.JSON
	if payload.SourceLogID == nil || *payload.SourceLogID <= 0 {
		return "", ErrMissingMessageIdentity
	}

	generation := int64(0)

	if payload.SourceGenerationID != nil {
		generation = *payload.SourceGenerationID
	}

	if account := strings.TrimSpace(payload.SourceAccountID); account != "" {
		return fmt.Sprintf("source:%s:%d:%d", account, generation, *payload.SourceLogID), nil
	}

	if room := strings.TrimSpace(message.Room); room != "" {
		return fmt.Sprintf("source-room:%s:%d:%d", room, generation, *payload.SourceLogID), nil
	}

	return "", ErrMissingMessageIdentity
}
