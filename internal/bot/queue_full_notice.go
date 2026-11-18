package bot

import (
	"context"
	"crypto/rand"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
)

const (
	queueFullNoticeSuppressWindow = time.Minute
	queueFullNoticeReleaseTimeout = time.Second
)

type queueFullNoticeGate struct {
	windows ttlwindow.Store
	logger  *slog.Logger
}

func newQueueFullNoticeGate(windows ttlwindow.Store, logger *slog.Logger) *queueFullNoticeGate {
	return &queueFullNoticeGate{windows: windows, logger: logger}
}

func queueFullNoticeKey(roomID, messageKey string) string {
	return "chatbot:queue-full-notice:{" + roomID + "}:" + messageKey
}

func (g *queueFullNoticeGate) allow(ctx context.Context, roomID, messageKey string) (string, bool) {
	token := rand.Text()

	reserved, err := g.windows.Reserve(ctx, queueFullNoticeKey(roomID, messageKey), token, queueFullNoticeSuppressWindow)
	if err != nil {
		g.warn("queue_full_notice_gate_failed", roomID, messageKey, err)

		return token, true
	}

	if !reserved {
		return "", false
	}

	return token, true
}

func (g *queueFullNoticeGate) release(ctx context.Context, roomID, messageKey, token string) {
	if token == "" {
		return
	}

	releaseCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), queueFullNoticeReleaseTimeout)
	defer cancel()

	if err := g.windows.Release(releaseCtx, queueFullNoticeKey(roomID, messageKey), token); err != nil {
		g.warn("queue_full_notice_release_failed", roomID, messageKey, err)
	}
}

func (g *queueFullNoticeGate) warn(event, roomID, messageKey string, err error) {
	g.logger.Warn(event, slog.String("room", roomID), slog.String("message_key", messageKey), slog.Any("error", err))
}

func notifyQueueFull(ctx context.Context, s *Service, meta *types.MessageContext, messageKey, failureLog string) {
	if meta == nil {
		return
	}

	token, ok := s.queueFullNotices.allow(ctx, meta.RoomID, messageKey)
	if !ok {
		return
	}

	if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get(messageKey), types.ReplyPolicy{FailureLog: failureLog}) {
		s.queueFullNotices.release(ctx, meta.RoomID, messageKey, token)
	}
}
