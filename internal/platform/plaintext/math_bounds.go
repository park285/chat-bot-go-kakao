package plaintext

import (
	"regexp"
	"strings"
	"unicode"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext/latex"
)

var reCurrencyProse = regexp.MustCompile(`[A-Za-z]{2,}|[^\x00-\x7f\p{Greek}\p{P}\p{S}\p{N}\s]`)

// mathScan은 한 입력의 여러 여는 구분자가 공유하는 탐색 색인이다.
// 닫히지 않은 구분자는 원문 문자로 넘기고 다음 위치에서 다시 찾으므로, 중괄호 짝과 환경 끝을 한 번만 계산해
// 그룹을 건너뛰고 같은 종류의 여는 구분자나 빈 줄에서 멈춘다. 그래서 반복 입력도 전체 비용이 입력 길이에 비례한다.
type mathScan struct {
	input        string
	braces       map[int]int
	percents     []int
	environments map[int]int
}

func newMathScan(input string) *mathScan {
	scan := &mathScan{input: input, braces: make(map[int]int)}

	var open []int

	for i := 0; i < len(input); i++ {
		switch input[i] {
		case '\\':
			i++
		case '{':
			open = append(open, i)
		case '}':
			if len(open) > 0 {
				scan.braces[open[len(open)-1]] = i
				open = open[:len(open)-1]
			}
		}
	}

	if strings.Contains(input, "%") {
		scan.percents = make([]int, len(input)+1)
		for i := range len(input) {
			scan.percents[i+1] = scan.percents[i]
			if input[i] == '%' {
				scan.percents[i+1]++
			}
		}
	}

	return scan
}

// expressionEnd는 start의 구분자가 닫히는 끝 위치와 디스플레이 여부를 반환한다.
// 닫는 구분자가 없거나 금액 표기로 판정되면 false를 반환해 여는 구분자를 원문으로 둔다.
func (s *mathScan) expressionEnd(start int) (int, bool, bool) {
	tail := s.input[start:]
	if strings.HasPrefix(tail, `\begin{`) {
		if s.environments == nil {
			s.environments = latex.EnvironmentEnds(s.input)
		}

		end, ok := s.environments[start]

		return end, false, ok
	}

	open, closeMarker, display := mathDelimiters(tail)
	if open == "" {
		return 0, false, false
	}

	if open == "$" {
		end, ok := s.dollarEnd(start)
		if !ok || currencyMathCandidate(s.input[start+1:end]) {
			return 0, false, false
		}

		return end + 1, false, true
	}

	end, ok := s.delimiterEnd(start+len(open), open, closeMarker)
	if !ok {
		return 0, false, false
	}

	return end + len(closeMarker), display, true
}

func mathDelimiters(input string) (string, string, bool) {
	for _, pair := range [][2]string{{"$$", "$$"}, {`\[`, `\]`}, {`\(`, `\)`}, {"$", "$"}} {
		if strings.HasPrefix(input, pair[0]) {
			return pair[0], pair[1], pair[0] == "$$" || pair[0] == `\[`
		}
	}

	return "", "", false
}

func (s *mathScan) delimiterEnd(start int, open, closeMarker string) (int, bool) {
	depth := 0

	for i := start; i < len(s.input); i++ {
		if depth == 0 {
			if strings.HasPrefix(s.input[i:], closeMarker) {
				return i, true
			}

			// 같은 종류의 여는 구분자가 먼저 나오면 앞 구분자는 닫히지 않은 원문이다.
			if open != closeMarker && strings.HasPrefix(s.input[i:], open) {
				return 0, false
			}
		}

		next, ok := s.step(i, &depth, closeMarker)
		if !ok {
			return 0, false
		}

		i = next
	}

	return 0, false
}

// dollarEnd는 Pandoc의 $ 수식 규칙으로 닫는 $를 찾는다. 여는 $ 바로 뒤가 공백이면 수식이 아니고,
// 첫 $ 후보가 다음 금액·변수의 여는 $로 보이면 앞 $는 원문이다. 그래서 $5~$10·$5 - $3·$AAPL와 $TSLA는 그대로 남는다.
func (s *mathScan) dollarEnd(start int) (int, bool) {
	bodyStart := start + 1
	if first, _ := utf8.DecodeRuneInString(s.input[bodyStart:]); bodyStart >= len(s.input) || unicode.IsSpace(first) {
		return 0, false
	}

	depth := 0

	for i := bodyStart; i < len(s.input); i++ {
		if depth == 0 && s.input[i] == '$' {
			return i, dollarCloses(s.input, bodyStart, i)
		}

		next, ok := s.step(i, &depth, "$")
		if !ok {
			return 0, false
		}

		i = next
	}

	return 0, false
}

func dollarCloses(input string, bodyStart, end int) bool {
	next, _ := utf8.DecodeRuneInString(input[end+1:])
	if end+1 >= len(input) || !unicode.IsLetter(next) && !unicode.IsDigit(next) && next != '\\' && next != '{' && next != '(' {
		return true
	}

	if before := input[end-1]; before == ' ' || before == '\t' || before == '\n' {
		return false
	}

	return next < '0' || next > '9' || !startsAmount(input[bodyStart:end])
}

// step은 닫는 구분자 탐색에서 i 위치 한 글자를 처리하고 다음으로 볼 위치의 직전 위치를 반환한다.
// 짝이 없는 중괄호, 남는 닫는 중괄호와 빈 줄은 이 구분자가 닫히지 않았다는 뜻이다.
func (s *mathScan) step(i int, depth *int, closeMarker string) (int, bool) {
	switch s.input[i] {
	case '\\':
		return i + 1, true
	case '{':
		end, ok := s.braces[i]
		if !ok {
			return 0, false
		}

		// 그룹 안 TeX 주석은 중괄호를 숨길 수 있으므로 그 그룹만 한 글자씩 읽는다.
		if len(s.percents) > end && s.percents[end]-s.percents[i] > 0 {
			*depth++

			return i, true
		}

		return end, true
	case '}':
		*depth--

		return i, *depth >= 0
	case '\n':
		return i, !blankLineAt(s.input, i+1)
	case '%':
		if latex.PercentIsLiteral(s.input, i, closeMarker) {
			return i, true
		}

		if end := strings.IndexByte(s.input[i:], '\n'); end >= 0 {
			return i + end - 1, true
		}

		return len(s.input), true
	}

	return i, true
}

func blankLineAt(input string, start int) bool {
	for start < len(input) && (input[start] == ' ' || input[start] == '\t' || input[start] == '\r') {
		start++
	}

	return start < len(input) && input[start] == '\n'
}

func startsAmount(input string) bool {
	input = strings.TrimLeft(input, " \t")
	return len(input) > 0 && (input[0] >= '0' && input[0] <= '9' || len(input) > 1 && input[0] == '.' && input[1] >= '0' && input[1] <= '9')
}

func currencyMathCandidate(body string) bool {
	return startsAmount(body) && !strings.ContainsAny(body, `\^_=+-*/<>`) && reCurrencyProse.MatchString(body)
}

// looseDisplayAt은 [와 ]만 있는 줄로 감싼 구분자 없는 디스플레이 수식을 찾는다.
// 빈 줄이나 다른 [ 줄을 먼저 만나면 닫히지 않은 것으로 보고 원문을 그대로 둔다.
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

		switch strings.TrimSpace(input[at:end]) {
		case "]":
			original := input[start:end]
			return end, latex.NormalizeLooseDisplayMathBlocks(original), true
		case "", "[":
			return 0, "", false
		}

		at = end + 1
	}

	return 0, "", false
}
