package guard

import (
	"fmt"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
)

func CheckPrompt(guard contracts.PromptGuard, promptText string) error {
	if guard == nil {
		return promptguard.ErrGuardUnavailable
	}

	if _, err := guard.Check(promptguard.CheckRequest{
		Text: promptText, Source: promptguard.SourceUserPrompt, Enforcement: promptguard.EnforcementInteractive,
	}); err != nil {
		return fmt.Errorf("check answer prompt: %w", err)
	}

	return nil
}
