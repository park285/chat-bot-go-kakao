package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type generateFunc func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error)

func (s *Service) runAnswerPipeline(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind CommandKind,
	generationTimeout time.Duration,
	generate generateFunc,
) {
	if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	s.logAnswerPipelineStage(meta, commandKind, "start", nil)

	s.resolveMemoryPreference(ctx, meta, commandKind)

	composer := newPromptComposer(s.prompts, s.userTemplates, s.guard, s.logger)
	if s.shouldUseStructuredOutputs(commandKind) {
		composer = newStructuredPromptComposer(s.prompts, s.userTemplates, s.guard, s.logger)
	}

	messages, err := s.composeAnswerMessages(ctx, meta, promptText, commandKind, composer)
	if err != nil {
		s.handleComposeError(ctx, meta, composer, err)

		return
	}

	answerResult, err := s.generateAnswer(ctx, meta, promptText, commandKind, generationTimeout, messages, generate)
	if err != nil {
		return
	}

	parseModel := resolveStoredModel(answerResult.Model, meta.sessionModel)
	output := s.prepareAnswerOutput(meta, promptText, commandKind, parseModel, answerResult.Text)

	if err := validateAnswerOutputs(output); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)

		return
	}

	if !s.sendAnswerAndLog(ctx, meta, commandKind, output.ReplyText) {
		return
	}

	s.finalizeAnswer(ctx, meta, promptText, output.StorageText, answerResult.Text, answerResult.Usage, resolveStoredModel(meta.sessionModel, answerResult.Model))
}

func (s *Service) handleAsk(ctx context.Context, meta *messageContext, promptText string) {
	timeout := s.generationTimeout
	if s.streamGen != nil {
		timeout = s.streamGenerationTimeout
	}

	s.runAnswerPipeline(ctx, meta, promptText, CommandAsk, timeout,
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

			doneCh := make(chan struct{})

			go s.runStreamNotifiers(ctx, meta, doneCh)

			answer, err := s.streamGen.CompleteStream(ctx, &req, nil)

			close(doneCh)

			if err != nil {
				return cliproxy.CompletionResult{}, fmt.Errorf("streaming generation: %w", err)
			}

			return answer, nil
		})
}

func (s *Service) runStreamNotifiers(ctx context.Context, meta *messageContext, doneCh <-chan struct{}) {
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

func (s *Service) maybeSendNotify(ctx context.Context, meta *messageContext, msgKey string) {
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

func (s *Service) logNotifyEvent(meta *messageContext, msgKey, event string) {
	if s.logger == nil {
		return
	}

	s.logger.Debug("stream_notify",
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("msg_key", msgKey),
		slog.String("event", event))
}

func (s *Service) loadPromptInputs(ctx context.Context, meta *messageContext, promptText string) (session.Session, MemoryContext) {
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

func (s *Service) resolveMemoryPreference(ctx context.Context, meta *messageContext, commandKind CommandKind) {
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

func (s *Service) composeAnswerMessages(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind CommandKind,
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

func (s *Service) executeGenerate(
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

func (s *Service) generateAnswer(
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

func (s *Service) sendAnswerAndLog(ctx context.Context, meta *messageContext, commandKind CommandKind, answer string) bool {
	sendStartedAt := time.Now()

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

func (s *Service) newDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	timeout := 10 * time.Second

	if s.generationTimeout > 0 && s.generationTimeout < timeout {
		timeout = s.generationTimeout
	}

	return withDetachedTimeout(ctx, timeout)
}

func (s *Service) handleComposeError(ctx context.Context, meta *messageContext, composer *promptComposer, err error) {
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

func (s *Service) finalizeAnswer(ctx context.Context, meta *messageContext, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string) {
	appendCtx, cancel := s.newSessionAppendContext(ctx)
	defer cancel()

	var appendErr error

	if meta.activeSessionID != "" {
		appendErr = s.sessions.AppendTurnPairManaged(appendCtx, meta.activeSessionID, meta.roomID, meta.userID, promptText, answer, usage, model)
	} else {
		keys := meta.sessionKeyArgs()

		appendErr = s.sessions.AppendTurnPair(appendCtx, keys.roomID, keys.threadID, keys.userID, promptText, answer, usage, model)
	}

	if appendErr != nil && s.logger != nil {
		s.logger.Warn("session_append_failed", slog.Any("error", appendErr))
	}

	if meta.activeSessionID != "" && s.metadataRepo != nil && appendErr == nil {
		if incrErr := s.metadataRepo.IncrementTurnCount(appendCtx, meta.activeSessionID, promptText); incrErr != nil && s.logger != nil {
			s.logger.Warn("session_metadata_incr_failed", slog.Any("error", incrErr), slog.String("session_id", meta.activeSessionID))
		}
	}

	if s.memoryCapture != nil && meta.memoryEnabled {
		s.memoryCapture.Enqueue(ctx, meta.roomID, meta.userID, meta.captureThreadID(), promptText, answer, modelAnswer, model)
	}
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
		return fmt.Errorf("validate reply text: %w", err)
	}

	if storage := strings.TrimSpace(output.StorageText); storage != "" && storage != output.ReplyText {
		if err := validateGeneratedAnswer(storage); err != nil {
			return fmt.Errorf("validate storage text: %w", err)
		}
	}

	return nil
}

func (s *Service) newGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return withDetachedTimeout(ctx, timeout)
}

func (s *Service) newSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return withDetachedTimeout(ctx, s.sessionAppendTimeout)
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

func (s *Service) logAnswerPipelineStage(meta *messageContext, commandKind CommandKind, stage string, extra []any) {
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
