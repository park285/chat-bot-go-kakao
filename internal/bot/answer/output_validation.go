package answer

import (
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func validateOutputs(
	protection prompt.GenerationProtection,
	output AnswerOutput,
) error {
	if strings.ContainsRune(output.ReplyText, 0) || strings.ContainsRune(output.StorageText, 0) {
		return errors.New("reply or storage text contains NUL")
	}

	if err := validateStructuredText(protection, output.ReplyText); err != nil {
		return fmt.Errorf("validate reply text: %w", err)
	}

	if storage := strings.TrimSpace(output.StorageText); storage != "" && storage != output.ReplyText {
		if err := validateStructuredText(protection, storage); err != nil {
			return fmt.Errorf("validate storage text: %w", err)
		}
	}

	if output.Artifact != nil {
		if err := validateStructuredText(protection, string(output.Artifact.Content)); err != nil {
			return fmt.Errorf("validate artifact content: %w", err)
		}
	}

	return nil
}

func validateStructuredText(protection prompt.GenerationProtection, value string) error {
	if err := protection.ValidateDecodedStructuredText(value); err != nil {
		return fmt.Errorf("validate decoded structured answer text: %w", err)
	}

	return nil
}
