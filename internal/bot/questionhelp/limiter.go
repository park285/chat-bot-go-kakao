package questionhelp

import (
	"context"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
)

const DefaultWindow = time.Minute

type Limiter struct {
	windows ttlwindow.Store
	window  time.Duration
}

func NewLimiter(windows ttlwindow.Store, window time.Duration) *Limiter {
	return &Limiter{windows: windows, window: window}
}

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
