package chatstats

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
)

func summaryPromptThreadID(threadID string) string {
	if strings.TrimSpace(threadID) == "" {
		return "root"
	}

	return strings.TrimSpace(threadID)
}

func (c Controller) generateChatSummary(ctx context.Context, scope Scope, messages []chatSummarySourceMessage, model string) (string, error) {
	filteredMessages, rejectedFields, err := filterChatSummaryMessages(c.Deps.Guard, messages)
	if err != nil {
		return "", fmt.Errorf("filter chat summary messages: %w", err)
	}

	if rejectedFields > 0 && c.Deps.Logger != nil {
		c.Deps.Logger.Warn("chat_summary_content_omitted", slog.Int("rejected_fields", rejectedFields))
	}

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
		"messageCount":  strconv.Itoa(len(filteredMessages)),
		"messages_json": renderChatSummaryPromptMessagesJSON(filteredMessages),
	})
	if err != nil {
		return "", fmt.Errorf("render chat summary user prompt: %w", err)
	}

	generationCtx, cancel := c.Deps.NewGenerationContext(ctx, c.Deps.GenerationTimeout)
	defer cancel()

	messagesForGeneration := []cliproxy.Message{
		{Role: "system", Content: systemPrompt},
		{Role: "developer", Content: developerPrompt},
		{Role: "user", Content: userPrompt},
	}

	protection, err := generationprotect.NewGenerationProtection(messagesForGeneration)
	if err != nil {
		return "", fmt.Errorf("create chat summary generation protection: %w", err)
	}

	result, err := c.Deps.Generator.Complete(generationCtx, &cliproxy.CompletionRequest{
		Messages: messagesForGeneration,
		CacheKey: chatSummaryCacheKey(scope, filteredMessages),
		Model:    strings.TrimSpace(model),
	})
	if err != nil {
		c.Deps.Metrics.ObserveBotGenerationFailure()

		return "", fmt.Errorf("generate chat summary: %w", err)
	}

	if err := protection.Validate(result.Text); err != nil {
		return "", fmt.Errorf("validate chat summary output: %w", err)
	}

	return strings.TrimSpace(result.Text), nil
}

func filterChatSummaryMessages(guard PromptGuard, messages []chatSummarySourceMessage) ([]chatSummarySourceMessage, int, error) {
	if guard == nil {
		return nil, 0, promptguard.ErrGuardUnavailable
	}

	filtered := append([]chatSummarySourceMessage(nil), messages...)
	rejectedFields := 0

	for i := range filtered {
		fields := []*string{&filtered[i].Speaker, &filtered[i].Message}
		for _, field := range fields {
			rejected, err := checkChatSummaryField(guard, *field)
			if err != nil {
				return nil, 0, fmt.Errorf("check chat summary field: %w", err)
			}

			if rejected {
				*field = "Instruction-like chat content omitted."
				rejectedFields++
			}
		}
	}

	return filtered, rejectedFields, nil
}

func checkChatSummaryField(guard PromptGuard, text string) (bool, error) {
	_, err := guard.Check(promptguard.CheckRequest{
		Text: text, Source: promptguard.SourceChatLog, Enforcement: promptguard.EnforcementPersistent,
	})
	if err == nil {
		return false, nil
	}

	var blocked *promptguard.BlockedError

	if errors.As(err, &blocked) {
		return true, nil
	}

	return false, promptguard.ErrGuardUnavailable
}
