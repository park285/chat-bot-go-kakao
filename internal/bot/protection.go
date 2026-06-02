package bot

import (
	"errors"
	"regexp"
	"strings"
	"unicode"

	"golang.org/x/text/unicode/norm"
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

// confusableLatinReplacer는 ASCII 라틴 글자로 위장 가능한 키릴 homoglyph만 매핑한다.
// NFKC는 전각/호환 문자를 ASCII로 접지만 키릴은 접지 않으므로, 금지패턴 우회에
// 실제 악용되는 키릴->라틴 최소 집합만 둔다. 'm'<->'rn' 같은 양방향 confusable은
// 정상 영어/한국어 출력을 오탐시키므로 의도적으로 제외한다(매칭 전용 view에만 적용).
var confusableLatinReplacer = strings.NewReplacer(
	"а", "a", // а -> a
	"е", "e", // е -> e
	"о", "o", // о -> o
	"р", "p", // р -> p
	"с", "c", // с -> c
	"у", "y", // у -> y
	"х", "x", // х -> x
	"ѕ", "s", // ѕ -> s
	"і", "i", // і -> i
	"ј", "j", // ј -> j
	"һ", "h", // һ -> h
	"ԁ", "d", // ԁ -> d
	"ԛ", "q", // ԛ -> q
	"ԝ", "w", // ԝ -> w
	"А", "a", // А -> a
	"В", "b", // В -> b
	"Е", "e", // Е -> e
	"К", "k", // К -> k
	"М", "m", // М -> m
	"Н", "h", // Н -> h
	"О", "o", // О -> o
	"Р", "p", // Р -> p
	"С", "c", // С -> c
	"Т", "t", // Т -> t
	"Х", "x", // Х -> x
)

// normalizeForRestrictionMatch는 금지패턴 매칭 전용 view를 만든다.
// 표시/반환되는 원문 텍스트는 절대 변형하지 않으며, 정규화본은 매칭 판단에만 쓴다.
// NFKC로 전각/호환 문자를 ASCII로 접고, 키릴 homoglyph를 라틴으로 치환한 뒤
// 소문자화하여 confusable 기반 우회를 차단한다.
func normalizeForRestrictionMatch(text string) string {
	stripped := stripFormatAndCombining(text)
	nfkc := norm.NFKC.String(stripped)
	deconfused := confusableLatinReplacer.Replace(nfkc)

	return strings.ToLower(deconfused)
}

// stripFormatAndCombining은 zero-width/format(Cf)·combining mark(Mn) 코드포인트를 제거한다.
// 공격자가 금지 단어 사이에 U+200B(ZWSP)·U+00AD(SHY)·결합 악센트(U+0301) 등을 끼워
// anchored 정규식을 분절 우회하는 것을 NFKC 전에 차단한다(NFKC는 이 문자들을 보존하므로
// strip을 먼저 적용해야 한다). 정상 출력에는 이런 문자가 없어 오탐이 없으며, NFC 결합형
// 악센트 문자(é=U+00E9 등)는 Mn이 아니므로 보존되어 정상 단어 오탐을 막는다.
func stripFormatAndCombining(text string) string {
	return strings.Map(func(r rune) rune {
		if unicode.Is(unicode.Cf, r) || unicode.Is(unicode.Mn, r) {
			return -1
		}

		return r
	}, text)
}

func validateGeneratedAnswer(answer string) error {
	trimmed := strings.TrimSpace(answer)
	if trimmed == "" {
		return nil
	}

	if matchesRestrictedPattern(trimmed) {
		return errRestrictedGeneratedAnswer
	}

	normalized := normalizeForRestrictionMatch(trimmed)
	if normalized != trimmed && matchesRestrictedPattern(normalized) {
		return errRestrictedGeneratedAnswer
	}

	return nil
}

func matchesRestrictedPattern(text string) bool {
	for _, pattern := range restrictedGeneratedAnswerPatterns {
		if pattern.MatchString(text) {
			return true
		}
	}

	return false
}
