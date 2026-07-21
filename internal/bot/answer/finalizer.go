package answer

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/memcapture"
)

func (s Controller) finalizeAnswer(ctx context.Context, meta *messageContext, promptText, answer string, usage cliproxy.TokenUsage, model string) bool {
	target := answerSideEffectTarget{
		RoomID: meta.RoomID, UserID: meta.UserID, ActiveSessionID: meta.ActiveSessionID,
		SessionThreadID: meta.SessionThreadKey(), CaptureThreadID: meta.CaptureThreadID(), MemoryEnabled: meta.MemoryEnabled,
	}

	return s.finalizeAnswerForTarget(ctx, target, promptText, answer, usage, model)
}

func (s Controller) finalizeStagedAnswer(ctx context.Context, staged StagedReply, promptText string) bool {
	target := answerSideEffectTarget{
		RoomID: staged.RoomID, UserID: staged.UserID, ActiveSessionID: staged.ActiveSessionID,
		SessionThreadID: staged.SessionThreadID, CaptureThreadID: staged.CaptureThreadID, MemoryEnabled: staged.MemoryEnabled,
		IdempotencyKey: strings.TrimSpace(staged.CanonicalMessageID),
	}

	return s.finalizeAnswerForTarget(ctx, target, promptText, staged.StorageText, staged.Usage, staged.Model)
}

type answerSideEffectTarget struct {
	RoomID          string
	UserID          string
	ActiveSessionID string
	SessionThreadID string
	CaptureThreadID string
	MemoryEnabled   bool
	IdempotencyKey  string
}

func (s Controller) finalizeAnswerForTarget(ctx context.Context, target answerSideEffectTarget, promptText, answer string, usage cliproxy.TokenUsage, model string) bool {
	appendCtx, cancel := s.Deps.Runtime.NewSessionAppendContext(ctx)
	defer cancel()

	appendErr := s.appendAnswerSession(appendCtx, target, promptText, answer, usage, model)
	if appendErr != nil {
		if s.Deps.Metrics != nil {
			s.Deps.Metrics.ObserveBotSessionAppendFailure()
		}

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_append_failed", slog.Any("error", appendErr))
		}

		return false
	}

	if metadataErr := s.updateAnswerSessionMetadata(appendCtx, target, promptText); metadataErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_metadata_incr_failed", slog.Any("error", metadataErr), slog.String("session_id", target.ActiveSessionID))
		}

		if target.IdempotencyKey != "" {
			return false
		}
	}

	captureID, captureErr := s.captureAnswerMemory(ctx, target, promptText, answer, model)
	if captureErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("memory_capture_failed", slog.Any("error", captureErr), slog.String("capture_id", captureID))
		}

		return false
	}

	return true
}

func (s Controller) updateAnswerSessionMetadata(ctx context.Context, target answerSideEffectTarget, promptText string) error {
	if target.ActiveSessionID == "" || s.Deps.MetadataRepo == nil {
		return nil
	}

	if target.IdempotencyKey == "" {
		if err := s.Deps.MetadataRepo.IncrementTurnCount(ctx, target.ActiveSessionID, promptText); err != nil {
			return fmt.Errorf("increment answer session turn count: %w", err)
		}

		return nil
	}

	idempotentMetadata, ok := s.Deps.MetadataRepo.(IdempotentSessionMetadataRepo)
	if !ok {
		return errors.New("idempotent session metadata capability unavailable")
	}

	result, err := idempotentMetadata.IncrementTurnCountOnce(ctx, target.ActiveSessionID, target.IdempotencyKey, promptText)
	if err != nil {
		return fmt.Errorf("increment answer session turn count idempotently: %w", err)
	}

	if !result.SessionFound {
		return errors.New("increment answer session turn count idempotently: session is missing")
	}

	return nil
}

func (s Controller) cleanupStagedAnswerMarker(ctx context.Context, staged StagedReply) error {
	idempotencyKey := strings.TrimSpace(staged.CanonicalMessageID)
	if idempotencyKey == "" {
		return nil
	}

	cleaner, ok := s.Deps.Sessions.(SessionIdempotencyCleaner)
	if !ok {
		return errors.New("session idempotency cleanup capability unavailable")
	}

	cleanupCtx, cancel := s.Deps.Runtime.NewSessionAppendContext(ctx)
	defer cancel()

	if staged.ActiveSessionID != "" {
		if err := cleaner.RemoveManagedAppliedExchange(cleanupCtx, staged.ActiveSessionID, idempotencyKey); err != nil {
			return fmt.Errorf("remove managed answer session idempotency marker: %w", err)
		}

		return nil
	}

	if err := cleaner.RemoveAppliedExchange(cleanupCtx, staged.RoomID, staged.SessionThreadID, staged.UserID, idempotencyKey); err != nil {
		return fmt.Errorf("remove answer session idempotency marker: %w", err)
	}

	return nil
}

