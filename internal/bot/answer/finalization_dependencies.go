package answer

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

type SessionAppender interface {
	AppendTurnPairIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage ai.TokenUsage, model, idempotencyKey string) error
}

type SessionAppendFailureMetrics interface {
	ObserveBotSessionAppendFailure()
}

type FinalizationWriter struct {
	sessions      SessionAppender
	metadata      SessionMetadataRepo
	metrics       SessionAppendFailureMetrics
	logger        *slog.Logger
	appendTimeout time.Duration
}

func NewFinalizationWriter(sessions SessionAppender, metadata SessionMetadataRepo, metrics SessionAppendFailureMetrics, logger *slog.Logger, appendTimeout time.Duration) FinalizationWriter {
	return FinalizationWriter{
		sessions: sessions, metadata: metadata, metrics: metrics,
		logger: logger, appendTimeout: appendTimeout,
	}
}
