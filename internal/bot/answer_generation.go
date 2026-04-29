package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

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
	commandKind CommandKind,
	generationTimeout time.Duration,
	messages []cliproxy.Message,
	generate generateFunc,
) (cliproxy.CompletionResult, error) {
	generationCtx, cancel := s.newGenerationContext(ctx, generationTimeout)
	defer cancel()

	generateStartedAt := time.Now()

	s.logAnswerPipelineStage(meta, commandKind, "generation_started", []any{
		slog.Duration("generation_timeout", generationTimeout),
	})

	answer, err := s.executeGenerate(generationCtx, messages, generate)
	if err != nil {
		s.logAnswerPipelineStage(meta, commandKind, "generation_failed", []any{
			slog.Duration("elapsed", time.Since(generateStartedAt)),
			slog.Any("error", err),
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
		s.logger.Error("generation_failed", attrs...)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send failure message failed"})
}

func appendRequestTimeoutRemaining(ctx context.Context, attrs []any) []any {
	if ctx == nil {
		return attrs
	}

	deadline, ok := ctx.Deadline()
	if !ok {
		return attrs
	}

	return append(attrs, slog.Duration("request_timeout_remaining", time.Until(deadline)))
}
