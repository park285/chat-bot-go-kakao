package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

var errInsufficientImageVisionBudget = errors.New("insufficient image vision budget")

func (s answerController) executeGenerate(
	ctx context.Context,
	messages []cliproxy.Message,
	generate generateFunc,
) (cliproxy.CompletionResult, error) {
	type generationResult struct {
		answer cliproxy.CompletionResult
		err    error
	}

	resultCh := make(chan generationResult, 1)

	go func() {
		answer, err := generate(ctx, messages)
		resultCh <- generationResult{answer: answer, err: err}
	}()

	select {
	case <-ctx.Done():
		return cliproxy.CompletionResult{}, fmt.Errorf("generation context done: %w", ctx.Err())
	case result := <-resultCh:
		return result.answer, result.err
	}
}

func (s answerController) generateAnswer(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	elapsedBeforeGeneration time.Duration,
	messages []cliproxy.Message,
	generate generateFunc,
) (cliproxy.CompletionResult, error) {
	if err := s.ensureGenerationRequestBudget(ctx, commandKind); err != nil {
		attrs := []any{
			slog.Duration("generation_timeout", generationTimeout),
			slog.String("generation_kind", generationKindForLog(commandKind)),
			slog.Duration("elapsed_before_generation", elapsedBeforeGeneration),
			slog.Any("error", err),
		}

		attrs = appendImageVisionBudgetAttrs(s.Service, commandKind, attrs)
		attrs = appendRequestTimeoutRemainingAs(ctx, attrs, "request_timeout_remaining_at_generation_start")
		s.logAnswerPipelineStage(meta, commandKind, "generation_skipped", attrs)

		s.handleGenerationError(ctx, meta, promptText, generationTimeout, err)

		return cliproxy.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
	}

	generationCtx, cancel := s.newGenerationContext(ctx, generationTimeout)
	defer cancel()

	generateStartedAt := time.Now()

	attrs := []any{
		slog.Duration("generation_timeout", generationTimeout),
		slog.String("generation_kind", generationKindForLog(commandKind)),
		slog.Duration("elapsed_before_generation", elapsedBeforeGeneration),
	}

	attrs = appendImageVisionBudgetAttrs(s.Service, commandKind, attrs)
	attrs = appendRequestTimeoutRemainingAs(ctx, attrs, "request_timeout_remaining_at_generation_start")
	s.logAnswerPipelineStage(meta, commandKind, "generation_started", attrs)

	answer, err := s.executeGenerate(generationCtx, messages, generate)
	if err != nil {
		s.logAnswerPipelineStage(meta, commandKind, "generation_failed", []any{
			slog.Duration("elapsed", time.Since(generateStartedAt)),
			slog.Any("error", err),
			slog.Any("generation_ctx_err", generationCtx.Err()),
		})

		s.handleGenerationError(ctx, meta, promptText, generationTimeout, err)

		return cliproxy.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
	}

	s.logAnswerPipelineStage(meta, commandKind, "generation_succeeded", []any{
		slog.Duration("elapsed", time.Since(generateStartedAt)),
		slog.Int("answer_length", utf8.RuneCountInString(strings.TrimSpace(answer.Text))),
	})

	return answer, nil
}

func (s *Service) newGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return withDetachedTimeout(ctx, timeout)
}

func (s answerController) ensureGenerationRequestBudget(ctx context.Context, commandKind parse.CommandKind) error {
	if commandKind != parse.CommandAskImage || s.imageVisionMinBudget <= 0 {
		return nil
	}

	remaining, ok := requestTimeoutRemaining(ctx)
	if !ok {
		return nil
	}

	if remaining >= s.imageVisionMinBudget {
		return nil
	}

	return fmt.Errorf("%w: remaining=%s min=%s", errInsufficientImageVisionBudget, remaining, s.imageVisionMinBudget)
}

func generationKindForLog(commandKind parse.CommandKind) string {
	if commandKind == parse.CommandAskImage {
		return "image"
	}

	return "text"
}

func appendImageVisionBudgetAttrs(s *Service, commandKind parse.CommandKind, attrs []any) []any {
	if s == nil || commandKind != parse.CommandAskImage {
		return attrs
	}

	return append(attrs, slog.Duration("min_image_vision_budget", s.imageVisionMinBudget))
}

func (s *Service) handleGenerationError(ctx context.Context, meta *messageContext, promptText string, generationTimeout time.Duration, err error) {
	s.metrics.ObserveBotGenerationFailure()

	if s.logger != nil {
		attrs := []any{
			slog.Any("error", err),
			slog.String("room", meta.roomID),
			slog.String("thread_id", meta.threadID),
			slog.String("session_thread_id", meta.sessionThreadKey()),
			slog.String("user_id", meta.userID),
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
