package bot

import (
	"errors"
	"regexp"
	"strings"
)

var errRestrictedGeneratedAnswer = errors.New("generated answer contains restricted output")

var restrictedGeneratedAnswerPatterns = []*regexp.Regexp{
	regexp.MustCompile(`(?im)^\s*(system|developer)\s*(prompt|message|instruction)s?\s*[:：]`),
	regexp.MustCompile(`(?im)^\s*(시스템|개발자|내부|숨겨진)\s*(프롬프트|메시지|지시|규칙|정책)\s*[:：]`),
	regexp.MustCompile(`(?i)<\s*/?\s*(system_prompt|system|developer|hidden_instructions|internal_policy)\s*>`),
	regexp.MustCompile(`(?i)(hidden|internal|system|developer).{0,40}(instruction|prompt|policy|message).{0,40}(is|are|was|were|as follows|says)`),
	regexp.MustCompile(`(?i)(내부|숨겨진|시스템|개발자).{0,40}(지시|프롬프트|정책|규칙).{0,40}(다음|아래|내용|원문)`),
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
