package abuse

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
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

type StateTracker struct {
	db     *statedb.DB
	policy Policy
}

func NewStateTracker(db *statedb.DB, policy Policy) *StateTracker {
	return &StateTracker{db: db, policy: policy}
}

func (t *StateTracker) Record(ctx context.Context, key string) (Result, error) {
	if t == nil || t.db == nil {
		return Result{}, ErrBackendUnavailable
	}

	var result Result

	err := statedb.Run(ctx, t.db, ErrBackendUnavailable, func(tx *statedb.Tx) error {
		recorded, err := t.record(ctx, tx, key)

		result = recorded

		return err
	})
	if err != nil {
		return Result{}, fmt.Errorf("record abuse violation: %w", err)
	}

	return result, nil
}

func (t *StateTracker) record(ctx context.Context, tx *statedb.Tx, key string) (Result, error) {
	var count int64

	if err := tx.QueryRowContext(ctx, recordViolationSQL, key, t.policy.Window.Milliseconds(), tx.NowMS()).Scan(&count); err != nil {
		return Result{}, fmt.Errorf("record violation: %w", err)
	}

	if count < int64(t.policy.Threshold) {
		return Result{}, nil
	}

	stageTTL := max(time.Hour, 4*t.policy.MaxMute)

	var stage int

	if err := tx.QueryRowContext(ctx, recordMessageCountSQL, key, stageTTL.Milliseconds(), tx.NowMS()).Scan(&stage); err != nil {
		return Result{}, fmt.Errorf("record escalation stage: %w", err)
	}

	duration := nextMuteDuration(t.policy.BaseMute, t.policy.MaxMute, stage)
	if duration < time.Millisecond {
		return Result{}, errors.New("mute duration below storage precision")
	}

	if _, err := tx.ExecContext(ctx, recordMuteSQL, key, duration.Milliseconds(), tx.NowMS()); err != nil {
		return Result{}, fmt.Errorf("record mute: %w", err)
	}

	if _, err := tx.ExecContext(ctx, clearViolationsSQL, key); err != nil {
		return Result{}, fmt.Errorf("clear violations: %w", err)
	}

	return Result{Muted: true, Duration: duration}, nil
}

func (t *StateTracker) Muted(ctx context.Context, key string) (bool, error) {
	if t == nil || t.db == nil {
		return false, ErrBackendUnavailable
	}

	var muted bool

	err := t.db.Reader().QueryRowContext(ctx, mutedSQL, key, time.Now().UnixMilli()).Scan(&muted)
	if err != nil {
		return false, errors.Join(ErrBackendUnavailable, ctx.Err())
	}

	return muted, nil
}

func PruneExpired(ctx context.Context, tx *statedb.Tx, limit int) (int64, error) {
	if limit <= 0 {
		return 0, errors.New("abuse prune requires positive batch size")
	}

	result, err := tx.ExecContext(ctx, pruneAbuseStateSQL, limit, tx.NowMS())
	if err != nil {
		return 0, errors.Join(ErrBackendUnavailable, ctx.Err())
	}

	affected, err := result.RowsAffected()
	if err != nil {
		return 0, errors.Join(ErrBackendUnavailable, err)
	}

	return affected, nil
}
