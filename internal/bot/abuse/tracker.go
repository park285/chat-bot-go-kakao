package abuse

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/pgwrite"
)

var ErrBackendUnavailable = errors.New("abuse tracker backend unavailable")

type Result struct {
	Muted    bool
	Duration time.Duration
}

type Tracker interface {
	Record(ctx context.Context, key string) (Result, error)
	Muted(ctx context.Context, key string) (bool, error)
}

type NoopTracker struct{}

func (NoopTracker) Record(context.Context, string) (Result, error) { return Result{}, nil }

func (NoopTracker) Muted(context.Context, string) (bool, error) { return false, nil }

type PostgresTracker struct {
	pool   *pgxpool.Pool
	policy Policy
}

func NewPostgresTracker(pool *pgxpool.Pool, policy Policy) *PostgresTracker {
	return &PostgresTracker{pool: pool, policy: policy}
}

func (t *PostgresTracker) Record(ctx context.Context, key string) (Result, error) {
	if t == nil || t.pool == nil {
		return Result{}, ErrBackendUnavailable
	}

	var result Result

	err := pgwrite.Run(ctx, t.pool, ErrBackendUnavailable, func(tx pgx.Tx) error {
		var count int64

		err := pgxdb.QueryRow(ctx, tx, recordViolationSQL, key, t.policy.Window.Milliseconds()).Scan(&count)

		if err != nil || count < int64(t.policy.Threshold) {
			return err
		}

		stageTTL := max(time.Hour, 4*t.policy.MaxMute)

		var stage int

		err = pgxdb.QueryRow(ctx, tx, recordMessageCountSQL, key, stageTTL.Milliseconds()).Scan(&stage)
		if err != nil {
			return err
		}

		duration := nextMuteDuration(t.policy.BaseMute, t.policy.MaxMute, stage)
		if duration < time.Millisecond {
			return errors.New("mute duration below storage precision")
		}

		if _, err := pgxdb.Exec(ctx, tx, recordMuteSQL, key, duration.Milliseconds()); err != nil {
			return err
		}

		if _, err := pgxdb.Exec(ctx, tx, clearViolationsSQL, key); err != nil {
			return err
		}

		result = Result{Muted: true, Duration: duration}

		return nil
	})
	if err != nil {
		return Result{}, fmt.Errorf("record abuse violation: %w", err)
	}

	return result, nil
}

func (t *PostgresTracker) Muted(ctx context.Context, key string) (bool, error) {
	if t == nil || t.pool == nil {
		return false, ErrBackendUnavailable
	}

	var muted bool

	err := pgxdb.QueryRow(ctx, t.pool, mutedSQL, key).Scan(&muted)
	if err != nil {
		return false, errors.Join(ErrBackendUnavailable, ctx.Err())
	}

	return muted, nil
}

func PruneExpired(ctx context.Context, tx pgx.Tx, limit int) (int64, error) {
	if limit <= 0 {
		return 0, errors.New("abuse prune requires positive batch size")
	}

	tag, err := pgxdb.Exec(ctx, tx, pruneAbuseStateSQL, limit)
	if err != nil {
		return 0, errors.Join(ErrBackendUnavailable, ctx.Err())
	}

	return tag.RowsAffected(), nil
}
