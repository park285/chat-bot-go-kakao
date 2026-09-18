package webhookinbox

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/irisdurable/pgstore"
)

// WithInboxPolicy는 runtime이 검증한 lease와 종단 보존을 공용 저장소에 전달한다.
func WithInboxPolicy(lease, retention time.Duration) RepositoryOption {
	return func(r *Repository) {
		r.coreOptions.Lease = lease
		r.coreOptions.InboxTerminalRetention = retention
		r.coreOptions.InboxManualReviewRetention = retention
	}
}

func (r *Repository) core(db pgstore.Querier) (*pgstore.Store, error) {
	if r == nil || r.pool == nil {
		return nil, errors.New("webhook inbox repository unavailable")
	}

	store, err := pgstore.New(db, r.coreOptions)
	if err != nil {
		return nil, fmt.Errorf("configure webhook inbox core: %w", err)
	}

	return store, nil
}

func (item Item) claim() pgstore.InboxClaim {
	return pgstore.InboxClaim{ID: item.ID, MessageID: item.MessageID, ClaimToken: item.ClaimToken, Attempts: item.Attempts}
}

func (r *Repository) inTransaction(ctx context.Context, run func(pgx.Tx, *pgstore.Store) error) (err error) {
	if r == nil || r.pool == nil {
		return errors.New("webhook inbox repository unavailable")
	}

	tx, err := r.pool.Begin(ctx)
	if err != nil {
		return fmt.Errorf("begin webhook inbox transition: %w", err)
	}
	defer pgxdb.RollbackDeferred(context.WithoutCancel(ctx), tx, &err)

	core, err := r.core(tx)
	if err != nil {
		return err
	}

	if err := run(tx, core); err != nil {
		if errors.Is(err, pgstore.ErrClaimLost) {
			return fmt.Errorf("webhook inbox transition: %w: %w", ErrClaimLost, err)
		}

		return fmt.Errorf("webhook inbox transition: %w", err)
	}

	if err := tx.Commit(ctx); err != nil {
		return fmt.Errorf("commit webhook inbox transition: %w", err)
	}

	return nil
}

func (r *Repository) Claim(ctx context.Context, limit int) (ClaimResult, error) {
	if r == nil || r.pool == nil {
		return ClaimResult{}, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return ClaimResult{}, nil
	}

	core, err := r.core(r.pool)
	if err != nil {
		return ClaimResult{}, err
	}

	claims, err := core.ClaimBatch(ctx, limit)
	if err != nil {
		return ClaimResult{}, fmt.Errorf("claim webhook inbox: %w", err)
	}

	ids := make([]int64, 0, len(claims))
	for _, claim := range claims {
		ids = append(ids, claim.ID)
	}

	parents, err := r.traceparents(ctx, ids)
	if err != nil {
		return ClaimResult{}, err
	}

	result := ClaimResult{Items: make([]Item, 0, len(claims))}
	for _, claim := range claims {
		item := Item{
			ID: claim.ID, MessageID: claim.MessageID, Attempts: claim.Attempts,
			CreatedAt: claim.CreatedAt, ClaimToken: claim.ClaimToken, Traceparent: parents[claim.ID],
		}
		if err := jsonv2.Unmarshal(claim.Payload, &item.Message); err != nil {
			if err := r.markDead(ctx, item, decodeFailureDetail); err != nil {
				return result, err
			}

			result.DecodeFailedRowIDs = append(result.DecodeFailedRowIDs, item.ID)

			continue
		}

		result.Items = append(result.Items, item)
	}

	return result, nil
}

func (r *Repository) traceparents(ctx context.Context, ids []int64) (map[int64]string, error) {
	parents := make(map[int64]string, len(ids))
	if len(ids) == 0 {
		return parents, nil
	}

	rows, err := r.pool.Query(ctx, queryReadTraceparents, ids)
	if err != nil {
		return nil, fmt.Errorf("read inbox trace metadata: %w", err)
	}
	defer rows.Close()

	for rows.Next() {
		var (
			id     int64
			parent string
		)

		if err := rows.Scan(&id, &parent); err != nil {
			return nil, fmt.Errorf("scan inbox trace metadata: %w", err)
		}

		parents[id] = parent
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate inbox trace metadata: %w", err)
	}

	if len(parents) != len(ids) {
		return nil, errors.New("webhook inbox metadata missing for claim")
	}

	return parents, nil
}

func (r *Repository) RecoverExpiredClaims(ctx context.Context, before time.Time, maxAttempts, limit int) (RecoveryResult, error) {
	if r == nil || r.pool == nil {
		return RecoveryResult{}, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return RecoveryResult{}, nil
	}

	var result RecoveryResult

	err := r.inTransaction(ctx, func(tx pgx.Tx, core *pgstore.Store) error {
		recovered, err := core.RecoverInboxBefore(ctx, before.Add(core.Options().Lease), maxAttempts, limit)
		if err != nil {
			return fmt.Errorf("recover inbox core: %w", err)
		}

		result = RecoveryResult{Retried: recovered.Retried, Dead: recovered.ManualReview}
		if err := updateInboxMetadata(ctx, tx, recovered.RetriedIDs, new("processing lease expired"), true); err != nil {
			return err
		}

		return updateInboxMetadata(ctx, tx, recovered.ManualReviewIDs, new("processing lease expired; max attempts exhausted"), false)
	})
	if err != nil {
		return RecoveryResult{}, err
	}

	return result, nil
}

func (r *Repository) MarkStaleBefore(ctx context.Context, before time.Time, limit int) (int64, error) {
	if r == nil || r.pool == nil {
		return 0, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return 0, nil
	}

	core, err := r.core(r.pool)
	if err != nil {
		return 0, err
	}

	n, err := core.CompletePendingInboxBefore(ctx, before, limit, "inbox age exceeded")
	if err != nil {
		return 0, fmt.Errorf("mark stale webhook inbox: %w", err)
	}

	return n, nil
}

func (r *Repository) PruneTerminalBefore(ctx context.Context, before time.Time, limit int) (int64, error) {
	if r == nil || r.pool == nil {
		return 0, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return 0, nil
	}

	core, err := r.core(r.pool)
	if err != nil {
		return 0, err
	}

	n, err := core.PruneInboxBefore(ctx, before, limit)
	if err != nil {
		return 0, fmt.Errorf("prune webhook inbox: %w", err)
	}

	return n, nil
}
