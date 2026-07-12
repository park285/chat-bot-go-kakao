package answer

import (
	"context"
	"fmt"
	"log/slog"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (s Controller) RunAnswerPipeline(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	generate GenerateFunc,
) {
	s.runPipeline(ctx, meta, promptText, commandKind, generationTimeout, generate)
}

func (s Controller) runPipeline(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	generate GenerateFunc,
) {
	pipelineStartedAt := time.Now()

	if err := checkAnswerPrompt(s.Deps.Guard, promptText); err != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, err)

		return
	}

	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "start", nil)

	s.resolveMemoryPreference(ctx, meta, commandKind)

	composer := s.Deps.Runtime.NewPromptComposer(s.Deps.Prompts, s.Deps.UserTemplates, s.Deps.Guard, s.Deps.Logger)
	if s.Deps.Runtime.ShouldUseStructuredOutputs(commandKind) {
		composer = s.Deps.Runtime.NewStructuredPromptComposer(s.Deps.Prompts, s.Deps.UserTemplates, s.Deps.Guard, s.Deps.Logger)
	}

	messages, err := s.composeAnswerMessages(ctx, meta, promptText, commandKind, composer)
	if err != nil {
		s.handleComposeError(ctx, meta, composer, err)

		return
	}

	protection, err := generationprotect.NewGenerationProtection(messages)
	if err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("create answer generation protection: %w", err))

		return
	}

	answerResult, err := s.generateAnswer(ctx, meta, promptText, commandKind, generationTimeout, time.Since(pipelineStartedAt), messages, generate)
	if err != nil {
		return
	}

	parseModel := resolveStoredModel(answerResult.Model, meta.SessionModel)
	output := s.Deps.Runtime.PrepareAnswerOutput(meta, promptText, commandKind, parseModel, answerResult.Text)

	if err := validateAnswerOutputs(protection, output); err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, err)

		return
	}

	if !s.sendAnswerAndLog(ctx, meta, commandKind, output.ReplyText) {
		return
	}

	if err := protection.Validate(output.StorageText); err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("validate storage text before persistence: %w", err))

		return
	}

	s.finalizeAnswer(ctx, meta, promptText, output.StorageText, answerResult.Usage, resolveStoredModel(meta.SessionModel, answerResult.Model))
}

func (s Controller) HandleAsk(ctx context.Context, meta *messageContext, promptText string) {
	timeout := s.Deps.GenerationTimeout
	if s.Deps.StreamGen != nil {
		timeout = s.Deps.StreamGenerationTimeout
	}

	s.RunAnswerPipeline(ctx, meta, promptText, parse.CommandAsk, timeout,
		func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
			req := cliproxy.CompletionRequest{
				Messages:       messages,
				CacheKey:       s.Deps.Runtime.PromptCacheKey(meta),
				AllowWebSearch: false,
				Model:          meta.SessionModel,
			}

			preparedMessages, err := s.prepareAskMessagesForGeneration(ctx, meta, promptText, &req)
			if err != nil {
				return cliproxy.CompletionResult{}, fmt.Errorf("prepare ask messages for generation: %w", err)
			}

			researchContext, hasResearchContext := resolveWebResearchContext(ctx, s.Deps.WebSearchResearcher, s.Deps.Logger, promptText)
			if hasResearchContext {
				preparedMessages = insertBeforeFinalUser(preparedMessages, researchContext)
				req.Messages = preparedMessages

				preparedMessages, err = s.prepareAskMessagesForGenerationWithPinnedContext(ctx, meta, promptText, &req, &researchContext)
				if err != nil {
					return cliproxy.CompletionResult{}, fmt.Errorf("prepare ask messages with web research: %w", err)
				}
			}

			req.Messages = preparedMessages

			if s.Deps.StreamGen == nil {
				answer, completeErr := s.Deps.Generator.Complete(ctx, &req)
				if completeErr != nil {
					return cliproxy.CompletionResult{}, fmt.Errorf("complete answer: %w", completeErr)
				}

				s.fillMissingInputTokens(ctx, meta, parse.CommandAsk, &req, &answer)

				return answer, nil
			}

			answer, err := s.runWithProgressNotifiers(ctx, meta, func() (cliproxy.CompletionResult, error) {
				answer, streamErr := s.Deps.StreamGen.CompleteStream(ctx, &req, nil)
				if streamErr != nil {
					return cliproxy.CompletionResult{}, fmt.Errorf("complete stream answer: %w", streamErr)
				}

				s.fillMissingInputTokens(ctx, meta, parse.CommandAsk, &req, &answer)

				return answer, nil
			})
			if err != nil {
				return cliproxy.CompletionResult{}, fmt.Errorf("streaming generation: %w", err)
			}

			return answer, nil
		})
}

func (s Controller) runWithProgressNotifiers(
	ctx context.Context,
	meta *messageContext,
	generate func() (cliproxy.CompletionResult, error),
) (cliproxy.CompletionResult, error) {
	doneCh := make(chan struct{})

	go runtimekit.RecoverLogged(s.Deps.Logger, "stream_notifiers", func() {
		s.runStreamNotifiers(ctx, meta, doneCh)
	})

	defer close(doneCh)

	answer, err := generate()
	if err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("progress-notified generation: %w", err)
	}

	return answer, nil
}

