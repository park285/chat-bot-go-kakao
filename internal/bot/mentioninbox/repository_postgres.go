package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgtype"
	"github.com/jackc/pgx/v5/pgxpool"
)

type PostgresRepository struct {
	pool    *pgxpool.Pool
	metrics Metrics
}

type rowScanner interface {
	Scan(dest ...any) error
}

func NewPostgresRepository(pool *pgxpool.Pool, metrics Metrics) *PostgresRepository {
	return &PostgresRepository{
		pool:    pool,
		metrics: normalizeMetrics(metrics),
	}
}

func (repository *PostgresRepository) LoadActiveClaim(
	ctx context.Context,
	roomID,
	targetUserID string,
) (Claim, bool, error) {
	if repository == nil || repository.pool == nil {
		return Claim{}, false, nil
	}

	claim, err := scanClaim(repository.pool.QueryRow(
		ctx,
		queryLoadActiveClaim,
		strings.TrimSpace(roomID),
		strings.TrimSpace(targetUserID),
	))
	if errors.Is(err, pgx.ErrNoRows) {
		return Claim{}, false, nil
	}
	if err != nil {
		return Claim{}, false, fmt.Errorf("load active mention digest claim: %w", err)
	}

	return claim, true, nil
}

func (repository *PostgresRepository) ListClaimItems(ctx context.Context, claimID string) ([]Item, error) {
	if repository == nil || repository.pool == nil {
		return nil, errors.New("mention inbox repository is unavailable")
	}
	claimID = strings.TrimSpace(claimID)
	if claimID == "" {
		return nil, ErrClaimNotFound
	}

	rows, err := repository.pool.Query(ctx, queryLoadClaimItems, claimID)
	if err != nil {
		return nil, fmt.Errorf("load mention digest claim items: %w", err)
	}
	defer rows.Close()

	items := make([]Item, 0, MaxClaimItems)
	for rows.Next() {
		item, scanErr := scanItem(rows)
		if scanErr != nil {
			return nil, fmt.Errorf("scan mention digest claim item: %w", scanErr)
		}
		items = append(items, item)
	}
	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate mention digest claim items: %w", err)
	}

	return items, nil
}

func (repository *PostgresRepository) PrepareClaim(
	ctx context.Context,
	claimID,
	markdownBody,
	bodySHA256 string,
) (Claim, error) {
	if repository == nil || repository.pool == nil {
		return Claim{}, errors.New("mention inbox repository is unavailable")
	}

	claimID = strings.TrimSpace(claimID)
	markdownBody = strings.TrimSpace(markdownBody)
	if claimID == "" {
		return Claim{}, ErrClaimNotFound
	}
	if markdownBody == "" {
		return Claim{}, errors.New("mention digest markdown body is empty")
	}
	if utf8.RuneCountInString(markdownBody) > MaxMarkdownRunes {
		return Claim{}, fmt.Errorf("mention digest markdown body exceeds %d Unicode code points", MaxMarkdownRunes)
	}

	expectedHash := MarkdownSHA256(markdownBody)
	bodySHA256 = strings.TrimSpace(bodySHA256)
	if bodySHA256 != "" && bodySHA256 != expectedHash {
		return Claim{}, errors.New("mention digest markdown body hash mismatch")
	}
	bodySHA256 = expectedHash

	preparedAt := time.Now().UTC()
	claim, err := scanClaim(repository.pool.QueryRow(
		ctx,
		queryPrepareClaim,
		claimID,
		markdownBody,
		bodySHA256,
		preparedAt,
	))
	if err == nil {
		return claim, nil
	}
	if !errors.Is(err, pgx.ErrNoRows) {
		return Claim{}, fmt.Errorf("prepare mention digest claim: %w", err)
	}

	claim, err = repository.loadClaim(ctx, claimID)
	if err != nil {
		return Claim{}, err
	}
	if claim.State != ClaimStateReady && claim.State != ClaimStateDelivered {
		return Claim{}, ErrClaimNotReady
	}
	if strings.TrimSpace(claim.MarkdownBody) == "" || claim.BodySHA256 != MarkdownSHA256(claim.MarkdownBody) {
		return Claim{}, errors.Join(ErrPermanentValidation, errors.New("stored mention digest body integrity check failed"))
	}

	// Another consumer may have won the compare-and-set with a body rendered from a
	// slightly different profile snapshot. The stored body is the immutable source of truth.
	return claim, nil
}

