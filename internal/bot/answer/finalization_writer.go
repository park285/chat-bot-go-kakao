package answer

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/park285/shared-go/v2/pkg/db/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

// Finalize는 pipeline 밖에서 이미 보낸 답변을 세션에 기록하고 성공 여부를 돌려준다.
// 실패 원인 로그와 metric은 writer가 남기며, 호출자는 false를 버리지 않고 자기 문맥으로 기록한다.
func (w FinalizationWriter) Finalize(ctx context.Context, meta *types.MessageContext, promptText, answer string, tokenUsage ai.TokenUsage, model string) bool {
	target := answerSideEffectTarget{
		RoomID: meta.RoomID, UserID: meta.UserID, ActiveSessionID: meta.ActiveSessionID,
		SessionThreadID: meta.SessionThreadKey(),
		IdempotencyKey:  strings.TrimSpace(meta.CanonicalMessageID),
	}

	return w.finalizeForTarget(ctx, target, promptText, answer, tokenUsage, model)
}

func (w FinalizationWriter) finalizeStaged(ctx context.Context, staged usage.StagedReply, promptText string) bool {
	target := answerSideEffectTarget{
		RoomID: staged.RoomID, UserID: staged.UserID, ActiveSessionID: staged.ActiveSessionID,
		SessionThreadID: staged.SessionThreadID,
		IdempotencyKey:  strings.TrimSpace(staged.CanonicalMessageID),
	}

	tokenUsage := ai.TokenUsage{
		InputTokens: staged.InputTokens, OutputTokens: staged.OutputTokens, TotalTokens: staged.TotalTokens,
		CachedInput: staged.CachedInput, ReasoningOutput: staged.ReasoningOutput,
	}

	return w.finalizeForTarget(ctx, target, promptText, staged.StorageText, tokenUsage, staged.Model)
}

type answerSideEffectTarget struct {
	RoomID          string
	UserID          string
	ActiveSessionID string
	SessionThreadID string
	IdempotencyKey  string
}

func (w FinalizationWriter) finalizeForTarget(ctx context.Context, target answerSideEffectTarget, promptText, answer string, tokenUsage ai.TokenUsage, model string) bool {
	if target.IdempotencyKey == "" {
		if w.metrics != nil {
			w.metrics.ObserveBotSessionAppendFailure()
		}

		if w.logger != nil {
			w.logger.Warn("session_append_failed", slog.String("reason", "missing idempotency key"))
		}

		return false
	}

	appendCtx, cancel := context.WithTimeout(ctx, w.appendTimeout)
	defer cancel()

	appendErr := w.appendSession(appendCtx, target, promptText, answer, tokenUsage, model)
	if appendErr != nil {
		if w.metrics != nil {
			w.metrics.ObserveBotSessionAppendFailure()
		}

		if w.logger != nil {
			w.logger.Warn("session_append_failed", slog.Any("error", appendErr))
		}

		return false
	}

	if metadataErr := w.updateSessionMetadata(pgxdb.WithControlAcquire(appendCtx), target, promptText); metadataErr != nil {
		if w.logger != nil {
			w.logger.Warn("session_metadata_incr_failed", slog.Any("error", metadataErr), slog.String("session_id", target.ActiveSessionID))
		}

		return false
	}

	return true
}

func (w FinalizationWriter) updateSessionMetadata(ctx context.Context, target answerSideEffectTarget, promptText string) error {
	if target.ActiveSessionID == "" || w.metadata == nil {
		return nil
	}

	result, err := w.metadata.IncrementTurnCountOnce(ctx, target.ActiveSessionID, target.IdempotencyKey, promptText)
	if err != nil {
		return fmt.Errorf("increment answer session turn count idempotently: %w", err)
	}

	if !result.SessionFound {
		return errors.New("increment answer session turn count idempotently: session is missing")
	}

	return nil
}

func (w FinalizationWriter) cleanupStagedMarker(ctx context.Context, staged usage.StagedReply) error {
	idempotencyKey := strings.TrimSpace(staged.CanonicalMessageID)
	if idempotencyKey == "" {
		return errors.New("session idempotency cleanup key is required")
	}

	cleaner, ok := w.sessions.(SessionIdempotencyCleaner)
	if !ok {
		return errors.New("session idempotency cleanup capability unavailable")
	}

	cleanupCtx, cancel := context.WithTimeout(ctx, w.appendTimeout)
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

func (w FinalizationWriter) appendSession(ctx context.Context, target answerSideEffectTarget, promptText, answer string, tokenUsage ai.TokenUsage, model string) error {
	if target.IdempotencyKey == "" {
		return errors.New("answer session idempotency key is required")
	}

	if target.ActiveSessionID != "" {
		if err := w.sessions.AppendTurnPairManagedIdempotent(ctx, target.ActiveSessionID, target.RoomID, target.UserID, promptText, answer, tokenUsage, model, target.IdempotencyKey); err != nil {
			return fmt.Errorf("append managed answer session idempotently: %w", err)
		}

		return nil
	}

	if err := w.sessions.AppendTurnPairIdempotent(ctx, target.RoomID, target.SessionThreadID, target.UserID, promptText, answer, tokenUsage, model, target.IdempotencyKey); err != nil {
		return fmt.Errorf("append answer session idempotently: %w", err)
	}

	return nil
}
