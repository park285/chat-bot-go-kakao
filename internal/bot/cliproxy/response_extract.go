package cliproxy

import (
	"strings"

	"github.com/openai/openai-go/v3/responses"
)

func completionResultFromResponse(response *responses.Response, requestedModel string) CompletionResult {
	if response == nil {
		return CompletionResult{Model: strings.TrimSpace(requestedModel)}
	}

	model := strings.TrimSpace(response.Model)
	if model == "" {
		model = strings.TrimSpace(requestedModel)
	}

	return CompletionResult{
		Text:  extractCompletionText(response),
		Usage: tokenUsageFromResponse(&response.Usage),
		Model: model,
	}
}

func extractCompletionText(response *responses.Response) string {
	if response == nil {
		return ""
	}

	if text := extractPreferredMessageText(response.Output); text != "" {
		return text
	}

	text := strings.TrimSpace(response.OutputText())
	if looksLikeToolCallEnvelope(text) {
		return ""
	}

	return text
}

func extractPreferredMessageText(items []responses.ResponseOutputItemUnion) string {
	var fallback string

	for i := range items {
		item := items[i]
		if item.Type != "message" || item.Status != "completed" {
			continue
		}

		text := extractMessageText(item.Content)
		if text == "" || looksLikeToolCallEnvelope(text) {
			continue
		}

		if item.Phase == responses.ResponseOutputMessagePhaseFinalAnswer {
			return text
		}

		fallback = text
	}

	return fallback
}

func extractMessageText(content []responses.ResponseOutputMessageContentUnion) string {
	var builder strings.Builder

	for i := range content {
		if content[i].Type != "output_text" {
			continue
		}

		builder.WriteString(content[i].Text)
	}

	return strings.TrimSpace(builder.String())
}

func looksLikeToolCallEnvelope(text string) bool {
	trimmed := strings.TrimSpace(text)
	if trimmed == "" {
		return false
	}

	return strings.HasPrefix(trimmed, `{"tool_calls":`) ||
		strings.HasPrefix(trimmed, `{"function_call":`) ||
		strings.HasPrefix(trimmed, `{"tool_call":`)
}

func tokenUsageFromResponse(usage *responses.ResponseUsage) TokenUsage {
	if usage == nil {
		return TokenUsage{}
	}

	return TokenUsage{
		InputTokens:     int(usage.InputTokens),
		OutputTokens:    int(usage.OutputTokens),
		TotalTokens:     int(usage.TotalTokens),
		CachedInput:     int(usage.InputTokensDetails.CachedTokens),
		ReasoningOutput: int(usage.OutputTokensDetails.ReasoningTokens),
	}
}
