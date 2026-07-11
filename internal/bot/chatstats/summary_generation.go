package chatstats

import (
	"context"
	"fmt"
	"strconv"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func summaryPromptThreadID(threadID string) string {
	if strings.TrimSpace(threadID) == "" {
		return "root"
	}

	return strings.TrimSpace(threadID)
}

func (c Controller) generateChatSummary(ctx context.Context, scope Scope, messages []chatSummarySourceMessage, model string) (string, error) {
	systemPrompt, err := c.Deps.Prompts.Static("chat_summary.system")
	if err != nil {
		return "", fmt.Errorf("load chat summary system prompt: %w", err)
	}

	developerPrompt, err := c.Deps.Prompts.Static("chat_summary.developer")
	if err != nil {
		return "", fmt.Errorf("load chat summary developer prompt: %w", err)
	}

	userPrompt, err := c.Deps.Prompts.Render("chat_summary.user", map[string]string{
		"roomId":        scope.RoomID,
		"threadId":      summaryPromptThreadID(scope.ThreadID),
		"messageCount":  strconv.Itoa(len(messages)),
		"messages_json": renderChatSummaryPromptMessagesJSON(messages),
	})
	if err != nil {
		return "", fmt.Errorf("render chat summary user prompt: %w", err)
	}

	generationCtx, cancel := c.Deps.NewGenerationContext(ctx, c.Deps.GenerationTimeout)
	defer cancel()

	result, err := c.Deps.Generator.Complete(generationCtx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: systemPrompt},
			{Role: "developer", Content: developerPrompt},
			{Role: "user", Content: userPrompt},
		},
		CacheKey: chatSummaryCacheKey(scope, messages),
		Model:    strings.TrimSpace(model),
	})
	if err != nil {
		c.Deps.Metrics.ObserveBotGenerationFailure()

		return "", fmt.Errorf("generate chat summary: %w", err)
	}

	return strings.TrimSpace(result.Text), nil
}
