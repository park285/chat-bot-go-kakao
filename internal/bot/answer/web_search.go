package answer

import (
	"context"
	"log/slog"
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
)

func withWebResearchContext(
	ctx context.Context,
	researcher WebSearchResearcher,
	logger *slog.Logger,
	query string,
	messages []cliproxy.Message,
) []cliproxy.Message {
	research, ok := resolveWebResearchContext(ctx, researcher, logger, query)
	if !ok {
		return messages
	}

	return insertBeforeFinalUser(messages, research)
}

func resolveWebResearchContext(
	ctx context.Context,
	researcher WebSearchResearcher,
	logger *slog.Logger,
	query string,
) (cliproxy.Message, bool) {
	if researcher == nil {
		return cliproxy.Message{}, false
	}

	research, err := researcher.Research(ctx, query)
	if err != nil {
		if logger != nil {
			logger.Warn("web_search_error")
		}

		research = websearch.FailureSynthesisMessage()
	}

	if strings.TrimSpace(research.Content) == "" {
		research = websearch.FailureSynthesisMessage()
	}

	return research, true
}

func insertBeforeFinalUser(messages []cliproxy.Message, contextMessage cliproxy.Message) []cliproxy.Message {
	insertAt := len(messages)
	for i, v := range slices.Backward(messages) {
		if v.Role == cliproxy.MessageRoleUser {
			insertAt = i
			break
		}
	}

	out := make([]cliproxy.Message, 0, len(messages)+1)

	out = append(out, messages[:insertAt]...)
	out = append(out, contextMessage)
	out = append(out, messages[insertAt:]...)

	return out
}