func (s Controller) runStreamNotifiers(ctx context.Context, meta *messageContext, doneCh <-chan struct{}) {
	firstTimer := time.NewTimer(s.Deps.StreamNotifyFirstDelay)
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

	remaining := s.Deps.StreamNotifySecondDelay - s.Deps.StreamNotifyFirstDelay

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

func (s Controller) maybeSendNotify(ctx context.Context, meta *messageContext, msgKey string) {
	if ctx.Err() != nil {
		s.logNotifyEvent(meta, msgKey, "skipped_ctx_done")

		return
	}

	if s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get(msgKey), "send_stream_notify_failed") {
		s.logNotifyEvent(meta, msgKey, "sent")
	} else {
		s.logNotifyEvent(meta, msgKey, "send_failed")
	}
}

func (s Controller) logNotifyEvent(meta *messageContext, msgKey, event string) {
	if s.Deps.Logger == nil {
		return
	}

	s.Deps.Logger.Debug("stream_notify",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("msg_key", msgKey),
		slog.String("event", event))
}

func (s Controller) loadPromptInputs(ctx context.Context, meta *messageContext, promptText string) (session.Session, memcapture.Context) {
	loadCtx, cancel := s.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	var (
		wg           sync.WaitGroup
		sessionState session.Session
		contextBlock memcapture.Context
		loadErr      error
		memoryErr    error
	)

	// crosscutting:allow 짧게 사는 load를 아래 wg.Wait로 동기 합류시킨다
	wg.Go(func() {
		keys := meta.SessionKeyArgs()

		sessionState, loadErr = s.Deps.Sessions.Load(loadCtx, keys.RoomID, keys.ThreadID, keys.UserID)
	})

	if meta.MemoryEnabled {
		// crosscutting:allow 짧게 사는 load를 아래 wg.Wait로 동기 합류시킨다
		wg.Go(func() {
			captureThread := meta.CaptureThreadID()

			contextBlock, memoryErr = s.Deps.Memory.LoadContext(loadCtx, meta.RoomID, captureThread, meta.UserID, promptText)
		})
	}

	wg.Wait()

	if loadErr != nil && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("session_load_failed", slog.Any("error", loadErr))
	}

	if memoryErr != nil && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("memory_context_load_failed", slog.Any("error", memoryErr))
	}

	return sessionState, contextBlock
}

func (s Controller) resolveMemoryPreference(ctx context.Context, meta *messageContext, commandKind parse.CommandKind) {
	meta.MemoryEnabled = false

	if !s.Deps.LongTermMemoryEnabled {
		s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "memory_globally_disabled", nil)

		return
	}

	prefCtx, prefCancel := s.Deps.Runtime.NewDependencyContext(ctx)
	defer prefCancel()

	prefStartedAt := time.Now()

	enabled, prefErr := s.Deps.Memory.IsMemoryEnabled(prefCtx, meta.UserID)
	if prefErr != nil {
		s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "memory_preference_failed", []any{
			slog.Duration("elapsed", time.Since(prefStartedAt)),
			slog.Any("error", prefErr),
		})

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("memory_preference_check_failed", slog.Any("error", prefErr), slog.String("user_id", meta.UserID))
		}

		return
	}

	meta.MemoryEnabled = enabled
	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "memory_preference_loaded", []any{
		slog.Duration("elapsed", time.Since(prefStartedAt)),
		slog.Bool("memory_enabled", enabled),
	})
}

func (s Controller) composeAnswerMessages(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind parse.CommandKind,
	composer PromptComposer,
) ([]cliproxy.Message, error) {
	loadStartedAt := time.Now()
	sessionState, contextBlock := s.loadPromptInputs(ctx, meta, promptText)
	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "prompt_inputs_loaded", []any{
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

	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "prompt_composed", []any{
		slog.Duration("elapsed", time.Since(composeStartedAt)),
		slog.Int("message_count", len(messages)),
	})

	return messages, nil
}

func (s Controller) sendAnswerAndLog(ctx context.Context, meta *messageContext, commandKind parse.CommandKind, answer string) bool {
	sendStartedAt := time.Now()

	if shouldMentionGeneratedAnswer(commandKind) {
		s.Deps.Runtime.SendResponseMention(ctx, meta, "send_answer_mention_failed")
	}

	if !s.Deps.Runtime.SendAnswer(ctx, meta, answer) {
		s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "reply_failed", []any{
			slog.Duration("elapsed", time.Since(sendStartedAt)),
		})

		return false
	}

	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "reply_sent", []any{
		slog.Duration("elapsed", time.Since(sendStartedAt)),
	})

	return true
}

func shouldMentionGeneratedAnswer(commandKind parse.CommandKind) bool {
	return commandKind == parse.CommandAsk || commandKind == parse.CommandAskImage
}

func (s Controller) handleComposeError(ctx context.Context, meta *messageContext, composer PromptComposer, err error) {
	if cause := composer.ValidationCause(err); cause != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, cause)

		return
	}

	s.Deps.Metrics.ObserveBotTemplateFailure()

	if s.Deps.Logger != nil {
		s.Deps.Logger.Error("prompt_build_failed", slog.Any("error", err))
	}

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.errors.template_failed"), "send_template_failure_message_failed")
}