func (s Controller) captureAnswerMemory(ctx context.Context, target answerSideEffectTarget, promptText, answer, model string) (string, error) {
	if s.Deps.MemoryCapture == nil || !target.MemoryEnabled {
		return "", nil
	}

	if target.IdempotencyKey == "" {
		s.Deps.MemoryCapture.Enqueue(ctx, target.RoomID, target.UserID, target.CaptureThreadID, promptText, answer, model)

		return "", nil
	}

	captureID := memcapture.CanonicalCaptureID(target.IdempotencyKey)
	if err := s.Deps.MemoryCapture.Capture(ctx, captureID, target.RoomID, target.UserID, target.CaptureThreadID, promptText, answer, model); err != nil {
		return captureID, fmt.Errorf("capture staged answer memory: %w", err)
	}

	return captureID, nil
}

func (s Controller) appendAnswerSession(ctx context.Context, target answerSideEffectTarget, promptText, answer string, usage cliproxy.TokenUsage, model string) error {
	if target.IdempotencyKey == "" {
		if err := s.appendLegacyAnswerSession(ctx, target, promptText, answer, usage, model); err != nil {
			return fmt.Errorf("append legacy answer session: %w", err)
		}

		return nil
	}

	idempotentSessions, ok := s.Deps.Sessions.(IdempotentSessionStore)
	if !ok {
		return errors.New("idempotent session append capability unavailable")
	}

	if target.ActiveSessionID != "" {
		if err := idempotentSessions.AppendTurnPairManagedIdempotent(ctx, target.ActiveSessionID, target.RoomID, target.UserID, promptText, answer, usage, model, target.IdempotencyKey); err != nil {
			return fmt.Errorf("append managed answer session idempotently: %w", err)
		}

		return nil
	}

	if err := idempotentSessions.AppendTurnPairIdempotent(ctx, target.RoomID, target.SessionThreadID, target.UserID, promptText, answer, usage, model, target.IdempotencyKey); err != nil {
		return fmt.Errorf("append answer session idempotently: %w", err)
	}

	return nil
}

func (s Controller) appendLegacyAnswerSession(ctx context.Context, target answerSideEffectTarget, promptText, answer string, usage cliproxy.TokenUsage, model string) error {
	if target.ActiveSessionID != "" {
		if err := s.Deps.Sessions.AppendTurnPairManaged(ctx, target.ActiveSessionID, target.RoomID, target.UserID, promptText, answer, usage, model); err != nil {
			return fmt.Errorf("append managed answer session: %w", err)
		}

		return nil
	}

	if err := s.Deps.Sessions.AppendTurnPair(ctx, target.RoomID, target.SessionThreadID, target.UserID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append answer session: %w", err)
	}

	return nil
}

var resolveStoredModel = bottypes.ResolveStoredModel

func validateAnswerOutputs(
	protection generationprotect.GenerationProtection,
	output AnswerOutput,
	decodedStructured bool,
) error {
	if err := validateAnswerText(protection, output.ReplyText, decodedStructured); err != nil {
		return fmt.Errorf("validate reply text: %w", err)
	}

	if storage := strings.TrimSpace(output.StorageText); storage != "" && storage != output.ReplyText {
		if err := validateAnswerText(protection, storage, decodedStructured); err != nil {
			return fmt.Errorf("validate storage text: %w", err)
		}
	}

	if output.Artifact != nil {
		if err := validateAnswerText(protection, string(output.Artifact.Content), true); err != nil {
			return fmt.Errorf("validate artifact content: %w", err)
		}
	}

	return nil
}

func validateAnswerText(
	protection generationprotect.GenerationProtection,
	text string,
	decodedStructured bool,
) error {
	if decodedStructured {
		if err := protection.ValidateDecodedStructuredText(text); err != nil {
			return fmt.Errorf("validate decoded structured answer text: %w", err)
		}

		return nil
	}

	if err := protection.Validate(text); err != nil {
		return fmt.Errorf("validate answer text: %w", err)
	}

	return nil
}
