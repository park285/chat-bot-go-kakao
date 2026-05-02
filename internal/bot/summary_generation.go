package bot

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

func (s summaryController) generateChatSummary(ctx context.Context, scope chatSummaryScope, messages []chatSummarySourceMessage, model string) (string, error) {
	systemPrompt, err := s.prompts.Static("chat_summary.system")
	if err != nil {
		return "", fmt.Errorf("load chat summary system prompt: %w", err)
	}

	userPrompt, err := s.prompts.Render("chat_summary.user", map[string]string{
		"roomId":       scope.RoomID,
		"threadId":     summaryPromptThreadID(scope.ThreadID),
		"messageCount": strconv.Itoa(len(messages)),
		"messages":     renderChatSummaryPromptMessages(messages),
	})
	if err != nil {
		return "", fmt.Errorf("render chat summary user prompt: %w", err)
	}

	generationCtx, cancel := s.newGenerationContext(ctx, s.generationTimeout)
	defer cancel()

	result, err := s.generator.Complete(generationCtx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: systemPrompt},
			{Role: "user", Content: userPrompt},
		},
		CacheKey: chatSummaryCacheKey(scope, messages),
		Model:    strings.TrimSpace(model),
	})
	if err != nil {
		s.metrics.ObserveBotGenerationFailure()
		return "", fmt.Errorf("generate chat summary: %w", err)
	}

	return strings.TrimSpace(result.Text), nil
}
