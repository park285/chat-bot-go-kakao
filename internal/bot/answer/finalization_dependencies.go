package answer

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

// SessionAppender는 확정한 응답을 멱등 키와 함께 일반 또는 관리 세션에 저장한다.
type SessionAppender interface {
	AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage ai.TokenUsage, model, idempotencyKey string) error
	AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage ai.TokenUsage, model, idempotencyKey string) error
}

// SessionAppendFailureMetrics는 세션 기록 실패를 관측하는 최소 계측 계약이다.
type SessionAppendFailureMetrics interface {
	ObserveBotSessionAppendFailure()
}

// FinalizationWriter는 응답의 세션·메타데이터 기록과 staging marker 정리를 수행한다.
type FinalizationWriter struct {
	sessions      SessionAppender
	metadata      SessionMetadataRepo
	metrics       SessionAppendFailureMetrics
	logger        *slog.Logger
	appendTimeout time.Duration
}

// NewFinalizationWriter는 finalization 의존성과 작업별 시간 예산을 보관하며 저장소 I/O는 실행하지 않는다.
func NewFinalizationWriter(sessions SessionAppender, metadata SessionMetadataRepo, metrics SessionAppendFailureMetrics, logger *slog.Logger, appendTimeout time.Duration) FinalizationWriter {
	return FinalizationWriter{
		sessions: sessions, metadata: metadata, metrics: metrics,
		logger: logger, appendTimeout: appendTimeout,
	}
}
