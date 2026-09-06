package generation

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/progress"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// GenerateAsk는 !질문 답변을 생성하며, streaming 경로에서는 prompt 준비와 web search grounding까지
// 진행 알림 타이머 안에 넣어 사용자가 첫 반응을 받기까지 grounding 소요 시간만큼 더 기다리지 않게 한다.
func (e Engine) GenerateAsk(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	messages []cliproxy.Message,
) (cliproxy.CompletionResult, error) {
	if e.Deps.StreamGen == nil {
		return e.generateAsk(ctx, meta, promptText, messages)
	}

	answer, err := (progress.Notifier{Deps: e.Deps}).Run(ctx, meta, func() (cliproxy.CompletionResult, error) {
		return e.generateAsk(ctx, meta, promptText, messages)
	})
	if err != nil {
		return answer, fmt.Errorf("generate ask with progress notifiers: %w", err)
	}

	return answer, nil
}

func (e Engine) generateAsk(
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

	// grounding은 promptText만 입력으로 쓰므로 prompt 준비·compaction과 겹쳐 돌려 왕복을 숨긴다.
	groundingCtx, cancelGrounding := context.WithCancel(ctx)
	defer cancelGrounding()

	awaitGrounding := e.startAskGrounding(groundingCtx, meta, promptText)

	if err := e.prepareAskRequest(ctx, meta, promptText, &req); err != nil {
		cancelGrounding()
		awaitGrounding()

		return cliproxy.CompletionResult{}, fmt.Errorf("prepare ask request: %w", err)
	}

	grounding := awaitGrounding()
	grounding.applyTo(&req)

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

var errSessionLoad = errors.New("answer session load failed")

func (e Engine) loadPromptInputs(ctx context.Context, meta *types.MessageContext) (session.Session, error) {
	loadCtx, cancel := e.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	keys := meta.SessionKeyArgs()

	sessionState, loadErr := e.Deps.Sessions.Load(loadCtx, keys.RoomID, keys.ThreadID, keys.UserID)
	if loadErr != nil {
		return session.Session{}, fmt.Errorf("%w: %w", errSessionLoad, loadErr)
	}

	return sessionState, nil
}

func (e Engine) ComposeMessages(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	composer contracts.PromptComposer,
) ([]cliproxy.Message, error) {
	loadStartedAt := time.Now()

	sessionState, err := e.loadPromptInputs(ctx, meta)
	if err != nil {
		return nil, err
	}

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
	if errors.Is(err, errSessionLoad) {
		e.Deps.Runtime.HandleQuestionReplyError(ctx, meta, err)

		return
	}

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
