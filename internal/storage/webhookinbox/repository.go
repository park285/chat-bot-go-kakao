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
	"github.com/park285/iris-client-go/webhook"
	json "github.com/park285/shared-go/pkg/json"
)

type Item struct {
	ID        int64
	MessageID string
	Message   webhook.Message
	Attempts  int
	CreatedAt time.Time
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
	if r == nil || r.pool == nil {
		return errors.New("webhook inbox repository unavailable")
	}

	if message == nil {
		return errors.New("webhook inbox message is nil")
	}

	messageID, err := StableMessageID(message)
	if err != nil {
		return fmt.Errorf("resolve webhook inbox message identity: %w", err)
	}

	payload, err := json.Marshal(message)
	if err != nil {
		return fmt.Errorf("marshal webhook inbox message: %w", err)
	}

	var orderingPartition *string

	if r.resolveOrderingPartitionKey != nil {
		partitionKey := strings.TrimSpace(r.resolveOrderingPartitionKey(message))
		if partitionKey != "" {
			digest := orderingDigest(partitionKey)

			orderingPartition = &digest
		}
	}

	orderingKey := StableOrderingKey(message)

	tx, beginErr := r.pool.Begin(ctx)
	if beginErr != nil {
		return fmt.Errorf("begin webhook inbox admission: %w", beginErr)
	}

	defer func() { _ = tx.Rollback(context.WithoutCancel(ctx)) }()

	var (
		rowID      int64
		admittedAt time.Time
	)

	if admitErr := tx.QueryRow(ctx, queryAdmit, messageID, orderingKey, orderingPartition, string(payload)).Scan(&rowID, &admittedAt); admitErr != nil {
		if errors.Is(admitErr, pgx.ErrNoRows) {
			return nil
		}

		return fmt.Errorf("insert webhook inbox admission: %w", admitErr)
	}

	var afterCommit func()

	if r.admissionRecorder != nil {
		afterCommit, err = r.admissionRecorder.RecordAdmission(ctx, tx, message, admittedAt.UTC())
		if err != nil {
			return fmt.Errorf("record webhook inbox admission side effects: %w", err)
		}
	}

	if err := tx.Commit(ctx); err != nil {
		return fmt.Errorf("commit webhook inbox admission: %w", err)
	}

	if afterCommit != nil {
		afterCommit()
	}

	return nil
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

func (r *Repository) Claim(ctx context.Context, limit int) ([]Item, error) {
	if r == nil || r.pool == nil {
		return nil, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return nil, nil
	}

	rows, err := r.pool.Query(ctx, queryClaim, limit)
	if err != nil {
		return nil, fmt.Errorf("claim webhook inbox rows: %w", err)
	}
	defer rows.Close()

	items := make([]Item, 0, limit)

	var undecodable []Item

	for rows.Next() {
		var (
			item    Item
			payload []byte
		)

		if err := rows.Scan(&item.ID, &item.MessageID, &payload, &item.Attempts, &item.CreatedAt); err != nil {
			return nil, fmt.Errorf("scan webhook inbox row: %w", err)
		}

		if err := json.Unmarshal(payload, &item.Message); err != nil {
			undecodable = append(undecodable, item)

			continue
		}

		items = append(items, item)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate webhook inbox rows: %w", err)
	}

	for _, dead := range undecodable {
		if err := r.updateClaim(ctx, dead, queryMarkDead, "webhook inbox payload decode failed"); err != nil {
			return nil, fmt.Errorf("mark undecodable webhook inbox row %d dead: %w", dead.ID, err)
		}
	}

	return items, nil
}

func (r *Repository) MarkSucceeded(ctx context.Context, item Item) error {
	if err := r.updateClaim(ctx, item, queryMarkSucceeded); err != nil {
		return fmt.Errorf("mark webhook inbox item succeeded: %w", err)
	}

	return nil
}

func (r *Repository) MarkRetry(ctx context.Context, item Item, detail string, availableAt time.Time, maxAttempts int) error {
	if strings.TrimSpace(detail) == string(JobOutcomePermanentFailure) {
		if err := r.updateClaim(ctx, item, queryMarkDead, truncateInboxError(detail)); err != nil {
			return fmt.Errorf("mark webhook inbox item dead after permanent failure: %w", err)
		}

		return nil
	}

	if maxAttempts > 0 && item.Attempts >= maxAttempts {
		if err := r.updateClaim(ctx, item, queryMarkDead, truncateInboxError(detail)); err != nil {
			return fmt.Errorf("mark webhook inbox item dead: %w", err)
		}

		return nil
	}

	if err := r.updateClaim(ctx, item, queryMarkRetry, availableAt.UTC(), truncateInboxError(detail)); err != nil {
		return fmt.Errorf("mark webhook inbox item retryable: %w", err)
	}

	return nil
}

func (r *Repository) MarkStaleClaim(ctx context.Context, item Item) error {
	if err := r.updateClaim(ctx, item, queryMarkStaleClaim); err != nil {
		return fmt.Errorf("mark webhook inbox item stale: %w", err)
	}

	return nil
}

func (r *Repository) RecoverExpiredClaims(ctx context.Context, before time.Time, maxAttempts int) (int64, error) {
	if r == nil || r.pool == nil {
		return 0, errors.New("webhook inbox repository unavailable")
	}

	tag, err := r.pool.Exec(ctx, queryRecoverExpiredClaims, before.UTC(), maxAttempts)
	if err != nil {
		return 0, fmt.Errorf("recover expired webhook inbox claims: %w", err)
	}

	return tag.RowsAffected(), nil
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
		snapshot      BacklogSnapshot
		oldestSeconds float64
	)

	if err := r.pool.QueryRow(ctx, queryReadBacklogSnapshot).Scan(&snapshot.Pending, &snapshot.Processing, &oldestSeconds); err != nil {
		return BacklogSnapshot{}, fmt.Errorf("read webhook inbox backlog snapshot: %w", err)
	}

	if oldestSeconds > 0 {
		snapshot.OldestAge = time.Duration(oldestSeconds * float64(time.Second))
	}

	return snapshot, nil
}

func (r *Repository) updateClaim(ctx context.Context, item Item, query string, args ...any) error {
	if r == nil || r.pool == nil {
		return errors.New("webhook inbox repository unavailable")
	}

	params := make([]any, 2, 2+len(args))

	params[0] = item.ID
	params[1] = item.Attempts
	params = append(params, args...)

	tag, err := r.pool.Exec(ctx, query, params...)
	if err != nil {
		return fmt.Errorf("update webhook inbox row %d: %w", item.ID, err)
	}

	if tag.RowsAffected() != 1 {
		return fmt.Errorf("update webhook inbox row %d: %w", item.ID, ErrClaimLost)
	}

	return nil
}

func truncateInboxError(detail string) string {
	const maxRunes = 1000

	detail = strings.TrimSpace(detail)

	runes := []rune(detail)

	if len(runes) > maxRunes {
		detail = string(runes[:maxRunes])
	}

	return detail
}
