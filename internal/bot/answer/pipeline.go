package answer

import (
	"context"
	"fmt"
	"log/slog"
	"sync"
	"time"

	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/memcapture"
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

//nolint:maintidx,funlen,wsl_v5,nlreturn // 답변 수명 주기의 단계별 조기 종료를 한곳에서 조율한다.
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

	if shouldRecordQuestionUsage(commandKind) {
		staged, found, err := s.Deps.Runtime.LoadQuestionReply(ctx, meta)
		if err != nil {
			s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, err)
			return
		}
		if found {
			s.deliverStagedQuestionReply(ctx, meta, promptText, commandKind, staged)
			return
		}
	}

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
	parseModel := resolveStoredModel(answerResult.Model, s.Deps.ChatModel)
	output, err := s.Deps.Runtime.PrepareAnswerOutput(meta, promptText, commandKind, parseModel, answerResult.Text)
	if err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("prepare answer output: %w", err))

		return
	}

	if err := validateAnswerOutputs(protection, output, false); err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, err)

		return
	}

	if err := validateAnswerText(protection, output.StorageText, false); err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("validate storage text before persistence: %w", err))

		return
	}

	if shouldRecordQuestionUsage(commandKind) {
		staged, err := s.Deps.Runtime.StageQuestionReply(ctx, meta, StagedReply{
			ReplyText: output.ReplyText, StorageText: output.StorageText, Artifact: output.Artifact,
			Usage: answerResult.Usage, Model: resolveStoredModel(s.Deps.ChatModel, answerResult.Model),
		})
		if err != nil {
			s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, err)
			return
		}
		s.deliverStagedQuestionReply(ctx, meta, promptText, commandKind, staged)
		return
	}

	if !s.sendAnswerAndLog(ctx, meta, commandKind, output.ReplyText) {
		return
	}
	_ = s.finalizeAnswer(ctx, meta, promptText, output.StorageText, answerResult.Usage, resolveStoredModel(s.Deps.ChatModel, answerResult.Model))
}

func shouldRecordQuestionUsage(commandKind parse.CommandKind) bool {
	switch commandKind {
	case parse.CommandAsk, parse.CommandAskImage:
		return true
	default:
		return false
	}
}

func (s Controller) generateAskAnswer(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	messages []cliproxy.Message,
) (cliproxy.CompletionResult, error) {
	req := cliproxy.CompletionRequest{
		Messages:         messages,
		CacheKey:         s.Deps.Runtime.PromptCacheKey(meta),
		AllowWebSearch:   s.Deps.NativeWebSearchEnabled,
		RequireWebSearch: false,
		DisableRetries:   s.Deps.NativeWebSearchEnabled,
		Model:            s.Deps.ChatModel,
	}
	if s.Deps.Runtime.ShouldUseStructuredOutputs(parse.CommandAsk) {
		req.ResponseFormat = s.Deps.Runtime.StructuredResponseFormat(parse.CommandAsk)
	}

	if err := s.prepareAskRequest(ctx, meta, promptText, &req); err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("prepare ask request: %w", err)
	}

	requestProtection, err := generationprotect.NewGenerationProtection(req.Messages)
	if err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("protect prepared ask request: %w", err)
	}

	if s.Deps.StreamGen == nil {
		answer, completionErr := s.completeAskRequest(ctx, meta, &req, requestProtection)
		if completionErr != nil {
			return answer, fmt.Errorf("complete ask request: %w", completionErr)
		}

		return answer, nil
	}

	answer, err := s.completeStreamingAskRequest(ctx, meta, &req, requestProtection)
	if err != nil {
		return answer, fmt.Errorf("complete streaming ask request: %w", err)
	}

	return answer, nil
}

func (s Controller) prepareAskRequest(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	req *cliproxy.CompletionRequest,
) error {
	preparedMessages, err := s.prepareAskMessagesForGenerationWithPinnedContext(
		ctx,
		meta,
		promptText,
		req,
		nil,
	)
	if err != nil {
		return fmt.Errorf("prepare ask messages for generation: %w", err)
	}

	req.Messages = preparedMessages

	return nil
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
