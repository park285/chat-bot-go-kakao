package answer

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	outputguard "github.com/park285/shared-go/pkg/outputguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var ErrInsufficientImageVisionBudget = errors.New("insufficient image vision budget")

func (s Controller) executeGenerate(
	ctx context.Context,
	messages []cliproxy.Message,
	generate GenerateFunc,
) (cliproxy.CompletionResult, error) {
	answer, err := generate(ctx, messages)
	if err != nil {
		return answer, fmt.Errorf("execute generation: %w", err)
	}

	if cause := context.Cause(ctx); cause != nil {
		return answer, fmt.Errorf("generation context done: %w", cause)
	}

	return answer, nil
}

func (s Controller) generateAnswer(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	elapsedBeforeGeneration time.Duration,
	messages []cliproxy.Message,
	generate GenerateFunc,
) (cliproxy.CompletionResult, error) {
	if err := s.ensureGenerationRequestBudget(ctx, commandKind); err != nil {
		attrs := []any{
			slog.Duration("generation_timeout", generationTimeout),
			slog.String("generation_kind", generationKindForLog(commandKind)),
			slog.Duration("elapsed_before_generation", elapsedBeforeGeneration),
			slog.Any("error", err),
		}

		attrs = appendImageVisionBudgetFromDeps(s.Deps.ImageVisionMinBudget, commandKind, attrs)
		attrs = appendRequestTimeoutRemainingAs(ctx, attrs, "request_timeout_remaining_at_generation_start")
		s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "generation_skipped", attrs)

		s.Deps.Runtime.HandleGenerationError(ctx, meta, promptText, generationTimeout, err)

		return cliproxy.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
	}

	generationCtx, cancel := s.Deps.Runtime.NewGenerationContext(ctx, generationTimeout)
	defer cancel()

	generateStartedAt := time.Now()

	attrs := []any{
		slog.Duration("generation_timeout", generationTimeout),
		slog.String("generation_kind", generationKindForLog(commandKind)),
		slog.Duration("elapsed_before_generation", elapsedBeforeGeneration),
	}

	attrs = appendImageVisionBudgetFromDeps(s.Deps.ImageVisionMinBudget, commandKind, attrs)
	attrs = appendRequestTimeoutRemainingAs(ctx, attrs, "request_timeout_remaining_at_generation_start")
	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "generation_started", attrs)

	answer, err := s.executeGenerate(generationCtx, messages, generate)
	s.observeWebSearchCalls(answer.WebSearchCalls)

	if err != nil {
		if s.handleBlockedGenerationOutput(ctx, meta, commandKind, generateStartedAt, err) {
			return cliproxy.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
		}

		s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "generation_failed", []any{
			slog.Duration("elapsed", time.Since(generateStartedAt)),
			slog.Any("error", err),
			slog.Any("generation_ctx_err", generationCtx.Err()),
		})

		s.Deps.Runtime.HandleGenerationError(ctx, meta, promptText, generationTimeout, err)

		return cliproxy.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
	}

	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "generation_succeeded", []any{
		slog.Duration("elapsed", time.Since(generateStartedAt)),
		slog.Int("answer_length", utf8.RuneCountInString(strings.TrimSpace(answer.Text))),
	})

	if metrics := s.Deps.llmMetrics(); metrics != nil {
		metrics.ObserveLLMGeneration(time.Since(generateStartedAt), answer.Usage.InputTokens, answer.Usage.CachedInput)
	}

	return answer, nil
}

func (s Controller) observeWebSearchCalls(calls int) {
	if s.Deps.WebSearchMetrics != nil {
		s.Deps.WebSearchMetrics.ObserveWebSearchCalls(calls)
	}
}

func (s Controller) handleBlockedGenerationOutput(
	ctx context.Context,
	meta *messageContext,
	commandKind parse.CommandKind,
	generateStartedAt time.Time,
	err error,
) bool {
	if !errors.Is(err, outputguard.ErrRestrictedGeneratedText) {
		return false
	}

	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "generation_blocked", []any{
		slog.Duration("elapsed", time.Since(generateStartedAt)),
		slog.Any("error", err),
	})

	s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("validate generated answer: %w", err))

	return true
}

func (d Deps) llmMetrics() BotLLMMetrics {
	if d.LLMMetrics != nil {
		return d.LLMMetrics
	}

	if metrics, ok := d.Metrics.(BotLLMMetrics); ok {
		return metrics
	}

	return nil
}

func (s Controller) ensureGenerationRequestBudget(ctx context.Context, commandKind parse.CommandKind) error {
	if commandKind != parse.CommandAskImage || s.Deps.ImageVisionMinBudget <= 0 {
		return nil
	}

	remaining, ok := requestTimeoutRemaining(ctx)
	if !ok {
		return nil
	}

	if remaining >= s.Deps.ImageVisionMinBudget {
		return nil
	}

	return fmt.Errorf("%w: remaining=%s min=%s", ErrInsufficientImageVisionBudget, remaining, s.Deps.ImageVisionMinBudget)
}

func generationKindForLog(commandKind parse.CommandKind) string {
	if commandKind == parse.CommandAskImage {
		return "image"
	}

	return "text"
}

func appendImageVisionBudgetFromDeps(imageVisionMinBudget time.Duration, commandKind parse.CommandKind, attrs []any) []any {
	if commandKind != parse.CommandAskImage {
		return attrs
	}

	return append(attrs, slog.Duration("min_image_vision_budget", imageVisionMinBudget))
}

func appendRequestTimeoutRemainingAs(ctx context.Context, attrs []any, key string) []any {
	if ctx == nil {
		return attrs
	}

	remaining, ok := requestTimeoutRemaining(ctx)
	if !ok {
		return attrs
	}

	return append(attrs, slog.Duration(key, remaining))
}

var requestTimeoutRemaining = bottypes.RequestTimeoutRemaining
