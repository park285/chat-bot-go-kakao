package session

import (
	"context"
	"fmt"
	"sync"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func (c *ValkeySessionCatalog) deleteActiveSessionIfSame(ctx context.Context, client valkey.Client, roomID, userID, sessionID string) error {
	key := memoryv2.ActiveSessionKey(roomID, userID)
	c.activeLocks.Lock(key)
	defer c.activeLocks.Unlock(key)

	resp := client.Do(ctx, client.B().Get().Key(key).Build())
	if err := resp.Error(); err != nil {
		if valkey.IsValkeyNil(err) {
			return nil
		}

		return fmt.Errorf("read active session pointer: %w", err)
	}

	active, err := resp.ToString()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return nil
		}

		return fmt.Errorf("decode active session pointer: %w", err)
	}

	if active != sessionID {
		return nil
	}

	if err := client.Do(ctx, client.B().Del().Key(key).Build()).Error(); err != nil {
		return fmt.Errorf("delete active session pointer: %w", err)
	}

	return nil
}

func (c *ValkeySessionCatalog) sessionLocker() *memoryv2.SessionLocker {
	if c == nil || c.sessionLocks == nil {
		return memoryv2.DefaultSessionLocker()
	}

	return c.sessionLocks
}

const catalogKeyedMutexShardCount = 256

type catalogKeyedMutex struct {
	shards [catalogKeyedMutexShardCount]sync.Mutex
}

func (m *catalogKeyedMutex) Lock(key string) {
	m.shards[catalogKeyedMutexShard(key)].Lock()
}

func (m *catalogKeyedMutex) Unlock(key string) {
	m.shards[catalogKeyedMutexShard(key)].Unlock()
}

func catalogKeyedMutexShard(key string) uint8 {
	const (
		offset32 = 2166136261
		prime32  = 16777619
	)

	hash := uint32(offset32)

	for i := range len(key) {
		hash ^= uint32(key[i])

		hash *= prime32
	}

	return uint8(hash)
}
