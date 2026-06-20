package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s *Service) newDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	timeout := 10 * time.Second

	if s.generationTimeout > 0 && s.generationTimeout < timeout {
		timeout = s.generationTimeout
	}

	return withDetachedTimeout(ctx, timeout)
}

// generation_started의 elapsed_before_generation이 이 구간들의 소요 시간을 요약하므로 INFO에서는 잉여다.
var debugAnswerPipelineStages = map[string]struct{}{
	"start":                    {},
	"memory_globally_disabled": {},
	"memory_preference_loaded": {},
	"prompt_inputs_loaded":     {},
	"prompt_composed":          {},
}

func (s *Service) logAnswerPipelineStage(meta *messageContext, commandKind parse.CommandKind, stage string, extra []any) {
	if s == nil || s.logger == nil {
		return
	}

	attrs := []any{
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

	s.logger.Log(context.Background(), level, "answer_pipeline_stage", attrs...)
}

func (s *Service) handleAnswerBlocked(ctx context.Context, meta *messageContext, err error) {
	s.metrics.ObserveBotSafetyBlocked()

	if s.logger != nil {
		s.logger.Warn("answer_output_blocked", slog.Any("error", err), slog.String("room", meta.RoomID))
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.answer_blocked"), replyPolicy{failureLog: "send_answer_blocked_message_failed"})
}

func (s *Service) newGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return withDetachedTimeout(ctx, generationTimeoutBoundedByHandlerDeadline(ctx, timeout))
}

func generationTimeoutBoundedByHandlerDeadline(ctx context.Context, timeout time.Duration) time.Duration {
	deadline, ok := bottypes.DetachedRequestDeadline(ctx)
	if !ok {
		return timeout
	}

	remaining := time.Until(deadline)
	if remaining <= 0 {
		return timeout
	}

	if timeout <= 0 || remaining < timeout {
		return remaining
	}

	return timeout
}

func (s *Service) newSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return withDetachedTimeout(ctx, s.sessionAppendTimeout)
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

func (s *Service) handleGenerationError(ctx context.Context, meta *messageContext, promptText string, generationTimeout time.Duration, err error) {
	s.metrics.ObserveBotGenerationFailure()

	if s.logger != nil {
		attrs := []any{
			slog.Any("error", err),
			slog.String("room", meta.RoomID),
			slog.String("thread_id", meta.ThreadID),
			slog.String("session_thread_id", meta.SessionThreadKey()),
			slog.String("user_id", meta.UserID),
			slog.String("failure_class", classifyGenerationError(err)),
			slog.Duration("generation_timeout", generationTimeout),
			slog.Int("question_length", utf8.RuneCountInString(strings.TrimSpace(promptText))),
			slog.Any("question_hash", lazyHash(promptText)),
		}

		attrs = appendRequestTimeoutRemaining(ctx, attrs)
		attrs = appendContextErr(ctx, attrs, "request_ctx_err")
		s.logger.Error("generation_failed", attrs...)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send_failure_message_failed"})
}

func classifyGenerationError(err error) string {
	switch {
	case errors.Is(err, answer.ErrInsufficientImageVisionBudget):
		return "insufficient_generation_budget"
	case errors.Is(err, context.DeadlineExceeded):
		return "deadline_exceeded"
	case errors.Is(err, context.Canceled):
		return "canceled"
	default:
		return "generator_error"
	}
}

func appendRequestTimeoutRemaining(ctx context.Context, attrs []any) []any {
	return appendRequestTimeoutRemainingAs(ctx, attrs, "request_timeout_remaining")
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

func appendContextErr(ctx context.Context, attrs []any, key string) []any {
	if ctx == nil || ctx.Err() == nil {
		return attrs
	}

	return append(attrs, slog.String(key, ctx.Err().Error()))
}
