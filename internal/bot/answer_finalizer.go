package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func (s answerController) finalizeAnswer(ctx context.Context, meta *messageContext, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string) {
	appendCtx, cancel := s.newSessionAppendContext(ctx)
	defer cancel()

	var appendErr error

	if meta.activeSessionID != "" {
		appendErr = s.sessions.AppendTurnPairManaged(appendCtx, meta.activeSessionID, meta.roomID, meta.userID, promptText, answer, usage, model)
	} else {
		keys := meta.sessionKeyArgs()

		appendErr = s.sessions.AppendTurnPair(appendCtx, keys.roomID, keys.threadID, keys.userID, promptText, answer, usage, model)
	}

	if appendErr != nil && s.logger != nil {
		s.logger.Warn("session_append_failed", slog.Any("error", appendErr))
	}

	if meta.activeSessionID != "" && s.metadataRepo != nil && appendErr == nil {
		if incrErr := s.metadataRepo.IncrementTurnCount(appendCtx, meta.activeSessionID, promptText); incrErr != nil && s.logger != nil {
			s.logger.Warn("session_metadata_incr_failed", slog.Any("error", incrErr), slog.String("session_id", meta.activeSessionID))
		}
	}

	if s.memoryCapture != nil && meta.memoryEnabled {
		s.memoryCapture.Enqueue(ctx, meta.roomID, meta.userID, meta.captureThreadID(), promptText, answer, modelAnswer, model)
	}
}

func (s *Service) newSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return withDetachedTimeout(ctx, s.sessionAppendTimeout)
}

func resolveStoredModel(values ...string) string {
	for _, value := range values {
		if trimmed := strings.TrimSpace(value); trimmed != "" {
			return trimmed
		}
	}

	return ""
}

func validateAnswerOutputs(output answerOutput) error {
	if err := validateGeneratedAnswer(output.ReplyText); err != nil {
		return fmt.Errorf("validate reply text: %w", err)
	}

	if storage := strings.TrimSpace(output.StorageText); storage != "" && storage != output.ReplyText {
		if err := validateGeneratedAnswer(storage); err != nil {
			return fmt.Errorf("validate storage text: %w", err)
		}
	}

	return nil
}
