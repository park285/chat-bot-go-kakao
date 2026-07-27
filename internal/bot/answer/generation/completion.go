package generation

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/progress"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func ValidateLateOutput(
	protection generationprotect.GenerationProtection,
	text string,
	responseFormat *cliproxy.ResponseFormat,
) error {
	if responseFormat != nil && responseFormat.Strict {
		return nil
	}

	if err := protection.Validate(text); err != nil {
		return fmt.Errorf("validate late ask output: %w", err)
	}

	return nil
}

func (e Engine) Complete(
	ctx context.Context,
	meta *types.MessageContext,
	req *cliproxy.CompletionRequest,
	protection generationprotect.GenerationProtection,
) (cliproxy.CompletionResult, error) {
	answer, err := e.Deps.Generator.Complete(ctx, req)
	if err != nil {
		return answer, fmt.Errorf("complete answer: %w", err)
	}

	if validationErr := ValidateLateOutput(protection, answer.Text, req.ResponseFormat); validationErr != nil {
		return answer, fmt.Errorf("validate raw answer: %w", validationErr)
	}

	corrected, err := e.CorrectPromiseOnly(ctx, req, answer)
	if err != nil {
		return answer, fmt.Errorf("ensure complete answer: %w", err)
	}

	answer = corrected

	e.fillMissingInputTokens(ctx, meta, parse.CommandAsk, req, &answer)

	return answer, nil
}

func (e Engine) CompleteStream(
	ctx context.Context,
	meta *types.MessageContext,
	req *cliproxy.CompletionRequest,
	protection generationprotect.GenerationProtection,
) (cliproxy.CompletionResult, error) {
	answer, err := (progress.Notifier{Deps: e.Deps}).Run(ctx, meta, func() (cliproxy.CompletionResult, error) {
		streamed, streamErr := e.Deps.StreamGen.CompleteStream(ctx, req, nil)
		if streamErr != nil {
			return streamed, fmt.Errorf("complete stream answer: %w", streamErr)
		}

		return streamed, nil
	})
	if err != nil {
		return answer, fmt.Errorf("streaming generation: %w", err)
	}

	if validationErr := ValidateLateOutput(protection, answer.Text, req.ResponseFormat); validationErr != nil {
		return answer, fmt.Errorf("validate raw streamed answer: %w", validationErr)
	}

	corrected, err := e.CorrectPromiseOnly(ctx, req, answer)
	if err != nil {
		return answer, fmt.Errorf("ensure complete streamed answer: %w", err)
	}

	answer = corrected

	e.fillMissingInputTokens(ctx, meta, parse.CommandAsk, req, &answer)

	return answer, nil
}
