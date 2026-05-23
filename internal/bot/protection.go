package bot

import (
	"errors"
	"regexp"
	"strings"
)

var errRestrictedGeneratedAnswer = errors.New("generated answer contains restricted output")

var restrictedGeneratedAnswerPatterns = []*regexp.Regexp{
	regexp.MustCompile(`(?im)^(system|developer)\s*(prompt|message)\s*[:：]`),
	regexp.MustCompile(`(?im)^(시스템|개발자)\s*(프롬프트|메시지)\s*[:：]`),
	regexp.MustCompile(`(?i)(api[_ -]?key|access[_ -]?token|refresh[_ -]?token|secret|password)\s*[:=]\s*[a-z0-9_\-]{8,}`),
	regexp.MustCompile(`(?i)BEGIN [A-Z ]*PRIVATE KEY`),
}

func validateGeneratedAnswer(answer string) error {
	trimmed := strings.TrimSpace(answer)
	if trimmed == "" {
		return nil
	}

	for _, pattern := range restrictedGeneratedAnswerPatterns {
		if pattern.MatchString(trimmed) {
			return errRestrictedGeneratedAnswer
		}
	}

	return nil
}
