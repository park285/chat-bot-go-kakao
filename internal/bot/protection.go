package bot

import outputguard "github.com/park285/shared-go/pkg/outputguard"

var errRestrictedGeneratedAnswer = outputguard.ErrRestrictedGeneratedText

func validateGeneratedAnswer(answer string) error {
	return outputguard.ValidateGeneratedText(answer)
}
