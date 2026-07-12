package answer

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s Controller) finalizeAnswer(ctx context.Context, meta *messageContext, promptText, answer string, usage cliproxy.TokenUsage, model string) {
	appendCtx, cancel := s.Deps.Runtime.NewSessionAppendContext(ctx)
	defer cancel()

	var appendErr error

	if meta.ActiveSessionID != "" {
		appendErr = s.Deps.Sessions.AppendTurnPairManaged(appendCtx, meta.ActiveSessionID, meta.RoomID, meta.UserID, promptText, answer, usage, model)
	} else {
		keys := meta.SessionKeyArgs()

		appendErr = s.Deps.Sessions.AppendTurnPair(appendCtx, keys.RoomID, keys.ThreadID, keys.UserID, promptText, answer, usage, model)
	}

	if appendErr != nil {
		if s.Deps.Metrics != nil {
			s.Deps.Metrics.ObserveBotSessionAppendFailure()
		}

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_append_failed", slog.Any("error", appendErr))
		}
	}

	if meta.ActiveSessionID != "" && s.Deps.MetadataRepo != nil && appendErr == nil {
		if incrErr := s.Deps.MetadataRepo.IncrementTurnCount(appendCtx, meta.ActiveSessionID, promptText); incrErr != nil && s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_metadata_incr_failed", slog.Any("error", incrErr), slog.String("session_id", meta.ActiveSessionID))
		}
	}

	if s.Deps.MemoryCapture != nil && meta.MemoryEnabled {
		s.Deps.MemoryCapture.Enqueue(ctx, meta.RoomID, meta.UserID, meta.CaptureThreadID(), promptText, answer, model)
	}
}

var resolveStoredModel = bottypes.ResolveStoredModel

func validateAnswerOutputs(protection generationprotect.GenerationProtection, output AnswerOutput) error {
	if err := protection.Validate(output.ReplyText); err != nil {
		return fmt.Errorf("validate reply text: %w", err)
	}

	if storage := strings.TrimSpace(output.StorageText); storage != "" && storage != output.ReplyText {
		if err := protection.Validate(storage); err != nil {
			return fmt.Errorf("validate storage text: %w", err)
		}
	}

	return nil
}
