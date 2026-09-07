package validation

import (
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
)

// Outputs는 답변의 표시·저장 텍스트를 검증하고 PostgreSQL text에 저장할 수 없는 NUL을 거부한다.
// 첨부 파일의 바이너리 내용에는 문자열 저장 제약을 적용하지 않는다.
func Outputs(
	protection generationprotect.GenerationProtection,
	output contracts.AnswerOutput,
	decodedStructured bool,
) error {
	if strings.ContainsRune(output.ReplyText, 0) || strings.ContainsRune(output.StorageText, 0) {
		return errors.New("reply or storage text contains NUL")
	}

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
