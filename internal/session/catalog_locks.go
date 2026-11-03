package session

import (
	"context"
	"fmt"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func (c *ValkeySessionCatalog) deleteActiveSessionIfSame(ctx context.Context, client valkey.Client, roomID, userID, sessionID string) error {
	// DELIFEQ는 비교와 삭제를 서버에서 한 번에 하므로 다른 연결이 그 사이에 공개한 새 포인터를 지우지 않는다.
	// 0(key 없음·다른 세션)은 지울 포인터가 없다는 뜻이다.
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
