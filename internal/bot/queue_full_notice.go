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
	// 억제 창은 webhook inbox 재시도 전체 구간(MaxAttempts 6, 지수 backoff 약 31초)을 덮어야 한다.
	queueFullNoticeSuppressWindow = time.Minute
	// 전송 실패 뒤의 해제는 요청 ctx가 끝나도(종료 중 취소) 실행해야 다음 재시도가 다시 알린다.
	queueFullNoticeReleaseTimeout = time.Second
)

// queueFullNoticeGate는 방·메시지 종류마다 억제 창 안에서 과부하 안내를 한 번만 보낸다.
// 운영 창은 Valkey key TTL이므로 재시작과 writer 인계 뒤에도 이어진다.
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

// allow는 창을 처음 연 호출에만 true와 해제용 token을 돌려준다. Valkey 오류는 안내를 보내는 쪽(fail-open)으로
// 처리하고 경고 로그로 드러낸다. 장애 중 durable 재시도마다 안내가 중복되는 편이 안내가 사라지는 것보다 낫다.
// 오류여도 SET NX가 서버에 적용됐을 수 있으므로 token을 함께 돌려줘, 전송 실패 시 release가 그 창을 닫게 한다.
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

// release는 전송에 실패한 창을 다시 연다. 같은 token일 때만 지우므로 그 사이 새로 열린 창은 남는다.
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
	if g.logger != nil {
		g.logger.Warn(event, slog.String("room", roomID), slog.String("message_key", messageKey), slog.Any("error", err))
	}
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
