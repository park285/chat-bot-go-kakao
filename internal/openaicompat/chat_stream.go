package openaicompat

import (
	"errors"
	"fmt"
	"strings"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/packages/respjson"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

type chatStreamState struct {
	accumulator    openai.ChatCompletionAccumulator
	usage          openai.CompletionUsage
	choiceFinished bool
}

func (s *chatStreamState) addChunk(chunk openai.ChatCompletionChunk) error {
	if len(chunk.Choices) > 1 || (len(chunk.Choices) == 1 && chunk.Choices[0].Index != 0) {
		return fmt.Errorf("chat completion chunk requires at most one choice at index zero: %w", ai.ErrMalformedProviderEnvelope)
	}

	if s.choiceFinished && len(chunk.Choices) > 0 {
		return fmt.Errorf("chat completion choice after finish: %w", ai.ErrMalformedProviderEnvelope)
	}

	// 공급자의 usage는 요청 전체 snapshot이며 SDK의 chunk별 합산 대상이 아니다.
	usage := chunk.Usage

	chunk.Usage = openai.CompletionUsage{}

	if !s.accumulator.AddChunk(chunk) {
		return errors.New("accumulate chat completion chunk")
	}

	if err := s.mergeUsage(usage); err != nil {
		return err
	}

	if len(chunk.Choices) == 1 {
		s.choiceFinished = chunk.Choices[0].FinishReason != ""
	}

	return nil
}

func (s *chatStreamState) result(requestedModel string) ai.CompletionResult {
	model := strings.TrimSpace(s.accumulator.Model)
	if model == "" {
		model = strings.TrimSpace(requestedModel)
	}

	return ai.CompletionResult{
		Text:          extractChatCompletionText(s.accumulator.Choices),
		Usage:         tokenUsageFromChatCompletion(&s.usage),
		UsageReported: s.usage.JSON.PromptTokens.Valid() && s.usage.JSON.CompletionTokens.Valid(),
		Model:         model,
	}
}

func (s *chatStreamState) mergeUsage(incoming openai.CompletionUsage) error {
	next := s.usage

	for _, counter := range []struct {
		value    *int64
		field    *respjson.Field
		incoming int64
		present  respjson.Field
	}{
		{&next.PromptTokens, &next.JSON.PromptTokens, incoming.PromptTokens, incoming.JSON.PromptTokens},
		{&next.CompletionTokens, &next.JSON.CompletionTokens, incoming.CompletionTokens, incoming.JSON.CompletionTokens},
		{&next.TotalTokens, &next.JSON.TotalTokens, incoming.TotalTokens, incoming.JSON.TotalTokens},
		{&next.PromptTokensDetails.CachedTokens, &next.PromptTokensDetails.JSON.CachedTokens, incoming.PromptTokensDetails.CachedTokens, incoming.PromptTokensDetails.JSON.CachedTokens},
		{&next.CompletionTokensDetails.ReasoningTokens, &next.CompletionTokensDetails.JSON.ReasoningTokens, incoming.CompletionTokensDetails.ReasoningTokens, incoming.CompletionTokensDetails.JSON.ReasoningTokens},
	} {
		if !counter.present.Valid() {
			continue
		}

		if counter.field.Valid() && *counter.value != counter.incoming {
			return fmt.Errorf("conflicting chat completion usage snapshots: %w", ai.ErrMalformedProviderEnvelope)
		}

		*counter.value = counter.incoming
		*counter.field = counter.present
	}

	s.usage = next

	return nil
}
