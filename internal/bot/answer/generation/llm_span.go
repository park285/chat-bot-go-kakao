package generation

import (
	"go.opentelemetry.io/otel/attribute"
	"go.opentelemetry.io/otel/codes"
	"go.opentelemetry.io/otel/trace"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func endLLMSpan(span trace.Span, answer cliproxy.CompletionResult, err error) {
	defer span.End()

	if err != nil {
		span.SetStatus(codes.Error, "generation failed")

		return
	}

	span.SetAttributes(
		attribute.Int("gen_ai.usage.input_tokens", answer.Usage.InputTokens),
		attribute.Int("gen_ai.usage.cached_input_tokens", answer.Usage.CachedInput),
		attribute.Int("gen_ai.usage.cache_write_tokens", answer.Usage.CacheWrite),
		attribute.Int("gen_ai.usage.output_tokens", answer.Usage.OutputTokens),
	)
}
