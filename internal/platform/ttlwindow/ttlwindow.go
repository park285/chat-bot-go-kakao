package ttlwindow

import (
	"context"
	"fmt"
	"time"

	"github.com/valkey-io/valkey-go"
)

type Store interface {
	Reserve(ctx context.Context, key, token string, ttl time.Duration) (bool, error)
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

func (s *ValkeyStore) Release(ctx context.Context, key, token string) error {
	if err := s.client.Do(ctx, s.client.B().Delifeq().Key(key).Value(token).Build()).Error(); err != nil {
		return fmt.Errorf("release ttl window: %w", err)
	}

	return nil
}
