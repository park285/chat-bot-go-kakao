package bot

import (
	"context"
	"fmt"
	"log/slog"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type generateFunc func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error)

func (s answerController) runAnswerPipeline(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	generate generateFunc,
) {
	answerPipeline{svc: s.Service}.run(ctx, meta, promptText, commandKind, generationTimeout, generate)
}

func (s answerController) handleAsk(ctx context.Context, meta *messageContext, promptText string) {
	timeout := s.generationTimeout
	if s.streamGen != nil {
		timeout = s.streamGenerationTimeout
	}

	s.runAnswerPipeline(ctx, meta, promptText, parse.CommandAsk, timeout,
		func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
			req := cliproxy.CompletionRequest{
				Messages:       messages,
				CacheKey:       promptCacheKey(meta),
				AllowWebSearch: true,
				Model:          meta.sessionModel,
			}

			if s.streamGen == nil {
				return s.generator.Complete(ctx, &req)
			}

			answer, err := s.runWithProgressNotifiers(ctx, meta, func() (cliproxy.CompletionResult, error) {
				return s.streamGen.CompleteStream(ctx, &req, nil)
			})
			if err != nil {
				return cliproxy.CompletionResult{}, fmt.Errorf("streaming generation: %w", err)
			}

			return answer, nil
		})
}

func (s answerController) runWithProgressNotifiers(
	ctx context.Context,
	meta *messageContext,
	generate func() (cliproxy.CompletionResult, error),
) (cliproxy.CompletionResult, error) {
	doneCh := make(chan struct{})

	go s.runStreamNotifiers(ctx, meta, doneCh)
	defer close(doneCh)

	answer, err := generate()
	if err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("progress-notified generation: %w", err)
	}

	return answer, nil
}

func (s answerController) runStreamNotifiers(ctx context.Context, meta *messageContext, doneCh <-chan struct{}) {
	firstTimer := time.NewTimer(s.streamNotifyFirstDelay)
	defer firstTimer.Stop()

	select {
	case <-firstTimer.C:
		select {
		case <-doneCh:
			return
		default:
		}

		s.maybeSendNotify(ctx, meta, "bot.notify.progress")
	case <-doneCh:
		return
	case <-ctx.Done():
		return
	}

	remaining := s.streamNotifySecondDelay - s.streamNotifyFirstDelay

	secondTimer := time.NewTimer(remaining)
	defer secondTimer.Stop()

	select {
	case <-secondTimer.C:
		select {
		case <-doneCh:
			return
		default:
		}

		s.maybeSendNotify(ctx, meta, "bot.notify.progress_extended")
	case <-doneCh:
		return
	case <-ctx.Done():
		return
	}
}

func (s answerController) maybeSendNotify(ctx context.Context, meta *messageContext, msgKey string) {
	if ctx.Err() != nil {
		s.logNotifyEvent(meta, msgKey, "skipped_ctx_done")
		return
	}

	if s.sendReplyWithPolicy(ctx, meta, s.messages.Get(msgKey),
		replyPolicy{failureLog: "send stream notify failed"}) {
		s.logNotifyEvent(meta, msgKey, "sent")
	} else {
		s.logNotifyEvent(meta, msgKey, "send_failed")
	}
}

func (s answerController) logNotifyEvent(meta *messageContext, msgKey, event string) {
	if s.logger == nil {
		return
	}

	s.logger.Debug("stream_notify",
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("msg_key", msgKey),
		slog.String("event", event))
}

func (s answerController) loadPromptInputs(ctx context.Context, meta *messageContext, promptText string) (session.Session, MemoryContext) {
	loadCtx, cancel := s.newDependencyContext(ctx)
	defer cancel()

	var (
		wg           sync.WaitGroup
		sessionState session.Session
		contextBlock MemoryContext
		loadErr      error
		memoryErr    error
	)

	wg.Go(func() {
		keys := meta.sessionKeyArgs()

		sessionState, loadErr = s.sessions.Load(loadCtx, keys.roomID, keys.threadID, keys.userID)
	})

	if meta.memoryEnabled {
		wg.Go(func() {
			captureThread := meta.captureThreadID()

			contextBlock, memoryErr = s.memory.LoadContext(loadCtx, meta.roomID, captureThread, meta.userID, promptText)
		})
	}

	wg.Wait()

	if loadErr != nil && s.logger != nil {
		s.logger.Warn("session_load_failed", slog.Any("error", loadErr))
	}

	if memoryErr != nil && s.logger != nil {
		s.logger.Warn("memory_context_load_failed", slog.Any("error", memoryErr))
	}

	return sessionState, contextBlock
}

