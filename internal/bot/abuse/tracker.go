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

// Result는 위반 1건을 기록한 결과를 담는다. Muted가 true면 이번 기록으로 mute가 발동했다.
type Result struct {
	Muted    bool
	Duration time.Duration
}

// Tracker는 가드 위반을 누적 추적하고 임계 초과 시 임시 mute를 건다.
type Tracker interface {
	Record(ctx context.Context, key string) (Result, error)
	Muted(ctx context.Context, key string) (bool, error)
}

// NoopTracker는 에스컬레이션 비활성 시 사용한다. 절대 mute하지 않는다.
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

// muteCountTTL은 백오프 단계를 기억하는 기간이다. 이 기간 안에 재차 임계를 넘기면
// 이전 단계에서 이어 2배로 늘어난다. 너무 짧으면 백오프가 매번 리셋된다.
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

	vioKey := violationKeyPrefix + key

	count, err := t.client.Do(ctx, t.client.B().Incr().Key(vioKey).Build()).AsInt64()
	if err != nil {
		return Result{}, fmt.Errorf("incr violation counter: %w", err)
	}

	if count == 1 {
		if expireErr := t.client.Do(ctx, t.client.B().Pexpire().Key(vioKey).Milliseconds(t.policy.Window.Milliseconds()).Build()).Error(); expireErr != nil {
			return Result{}, fmt.Errorf("expire violation counter: %w", expireErr)
		}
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
	if err := t.client.Do(ctx, t.client.B().Del().Key(vioKey).Build()).Error(); err != nil {
		return Result{}, fmt.Errorf("reset violation counter: %w", err)
	}

	mcKey := muteCountKeyPrefix + key

	muteCount, err := t.client.Do(ctx, t.client.B().Incr().Key(mcKey).Build()).AsInt64()
	if err != nil {
		return Result{}, fmt.Errorf("incr mute counter: %w", err)
	}

	if err := t.client.Do(ctx, t.client.B().Pexpire().Key(mcKey).Milliseconds(t.muteCountTTL().Milliseconds()).Build()).Error(); err != nil {
		return Result{}, fmt.Errorf("expire mute counter: %w", err)
	}

	duration := nextMuteDuration(t.policy.BaseMute, t.policy.MaxMute, int(muteCount))

	muteKey := muteKeyPrefix + key
	if err := t.client.Do(ctx, t.client.B().Set().Key(muteKey).Value("1").Px(duration).Build()).Error(); err != nil {
		return Result{}, fmt.Errorf("set mute: %w", err)
	}

	return Result{Muted: true, Duration: duration}, nil
}

func (t *ValkeyTracker) Muted(ctx context.Context, key string) (bool, error) {
	if t == nil || t.client == nil {
		return false, ErrBackendUnavailable
	}

	exists, err := t.client.Do(ctx, t.client.B().Exists().Key(muteKeyPrefix+key).Build()).AsInt64()
	if err != nil {
		return false, fmt.Errorf("check mute: %w", err)
	}

	return exists > 0, nil
}
