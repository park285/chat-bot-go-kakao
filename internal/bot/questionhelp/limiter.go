package questionhelp

import (
	"context"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
)

const DefaultWindow = time.Minute

// Limiter는 방·사용자마다 window 안에서 도움말 카드 배치를 한 번만 허용한다. 창은 첫 허용 시각부터
// window 동안 유지되며, 운영 창은 Valkey key TTL이므로 재시작과 writer 인계 뒤에도 이어진다.
type Limiter struct {
	windows ttlwindow.Store
	window  time.Duration
}

func NewLimiter(windows ttlwindow.Store, window time.Duration) *Limiter {
	return &Limiter{windows: windows, window: window}
}

// Allow는 이 창에서 처음 요청한 경우에만 true를 돌려준다. 저장소 오류는 false와 함께 돌려주므로 호출자는
// 카드 대신 전체 plaintext 도움말을 보내 내용이 빠지지 않게 한다.
func (l *Limiter) Allow(ctx context.Context, roomID, userID string) (bool, error) {
	if l == nil || l.windows == nil {
		return false, nil
	}

	window := l.window
	if window <= 0 {
		window = DefaultWindow
	}

	key := "chatbot:question-help-cards:{" + strings.TrimSpace(roomID) + "}:" + strings.TrimSpace(userID)

	reserved, err := l.windows.Reserve(ctx, key, "1", window)
	if err != nil {
		return false, fmt.Errorf("reserve question help card window: %w", err)
	}

	return reserved, nil
}