func (repository *PostgresRepository) RecordAttempt(ctx context.Context, claimID string, attemptedAt time.Time) error {
	if repository == nil || repository.pool == nil {
		return errors.New("mention inbox repository is unavailable")
	}

	commandTag, err := repository.pool.Exec(ctx, queryRecordAttempt, strings.TrimSpace(claimID), attemptedAt.UTC())
	if err != nil {
		return fmt.Errorf("record mention digest send attempt: %w", err)
	}
	if commandTag.RowsAffected() == 1 {
		return nil
	}

	var state string
	if err := repository.pool.QueryRow(ctx, queryLoadClaimState, strings.TrimSpace(claimID)).Scan(&state); err != nil {
		if errors.Is(err, pgx.ErrNoRows) {
			return ErrClaimNotFound
		}

		return fmt.Errorf("load mention digest claim state after attempt race: %w", err)
	}
	if state == ClaimStateDelivered {
		return ErrClaimAlreadyDelivered
	}

	return ErrClaimNotReady
}

func (repository *PostgresRepository) CompleteClaim(ctx context.Context, claimID string, completedAt time.Time) error {
	if repository == nil || repository.pool == nil {
		return errors.New("mention inbox repository is unavailable")
	}

	claimID = strings.TrimSpace(claimID)
	if claimID == "" {
		return ErrClaimNotFound
	}
	completedAt = completedAt.UTC()

	tx, err := repository.pool.Begin(ctx)
	if err != nil {
		return fmt.Errorf("begin mention digest completion transaction: %w", err)
	}
	defer func() { _ = tx.Rollback(context.Background()) }()

	var state string
	if err := tx.QueryRow(ctx, queryLockClaimForCompletion, claimID).Scan(&state); err != nil {
		if errors.Is(err, pgx.ErrNoRows) {
			return ErrClaimNotFound
		}

		return fmt.Errorf("lock mention digest claim for completion: %w", err)
	}
	if state == ClaimStateDelivered {
		if err := tx.Commit(ctx); err != nil {
			return fmt.Errorf("commit idempotent mention digest completion: %w", err)
		}

		return nil
	}
	if state != ClaimStateReady {
		return ErrClaimNotReady
	}

	rows, err := tx.Query(ctx, queryLockClaimItemsForCompletion, claimID)
	if err != nil {
		return fmt.Errorf("lock mention digest claim items for completion: %w", err)
	}

	itemCount := 0
	for rows.Next() {
		var (
			itemID    int64
			itemState string
		)
		if err := rows.Scan(&itemID, &itemState); err != nil {
			rows.Close()

			return fmt.Errorf("scan mention digest claim item for completion: %w", err)
		}
		if itemID <= 0 || itemState != ItemStateClaimed {
			rows.Close()

			return errors.Join(ErrPermanentValidation, errors.New("mention digest claim item state changed before completion"))
		}
		itemCount++
	}
	if err := rows.Err(); err != nil {
		rows.Close()

		return fmt.Errorf("iterate mention digest claim items for completion: %w", err)
	}
	rows.Close()
	if itemCount == 0 {
		return errors.Join(ErrPermanentValidation, errors.New("mention digest claim has no claimed items"))
	}

	itemTag, err := tx.Exec(ctx, queryCompleteItems, claimID, completedAt)
	if err != nil {
		return fmt.Errorf("complete mention digest claim items: %w", err)
	}
	if itemTag.RowsAffected() != int64(itemCount) {
		return errors.Join(
			ErrPermanentValidation,
			fmt.Errorf("complete mention digest claim items: updated %d of %d rows", itemTag.RowsAffected(), itemCount),
		)
	}

	claimTag, err := tx.Exec(ctx, queryCompleteClaim, claimID, completedAt)
	if err != nil {
		return fmt.Errorf("complete mention digest claim: %w", err)
	}
	if claimTag.RowsAffected() != 1 {
		return errors.Join(ErrPermanentValidation, errors.New("mention digest claim state changed during completion"))
	}

	if err := tx.Commit(ctx); err != nil {
		return fmt.Errorf("commit mention digest completion: %w", err)
	}

	repository.metrics.ObserveMentionInboxResolve(ResolutionDelivered, itemCount)

	return nil
}

