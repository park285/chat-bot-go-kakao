package validation

import (
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// Outputs는 strict schema로 해석한 답변의 표시·저장 텍스트를 검증하고 PostgreSQL text에 저장할 수 없는 NUL을
// 거부한다. 질문 답변은 structured output 한 경로만 쓰므로 모든 필드를 decoded structured 기준으로 검사한다.
// 첨부 파일의 바이너리 내용에는 문자열 저장 제약을 적용하지 않는다.
func Outputs(
	protection bottypes.GenerationProtection,
	output contracts.AnswerOutput,
) error {
	if strings.ContainsRune(output.ReplyText, 0) || strings.ContainsRune(output.StorageText, 0) {
		return errors.New("reply or storage text contains NUL")
	}

	if err := text(protection, output.ReplyText); err != nil {
		return fmt.Errorf("validate reply text: %w", err)
	}

	if storage := strings.TrimSpace(output.StorageText); storage != "" && storage != output.ReplyText {
		if err := text(protection, storage); err != nil {
			return fmt.Errorf("validate storage text: %w", err)
		}
	}

	if output.Artifact != nil {
		if err := text(protection, string(output.Artifact.Content)); err != nil {
			return fmt.Errorf("validate artifact content: %w", err)
		}
	}

	return nil
}

func text(protection bottypes.GenerationProtection, value string) error {
	if err := protection.ValidateDecodedStructuredText(value); err != nil {
		return fmt.Errorf("validate decoded structured answer text: %w", err)
	}

	return nil
}
