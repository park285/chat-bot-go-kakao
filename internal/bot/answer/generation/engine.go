package generation

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	outputguard "github.com/park285/shared-go/v2/pkg/outputguard"
	"go.opentelemetry.io/otel"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type Engine struct {
	Deps contracts.Deps
}

var ErrInsufficientImageVisionBudget = errors.New("insufficient image vision budget")

func (e Engine) Execute(
	ctx context.Context,
	messages []cliproxy.Message,
	generate contracts.GenerateFunc,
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

func (e Engine) logSkippedGeneration(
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
		slog.String("generation_kind", KindForLog(commandKind)),
		slog.Duration("elapsed_before_generation", elapsedBeforeGeneration),
		slog.Any("error", err),
	}

	attrs = AppendImageVisionBudget(e.Deps.ImageVisionMinBudget, commandKind, attrs)
	attrs = AppendTimeoutRemainingAtGenerationStart(ctx, attrs)
	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "generation_skipped", attrs)

	e.Deps.Runtime.HandleGenerationError(ctx, meta, promptText, generationTimeout, err)
}

func (e Engine) Generate(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	elapsedBeforeGeneration time.Duration,
	messages []cliproxy.Message,
	generate contracts.GenerateFunc,
) (cliproxy.CompletionResult, error) {
	if err := e.EnsureRequestBudget(ctx, commandKind); err != nil {
		e.logSkippedGeneration(ctx, meta, promptText, commandKind, generationTimeout, elapsedBeforeGeneration, err)

		return cliproxy.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
	}

	generationCtx, cancel := e.Deps.Runtime.NewGenerationContext(ctx, generationTimeout)
	defer cancel()

	generationCtx, llmSpan := otel.Tracer("chatbotgo/llm").Start(generationCtx, "llm.generate")

	generateStartedAt := time.Now()

	attrs := []slog.Attr{
		slog.Duration("generation_timeout", generationTimeout),
		slog.String("generation_kind", KindForLog(commandKind)),
		slog.Duration("elapsed_before_generation", elapsedBeforeGeneration),
	}

	attrs = AppendImageVisionBudget(e.Deps.ImageVisionMinBudget, commandKind, attrs)
	attrs = AppendTimeoutRemainingAtGenerationStart(ctx, attrs)
	e.Deps.Runtime.LogAnswerPipelineStage(generationCtx, meta, commandKind, "generation_started", attrs)

	answer, err := e.Execute(generationCtx, messages, generate)
	endLLMSpan(llmSpan, answer, err)
	e.observeWebSearchCalls(answer.WebSearchCalls)

	if err != nil {
		if e.handleBlockedGenerationOutput(ctx, meta, commandKind, generateStartedAt, err) {
			return cliproxy.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
		}

		e.Deps.Runtime.LogAnswerPipelineStage(generationCtx, meta, commandKind, "generation_failed", append([]slog.Attr{
			slog.Duration("elapsed", time.Since(generateStartedAt)),
			slog.Any("error", err),
			slog.Any("generation_ctx_err", generationCtx.Err()),
		}, usageAttrs(answer.Usage)...))

		e.Deps.Runtime.HandleGenerationError(ctx, meta, promptText, generationTimeout, err)

		return cliproxy.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
	}

	e.Deps.Runtime.LogAnswerPipelineStage(generationCtx, meta, commandKind, "generation_succeeded", append([]slog.Attr{
		slog.Duration("elapsed", time.Since(generateStartedAt)),
		slog.Int("answer_length", utf8.RuneCountInString(strings.TrimSpace(answer.Text))),
	}, usageAttrs(answer.Usage)...))

	// 성공 경로만 관측한다. 실패·취소·시간 초과는 HandleGenerationError의 실패 counter, 차단은 HandleAnswerBlocked가 맡는다.
	if metrics := llmMetrics(e.Deps); metrics != nil {
		metrics.ObserveLLMGeneration(time.Since(generateStartedAt), answer.Usage.InputTokens, answer.Usage.CachedInput, answer.Usage.CacheWrite)
	}

	return answer, nil
}

// usageAttrs는 공급자가 보고한 사용량이다. 실패 시에는 stream이 끊기기 전까지 받은 값이며 받지 못했으면 0이다.
// 영상 처리 기준값(프레임 상한·agentic 선택 길이)을 운영 데이터로 조정하려고 남긴다.
func usageAttrs(usage cliproxy.TokenUsage) []slog.Attr {
	return []slog.Attr{
		slog.Int("input_tokens", usage.InputTokens),
		slog.Int("tool_use_input_tokens", usage.ToolUseInput),
		slog.Int("reasoning_tokens", usage.ReasoningOutput),
		slog.Int("output_tokens", usage.OutputTokens),
	}
}

func (e Engine) observeWebSearchCalls(calls int) {
	if e.Deps.WebSearchMetrics != nil {
		e.Deps.WebSearchMetrics.ObserveWebSearchCalls(calls)
	}
}

func (e Engine) handleBlockedGenerationOutput(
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

func llmMetrics(d contracts.Deps) contracts.BotLLMMetrics {
	if d.LLMMetrics != nil {
		return d.LLMMetrics
	}

	if metrics, ok := d.Metrics.(contracts.BotLLMMetrics); ok {
		return metrics
	}

	return nil
}

func (e Engine) EnsureRequestBudget(ctx context.Context, commandKind parse.CommandKind) error {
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

func KindForLog(commandKind parse.CommandKind) string {
	if commandKind == parse.CommandAskImage {
		return "image"
	}

	return "text"
}

func AppendImageVisionBudget(imageVisionMinBudget time.Duration, commandKind parse.CommandKind, attrs []slog.Attr) []slog.Attr {
	if commandKind != parse.CommandAskImage {
		return attrs
	}

	return append(attrs, slog.Duration("min_image_vision_budget", imageVisionMinBudget))
}

func AppendTimeoutRemainingAtGenerationStart(ctx context.Context, attrs []slog.Attr) []slog.Attr {
	remaining, ok := types.RequestTimeoutRemaining(ctx)
	if !ok {
		return attrs
	}

	return append(attrs, slog.Duration("request_timeout_remaining_at_generation_start", remaining))
}
