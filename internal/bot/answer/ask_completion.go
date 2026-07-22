package answer

import (
	"context"
	"fmt"

	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func (s Controller) HandleAsk(ctx context.Context, meta *messageContext, promptText string) {
	timeout := s.Deps.GenerationTimeout
	if s.Deps.StreamGen != nil {
		timeout = s.Deps.StreamGenerationTimeout
	}

	s.RunAnswerPipeline(ctx, meta, promptText, parse.CommandAsk, timeout,
		func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return s.generateAskAnswer(ctx, meta, promptText, messages)
		})
}

func validateLateAskOutput(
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

func (s Controller) completeAskRequest(
	ctx context.Context,
	meta *messageContext,
	req *cliproxy.CompletionRequest,
	protection generationprotect.GenerationProtection,
) (cliproxy.CompletionResult, error) {
	answer, err := s.Deps.Generator.Complete(ctx, req)
	if err != nil {
		return answer, fmt.Errorf("complete answer: %w", err)
	}

	if validationErr := validateLateAskOutput(protection, answer.Text, req.ResponseFormat); validationErr != nil {
		return answer, fmt.Errorf("validate raw answer: %w", validationErr)
	}

	corrected, err := s.correctPromiseOnlyAnswer(ctx, req, answer)
	if err != nil {
		return answer, fmt.Errorf("ensure complete answer: %w", err)
	}

	answer = corrected

	s.fillMissingInputTokens(ctx, meta, parse.CommandAsk, req, &answer)

	return answer, nil
}

func (s Controller) completeStreamingAskRequest(
	ctx context.Context,
	meta *messageContext,
	req *cliproxy.CompletionRequest,
	protection generationprotect.GenerationProtection,
) (cliproxy.CompletionResult, error) {
	answer, err := s.runWithProgressNotifiers(ctx, meta, func() (cliproxy.CompletionResult, error) {
		streamed, streamErr := s.Deps.StreamGen.CompleteStream(ctx, req, nil)
		if streamErr != nil {
			return streamed, fmt.Errorf("complete stream answer: %w", streamErr)
		}

		return streamed, nil
	})
	if err != nil {
		return answer, fmt.Errorf("streaming generation: %w", err)
	}

	if validationErr := validateLateAskOutput(protection, answer.Text, req.ResponseFormat); validationErr != nil {
		return answer, fmt.Errorf("validate raw streamed answer: %w", validationErr)
	}

	corrected, err := s.correctPromiseOnlyAnswer(ctx, req, answer)
	if err != nil {
		return answer, fmt.Errorf("ensure complete streamed answer: %w", err)
	}

	answer = corrected

	s.fillMissingInputTokens(ctx, meta, parse.CommandAsk, req, &answer)

	return answer, nil
}
