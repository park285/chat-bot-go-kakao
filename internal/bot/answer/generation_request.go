package answer

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (e GenerationEngine) generateAskWithProgress(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	messages []ai.Message,
) (ai.CompletionResult, error) {
	answer, err := ProgressNotifier(e).Run(ctx, meta, func() (ai.CompletionResult, error) {
		return e.generateAsk(ctx, meta, promptText, messages)
	})
	if err != nil {
		return answer, fmt.Errorf("generate ask with progress notifiers: %w", err)
	}

	return answer, nil
}

func (e GenerationEngine) generateAsk(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	messages []ai.Message,
) (ai.CompletionResult, error) {
	req := ai.CompletionRequest{
		Messages:         messages,
		CacheKey:         PromptCacheKey(meta),
		AllowWebSearch:   e.Deps.NativeWebSearchEnabled,
		RequireWebSearch: false,
		DisableRetries:   e.Deps.NativeWebSearchEnabled,
		Model:            e.Deps.ChatModel,
		ResponseFormat:   e.Deps.Runtime.StructuredResponseFormat(parse.CommandAsk),
	}

	var grounding askGrounding

	if e.Deps.WebSearchGrounder != nil {
		grounding = e.runAskGrounding(ctx, meta, promptText)
		grounding.applyTo(&req)
	}

	answer, err := e.CompleteQuestion(ctx, meta, promptText, parse.CommandAsk, &req, grounding.contextMessages, CompletionSteps{CorrectPromiseOnly: true, FillInputTokens: true})
	if err != nil {
		return answer, fmt.Errorf("complete ask request: %w", err)
	}

	grounding.overlay(&answer)

	return answer, nil
}

func (e GenerationEngine) CompleteQuestion(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	req *ai.CompletionRequest,
	pinnedContext []ai.Message,
	steps CompletionSteps,
) (ai.CompletionResult, error) {
	pinned, err := e.prepareQuestionRequest(ctx, meta, promptText, commandKind, req, pinnedContext)
	if err != nil {
		return ai.CompletionResult{}, fmt.Errorf("prepare question request: %w", err)
	}

	answer, err := e.Complete(ctx, meta, commandKind, req, steps)
	if !errors.Is(err, ai.ErrAgenticVideoUnsupported) || !hasAgenticVideo(req) || answer.Usage != (ai.TokenUsage{}) || answer.Text != "" {
		return answer, err
	}

	useStaticVideoProcessing(req)

	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "video_agentic_rejected_switched_to_static", []slog.Attr{
		slog.String("model", req.Model),
		slog.Int("videos", len(req.InputVideoProcessing)),
		slog.Float64("video_fps", req.InputVideoFPS),
	})

	req.Messages, err = e.prepareQuestionMessagesForGeneration(ctx, meta, promptText, commandKind, req, pinned)
	if err != nil {
		return ai.CompletionResult{}, fmt.Errorf("prepare static video request after agentic rejection: %w", err)
	}

	return e.Complete(ctx, meta, commandKind, req, steps)
}

func (e GenerationEngine) prepareQuestionRequest(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	req *ai.CompletionRequest,
	pinnedContext []ai.Message,
) ([]ai.Message, error) {
	if req == nil {
		return nil, errors.New("completion request is nil")
	}

	videoContext, err := e.prepareVideoInputs(req, promptText)
	if err != nil {
		return nil, err
	}

	if len(videoContext) == 0 && commandKind == parse.CommandAskImage {
		return pinnedContext, nil
	}

	if len(videoContext) > 0 {
		req.Messages = insertContextMessages(req.Messages, videoContext...)
		pinnedContext = append(pinnedContext, videoContext...)

		if selectErr := e.selectVideoProcessing(ctx, meta, commandKind, req); selectErr != nil {
			return nil, selectErr
		}
	}

	preparedMessages, err := e.prepareQuestionMessagesForGeneration(ctx, meta, promptText, commandKind, req, pinnedContext)
	if err != nil {
		return nil, fmt.Errorf("prepare ask messages for generation: %w", err)
	}

	req.Messages = preparedMessages

	return pinnedContext, nil
}

var errSessionLoad = errors.New("answer session load failed")

func (e GenerationEngine) loadPromptInputs(ctx context.Context, meta *types.MessageContext) (session.Session, error) {
	loadCtx, cancel := e.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	sessionState, loadErr := e.Deps.Sessions.Load(loadCtx, meta.ActiveSessionID)
	if loadErr != nil {
		return session.Session{}, fmt.Errorf("%w: %w", errSessionLoad, loadErr)
	}

	return sessionState, nil
}

func (e GenerationEngine) composeMessages(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	composer PromptComposer,
) ([]ai.Message, error) {
	loadStartedAt := time.Now()

	sessionState, err := e.loadPromptInputs(ctx, meta)
	if err != nil {
		return nil, err
	}

	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "prompt_inputs_loaded", []slog.Attr{
		slog.Duration("elapsed", time.Since(loadStartedAt)),
		slog.Int("session_turns", len(sessionState.Turns)),
	})

	composeStartedAt := time.Now()

	messages, err := composer.Compose(sessionState, promptText)
	if err != nil {
		return nil, fmt.Errorf("compose answer messages: %w", err)
	}

	e.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "prompt_composed", []slog.Attr{
		slog.Duration("elapsed", time.Since(composeStartedAt)),
		slog.Int("message_count", len(messages)),
	})

	return messages, nil
}

func (e GenerationEngine) handleComposeError(ctx context.Context, meta *types.MessageContext, composer PromptComposer, err error) {
	if errors.Is(err, errSessionLoad) {
		e.Deps.Runtime.HandleQuestionReplyError(ctx, meta, err)

		return
	}

	if cause := composer.ValidationCause(err); cause != nil {
		e.Deps.Runtime.HandleGuardFailure(ctx, meta, cause)

		return
	}

	e.Deps.Metrics.ObserveBotTemplateFailure()

	e.Deps.Logger.Error("prompt_build_failed", slog.Any("error", err))

	e.Deps.Runtime.SendReplyWithPolicy(ctx, meta, e.Deps.Messages.Get("bot.errors.template_failed"), types.ReplyPolicy{FailureLog: "send_template_failure_message_failed"})
}
