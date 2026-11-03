// Package ttlwindow는 key마다 TTL 동안 한 번만 열리는 창을 제공한다.
// Valkey 구현의 창은 key TTL이므로 프로세스 재시작과 writer 인계 뒤에도 이어진다.
package ttlwindow

import (
	"context"
	"fmt"
	"time"

	"github.com/valkey-io/valkey-go"
)

// Store는 TTL 창 저장소다. 네트워크 client는 synctest bubble의 가짜 시간을 멈추게 하므로 bubble 시험은 메모리 구현을 쓴다.
type Store interface {
	// Reserve는 key의 창이 비어 있을 때만 token으로 ttl 동안 열고 true를 돌려준다.
	Reserve(ctx context.Context, key, token string, ttl time.Duration) (bool, error)
	// Release는 key가 아직 token일 때만 창을 닫는다. 그 사이 다시 열린 창은 남는다.
	Release(ctx context.Context, key, token string) error
}

type ValkeyStore struct {
	client valkey.Client
}

func NewValkeyStore(client valkey.Client) *ValkeyStore {
	return &ValkeyStore{client: client}
}

func (s *ValkeyStore) Reserve(ctx context.Context, key, token string, ttl time.Duration) (bool, error) {
	err := s.client.Do(ctx, s.client.B().Set().Key(key).Value(token).Nx().Px(ttl).Build()).Error()
	if valkey.IsValkeyNil(err) {
		return false, nil
	}

	if err != nil {
		return false, fmt.Errorf("reserve ttl window: %w", err)
	}

	return true, nil
}

// Release는 DELIFEQ(Valkey 9.0+)로 비교와 삭제를 한 명령에 수행한다. 0(key 없음·다른 token)은 닫을 창이 없다는 뜻이다.
func (s *ValkeyStore) Release(ctx context.Context, key, token string) error {
	if err := s.client.Do(ctx, s.client.B().Delifeq().Key(key).Value(token).Build()).Error(); err != nil {
		return fmt.Errorf("release ttl window: %w", err)
	}

	return nil
}
