package image

import (
	"context"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type stubImageLocks struct {
	mu   sync.Mutex
	held map[string]bool
	fail map[types.LockScope]bool
}

func newStubImageLocks() *stubImageLocks {
	return &stubImageLocks{
		held: make(map[string]bool),
		fail: make(map[types.LockScope]bool),
	}
}

func (l *stubImageLocks) acquire(_ context.Context, meta *types.MessageContext, scope types.LockScope, _ time.Duration, onBusy func()) (func(), bool) {
	key := string(scope) + ":" + meta.RoomID + ":" + meta.SessionThreadKey() + ":" + meta.ActiveSessionID + ":" + meta.UserID

	l.mu.Lock()
	defer l.mu.Unlock()

	if l.fail[scope] || l.held[key] {
		onBusy()

		return nil, false
	}

	l.held[key] = true

	return func() {
		l.mu.Lock()
		defer l.mu.Unlock()

		delete(l.held, key)
	}, true
}

func testImageMeta() *types.MessageContext {
	return &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
}

func testOpenChatMeta(chatLogID string) *types.MessageContext {
	return &types.MessageContext{
		RoomID:     captureTestRoomID,
		UserID:     captureTestUserID,
		ChatLogID:  chatLogID,
		RoomType:   "OD",
		RoomLinkID: testOpenChatID,
	}
}
