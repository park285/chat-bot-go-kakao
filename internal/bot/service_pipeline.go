package bot

import (
	"context"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type generateFunc func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error)

func (s *Service) newDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	timeout := 10 * time.Second

	if s.generationTimeout > 0 && s.generationTimeout < timeout {
		timeout = s.generationTimeout
	}

	return withDetachedTimeout(ctx, timeout)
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

	s.logger.Debug("answer_pipeline_stage", attrs...)
}

func (s *Service) handleAnswerBlocked(ctx context.Context, meta *messageContext, err error) {
	s.metrics.ObserveBotSafetyBlocked()

	if s.logger != nil {
		s.logger.Warn("answer_output_blocked", slog.Any("error", err), slog.String("room", meta.RoomID))
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.answer_blocked"), replyPolicy{failureLog: "send answer blocked message failed"})
}

func (s *Service) newGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return withDetachedTimeout(ctx, timeout)
}

func (s *Service) newSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return withDetachedTimeout(ctx, s.sessionAppendTimeout)
}

func resolveStoredModel(values ...string) string {
	for _, value := range values {
		if trimmed := strings.TrimSpace(value); trimmed != "" {
			return trimmed
		}
	}

	return ""
}

func validateAnswerOutputs(output answerOutput) error {
	if err := validateGeneratedAnswer(output.ReplyText); err != nil {
		return err
	}

	if storage := strings.TrimSpace(output.StorageText); storage != "" && storage != output.ReplyText {
		if err := validateGeneratedAnswer(storage); err != nil {
			return err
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
			slog.String("question_hash", hashForLog(promptText)),
		}

		attrs = appendRequestTimeoutRemaining(ctx, attrs)
		attrs = appendContextErr(ctx, attrs, "request_ctx_err")
		s.logger.Error("generation_failed", attrs...)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send failure message failed"})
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

func requestTimeoutRemaining(ctx context.Context) (time.Duration, bool) {
	if ctx == nil {
		return 0, false
	}

	deadline, ok := ctx.Deadline()
	if ok {
		return time.Until(deadline), true
	}

	deadline, ok = ctx.Value(detachedRequestDeadlineContextKey{}).(time.Time)
	if !ok {
		return 0, false
	}

	return time.Until(deadline), true
}

func appendContextErr(ctx context.Context, attrs []any, key string) []any {
	if ctx == nil || ctx.Err() == nil {
		return attrs
	}

	return append(attrs, slog.String(key, ctx.Err().Error()))
}

func appendImageVisionBudgetAttrs(s *Service, commandKind parse.CommandKind, attrs []any) []any {
	if s == nil || commandKind != parse.CommandAskImage {
		return attrs
	}

	return append(attrs, slog.Duration("min_image_vision_budget", s.imageVisionMinBudget))
}

func appendImageVisionBudgetFromDeps(imageVisionMinBudget time.Duration, commandKind parse.CommandKind, attrs []any) []any {
	if commandKind != parse.CommandAskImage {
		return attrs
	}

	return append(attrs, slog.Duration("min_image_vision_budget", imageVisionMinBudget))
}
