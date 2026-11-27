package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/park285/shared-go/sqlite/sqlitestore"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

const decodeFailureDetail = "webhook inbox payload decode failed"

func (r *Repository) MarkSucceeded(ctx context.Context, item Item) (Transition, error) {
	if err := r.transition(ctx, item, new(""), false, func(core *sqlitestore.Store) error { return core.Complete(ctx, item.claim(), "") }); err != nil {
		return failedTransition(err), fmt.Errorf("mark webhook inbox item succeeded: %w", err)
	}

	return Transition{Kind: TransitionSucceeded}, nil
}

func (r *Repository) MarkRetry(
	ctx context.Context,
	item Item,
	detail string,
	availableAt time.Time,
	maxAttempts int,
) (Transition, error) {
	if reason, terminal := deadReasonForRetry(detail, item.Attempts, maxAttempts); terminal {
		if err := r.markDead(ctx, item, detail); err != nil {
			return failedTransition(err), fmt.Errorf("mark webhook inbox item dead (%s): %w", reason, err)
		}

		return Transition{Kind: TransitionDead, DeadReason: reason}, nil
	}

	if err := r.transition(ctx, item, new(truncateInboxError(detail)), true, func(core *sqlitestore.Store) error { return core.ReleaseInboxAt(ctx, item.claim(), availableAt) }); err != nil {
		return failedTransition(err), fmt.Errorf("mark webhook inbox item retryable: %w", err)
	}

	return Transition{Kind: TransitionRetry}, nil
}

func (r *Repository) MarkUnattempted(ctx context.Context, item Item, availableAt time.Time) (Transition, error) {
	if err := r.transition(ctx, item, nil, false, func(core *sqlitestore.Store) error { return core.DeferInboxUntil(ctx, item.claim(), availableAt) }); err != nil {
		return failedTransition(err), fmt.Errorf("release webhook inbox item without attempt: %w", err)
	}

	return Transition{Kind: TransitionReleased}, nil
}

func (r *Repository) MarkStaleClaim(ctx context.Context, item Item) (Transition, error) {
	if !r.available() {
		return failedTransition(errRepositoryUnavailable), errRepositoryUnavailable
	}

	scope := r.store.Options().Scope

	result, err := r.reconcileInbox(ctx, true, 0, selectStaleClaimSQL, func(int64) []any {
		return []any{scope, item.ID, item.MessageID, item.ClaimToken, time.Now().UnixMilli()}
	})
	if err != nil {
		return failedTransition(err), fmt.Errorf("mark webhook inbox item stale: %w", err)
	}

	if result.count() == 0 {
		return failedTransition(ErrClaimLost), ErrClaimLost
	}

	if result.Unknown > 0 {
		return Transition{Kind: TransitionDead, DeadReason: DeadReasonUnknown}, nil
	}

	if result.Completed > 0 {
		return Transition{Kind: TransitionSucceeded}, nil
	}

	return Transition{Kind: TransitionStale}, nil
}

func (r *Repository) markDead(ctx context.Context, item Item, detail string) error {
	detail = truncateInboxError(detail)

	reason := detail

	if reason == "" {
		reason = "max attempts exhausted"
	}

	return r.transition(ctx, item, new(detail), false, func(core *sqlitestore.Store) error { return core.ManualReviewInbox(ctx, item.claim(), reason) })
}

func (r *Repository) transition(ctx context.Context, item Item, detail *string, retryScheduled bool, apply func(*sqlitestore.Store) error) error {
	return r.inTransaction(ctx, func(tx *statedb.Tx, core *sqlitestore.Store) error {
		if err := apply(core); err != nil {
			return err
		}

		return updateInboxMetadata(ctx, tx, []int64{item.ID}, detail, retryScheduled)
	})
}

func updateInboxMetadata(ctx context.Context, tx *statedb.Tx, ids []int64, detail *string, retryScheduled bool) error {
	if len(ids) == 0 {
		return nil
	}

	encoded, err := statedb.JSONList(ids)
	if err != nil {
		return fmt.Errorf("update inbox metadata: %w", err)
	}

	result, err := tx.ExecContext(ctx, updateRetryErrorsSQL, encoded, detail, retryScheduled)
	if err != nil {
		return fmt.Errorf("update inbox metadata: %w", err)
	}

	updated, err := result.RowsAffected()
	if err != nil {
		return fmt.Errorf("count updated inbox metadata: %w", err)
	}

	if updated != int64(len(ids)) {
		return errors.New("webhook inbox metadata missing for transition")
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
