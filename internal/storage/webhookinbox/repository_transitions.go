package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"
)

const decodeFailureDetail = "webhook inbox payload decode failed"

func (r *Repository) MarkSucceeded(ctx context.Context, item Item) (Transition, error) {
	if err := r.updateClaim(ctx, item, queryMarkSucceeded); err != nil {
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
		if err := r.updateClaim(ctx, item, queryMarkDead, truncateInboxError(detail)); err != nil {
			return failedTransition(err), fmt.Errorf("mark webhook inbox item dead (%s): %w", reason, err)
		}

		return Transition{Kind: TransitionDead, DeadReason: reason}, nil
	}

	if err := r.updateClaim(ctx, item, queryMarkRetry, availableAt.UTC(), truncateInboxError(detail)); err != nil {
		return failedTransition(err), fmt.Errorf("mark webhook inbox item retryable: %w", err)
	}

	return Transition{Kind: TransitionRetry}, nil
}

func (r *Repository) MarkUnattempted(ctx context.Context, item Item, availableAt time.Time) (Transition, error) {
	if err := r.updateClaim(ctx, item, queryReleaseUnattempted, availableAt.UTC()); err != nil {
		return failedTransition(err), fmt.Errorf("release webhook inbox item without attempt: %w", err)
	}

	return Transition{Kind: TransitionReleased}, nil
}

func (r *Repository) MarkStaleClaim(ctx context.Context, item Item) (Transition, error) {
	if err := r.updateClaim(ctx, item, queryMarkStaleClaim); err != nil {
		return failedTransition(err), fmt.Errorf("mark webhook inbox item stale: %w", err)
	}

	return Transition{Kind: TransitionStale}, nil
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
