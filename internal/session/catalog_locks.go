package session

import (
	"context"
	"fmt"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func (c *ValkeySessionCatalog) deleteActiveSessionIfSame(ctx context.Context, client valkey.Client, roomID, userID, sessionID string) error {
	key := memoryv2.ActiveSessionKey(roomID, userID)
	if err := client.Do(ctx, client.B().Delifeq().Key(key).Value(sessionID).Build()).Error(); err != nil {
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
