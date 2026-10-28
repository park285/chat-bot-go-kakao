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

// guardKey는 한 사용자의 위반·단계·mute 키를 hash tag로 같은 slot에 둔다. MULTI/EXEC가 세 키를 함께 쓰므로
// cluster client에서도 한 transaction으로 보내려면 같은 slot이어야 한다.
func guardKey(prefix, key string) string {
	return prefix + "{" + key + "}"
}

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

// Record는 위반 1건을 기록한다. INCR과 PEXPIRE NX를 한 MULTI/EXEC로 매번 보내므로, 앞선 실패로 TTL을
// 잃은 카운터도 다음 위반 때 window TTL을 되찾고 영구 누적되지 않는다.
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

// escalate는 위반 카운터 초기화, mute 단계 증가와 TTL, mute 설정을 한 MULTI/EXEC로 적용한다. 키가 서로 다른
// slot이라 Lua를 쓸 수 없으므로 mute 기간은 직전 단계를 읽어 정한다. 같은 사용자의 동시 escalate가 겹치면 두 번째
// 기간이 한 단계 짧을 수 있지만, 네 쓰기는 함께 적용되거나 함께 빠져 TTL 없는 키나 mute 없는 단계 증가를 남기지 않는다.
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

// execMulti는 commands를 MULTI/EXEC로 보내고 EXEC 결과 배열을 돌려준다.
func (t *ValkeyTracker) execMulti(ctx context.Context, commands ...valkey.Completed) ([]valkey.ValkeyMessage, error) {
	batch := make([]valkey.Completed, 0, len(commands)+2)

	batch = append(batch, t.client.B().Multi().Build())
	batch = append(batch, commands...)
	batch = append(batch, t.client.B().Exec().Build())

	responses := t.client.DoMulti(ctx, batch...)
	// 응답 수가 batch와 다르면 EXEC 결과 위치를 특정할 수 없다(valkey-go는 빈 batch에 nil을 돌려준다).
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
