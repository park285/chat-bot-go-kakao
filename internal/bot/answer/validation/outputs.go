package validation

import (
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
)

func Outputs(
	protection generationprotect.GenerationProtection,
	output contracts.AnswerOutput,
	decodedStructured bool,
) error {
	if err := text(protection, output.ReplyText, decodedStructured); err != nil {
		return fmt.Errorf("validate reply text: %w", err)
	}

	if storage := strings.TrimSpace(output.StorageText); storage != "" && storage != output.ReplyText {
		if err := text(protection, storage, decodedStructured); err != nil {
			return fmt.Errorf("validate storage text: %w", err)
		}
	}

	if output.Artifact != nil {
		if err := text(protection, string(output.Artifact.Content), true); err != nil {
			return fmt.Errorf("validate artifact content: %w", err)
		}
	}

	return nil
}

func text(protection generationprotect.GenerationProtection, value string, decodedStructured bool) error {
	if decodedStructured {
		if err := protection.ValidateDecodedStructuredText(value); err != nil {
			return fmt.Errorf("validate decoded structured answer text: %w", err)
		}

		return nil
	}

	if err := protection.Validate(value); err != nil {
		return fmt.Errorf("validate answer text: %w", err)
	}

	return nil
}
