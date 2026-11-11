package answer

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const maxPreGenerationCompactionPasses = 3

func (e GenerationEngine) prepareQuestionMessagesForGeneration(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	req *ai.CompletionRequest,
	pinnedContext []ai.Message,
) ([]ai.Message, error) {
	if req == nil {
		return nil, errors.New("completion request is nil")
	}

	messages := req.Messages
	lastInputTokens := 0

	for range maxPreGenerationCompactionPasses {
		req.Messages = messages

		compacted, inputTokens, err := e.compactBeforeGenerationIfNeeded(ctx, meta, commandKind, req)
		if err != nil {
			return nil, fmt.Errorf("compact before generation if needed: %w", err)
		}

		if !compacted {
			return messages, nil
		}

		lastInputTokens = inputTokens

		composer := e.Deps.Runtime.NewStructuredPromptComposer(meta, e.Deps.Prompts, e.Deps.Guard, e.Deps.Logger)

		recomposed, err := e.composeMessages(ctx, meta, promptText, commandKind, composer)
		if err != nil {
			return nil, fmt.Errorf("recompose answer messages after pre-generation compaction: %w", err)
		}

		messages = recomposed

		if len(pinnedContext) > 0 {
			messages = insertContextMessages(messages, pinnedContext...)
		}
	}

	// 영상 요청은 영상만으로 압축 기준을 넘을 수 있어 대화 압축이 수렴하지 않는다. 압축은 대화만 줄이므로
	// 마지막 집계가 입력 허용 한도 안이면 압축된 대화로 생성한다.
	if limit := e.Deps.Sessions.InputAdmissionLimit(req.Model); len(req.InputVideoURLs) > 0 && limit > 0 && lastInputTokens < limit {
		e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "pre_generation_compaction_unconverged_video_admitted", []slog.Attr{
			slog.Int("input_tokens", lastInputTokens),
			slog.Int("admission_limit", limit),
		})

		return messages, nil
	}

	return nil, errors.New("pre-generation compaction did not converge")
}

func (e GenerationEngine) compactBeforeGenerationIfNeeded(
	ctx context.Context,
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	req *ai.CompletionRequest,
) (bool, int, error) {
	counter := e.inputTokenCounter()
	if counter == nil {
		return false, 0, nil
	}

	startedAt := time.Now()

	inputTokens, err := counter.CountInputTokens(ctx, req)
	if err != nil {
		return false, 0, e.finishInputTokenPreflightError(ctx, meta, commandKind, startedAt, err, len(req.InputVideoURLs) > 0)
	}

	e.observeInputTokenPreflight(nil)

	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "input_tokens_preflight_counted", []slog.Attr{
		slog.Duration("elapsed", time.Since(startedAt)),
		slog.Int("input_tokens", inputTokens),
	})

	inputTokens, err = e.fitVideoFramesToAdmission(ctx, meta, commandKind, counter, req, inputTokens)
	if err != nil {
		return false, 0, fmt.Errorf("fit video frames to input admission: %w", err)
	}

	compactStartedAt := time.Now()

	compacted, err := e.Deps.Sessions.CompactBeforeGeneration(ctx, meta.ActiveSessionID, req.Model, inputTokens, len(req.InputVideoURLs) > 0)
	if err != nil {
		e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "pre_generation_compaction_failed", []slog.Attr{
			slog.Duration("elapsed", time.Since(compactStartedAt)),
			slog.Int("input_tokens", inputTokens),
			slog.Any("error", err),
		})

		return false, 0, fmt.Errorf("compact before generation: %w", err)
	}

	if compacted {
		e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "pre_generation_compacted", []slog.Attr{
			slog.Duration("elapsed", time.Since(compactStartedAt)),
			slog.Int("input_tokens", inputTokens),
		})
	}

	return compacted, inputTokens, nil
}

func (e GenerationEngine) finishInputTokenPreflightError(
	ctx context.Context,
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	startedAt time.Time,
	err error,
	requireCount bool,
) error {
	e.observeInputTokenPreflight(err)

	if !requireCount && errors.Is(err, ai.ErrInputTokenCountUnsupported) {
		e.logInputTokenCountOutcome(ctx, meta, commandKind, "input_tokens_preflight_skipped", startedAt, err)

		return nil
	}

	e.logInputTokenCountOutcome(ctx, meta, commandKind, "input_tokens_preflight_failed", startedAt, err)

	return fmt.Errorf("count input tokens before generation: %w", err)
}

func (e GenerationEngine) logInputTokenCountOutcome(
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

	e.Deps.Logger.WarnContext(ctx, stage, slog.String("reason", string(reason)), slog.Any("error", err))
}

func (e GenerationEngine) fillMissingInputTokens(
	ctx context.Context,
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	req *ai.CompletionRequest,
	answer *ai.CompletionResult,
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

		if errors.Is(err, ai.ErrInputTokenCountUnsupported) {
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

func (e GenerationEngine) inputTokenCounter() InputTokenCounter {
	if counter, ok := e.Deps.Generator.(InputTokenCounter); ok {
		return counter
	}

	return nil
}
