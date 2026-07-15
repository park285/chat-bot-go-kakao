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
	if p.guard == nil || p.protectedTextCount == 0 {
		return ErrGenerationProtectionUnavailable
	}

	if err := p.guard.Validate(text); err != nil {
		return fmt.Errorf("validate generated text with request protection: %w", err)
	}

	return nil
}

func (p GenerationProtection) ProtectedTextCount() int {
	return p.protectedTextCount
}
