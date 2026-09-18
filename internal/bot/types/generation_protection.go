package types

import (
	"errors"
	"fmt"
	"strings"

	outputguard "github.com/park285/shared-go/v2/pkg/outputguard"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

// ErrGenerationProtectionUnavailable은 검증할 지시문이 없거나 보호 규칙을 구성하지 못한 상태다.
var ErrGenerationProtectionUnavailable = errors.New("generation protection unavailable")

// GenerationProtection은 한 생성 요청의 지시문에 결합된 출력 보호 상태다.
type GenerationProtection struct {
	guard              *outputguard.BoundGuard
	protectedTextCount int
}

// NewGenerationProtection은 system/developer 메시지만 보호 대상으로 삼으며 원본 메시지를 변경하지 않는다.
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

	protection, err := NewGenerationProtectionFromInstructions(protected...)
	if err != nil {
		return GenerationProtection{}, fmt.Errorf("create generation protection from instruction messages: %w", err)
	}

	return protection, nil
}

// NewGenerationProtectionFromInstructions는 비어 있지 않은 지시문으로 보호 규칙을 결합한다.
// 대상이나 규칙을 만들 수 없으면 검사를 생략하지 않고 unavailable 오류를 반환한다.
func NewGenerationProtectionFromInstructions(protectedTexts ...string) (GenerationProtection, error) {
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

// Validate는 생성 결과의 제한된 지시문 노출을 검사하고 미구성 상태도 거부한다.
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

// ProtectedTextCount는 실제 보호에 결합한 비어 있지 않은 지시문 개수다.
func (p GenerationProtection) ProtectedTextCount() int {
	return p.protectedTextCount
}
