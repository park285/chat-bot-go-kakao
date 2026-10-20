package generation

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contextmessages"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const MaxPreGenerationCompactionPasses = 3

func (e Engine) prepareQuestionMessagesForGeneration(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	req *cliproxy.CompletionRequest,
	pinnedContext []cliproxy.Message,
) ([]cliproxy.Message, error) {
	if req == nil {
		return nil, errors.New("completion request is nil")
	}

	messages := req.Messages

	for range MaxPreGenerationCompactionPasses {
		req.Messages = messages

		compacted, err := e.compactBeforeGenerationIfNeeded(ctx, meta, commandKind, req)
		if err != nil {
			return nil, fmt.Errorf("compact before generation if needed: %w", err)
		}

		if !compacted {
			return messages, nil
		}

		composer := e.Deps.Runtime.NewStructuredPromptComposer(meta, e.Deps.Prompts, e.Deps.UserTemplates, e.Deps.Guard, e.Deps.Logger)

		recomposed, err := e.ComposeMessages(ctx, meta, promptText, commandKind, composer)
		if err != nil {
			return nil, fmt.Errorf("recompose answer messages after pre-generation compaction: %w", err)
		}

		messages = recomposed

		if len(pinnedContext) > 0 {
			messages = contextmessages.Insert(messages, pinnedContext...)
		}
	}

	return nil, errors.New("pre-generation compaction did not converge")
}

func (e Engine) compactBeforeGenerationIfNeeded(
	ctx context.Context,
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	req *cliproxy.CompletionRequest,
) (bool, error) {
	counter := e.inputTokenCounter()
	if counter == nil {
		return false, nil
	}

	compactor, ok := e.Deps.Sessions.(contracts.GenerationBudgetCompactor)
	if !ok || compactor == nil {
		return false, nil
	}

	startedAt := time.Now()

	inputTokens, err := counter.CountInputTokens(ctx, req)
	if err != nil {
		return e.finishInputTokenPreflightError(ctx, meta, commandKind, startedAt, err, len(req.InputVideoURLs) > 0)
	}

	e.observeInputTokenPreflight(nil)

	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "input_tokens_preflight_counted", []slog.Attr{
		slog.Duration("elapsed", time.Since(startedAt)),
		slog.Int("input_tokens", inputTokens),
	})

	inputTokens, err = e.fitVideoFramesToAdmission(ctx, meta, commandKind, counter, req, inputTokens)
	if err != nil {
		return false, fmt.Errorf("fit video frames to input admission: %w", err)
	}

	keys := meta.SessionKeyArgs()
	compactStartedAt := time.Now()

	compacted, err := compactor.CompactBeforeGeneration(ctx, keys.RoomID, keys.ThreadID, keys.UserID, req.Model, inputTokens, len(req.InputVideoURLs) > 0)
	if err != nil {
		e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "pre_generation_compaction_failed", []slog.Attr{
			slog.Duration("elapsed", time.Since(compactStartedAt)),
			slog.Int("input_tokens", inputTokens),
			slog.Any("error", err),
		})

		return false, fmt.Errorf("compact before generation: %w", err)
	}

	if compacted {
		e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "pre_generation_compacted", []slog.Attr{
			slog.Duration("elapsed", time.Since(compactStartedAt)),
			slog.Int("input_tokens", inputTokens),
		})
	}

	return compacted, nil
}

func (e Engine) finishInputTokenPreflightError(
	ctx context.Context,
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	startedAt time.Time,
	err error,
	requireCount bool,
) (bool, error) {
	e.observeInputTokenPreflight(err)

	if !requireCount && errors.Is(err, cliproxy.ErrInputTokenCountUnsupported) {
		e.logInputTokenCountOutcome(ctx, meta, commandKind, "input_tokens_preflight_skipped", startedAt, err)

		return false, nil
	}

	e.logInputTokenCountOutcome(ctx, meta, commandKind, "input_tokens_preflight_failed", startedAt, err)

	return false, fmt.Errorf("count input tokens before generation: %w", err)
}

func (e Engine) logInputTokenCountOutcome(
	ctx context.Context,
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	stage string,
	startedAt time.Time,
	err error,
) {
	reason := inputTokenPreflightReason(err)
	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, stage, []slog.Attr{
		slog.Duration("elapsed", time.Since(startedAt)),
		slog.String("reason", string(reason)),
		slog.Any("error", err),
	})

	if e.Deps.Logger != nil {
		e.Deps.Logger.WarnContext(ctx, stage, slog.String("reason", string(reason)), slog.Any("error", err))
	}
}

func (e Engine) fillMissingInputTokens(
	ctx context.Context,
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	req *cliproxy.CompletionRequest,
	answer *cliproxy.CompletionResult,
) {
	if answer == nil || answer.Usage.InputTokens > 0 {
		return
	}

	counter := e.inputTokenCounter()
	if counter == nil {
		return
	}

	startedAt := time.Now()

	inputTokens, err := counter.CountInputTokens(ctx, req)
	if err != nil {
		stage := "input_tokens_fallback_count_failed"

		if errors.Is(err, cliproxy.ErrInputTokenCountUnsupported) {
			stage = "input_tokens_fallback_count_skipped"
		}

		e.logInputTokenCountOutcome(ctx, meta, commandKind, stage, startedAt, err)

		return
	}

	answer.Usage.InputTokens = inputTokens

	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "input_tokens_fallback_counted", []slog.Attr{
		slog.Duration("elapsed", time.Since(startedAt)),
		slog.Int("input_tokens", inputTokens),
	})
}

func (e Engine) inputTokenCounter() contracts.InputTokenCounter {
	if counter, ok := e.Deps.Generator.(contracts.InputTokenCounter); ok {
		return counter
	}

	return nil
}
