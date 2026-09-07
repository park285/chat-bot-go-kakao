package plaintext

import (
	"regexp"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext/latex"
)

var reCurrencyProse = regexp.MustCompile(`[A-Za-z]{2,}|[^\x00-\x7f\p{Greek}\p{P}\p{S}\p{N}\s]`)

func mathExpressionEnd(input string, start int) (int, bool, bool) {
	tail := input[start:]
	if strings.HasPrefix(tail, `\begin{`) {
		if end, ok := latex.EnvironmentEnd(tail); ok {
			return start + end, false, true
		}

		return len(input), false, true
	}

	open, closeMarker, display := mathDelimiters(tail)
	if open == "" {
		return 0, false, false
	}

	end, ok := mathDelimiterEnd(input, start+len(open), closeMarker)
	if ok {
		if open == "$" && currencyMathCandidate(input[start+1:end]) {
			return 0, false, false
		}

		return end + len(closeMarker), display, true
	}

	// 미완성 중괄호 식을 금액으로 다시 검색하면 반복 입력에서 같은 접미사를 계속 훑는다.
	if open == "$" && startsAmount(tail[1:]) && !strings.ContainsAny(tail[1:], "{}") {
		return 0, false, false
	}

	return len(input), display, true
}

func mathDelimiters(input string) (string, string, bool) {
	for _, pair := range [][2]string{{"$$", "$$"}, {`\[`, `\]`}, {`\(`, `\)`}, {"$", "$"}} {
		if strings.HasPrefix(input, pair[0]) {
			return pair[0], pair[1], pair[0] == "$$" || pair[0] == `\[`
		}
	}

	return "", "", false
}

func mathDelimiterEnd(input string, start int, closeMarker string) (int, bool) {
	depth := 0

	for i := start; i < len(input); i++ {
		if depth == 0 && strings.HasPrefix(input[i:], closeMarker) {
			return i, true
		}

		switch input[i] {
		case '\\':
			i++
		case '{':
			depth++
		case '}':
			depth--
		case '%':
			for i < len(input) && input[i] != '\n' {
				i++
			}
		}
	}

	return 0, false
}

func startsAmount(input string) bool {
	input = strings.TrimLeft(input, " \t")
	return len(input) > 0 && (input[0] >= '0' && input[0] <= '9' || len(input) > 1 && input[0] == '.' && input[1] >= '0' && input[1] <= '9')
}

func currencyMathCandidate(body string) bool {
	return startsAmount(body) && !strings.ContainsAny(body, `\^_=+-*/<>`) && reCurrencyProse.MatchString(body)
}

func looseDisplayAt(input string, start int) (int, string, bool) {
	if input[start] != '[' {
		return 0, "", false
	}

	lineStart := start
	for lineStart > 0 && start-lineStart < 4 && (input[lineStart-1] == ' ' || input[lineStart-1] == '\t') {
		lineStart--
	}

	if lineStart > 0 && input[lineStart-1] != '\n' {
		return 0, "", false
	}

	newline := strings.IndexByte(input[start:], '\n')
	if newline < 0 || strings.TrimSpace(input[start:start+newline]) != "[" {
		return 0, "", false
	}

	for at := start + newline + 1; at < len(input); {
		end := len(input)
		if next := strings.IndexByte(input[at:], '\n'); next >= 0 {
			end = at + next
		}

		if strings.TrimSpace(input[at:end]) == "]" {
			original := input[start:end]
			return end, latex.NormalizeLooseDisplayMathBlocks(original), true
		}

		at = end + 1
	}

	return len(input), input[start:], true
}
