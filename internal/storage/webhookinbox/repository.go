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
	"github.com/park285/iris-client-go/v2/webhook"
	json "github.com/park285/shared-go/pkg/json"
	"github.com/park285/shared-go/pkg/workercontract"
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
}

type AdmissionRecorder interface {
	RecordAdmission(ctx context.Context, tx pgx.Tx, message *webhook.Message, admittedAt time.Time) (afterCommit func(), err error)
}

type RepositoryOption func(*Repository)

type OrderingPartitionKeyResolver func(*webhook.Message) string

type Repository struct {
	pool                        *pgxpool.Pool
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

func NewRepository(pool *pgxpool.Pool, options ...RepositoryOption) *Repository {
	repository := &Repository{pool: pool}

	for _, option := range options {
		if option != nil {
			option(repository)
		}
	}

	return repository
}

func (r *Repository) Admit(ctx context.Context, message *webhook.Message) error {
	_, err := r.AdmitResult(ctx, message)
	return err
}

func (r *Repository) AdmitResult(ctx context.Context, message *webhook.Message) (workercontract.AdmissionResult, error) {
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

	defer func() { _ = tx.Rollback(context.WithoutCancel(ctx)) }()

	var (
		rowID      int64
		admittedAt time.Time
	)

	if admitErr := tx.QueryRow(ctx, queryAdmit, row.messageID, row.orderingKey,
		&row.orderingPartition, row.payload, row.traceparent).Scan(&rowID, &admittedAt); admitErr != nil {
		if errors.Is(admitErr, pgx.ErrNoRows) {
			return workercontract.AdmissionDuplicate, nil
		}

		return workercontract.AdmissionFailed, fmt.Errorf("insert webhook inbox admission: %w", admitErr)
	}

	var afterCommit func()

	if r.admissionRecorder != nil {
		afterCommit, err = r.admissionRecorder.RecordAdmission(ctx, tx, message, admittedAt.UTC())
		if err != nil {
			return workercontract.AdmissionFailed, fmt.Errorf("record webhook inbox admission side effects: %w", err)
		}
	}

	if err := tx.Commit(ctx); err != nil {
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

	payload, err := json.Marshal(message)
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

func (r *Repository) Claim(ctx context.Context, limit int) (ClaimResult, error) {
	if r == nil || r.pool == nil {
		return ClaimResult{}, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return ClaimResult{}, nil
	}

	rows, err := r.pool.Query(ctx, queryClaim, limit)
	if err != nil {
		return ClaimResult{}, fmt.Errorf("claim webhook inbox rows: %w", err)
	}
	defer rows.Close()

	result := ClaimResult{Items: make([]Item, 0, limit)}

	var undecodable []Item

	for rows.Next() {
		var (
			item        Item
			payload     []byte
			traceparent *string
		)

		if err := rows.Scan(&item.ID, &item.MessageID, &payload, &item.Attempts, &item.CreatedAt, &traceparent); err != nil {
			return result, fmt.Errorf("scan webhook inbox row: %w", err)
		}

		if traceparent != nil {
			item.Traceparent = *traceparent
		}

		if err := json.Unmarshal(payload, &item.Message); err != nil {
			undecodable = append(undecodable, item)

			continue
		}

		result.Items = append(result.Items, item)
	}

	if err := rows.Err(); err != nil {
		return result, fmt.Errorf("iterate webhook inbox rows: %w", err)
	}

	for _, dead := range undecodable {
		if err := r.updateClaim(ctx, dead, queryMarkDead, decodeFailureDetail); err != nil {
			return result, fmt.Errorf("mark undecodable webhook inbox row %d dead: %w", dead.ID, err)
		}

		result.DecodeFailedRowIDs = append(result.DecodeFailedRowIDs, dead.ID)
	}

	return result, nil
}

func (r *Repository) RecoverExpiredClaims(ctx context.Context, before time.Time, maxAttempts int) (RecoveryResult, error) {
	if r == nil || r.pool == nil {
		return RecoveryResult{}, errors.New("webhook inbox repository unavailable")
	}

	var result RecoveryResult

	if err := r.pool.QueryRow(ctx, queryRecoverExpiredClaims, before.UTC(), maxAttempts).
		Scan(&result.Retried, &result.Dead); err != nil {
		return RecoveryResult{}, fmt.Errorf("recover expired webhook inbox claims: %w", err)
	}

	return result, nil
}

func (r *Repository) MarkStaleBefore(ctx context.Context, before time.Time) (int64, error) {
	if r == nil || r.pool == nil {
		return 0, errors.New("webhook inbox repository unavailable")
	}

	tag, err := r.pool.Exec(ctx, queryMarkStaleBefore, before.UTC())
	if err != nil {
		return 0, fmt.Errorf("mark stale webhook inbox rows: %w", err)
	}

	return tag.RowsAffected(), nil
}

func (r *Repository) PruneTerminalBefore(ctx context.Context, before time.Time, limit int) (int64, error) {
	if r == nil || r.pool == nil {
		return 0, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return 0, nil
	}

	tag, err := r.pool.Exec(ctx, queryPruneTerminalBefore, before.UTC(), limit)
	if err != nil {
		return 0, fmt.Errorf("prune terminal webhook inbox rows: %w", err)
	}

	return tag.RowsAffected(), nil
}

func (r *Repository) ReadBacklogSnapshot(ctx context.Context) (BacklogSnapshot, error) {
	if r == nil || r.pool == nil {
		return BacklogSnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	var (
		snapshot           BacklogSnapshot
		oldestSeconds      float64
		oldestRetrySeconds float64
		oldestDeadSeconds  float64
	)

	if err := r.pool.QueryRow(ctx, queryReadBacklogSnapshot).Scan(
		&snapshot.Pending,
		&snapshot.Processing,
		&oldestSeconds,
		&snapshot.Dead,
		&oldestRetrySeconds,
		&oldestDeadSeconds,
	); err != nil {
		return BacklogSnapshot{}, fmt.Errorf("read webhook inbox backlog snapshot: %w", err)
	}

	snapshot.OldestAge = backlogAge(oldestSeconds)
	snapshot.OldestRetryAge = backlogAge(oldestRetrySeconds)
	snapshot.OldestDeadAge = backlogAge(oldestDeadSeconds)

	return snapshot, nil
}

func (r *Repository) ReadReadySnapshot(ctx context.Context) (ReadySnapshot, error) {
	if r == nil || r.pool == nil {
		return ReadySnapshot{}, errors.New("webhook inbox repository unavailable")
	}

	var snapshot ReadySnapshot
	var oldestSeconds float64
	if err := r.pool.QueryRow(ctx, queryReadReadySnapshot).Scan(&snapshot.Depth, &oldestSeconds); err != nil {
		return ReadySnapshot{}, fmt.Errorf("read webhook inbox ready snapshot: %w", err)
	}
	snapshot.OldestAge = backlogAge(oldestSeconds)
	return snapshot, nil
}

func backlogAge(seconds float64) time.Duration {
	if seconds <= 0 {
		return 0
	}

	return time.Duration(seconds * float64(time.Second))
}
