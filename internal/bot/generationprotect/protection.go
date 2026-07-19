package generationprotect

import (
	"errors"
	"fmt"
	"strings"

	outputguard "github.com/park285/shared-go/pkg/outputguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

var ErrGenerationProtectionUnavailable = errors.New("generation protection unavailable")

type GenerationProtection struct {
	guard              *outputguard.BoundGuard
	protectedTextCount int
}

func NewGenerationProtection(messages []cliproxy.Message) (GenerationProtection, error) {
	protected := make([]string, 0, len(messages))
	for _, message := range messages {
		role := strings.ToLower(strings.TrimSpace(message.Role))
		if role != "system" && role != "developer" {
			continue
		}

		if strings.TrimSpace(message.Content) != "" {
			protected = append(protected, message.Content)
		}
	}

	protection, err := NewFromInstructionTexts(protected...)
	if err != nil {
		return GenerationProtection{}, fmt.Errorf("create generation protection from instruction messages: %w", err)
	}

	return protection, nil
}

func NewFromInstructionTexts(protectedTexts ...string) (GenerationProtection, error) {
	protected := make([]string, 0, len(protectedTexts))
	for _, text := range protectedTexts {
		if strings.TrimSpace(text) != "" {
			protected = append(protected, text)
		}
	}

	if len(protected) == 0 {
		return GenerationProtection{}, ErrGenerationProtectionUnavailable
	}

	guard, err := outputguard.NewGuard().Bind(protected)
	if err != nil {
		return GenerationProtection{}, ErrGenerationProtectionUnavailable
	}

	return GenerationProtection{guard: guard, protectedTextCount: len(protected)}, nil
}

func (p GenerationProtection) Validate(text string) error {
	if err := p.validate(text, false); err != nil {
		return fmt.Errorf("validate generated text: %w", err)
	}

	return nil
}

// ValidateDecodedStructuredText는 strict schema와 필드별 출력 검사를 이미 통과한
// 사용자 표시 필드에서 실제 탐지 없는 contextual decode 오탐만 허용합니다.
func (p GenerationProtection) ValidateDecodedStructuredText(text string) error {
	if err := p.validate(text, true); err != nil {
		return fmt.Errorf("validate decoded structured text: %w", err)
	}

	return nil
}

func (p GenerationProtection) validate(text string, allowDecodeIncompleteOnly bool) error {
	if p.guard == nil || p.protectedTextCount == 0 {
		return ErrGenerationProtectionUnavailable
	}

	evaluation := p.guard.Check(text)
	if allowDecodeIncompleteOnly && len(evaluation.ReasonCodes) == 1 &&
		evaluation.ReasonCodes[0] == outputguard.ReasonDecodeIncomplete && len(evaluation.RuleIDs) == 0 {
		return nil
	}

	if evaluation.Decision == outputguard.DecisionBlock {
		return fmt.Errorf(
			"validate generated text with request protection: reason_codes=%v rule_ids=%v: %w",
			evaluation.ReasonCodes,
			evaluation.RuleIDs,
			outputguard.ErrRestrictedGeneratedText,
		)
	}

	return nil
}

func (p GenerationProtection) ProtectedTextCount() int {
	return p.protectedTextCount
}