func (repository *PostgresRepository) Prune(ctx context.Context, before time.Time, batchSize int) (PruneResult, error) {
	if repository == nil || repository.pool == nil {
		return PruneResult{}, nil
	}
	if batchSize <= 0 {
		batchSize = DefaultPruneBatch
	}

	now := time.Now().UTC()
	before = before.UTC()
	result := PruneResult{}

	expired, err := drainPruneBatches(ctx, batchSize, func() (int64, error) {
		tag, execErr := repository.pool.Exec(ctx, queryExpirePending, before, batchSize, now)
		if execErr != nil {
			return 0, fmt.Errorf("expire pending mention inbox items: %w", execErr)
		}

		return tag.RowsAffected(), nil
	})
	result.ExpiredPending = expired
	if err != nil {
		return result, err
	}

	deletedItems, err := drainPruneBatches(ctx, batchSize, func() (int64, error) {
		tag, execErr := repository.pool.Exec(ctx, queryDeleteTerminalItems, before, batchSize)
		if execErr != nil {
			return 0, fmt.Errorf("delete terminal mention inbox items: %w", execErr)
		}

		return tag.RowsAffected(), nil
	})
	result.DeletedItems = deletedItems
	if err != nil {
		return result, err
	}

	deletedClaims, err := drainPruneBatches(ctx, batchSize, func() (int64, error) {
		tag, execErr := repository.pool.Exec(ctx, queryDeleteDeliveredClaims, before, batchSize)
		if execErr != nil {
			return 0, fmt.Errorf("delete delivered mention digest claims: %w", execErr)
		}

		return tag.RowsAffected(), nil
	})
	result.DeletedClaims = deletedClaims
	if err != nil {
		return result, err
	}

	if result.ExpiredPending > 0 {
		repository.metrics.ObserveMentionInboxResolve(ResolutionExpired, int(result.ExpiredPending))
	}

	pending, err := repository.CountPending(ctx)
	if err != nil {
		return result, err
	}
	result.Pending = pending
	repository.metrics.SetMentionDigestPending(pending)

	return result, nil
}

func drainPruneBatches(ctx context.Context, batchSize int, execute func() (int64, error)) (int64, error) {
	const batchPause = 50 * time.Millisecond

	var total int64
	for {
		if err := ctx.Err(); err != nil {
			return total, fmt.Errorf("mention inbox prune canceled: %w", err)
		}

		affected, err := execute()
		if err != nil {
			return total, err
		}
		total += affected
		if affected < int64(batchSize) {
			return total, nil
		}

		select {
		case <-ctx.Done():
			return total, fmt.Errorf("mention inbox prune canceled: %w", ctx.Err())
		case <-time.After(batchPause):
		}
	}
}

func (repository *PostgresRepository) CountPending(ctx context.Context) (int, error) {
	if repository == nil || repository.pool == nil {
		return 0, nil
	}

	var count int
	if err := repository.pool.QueryRow(ctx, queryCountPending).Scan(&count); err != nil {
		return 0, fmt.Errorf("count pending mention inbox items: %w", err)
	}

	return count, nil
}

func (repository *PostgresRepository) loadClaim(ctx context.Context, claimID string) (Claim, error) {
	claim, err := scanClaim(repository.pool.QueryRow(ctx, queryLoadClaim, claimID))
	if errors.Is(err, pgx.ErrNoRows) {
		return Claim{}, ErrClaimNotFound
	}
	if err != nil {
		return Claim{}, fmt.Errorf("load mention digest claim: %w", err)
	}

	return claim, nil
}

func scanClaim(row rowScanner) (Claim, error) {
	var (
		claim         Claim
		lastAttemptAt pgtype.Timestamptz
		completedAt   pgtype.Timestamptz
	)
	err := row.Scan(
		&claim.ID,
		&claim.RoomID,
		&claim.TargetUserID,
		&claim.ReturnMessageID,
		&claim.ReplyThreadID,
		&claim.ReplyThreadScope,
		&claim.ReturnedAt,
		&claim.State,
		&claim.MarkdownBody,
		&claim.BodySHA256,
		&claim.RemainingCount,
		&claim.Attempts,
		&lastAttemptAt,
		&completedAt,
		&claim.CreatedAt,
		&claim.UpdatedAt,
	)
	if err != nil {
		return Claim{}, err
	}
	if lastAttemptAt.Valid {
		value := lastAttemptAt.Time.UTC()
		claim.LastAttemptAt = &value
	}
	if completedAt.Valid {
		value := completedAt.Time.UTC()
		claim.CompletedAt = &value
	}

	return claim, nil
}

func scanItem(row rowScanner) (Item, error) {
	var (
		item       Item
		consumedAt pgtype.Timestamptz
	)
	err := row.Scan(
		&item.ID,
		&item.RoomID,
		&item.TargetUserID,
		&item.SourceMessageID,
		&item.SenderUserID,
		&item.SenderNameSnapshot,
		&item.MentionedAt,
		&item.State,
		&item.ClaimID,
		&item.ResolutionReason,
		&consumedAt,
		&item.CreatedAt,
		&item.UpdatedAt,
	)
	if err != nil {
		return Item{}, err
	}
	if consumedAt.Valid {
		value := consumedAt.Time.UTC()
		item.ConsumedAt = &value
	}

	return item, nil
}
