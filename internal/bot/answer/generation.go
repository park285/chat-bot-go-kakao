package answer

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	outputguard "github.com/park285/shared-go/v2/pkg/outputguard"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type GenerationEngine struct {
	Deps Deps
}

var ErrInsufficientImageVisionBudget = errors.New("insufficient image vision budget")

func (e GenerationEngine) execute(
	ctx context.Context,
	messages []ai.Message,
	generate GenerateFunc,
) (ai.CompletionResult, error) {
	answer, err := generate(ctx, messages)
	if err != nil {
		return answer, fmt.Errorf("execute generation: %w", err)
	}

	if cause := context.Cause(ctx); cause != nil {
		return answer, fmt.Errorf("generation context done: %w", cause)
	}

	return answer, nil
}

func (e GenerationEngine) logSkippedGeneration(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	elapsedBeforeGeneration time.Duration,
	err error,
) {
	attrs := []slog.Attr{
		slog.Duration("generation_timeout", generationTimeout),
		slog.String("generation_kind", kindForLog(commandKind)),
		slog.Duration("elapsed_before_generation", elapsedBeforeGeneration),
		slog.Any("error", err),
	}

	attrs = appendImageVisionBudget(e.Deps.ImageVisionMinBudget, commandKind, attrs)
	attrs = appendTimeoutRemainingAtGenerationStart(ctx, attrs)
	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "generation_skipped", attrs)

	e.Deps.Runtime.HandleGenerationError(ctx, meta, promptText, generationTimeout, err)
}

func (e GenerationEngine) generateAnswer(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	elapsedBeforeGeneration time.Duration,
	messages []ai.Message,
	generate GenerateFunc,
) (ai.CompletionResult, error) {
	if err := e.ensureRequestBudget(ctx, commandKind); err != nil {
		e.logSkippedGeneration(ctx, meta, promptText, commandKind, generationTimeout, elapsedBeforeGeneration, err)

		return ai.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
	}

	generationCtx, cancel := context.WithTimeout(ctx, generationTimeout)
	defer cancel()

	generateStartedAt := time.Now()

	attrs := []slog.Attr{
		slog.Duration("generation_timeout", generationTimeout),
		slog.String("generation_kind", kindForLog(commandKind)),
		slog.Duration("elapsed_before_generation", elapsedBeforeGeneration),
	}

	attrs = appendImageVisionBudget(e.Deps.ImageVisionMinBudget, commandKind, attrs)
	attrs = appendTimeoutRemainingAtGenerationStart(ctx, attrs)
	e.Deps.Runtime.LogAnswerPipelineStage(generationCtx, meta, commandKind, "generation_started", attrs)

	answer, err := e.execute(generationCtx, messages, generate)
	e.Deps.Metrics.ObserveWebSearchCalls(answer.WebSearchCalls)

	if err != nil {
		if e.handleBlockedGenerationOutput(ctx, meta, commandKind, generateStartedAt, err) {
			return ai.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
		}

		e.Deps.Runtime.LogAnswerPipelineStage(generationCtx, meta, commandKind, "generation_failed", append([]slog.Attr{
			slog.Duration("elapsed", time.Since(generateStartedAt)),
			slog.Any("error", err),
			slog.Any("generation_ctx_err", generationCtx.Err()),
		}, usageAttrs(answer.Usage)...))

		e.Deps.Runtime.HandleGenerationError(ctx, meta, promptText, generationTimeout, err)

		return ai.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
	}

	succeeded := append([]slog.Attr{
		slog.Duration("elapsed", time.Since(generateStartedAt)),
		slog.Int("answer_length", utf8.RuneCountInString(strings.TrimSpace(answer.Text))),
	}, usageAttrs(answer.Usage)...)

	if tier := answer.Billing.ServiceTier; tier != "" {
		succeeded = append(succeeded, slog.String("service_tier", tier))
	}

	e.Deps.Runtime.LogAnswerPipelineStage(generationCtx, meta, commandKind, "generation_succeeded", succeeded)

	e.Deps.Metrics.ObserveLLMGeneration(time.Since(generateStartedAt), answer.Usage.InputTokens, answer.Usage.CachedInput, answer.Usage.CacheWrite)

	return answer, nil
}

func usageAttrs(usage ai.TokenUsage) []slog.Attr {
	return []slog.Attr{
		slog.Int("input_tokens", usage.InputTokens),
		slog.Int("tool_use_input_tokens", usage.ToolUseInput),
		slog.Int("reasoning_tokens", usage.ReasoningOutput),
		slog.Int("output_tokens", usage.OutputTokens),
	}
}

func (e GenerationEngine) handleBlockedGenerationOutput(
	ctx context.Context,
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	generateStartedAt time.Time,
	err error,
) bool {
	if !errors.Is(err, outputguard.ErrRestrictedGeneratedText) {
		return false
	}

	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "generation_blocked", []slog.Attr{
		slog.Duration("elapsed", time.Since(generateStartedAt)),
		slog.Any("error", err),
	})

	e.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("validate generated answer: %w", err))

	return true
}

func (e GenerationEngine) ensureRequestBudget(ctx context.Context, commandKind parse.CommandKind) error {
	if commandKind != parse.CommandAskImage || e.Deps.ImageVisionMinBudget <= 0 {
		return nil
	}

	remaining, ok := types.RequestTimeoutRemaining(ctx)
	if !ok {
		return nil
	}

	if remaining >= e.Deps.ImageVisionMinBudget {
		return nil
	}

	return fmt.Errorf("%w: remaining=%s min=%s", ErrInsufficientImageVisionBudget, remaining, e.Deps.ImageVisionMinBudget)
}

func kindForLog(commandKind parse.CommandKind) string {
	if commandKind == parse.CommandAskImage {
		return "image"
	}

	return "text"
}

func appendImageVisionBudget(imageVisionMinBudget time.Duration, commandKind parse.CommandKind, attrs []slog.Attr) []slog.Attr {
	if commandKind != parse.CommandAskImage {
		return attrs
	}

	return append(attrs, slog.Duration("min_image_vision_budget", imageVisionMinBudget))
}

func appendTimeoutRemainingAtGenerationStart(ctx context.Context, attrs []slog.Attr) []slog.Attr {
	remaining, ok := types.RequestTimeoutRemaining(ctx)
	if !ok {
		return attrs
	}

	return append(attrs, slog.Duration("request_timeout_remaining_at_generation_start", remaining))
}
