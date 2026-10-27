package webhookinbox

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v4/iris"
	"github.com/park285/iris-client-go/v4/webhook"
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
	EligibleAt  time.Time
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
	reconciler                  RecoveryReconciler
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

// InboxPolicy는 runtime이 검증한 claim lease와 종단 보존이다. 공용 pgstore가 숨은 기본값을 두지 않으므로 생성 시 필수다.
// 종단 보존은 Iris admission 보존(iris.ReplyAdmissionRetention)보다 길어야 한다.
type InboxPolicy struct {
	Lease             time.Duration
	TerminalRetention time.Duration
}

// NewRepository는 저장소와 보존·lease 계약을 검증한다. DB 변경이나 worker 기동은 하지 않는다.
// 회수 경로의 draw 증거 소유자인 reconciler는 필수다.
func NewRepository(pool *pgxpool.Pool, policy InboxPolicy, reconciler RecoveryReconciler, options ...RepositoryOption) (*Repository, error) {
	if policy.Lease <= 0 || policy.TerminalRetention <= 0 {
		return nil, errors.New("webhook inbox policy requires positive lease and terminal retention")
	}

	if reconciler == nil {
		return nil, errors.New("webhook inbox recovery reconciler is required")
	}

	repository := &Repository{pool: pool, reconciler: reconciler, coreOptions: pgstore.Options{
		Scope: "chatbotgo", InboxExplicitRecovery: true, DiscardInboxManualReviewPayload: true,
		Lease:                      policy.Lease,
		IrisAdmissionRetention:     iris.ReplyAdmissionRetention,
		InboxTerminalRetention:     policy.TerminalRetention,
		InboxManualReviewRetention: policy.TerminalRetention,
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

// AdmitResult는 HMAC 검증을 통과한 Iris 원본 본문을 inbox payload로 저장한다. Claim은 같은 본문을
// webhook.DecodeMessage로 복원하므로 SDK 구조체가 저장 형식을 소유하지 않는다.
func (r *Repository) AdmitResult(ctx context.Context, message *webhook.Message, body []byte) (_ workercontract.AdmissionResult, err error) {
	if r == nil || r.pool == nil {
		return workercontract.AdmissionFailed, errors.New("webhook inbox repository unavailable")
	}

	if message == nil {
		return workercontract.AdmissionFailed, errors.New("webhook inbox message is nil")
	}

	if len(body) == 0 {
		return workercontract.AdmissionFailed, errors.New("webhook inbox message body is empty")
	}

	row, err := r.admissionRow(ctx, message, body)
	if err != nil {
		return workercontract.AdmissionFailed, fmt.Errorf("build webhook inbox admission row: %w", err)
	}

	tx, beginErr := r.pool.Begin(ctx)
	if beginErr != nil {
		return workercontract.AdmissionFailed, fmt.Errorf("begin webhook inbox admission: %w", beginErr)
	}

	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	core, coreErr := r.core(tx)
	if coreErr != nil {
		return workercontract.AdmissionFailed, coreErr
	}

	admission, admitErr := core.Admit(ctx, irisdurable.AdmissionInput{
		MessageID: row.messageID, OrderingKey: row.orderingKey + ":" + row.orderingPartition, Payload: row.payload,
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
	payload           []byte
	traceparent       *string
}

func (r *Repository) admissionRow(ctx context.Context, message *webhook.Message, body []byte) (admissionRow, error) {
	messageID, err := StableMessageID(message)
	if err != nil {
		return admissionRow{}, fmt.Errorf("resolve webhook inbox message identity: %w", err)
	}

	orderingKey := StableOrderingKey(message)
	row := admissionRow{
		messageID:         messageID,
		orderingKey:       orderingKey,
		orderingPartition: orderingKey,
		payload:           body,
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

// StableMessageID는 SDK v3가 검증한 body messageId만 inbox PK로 사용한다.
func StableMessageID(message *webhook.Message) (string, error) {
	if message == nil || message.JSON == nil {
		return "", ErrMissingMessageIdentity
	}

	id := strings.TrimSpace(message.JSON.MessageID)
	if id == "" {
		return "", ErrMissingMessageIdentity
	}

	return "message:" + id, nil
}
