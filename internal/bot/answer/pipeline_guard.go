package answer

import (
	"fmt"

	promptguard "github.com/park285/shared-go/pkg/promptguard"
)

func checkAnswerPrompt(guard PromptGuard, promptText string) error {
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
