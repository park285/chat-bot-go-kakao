package bot

import (
	"fmt"

	outputguard "github.com/park285/shared-go/pkg/outputguard"
)

var generatedOutputGuard = outputguard.NewGuard()

func validateGeneratedAnswer(answer string) error {
	if err := generatedOutputGuard.Validate(outputguard.CheckRequest{Text: answer}); err != nil {
		return fmt.Errorf("validate generated answer: %w", err)
	}

	return nil
}
