package generation

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (e Engine) GenerateAsk(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	messages []cliproxy.Message,
) (cliproxy.CompletionResult, error) {
	req := cliproxy.CompletionRequest{
		Messages:         messages,
		CacheKey:         e.Deps.Runtime.PromptCacheKey(meta),
		AllowWebSearch:   e.Deps.NativeWebSearchEnabled,
		RequireWebSearch: false,
		DisableRetries:   e.Deps.NativeWebSearchEnabled,
		Model:            e.Deps.ChatModel,
	}

	if e.Deps.Runtime.ShouldUseStructuredOutputs(parse.CommandAsk) {
		req.ResponseFormat = e.Deps.Runtime.StructuredResponseFormat(parse.CommandAsk)
	}

	if err := e.prepareAskRequest(ctx, meta, promptText, &req); err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("prepare ask request: %w", err)
	}

	grounding := e.groundAskRequest(ctx, meta, promptText, &req)

	requestProtection, err := generationprotect.NewGenerationProtection(req.Messages)
	if err != nil {
		return cliproxy.CompletionResult{}, fmt.Errorf("protect prepared ask request: %w", err)
	}

	if e.Deps.StreamGen == nil {
		answer, completionErr := e.Complete(ctx, meta, &req, requestProtection)
		if completionErr != nil {
			return answer, fmt.Errorf("complete ask request: %w", completionErr)
		}

		grounding.overlay(&answer)

		return answer, nil
	}

	answer, err := e.CompleteStream(ctx, meta, &req, requestProtection)
	if err != nil {
		return answer, fmt.Errorf("complete streaming ask request: %w", err)
	}

	grounding.overlay(&answer)

	return answer, nil
}

func (e Engine) prepareAskRequest(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	req *cliproxy.CompletionRequest,
) error {
	preparedMessages, err := e.prepareAskMessagesForGenerationWithPinnedContext(ctx, meta, promptText, req, nil)
	if err != nil {
		return fmt.Errorf("prepare ask messages for generation: %w", err)
	}

	req.Messages = preparedMessages

	return nil
}

func (e Engine) loadPromptInputs(ctx context.Context, meta *types.MessageContext) session.Session {
	loadCtx, cancel := e.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	keys := meta.SessionKeyArgs()
	sessionState, loadErr := e.Deps.Sessions.Load(loadCtx, keys.RoomID, keys.ThreadID, keys.UserID)

	if loadErr != nil && e.Deps.Logger != nil {
		e.Deps.Logger.Warn("session_load_failed", slog.Any("error", loadErr))
	}

	return sessionState
}

func (e Engine) ComposeMessages(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	composer contracts.PromptComposer,
) ([]cliproxy.Message, error) {
	loadStartedAt := time.Now()
	sessionState := e.loadPromptInputs(ctx, meta)
	e.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "prompt_inputs_loaded", []slog.Attr{
		slog.Duration("elapsed", time.Since(loadStartedAt)),
		slog.Int("session_turns", len(sessionState.Turns)),
	})

	composeStartedAt := time.Now()

	messages, err := composer.Compose(sessionState, promptText)
	if err != nil {
		return nil, fmt.Errorf("compose answer messages: %w", err)
	}

	e.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "prompt_composed", []slog.Attr{
		slog.Duration("elapsed", time.Since(composeStartedAt)),
		slog.Int("message_count", len(messages)),
	})

	return messages, nil
}

func (e Engine) HandleComposeError(ctx context.Context, meta *types.MessageContext, composer contracts.PromptComposer, err error) {
	if cause := composer.ValidationCause(err); cause != nil {
		e.Deps.Runtime.HandleGuardFailure(ctx, meta, cause)

		return
	}

	e.Deps.Metrics.ObserveBotTemplateFailure()

	if e.Deps.Logger != nil {
		e.Deps.Logger.Error("prompt_build_failed", slog.Any("error", err))
	}

	e.Deps.Runtime.SendReplyWithPolicy(ctx, meta, e.Deps.Messages.Get("bot.errors.template_failed"), "send_template_failure_message_failed")
}
