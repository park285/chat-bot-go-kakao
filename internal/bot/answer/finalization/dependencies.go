package finalization

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type SessionAppender interface {
	AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error
	AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error
}

type Metrics interface {
	ObserveBotSessionAppendFailure()
}

type Writer struct {
	sessions      SessionAppender
	metadata      contracts.SessionMetadataRepo
	metrics       Metrics
	logger        *slog.Logger
	appendTimeout time.Duration
}

func New(sessions SessionAppender, metadata contracts.SessionMetadataRepo, metrics Metrics, logger *slog.Logger, appendTimeout time.Duration) Writer {
	return Writer{
		sessions: sessions, metadata: metadata, metrics: metrics,
		logger: logger, appendTimeout: appendTimeout,
	}
}

func (w Writer) newSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	if ctx == nil {
		ctx = context.Background()
	}

	// 기존 child-timeout 정책을 유지하며 Service를 캡처하는 메서드 값을 보관하지 않는다.
	if w.appendTimeout <= 0 {
		return ctx, func() {}
	}

	return context.WithTimeout(ctx, w.appendTimeout)
}
