package webhookinbox

import (
	"context"
	"log/slog"
	"time"

	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/workerpool"
)

func (r *Runtime) finalizeTracked(parent context.Context, item Item, outcome workerpool.JobOutcome, handlerRan bool) {
	ctx, cancel := context.WithTimeout(context.WithoutCancel(parent), r.config.CleanupTimeout)
	defer cancel()

	r.finalize(ctx, item, outcome, handlerRan)
}

func (r *Runtime) finalize(ctx context.Context, item Item, outcome workerpool.JobOutcome, handlerRan bool) {
	var (
		transition Transition
		err        error
	)

	// 정산에만 예약 연결을 허용하고 뒤따르는 분석 기록은 일반 획득을 유지한다.
	settleCtx := pgxdb.WithControlAcquire(ctx)

	switch {
	case outcome == workerpool.JobOutcomeSuccess:
		transition, err = r.store.MarkSucceeded(settleCtx, item)
	case outcome == workerpool.JobOutcomeStale:
		transition, err = r.store.MarkStaleClaim(settleCtx, item)
	case !handlerRan && (outcome == workerpool.JobOutcomeRejected || outcome == workerpool.JobOutcomeShutdown):
		transition, err = r.store.MarkUnattempted(settleCtx, item, time.Now().Add(r.retryDelay(item.Attempts)))
	default:
		transition, err = r.store.MarkRetry(settleCtx, item, string(outcome), time.Now().Add(r.retryDelay(item.Attempts)), r.config.MaxAttempts)
	}

	if err != nil && !isContextDone(err) {
		r.logger.Error(
			"webhook_inbox_finalize_failed",
			slog.Int64("inbox_id", item.ID),
			slog.String("outcome", string(outcome)),
			slog.String("transition", string(transition.Kind)),
			slog.Any("error", err),
		)
	}

	if transition.Kind == TransitionDead {
		r.logger.Warn(
			"webhook_inbox_dead_letter",
			slog.Int64("inbox_id", item.ID),
			slog.String("reason", string(transition.DeadReason)),
			slog.Int("attempts", item.Attempts),
		)
	}

	r.recordFinalize(outcome, transition, err)
	r.recordAnalytics(ctx, outcome, transition, err, handlerRan)
}
