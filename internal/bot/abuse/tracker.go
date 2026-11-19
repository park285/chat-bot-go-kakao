package abuse

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/valkey-io/valkey-go"
)

var ErrBackendUnavailable = errors.New("abuse tracker backend unavailable")

const (
	violationKeyPrefix = "bot:guard:vio:"
	muteCountKeyPrefix = "bot:guard:mc:"
	muteKeyPrefix      = "bot:guard:mute:"
)

func guardKey(prefix, key string) string {
	return prefix + "{" + key + "}"
}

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

type ValkeyTracker struct {
	client valkey.Client
	policy Policy
}

func NewValkeyTracker(client valkey.Client, policy Policy) *ValkeyTracker {
	return &ValkeyTracker{client: client, policy: policy}
}

func (t *ValkeyTracker) muteCountTTL() time.Duration {
	ttl := t.policy.MaxMute * 4
	if ttl < time.Hour {
		return time.Hour
	}

	return ttl
}

func (t *ValkeyTracker) Record(ctx context.Context, key string) (Result, error) {
	if t == nil || t.client == nil {
		return Result{}, ErrBackendUnavailable
	}

	vioKey := guardKey(violationKeyPrefix, key)

	replies, err := t.execMulti(ctx,
		t.client.B().Incr().Key(vioKey).Build(),
		t.client.B().Pexpire().Key(vioKey).Milliseconds(t.policy.Window.Milliseconds()).Nx().Build(),
	)
	if err != nil {
		return Result{}, fmt.Errorf("record violation counter: %w", err)
	}

	count, err := replies[0].AsInt64()
	if err != nil {
		return Result{}, fmt.Errorf("read violation counter: %w", err)
	}

	if count < int64(t.policy.Threshold) {
		return Result{}, nil
	}

	result, err := t.escalate(ctx, key, vioKey)
	if err != nil {
		return Result{}, fmt.Errorf("escalate violation: %w", err)
	}

	return result, nil
}

func (t *ValkeyTracker) escalate(ctx context.Context, key, vioKey string) (Result, error) {
	mcKey := guardKey(muteCountKeyPrefix, key)

	previous, err := t.client.Do(ctx, t.client.B().Get().Key(mcKey).Build()).AsInt64()
	if err != nil && !valkey.IsValkeyNil(err) {
		return Result{}, fmt.Errorf("read mute stage: %w", err)
	}

	duration := nextMuteDuration(t.policy.BaseMute, t.policy.MaxMute, int(previous)+1)

	if _, err := t.execMulti(ctx,
		t.client.B().Del().Key(vioKey).Build(),
		t.client.B().Incr().Key(mcKey).Build(),
		t.client.B().Pexpire().Key(mcKey).Milliseconds(t.muteCountTTL().Milliseconds()).Build(),
		t.client.B().Set().Key(guardKey(muteKeyPrefix, key)).Value("1").Px(duration).Build(),
	); err != nil {
		return Result{}, fmt.Errorf("apply mute escalation: %w", err)
	}

	return Result{Muted: true, Duration: duration}, nil
}

func (t *ValkeyTracker) execMulti(ctx context.Context, commands ...valkey.Completed) ([]valkey.ValkeyMessage, error) {
	batch := make([]valkey.Completed, 0, len(commands)+2)

	batch = append(batch, t.client.B().Multi().Build())
	batch = append(batch, commands...)
	batch = append(batch, t.client.B().Exec().Build())

	responses := t.client.DoMulti(ctx, batch...)
	if len(responses) != len(batch) {
		return nil, fmt.Errorf("transaction response count %d, want %d", len(responses), len(batch))
	}

	for index := range len(responses) - 1 {
		if err := responses[index].Error(); err != nil {
			return nil, fmt.Errorf("queue transaction command %d: %w", index, err)
		}
	}

	replies, err := responses[len(responses)-1].ToArray()
	if err != nil {
		return nil, fmt.Errorf("execute transaction: %w", err)
	}

	if len(replies) != len(commands) {
		return nil, fmt.Errorf("transaction reply count %d, want %d", len(replies), len(commands))
	}

	for index := range replies {
		if err := replies[index].Error(); err != nil {
			return nil, fmt.Errorf("transaction command %d: %w", index, err)
		}
	}

	return replies, nil
}

func (t *ValkeyTracker) Muted(ctx context.Context, key string) (bool, error) {
	if t == nil || t.client == nil {
		return false, ErrBackendUnavailable
	}

	exists, err := t.client.Do(ctx, t.client.B().Exists().Key(guardKey(muteKeyPrefix, key)).Build()).AsInt64()
	if err != nil {
		return false, fmt.Errorf("check mute: %w", err)
	}

	return exists > 0, nil
}
