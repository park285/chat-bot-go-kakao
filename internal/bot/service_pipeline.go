package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net"
	"net/http"
	"strings"
	"time"
	"unicode/utf8"

	answergeneration "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

func (s *Service) newDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	timeout := 10 * time.Second

	if s.generationTimeout > 0 && s.generationTimeout < timeout {
		timeout = s.generationTimeout
	}

	return withChildTimeout(ctx, timeout)
}

// generation_started의 elapsed_before_generation이 이 구간들의 소요 시간을 요약하므로 INFO에서는 잉여다.
var debugAnswerPipelineStages = map[string]struct{}{
	"start":                {},
	"prompt_inputs_loaded": {},
	"prompt_composed":      {},
}

func (s *Service) logAnswerPipelineStage(meta *types.MessageContext, commandKind parse.CommandKind, stage string, extra []slog.Attr) {
	if s == nil || s.logger == nil {
		return
	}

	attrs := []slog.Attr{
		slog.String("room", meta.RoomID),
		slog.String("thread_id", meta.ThreadID),
		slog.String("session_thread_id", meta.SessionThreadKey()),
		slog.String("user_id", meta.UserID),
		slog.String("command_kind", string(commandKind)),
		slog.String("stage", stage),
	}

	if len(extra) > 0 {
		attrs = append(attrs, extra...)
	}

	level := slog.LevelInfo

	if _, ok := debugAnswerPipelineStages[stage]; ok {
		level = slog.LevelDebug
	}

	s.logger.LogAttrs(context.Background(), level, "answer_pipeline_stage", attrs...)
}

func (s *Service) handleAnswerBlocked(ctx context.Context, meta *types.MessageContext, err error) {
	s.metrics.ObserveBotSafetyBlocked()

	if s.logger != nil {
		s.logger.Warn("answer_output_blocked", slog.Any("error", err), slog.String("room", meta.RoomID))
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.answer_blocked"), replyPolicy{failureLog: "send_answer_blocked_message_failed"})
}

func (s *Service) newGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return withChildTimeout(ctx, timeout)
}

func (s *Service) newSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return withChildTimeout(ctx, s.sessionAppendTimeout)
}

func validateAnswerOutputs(output answerOutput) error {
	if err := validateGeneratedAnswer(output.ReplyText); err != nil {
		return fmt.Errorf("validate reply text: %w", err)
	}

	if storage := strings.TrimSpace(output.StorageText); storage != "" && storage != output.ReplyText {
		if err := validateGeneratedAnswer(storage); err != nil {
			return fmt.Errorf("validate storage text: %w", err)
		}
	}

	return nil
}

func (s *Service) handleGenerationError(ctx context.Context, meta *types.MessageContext, promptText string, generationTimeout time.Duration, err error) {
	failureReason := classifyGenerationError(err)

	s.metrics.ObserveBotGenerationFailure()
	s.metrics.ObserveLLMGenerationFailure(failureReason)

	if s.logger != nil {
		attrs := []slog.Attr{
			slog.Any("error", err),
			slog.String("room", meta.RoomID),
			slog.String("thread_id", meta.ThreadID),
			slog.String("session_thread_id", meta.SessionThreadKey()),
			slog.String("user_id", meta.UserID),
			slog.String("failure_class", string(failureReason)),
			slog.Duration("generation_timeout", generationTimeout),
			slog.Int("question_length", utf8.RuneCountInString(strings.TrimSpace(promptText))),
		}

		attrs = appendRequestTimeoutRemaining(ctx, attrs)
		attrs = appendRequestContextErr(ctx, attrs)
		s.logger.LogAttrs(context.Background(), slog.LevelError, "generation_failed", attrs...)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send_failure_message_failed"})
}

func classifyGenerationError(err error) llmmetrics.FailureReason {
	switch {
	case errors.Is(err, answergeneration.ErrInsufficientImageVisionBudget):
		return llmmetrics.FailureReasonInsufficientGenerationBudget
	case errors.Is(err, context.DeadlineExceeded):
		return llmmetrics.FailureReasonDeadlineExceeded
	case errors.Is(err, context.Canceled):
		return llmmetrics.FailureReasonCanceled
	}

	if statusCode, ok := cliproxy.ProviderStatusCode(err); ok {
		switch {
		case statusCode == http.StatusTooManyRequests:
			return llmmetrics.FailureReasonRateLimited
		case statusCode >= http.StatusBadRequest && statusCode < http.StatusInternalServerError:
			return llmmetrics.FailureReasonProvider4xx
		case statusCode >= http.StatusInternalServerError && statusCode < 600:
			return llmmetrics.FailureReasonProvider5xx
		}
	}

	var networkError net.Error

	if errors.As(err, &networkError) {
		return llmmetrics.FailureReasonTransportError
	}

	return llmmetrics.FailureReasonGeneratorError
}

func appendRequestTimeoutRemaining(ctx context.Context, attrs []slog.Attr) []slog.Attr {
	if ctx == nil {
		return attrs
	}

	remaining, ok := requestTimeoutRemaining(ctx)
	if !ok {
		return attrs
	}

	return append(attrs, slog.Duration("request_timeout_remaining", remaining))
}

var requestTimeoutRemaining = types.RequestTimeoutRemaining

func appendRequestContextErr(ctx context.Context, attrs []slog.Attr) []slog.Attr {
	if ctx == nil || ctx.Err() == nil {
		return attrs
	}

	return append(attrs, slog.String("request_ctx_err", ctx.Err().Error()))
}
