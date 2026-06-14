package bot

import (
	"fmt"

	outputguard "github.com/park285/shared-go/pkg/outputguard"
)

var errRestrictedGeneratedAnswer = outputguard.ErrRestrictedGeneratedText

func validateGeneratedAnswer(answer string) error {
	if err := outputguard.ValidateGeneratedText(answer); err != nil {
		return fmt.Errorf("validate generated answer: %w", err)
	}

	return nil
}
