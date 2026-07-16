package answer

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const maxAskPreGenerationCompactionPasses = 3

func (s Controller) prepareAskMessagesForGeneration(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	req *cliproxy.CompletionRequest,
) ([]cliproxy.Message, error) {
	messages, err := s.prepareAskMessagesForGenerationWithPinnedContext(ctx, meta, promptText, req, nil)
	if err != nil {
		return nil, fmt.Errorf("prepare ask messages for generation: %w", err)
	}

	return messages, nil
}

func (s Controller) prepareAskMessagesForGenerationWithPinnedContext(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	req *cliproxy.CompletionRequest,
	pinnedContext []cliproxy.Message,
) ([]cliproxy.Message, error) {
	if req == nil {
		return nil, errors.New("completion request is nil")
	}

	messages := req.Messages

	for range maxAskPreGenerationCompactionPasses {
		req.Messages = messages

		compacted, err := s.compactBeforeGenerationIfNeeded(ctx, meta, parse.CommandAsk, req)
		if err != nil {
			return nil, fmt.Errorf("compact before generation if needed: %w", err)
		}

		if !compacted {
			return messages, nil
		}

		composer := s.Deps.Runtime.NewPromptComposer(s.Deps.Prompts, s.Deps.UserTemplates, s.Deps.Guard, s.Deps.Logger)
		if s.Deps.Runtime.ShouldUseStructuredOutputs(parse.CommandAsk) {
			composer = s.Deps.Runtime.NewStructuredPromptComposer(s.Deps.Prompts, s.Deps.UserTemplates, s.Deps.Guard, s.Deps.Logger)
		}

		recomposed, err := s.composeAnswerMessages(ctx, meta, promptText, parse.CommandAsk, composer)
		if err != nil {
			return nil, fmt.Errorf("recompose answer messages after pre-generation compaction: %w", err)
		}

		messages = recomposed

		if len(pinnedContext) > 0 {
			messages = insertBeforeFinalUser(messages, pinnedContext...)
		}
	}

	return nil, errors.New("pre-generation compaction did not converge")
}

func (s Controller) compactBeforeGenerationIfNeeded(
	ctx context.Context,
	meta *messageContext,
	commandKind parse.CommandKind,
	req *cliproxy.CompletionRequest,
) (bool, error) {
	counter := s.inputTokenCounter()
	if counter == nil {
		return false, nil
	}

	compactor, ok := s.Deps.Sessions.(GenerationBudgetCompactor)
	if !ok || compactor == nil {
		return false, nil
	}

	startedAt := time.Now()

	inputTokens, err := counter.CountInputTokens(ctx, req)
	if err != nil {
		if errors.Is(err, cliproxy.ErrInputTokenCountUnsupported) {
			return false, nil
		}

		s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "input_tokens_preflight_failed", []any{
			slog.Duration("elapsed", time.Since(startedAt)),
			slog.Any("error", err),
		})

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("input_tokens_preflight_failed", slog.Any("error", err))
		}

		return false, fmt.Errorf("count input tokens before generation: %w", err)
	}

	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "input_tokens_preflight_counted", []any{
		slog.Duration("elapsed", time.Since(startedAt)),
		slog.Int("input_tokens", inputTokens),
	})

	keys := meta.SessionKeyArgs()
	compactStartedAt := time.Now()

	compacted, err := compactor.CompactBeforeGeneration(ctx, keys.RoomID, keys.ThreadID, keys.UserID, req.Model, inputTokens)
	if err != nil {
		s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "pre_generation_compaction_failed", []any{
			slog.Duration("elapsed", time.Since(compactStartedAt)),
			slog.Int("input_tokens", inputTokens),
			slog.Any("error", err),
		})

		return false, fmt.Errorf("compact before generation: %w", err)
	}

	if compacted {
		s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "pre_generation_compacted", []any{
			slog.Duration("elapsed", time.Since(compactStartedAt)),
			slog.Int("input_tokens", inputTokens),
		})
	}

	return compacted, nil
}

func (s Controller) fillMissingInputTokens(
	ctx context.Context,
	meta *messageContext,
	commandKind parse.CommandKind,
	req *cliproxy.CompletionRequest,
	answer *cliproxy.CompletionResult,
) {
	if answer == nil || answer.Usage.InputTokens > 0 {
		return
	}

	counter := s.inputTokenCounter()
	if counter == nil {
		return
	}

	startedAt := time.Now()

	inputTokens, err := counter.CountInputTokens(ctx, req)
	if err != nil {
		if errors.Is(err, cliproxy.ErrInputTokenCountUnsupported) {
			return
		}

		s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "input_tokens_fallback_count_failed", []any{
			slog.Duration("elapsed", time.Since(startedAt)),
			slog.Any("error", err),
		})

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("input_tokens_fallback_count_failed", slog.Any("error", err))
		}

		return
	}

	answer.Usage.InputTokens = inputTokens

	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "input_tokens_fallback_counted", []any{
		slog.Duration("elapsed", time.Since(startedAt)),
		slog.Int("input_tokens", inputTokens),
	})
}

func (s Controller) inputTokenCounter() InputTokenCounter {
	if s.Deps.StreamGen != nil {
		if counter, ok := s.Deps.StreamGen.(InputTokenCounter); ok {
			return counter
		}
	}

	if s.Deps.Generator != nil {
		if counter, ok := s.Deps.Generator.(InputTokenCounter); ok {
			return counter
		}
	}

	return nil
}
