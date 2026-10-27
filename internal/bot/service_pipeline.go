package bot

import (
	"context"
	"errors"
	"log/slog"
	"net"
	"net/http"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	answergeneration "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	"github.com/kapu/chat-bot-go-kakao/internal/youtube"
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

func (s *Service) logAnswerPipelineStage(ctx context.Context, meta *types.MessageContext, commandKind parse.CommandKind, stage string, extra []slog.Attr) {
	if s == nil || s.logger == nil {
		return
	}

	attrs := []slog.Attr{
		slog.String("room", meta.RoomID),
		slog.String("thread_id", meta.ThreadID),
		slog.String("session_thread_id", meta.SessionThreadKey()),
		slog.String("user_id", privacylog.Ref(meta.UserID)),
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

	s.logger.LogAttrs(ctx, level, "answer_pipeline_stage", attrs...)
}

func (s *Service) handleAnswerBlocked(ctx context.Context, meta *types.MessageContext, err error) {
	s.metrics.ObserveBotSafetyBlocked()

	if s.logger != nil {
		s.logger.Warn("answer_output_blocked", slog.Any("error", err), slog.String("room", meta.RoomID))
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.answer_blocked"), types.ReplyPolicy{FailureLog: "send_answer_blocked_message_failed"})
}

func (s *Service) newGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return withChildTimeout(ctx, timeout)
}

func (s *Service) newSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return withChildTimeout(ctx, s.sessionAppendTimeout)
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
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.String("failure_class", string(failureReason)),
			slog.Duration("generation_timeout", generationTimeout),
			slog.Int("question_length", utf8.RuneCountInString(strings.TrimSpace(promptText))),
		}

		attrs = appendRequestTimeoutRemaining(ctx, attrs)
		attrs = appendRequestContextErr(ctx, attrs)
		s.logger.LogAttrs(context.WithoutCancel(ctx), slog.LevelError, "generation_failed", attrs...)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get(generationFailureMessageKey(promptText, err)), types.ReplyPolicy{FailureLog: "send_failure_message_failed"})
}

// generationFailureMessageKey는 영상 질문의 실패에 재시도와 구간 지정 안내를 함께 담은 문구를 고른다.
// 일시 오류와 긴 영상 전체 요청을 오류만으로 가를 수 없어 원인을 단정하지 않는다. 영상 입력을 지원하지 않는 공급자의 실패는 일반 문구다.
func generationFailureMessageKey(promptText string, err error) string {
	if errors.Is(err, ai.ErrVideoInputUnsupported) {
		return "bot.errors.generation_failed"
	}

	if videos, extractErr := youtube.Extract(promptText); extractErr == nil && len(videos) > 0 {
		return "bot.errors.video_generation_failed"
	}

	return "bot.errors.generation_failed"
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

	if statusCode, ok := ai.ProviderStatusCode(err); ok {
		switch {
		case statusCode == http.StatusTooManyRequests:
			return llmmetrics.FailureReasonRateLimited
		case statusCode >= http.StatusBadRequest && statusCode < http.StatusInternalServerError:
			return llmmetrics.FailureReasonProvider4xx
		case statusCode >= http.StatusInternalServerError && statusCode < 600:
			return llmmetrics.FailureReasonProvider5xx
		}
	}

	if _, ok := errors.AsType[net.Error](err); ok {
		return llmmetrics.FailureReasonTransportError
	}

	return llmmetrics.FailureReasonGeneratorError
}

func appendRequestTimeoutRemaining(ctx context.Context, attrs []slog.Attr) []slog.Attr {
	remaining, ok := requestTimeoutRemaining(ctx)
	if !ok {
		return attrs
	}

	return append(attrs, slog.Duration("request_timeout_remaining", remaining))
}

var requestTimeoutRemaining = types.RequestTimeoutRemaining

func appendRequestContextErr(ctx context.Context, attrs []slog.Attr) []slog.Attr {
	if ctx.Err() == nil {
		return attrs
	}

	return append(attrs, slog.String("request_ctx_err", ctx.Err().Error()))
}