func (s answerController) resolveMemoryPreference(ctx context.Context, meta *messageContext, commandKind parse.CommandKind) {
	meta.memoryEnabled = false

	if !s.longTermMemoryEnabled {
		s.logAnswerPipelineStage(meta, commandKind, "memory_globally_disabled", nil)
		return
	}

	prefCtx, prefCancel := s.newDependencyContext(ctx)
	defer prefCancel()

	prefStartedAt := time.Now()

	enabled, prefErr := s.memory.IsMemoryEnabled(prefCtx, meta.userID)
	if prefErr != nil {
		s.logAnswerPipelineStage(meta, commandKind, "memory_preference_failed", []any{
			slog.Duration("elapsed", time.Since(prefStartedAt)),
			slog.Any("error", prefErr),
		})

		if s.logger != nil {
			s.logger.Warn("memory_preference_check_failed", slog.Any("error", prefErr), slog.String("user_id", meta.userID))
		}

		return
	}

	meta.memoryEnabled = enabled
	s.logAnswerPipelineStage(meta, commandKind, "memory_preference_loaded", []any{
		slog.Duration("elapsed", time.Since(prefStartedAt)),
		slog.Bool("memory_enabled", enabled),
	})
}

func (s answerController) composeAnswerMessages(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind parse.CommandKind,
	composer *promptComposer,
) ([]cliproxy.Message, error) {
	loadStartedAt := time.Now()
	sessionState, contextBlock := s.loadPromptInputs(ctx, meta, promptText)
	s.logAnswerPipelineStage(meta, commandKind, "prompt_inputs_loaded", []any{
		slog.Duration("elapsed", time.Since(loadStartedAt)),
		slog.Int("session_turns", len(sessionState.Turns)),
		slog.Int("memory_hits", len(contextBlock.PersonalHits)),
		slog.Int("memory_records", len(contextBlock.PersonalRecords)),
	})

	composeStartedAt := time.Now()

	messages, err := composer.Compose(
		sessionState,
		contextBlock.PersonalHits,
		contextBlock.PersonalRecords,
		promptText,
	)
	if err != nil {
		return nil, fmt.Errorf("compose answer messages: %w", err)
	}

	s.logAnswerPipelineStage(meta, commandKind, "prompt_composed", []any{
		slog.Duration("elapsed", time.Since(composeStartedAt)),
		slog.Int("message_count", len(messages)),
	})

	return messages, nil
}

func (s answerController) sendAnswerAndLog(ctx context.Context, meta *messageContext, commandKind parse.CommandKind, answer string) bool {
	sendStartedAt := time.Now()

	if shouldMentionGeneratedAnswer(commandKind) {
		s.sendResponseMention(ctx, meta, "send answer mention failed")
	}

	if !s.sendAnswer(ctx, meta, answer) {
		s.logAnswerPipelineStage(meta, commandKind, "reply_failed", []any{
			slog.Duration("elapsed", time.Since(sendStartedAt)),
		})

		return false
	}

	s.logAnswerPipelineStage(meta, commandKind, "reply_sent", []any{
		slog.Duration("elapsed", time.Since(sendStartedAt)),
	})

	return true
}

func shouldMentionGeneratedAnswer(commandKind parse.CommandKind) bool {
	return commandKind == parse.CommandAsk || commandKind == parse.CommandAskImage
}

func (s *Service) newDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	timeout := 10 * time.Second

	if s.generationTimeout > 0 && s.generationTimeout < timeout {
		timeout = s.generationTimeout
	}

	return withDetachedTimeout(ctx, timeout)
}

func (s answerController) handleComposeError(ctx context.Context, meta *messageContext, composer *promptComposer, err error) {
	if cause := composer.validationCause(err); cause != nil {
		s.handleGuardFailure(ctx, meta, cause)
		return
	}

	s.metrics.ObserveBotTemplateFailure()

	if s.logger != nil {
		s.logger.Error("prompt_build_failed", slog.Any("error", err))
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.template_failed"), replyPolicy{failureLog: "send template failure message failed"})
}

func (s *Service) logAnswerPipelineStage(meta *messageContext, commandKind parse.CommandKind, stage string, extra []any) {
	if s == nil || s.logger == nil {
		return
	}

	attrs := []any{
		slog.String("room", meta.roomID),
		slog.String("thread_id", meta.threadID),
		slog.String("session_thread_id", meta.sessionThreadKey()),
		slog.String("user_id", meta.userID),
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
		s.logger.Warn("answer_output_blocked", slog.Any("error", err), slog.String("room", meta.roomID))
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.answer_blocked"), replyPolicy{failureLog: "send answer blocked message failed"})
}
