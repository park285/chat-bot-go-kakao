package finalization

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

// SessionAppender는 확정한 응답을 멱등 키와 함께 일반 또는 관리 세션에 저장한다.
type SessionAppender interface {
	AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error
	AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error
}

// Metrics는 세션 기록 실패를 관측하는 최소 계측 계약이다.
type Metrics interface {
	ObserveBotSessionAppendFailure()
}

// Writer는 응답의 세션·메타데이터 기록과 staging marker 정리를 수행한다.
type Writer struct {
	sessions      SessionAppender
	metadata      contracts.SessionMetadataRepo
	metrics       Metrics
	logger        *slog.Logger
	appendTimeout time.Duration
}

// New는 finalization 의존성과 작업별 시간 예산을 보관하며 저장소 I/O는 실행하지 않는다.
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
