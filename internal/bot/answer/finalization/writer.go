package finalization

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type Writer struct {
	Deps contracts.Deps
}

func (w Writer) Finalize(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage cliproxy.TokenUsage, model string) bool {
	target := answerSideEffectTarget{
		RoomID: meta.RoomID, UserID: meta.UserID, ActiveSessionID: meta.ActiveSessionID,
		SessionThreadID: meta.SessionThreadKey(),
	}

	return w.finalizeForTarget(ctx, target, promptText, answer, usage, model)
}

func (w Writer) FinalizeStaged(ctx context.Context, staged contracts.StagedReply, promptText string) bool {
	target := answerSideEffectTarget{
		RoomID: staged.RoomID, UserID: staged.UserID, ActiveSessionID: staged.ActiveSessionID,
		SessionThreadID: staged.SessionThreadID,
		IdempotencyKey:  strings.TrimSpace(staged.CanonicalMessageID),
	}

	return w.finalizeForTarget(ctx, target, promptText, staged.StorageText, staged.Usage, staged.Model)
}

type answerSideEffectTarget struct {
	RoomID          string
	UserID          string
	ActiveSessionID string
	SessionThreadID string
	IdempotencyKey  string
}

func (w Writer) finalizeForTarget(ctx context.Context, target answerSideEffectTarget, promptText, answer string, usage cliproxy.TokenUsage, model string) bool {
	appendCtx, cancel := w.Deps.Runtime.NewSessionAppendContext(ctx)
	defer cancel()

	appendErr := w.appendSession(appendCtx, target, promptText, answer, usage, model)
	if appendErr != nil {
		if w.Deps.Metrics != nil {
			w.Deps.Metrics.ObserveBotSessionAppendFailure()
		}

		if w.Deps.Logger != nil {
			w.Deps.Logger.Warn("session_append_failed", slog.Any("error", appendErr))
		}

		return false
	}

	if metadataErr := w.updateSessionMetadata(appendCtx, target, promptText); metadataErr != nil {
		if w.Deps.Logger != nil {
			w.Deps.Logger.Warn("session_metadata_incr_failed", slog.Any("error", metadataErr), slog.String("session_id", target.ActiveSessionID))
		}

		if target.IdempotencyKey != "" {
			return false
		}
	}

	return true
}

func (w Writer) updateSessionMetadata(ctx context.Context, target answerSideEffectTarget, promptText string) error {
	if target.ActiveSessionID == "" || w.Deps.MetadataRepo == nil {
		return nil
	}

	if target.IdempotencyKey == "" {
		if err := w.Deps.MetadataRepo.IncrementTurnCount(ctx, target.ActiveSessionID, promptText); err != nil {
			return fmt.Errorf("increment answer session turn count: %w", err)
		}

		return nil
	}

	idempotentMetadata, ok := w.Deps.MetadataRepo.(contracts.IdempotentSessionMetadataRepo)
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

func (w Writer) CleanupStagedMarker(ctx context.Context, staged contracts.StagedReply) error {
	idempotencyKey := strings.TrimSpace(staged.CanonicalMessageID)
	if idempotencyKey == "" {
		return nil
	}

	cleaner, ok := w.Deps.Sessions.(contracts.SessionIdempotencyCleaner)
	if !ok {
		return errors.New("session idempotency cleanup capability unavailable")
	}

	cleanupCtx, cancel := w.Deps.Runtime.NewSessionAppendContext(ctx)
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

func (w Writer) appendSession(ctx context.Context, target answerSideEffectTarget, promptText, answer string, usage cliproxy.TokenUsage, model string) error {
	if target.IdempotencyKey == "" {
		if err := w.appendLegacySession(ctx, target, promptText, answer, usage, model); err != nil {
			return fmt.Errorf("append legacy answer session: %w", err)
		}

		return nil
	}

	idempotentSessions, ok := w.Deps.Sessions.(contracts.IdempotentSessionStore)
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

func (w Writer) appendLegacySession(ctx context.Context, target answerSideEffectTarget, promptText, answer string, usage cliproxy.TokenUsage, model string) error {
	if target.ActiveSessionID != "" {
		if err := w.Deps.Sessions.AppendTurnPairManaged(ctx, target.ActiveSessionID, target.RoomID, target.UserID, promptText, answer, usage, model); err != nil {
			return fmt.Errorf("append managed answer session: %w", err)
		}

		return nil
	}

	if err := w.Deps.Sessions.AppendTurnPair(ctx, target.RoomID, target.SessionThreadID, target.UserID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append answer session: %w", err)
	}

	return nil
}
