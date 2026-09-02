package bot

import (
	"context"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// 억제 창은 webhook inbox 재시도 전체 구간(MaxAttempts 6, 지수 backoff 약 31초)을 덮어야 한다.
const (
	queueFullNoticeSuppressWindow = time.Minute
	queueFullNoticeMaxEntries     = 10_000
)

type queueFullNoticeGate struct {
	mu        sync.Mutex
	last      map[string]time.Time
	nextSweep time.Time
}

func newQueueFullNoticeGate() *queueFullNoticeGate {
	return &queueFullNoticeGate{last: make(map[string]time.Time)}
}

func (g *queueFullNoticeGate) allow(roomID, messageKey string, now time.Time) bool {
	key := roomID + "\x00" + messageKey

	g.mu.Lock()
	defer g.mu.Unlock()

	if !now.Before(g.nextSweep) {
		for existingKey, stamped := range g.last {
			if now.Sub(stamped) >= queueFullNoticeSuppressWindow {
				delete(g.last, existingKey)
			}
		}

		g.nextSweep = now.Add(queueFullNoticeSuppressWindow)
	}

	if last, ok := g.last[key]; ok && now.Sub(last) < queueFullNoticeSuppressWindow {
		return false
	}

	if len(g.last) >= queueFullNoticeMaxEntries {
		oldestKey := ""

		var oldest time.Time

		for existingKey, stamped := range g.last {
			if oldestKey == "" || stamped.Before(oldest) {
				oldestKey = existingKey
				oldest = stamped
			}
		}

		delete(g.last, oldestKey)
	}

	g.last[key] = now

	return true
}

func (g *queueFullNoticeGate) release(roomID, messageKey string, stamped time.Time) {
	key := roomID + "\x00" + messageKey

	g.mu.Lock()
	defer g.mu.Unlock()

	if last, ok := g.last[key]; ok && last.Equal(stamped) {
		delete(g.last, key)
	}
}

func notifyQueueFull(ctx context.Context, s *Service, meta *types.MessageContext, messageKey, failureLog string) {
	if meta == nil {
		return
	}

	now := time.Now()
	if !s.queueFullNotices.allow(meta.RoomID, messageKey, now) {
		return
	}

	if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get(messageKey), types.ReplyPolicy{FailureLog: failureLog}) {
		s.queueFullNotices.release(meta.RoomID, messageKey, now)
	}
}
