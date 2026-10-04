package latex

import (
	"strings"
	"unicode"
	"unicode/utf8"
)

// 중첩 입력은 제한 안에서만 해석하고 초과하면 호출자가 식 전체의 원문을 보존한다.
const maxMathDepth = 64

type mathValue struct {
	text     string
	infix    string
	atoms    int
	compound bool
	limit    bool
	fraction bool
	textMode bool
	operator bool
	radical  bool
}

type mathParser struct {
	input     string
	pos       int
	leftDepth int
	// lineBreaks는 환경 밖 최상위 식에서만 \\를 줄바꿈으로 허용한다. 환경 본문은 각 환경 규칙을 따른다.
	lineBreaks bool
}

func parseMath(input string, depth int) (mathValue, bool) {
	// 행·열이나 명령 인자를 나누기 전에 주석을 제거해야 주석 속 구분자가 되살아나지 않는다.
	p := mathParser{input: stripMathComments(input), lineBreaks: depth == 0}
	value, ok := p.sequence(0, depth)

	return value, ok && p.pos == len(p.input) && p.leftDepth == 0
}

func (p *mathParser) sequence(stop byte, depth int) (mathValue, bool) {
	stops := ""

	if stop != 0 {
		stops = string(stop)
	}

	value, _, ok := p.sequenceUntil(stops, depth)

	return value, ok
}

// sequenceUntil은 stops 중 하나를 만날 때까지 항을 이어 붙이고 실제로 닫은 문자를 함께 반환한다.
// 입력 끝까지 읽으려면 stops를 비운다. 중위 명령 \over·\choose는 그 앞뒤 항 전체를 한 분수로 묶는다.
func (p *mathParser) sequenceUntil(stops string, depth int) (mathValue, byte, bool) {
	if depth > maxMathDepth {
		return mathValue{}, 0, false
	}

	var terms mathTerms

	for p.pos < len(p.input) {
		if stops != "" && strings.IndexByte(stops, p.input[p.pos]) >= 0 {
			closed := p.input[p.pos]
			p.pos++

			result, ok := terms.finish()

			return result, closed, ok
		}

		char, size := utf8.DecodeRuneInString(p.input[p.pos:])
		if unicode.IsSpace(char) {
			terms.output.WriteByte(' ')

			p.pos += size

			continue
		}

		atom, ok := p.atom(depth)
		if ok && atom.infix == "" {
			atom, ok = p.scripts(atom, depth)
		}

		if !ok || !terms.add(atom) {
			return mathValue{}, 0, false
		}
	}

	result, ok := terms.finish()

	return result, 0, ok && stops == ""
}

// mathTerms는 한 sequence에서 이어 붙인 항과 중위 분수의 왼쪽 항을 보관한다.
type mathTerms struct {
	output   strings.Builder
	left     mathValue
	infix    string
	value    mathValue
	previous mathValue
}

func (t *mathTerms) add(atom mathValue) bool {
	if atom.infix != "" {
		if t.infix != "" {
			return false
		}

		t.left, t.infix = t.value, atom.infix
		t.left.text = normalizeMathSpaces(t.output.String())

		t.output.Reset()

		t.value, t.previous = mathValue{}, mathValue{}

		return true
	}

	// 식 시작이나 관계·연산 기호 뒤의 부호는 단항이므로 피연산자에 붙인다.
	if signAtom(atom) && t.previous.atoms == 0 {
		atom.text = strings.TrimSpace(atom.text)
	}

	t.output.WriteString(mathAtomSeparator(t.previous, atom))
	t.output.WriteString(atom.text)

	if atom.text != "" {
		t.previous = atom
	}

	t.value.atoms += atom.atoms

	t.value.compound = t.value.compound || atom.compound
	t.value.textMode = t.value.textMode || atom.textMode

	return true
}

func (t *mathTerms) finish() (mathValue, bool) {
	t.value.text = normalizeMathSpaces(t.output.String())

	if t.infix == "" {
		return t.value, true
	}

	return combineInfix(t.infix, t.left, t.value)
}

func signAtom(value mathValue) bool {
	switch strings.TrimSpace(value.text) {
	case "-", "+", "±", "∓":
		return value.compound && value.atoms == 0
	default:
		return false
	}
}

func combineInfix(name string, left, right mathValue) (mathValue, bool) {
	if left.text == "" || right.text == "" {
		return mathValue{}, false
	}

	if name == "choose" {
		return mathValue{text: "C(" + left.text + ", " + right.text + ")", atoms: 1}, true
	}

	return mathValue{text: groupedFraction(left) + "/" + groupedFraction(right), atoms: 1, compound: true, fraction: true}, true
}

func normalizeMathSpaces(value string) string {
	return strings.TrimSpace(reMathLineBreakSpaces.ReplaceAllString(reMathSpaces.ReplaceAllString(value, " "), "\n"))
}

func stripMathComments(input string) string {
	if !strings.Contains(input, "%") {
		return input
	}

	var output strings.Builder

	controlWord := false

	for i := 0; i < len(input); i++ {
		switch input[i] {
		case '\\':
			output.WriteByte(input[i])

			controlWord = i+1 < len(input) && isCommandLetter(input[i+1])

			if i+1 < len(input) {
				i++
				output.WriteByte(input[i])
			}

			for controlWord && i+1 < len(input) && isCommandLetter(input[i+1]) {
				i++
				output.WriteByte(input[i])
			}
		case '%':
			if PercentIsLiteral(input, i, "") {
				output.WriteByte('%')

				controlWord = false

				continue
			}

			for i < len(input) && input[i] != '\n' {
				i++
			}

			// 주석은 개행까지 지운다. 단, 이미 끝난 제어어에 다음 줄의 문자가 붙어서는 안 된다.
			if controlWord && i+1 < len(input) && isCommandLetter(input[i+1]) {
				output.WriteByte(' ')

				controlWord = false
			}
		default:
			output.WriteByte(input[i])

			controlWord = false
		}
	}

	return output.String()
}

// 이름 있는 연산자와 인자의 경계를 보존하되 sin(x)의 명시적 괄호는 그대로 둔다.
func mathAtomSeparator(previous, current mathValue) string {
	if separator := fractionSeparator(previous, current); separator != "" {
		return separator
	}

	// 괄호를 생략한 근호 뒤에 문자가 붙으면 근호 안으로 읽히므로 곱셈점을 둔다.
	if previous.radical && current.atoms > 0 && current.text != "" {
		if first, _ := utf8.DecodeRuneInString(current.text); unicode.IsLetter(first) || unicode.IsDigit(first) {
			return " · "
		}
	}

	if previous.operator && current.atoms > 0 && current.text != "" && !strings.ContainsAny(current.text[:1], "(),;:)]}") {
		return " "
	}

	if current.operator && previous.atoms > 0 && !strings.HasSuffix(previous.text, "(") {
		return " "
	}

	return ""
}

func (p *mathParser) atom(depth int) (mathValue, bool) {
	if depth > maxMathDepth || p.pos >= len(p.input) {
		return mathValue{}, false
	}

	char, size := utf8.DecodeRuneInString(p.input[p.pos:])

	p.pos += size

	switch char {
	case '\\':
		return p.command(depth)
	case '(', '[':
		// 반열린구간 [0, 1)·(0, 1]처럼 여는 괄호와 다른 괄호로 닫힐 수 있다.
		value, closed, ok := p.sequenceUntil(")]", depth+1)

		value.text = string(char) + value.text + string(closed)
		value.atoms, value.compound, value.fraction = 1, false, false

		return value, ok
	case '{':
		value, ok := p.sequence('}', depth+1)
		if value.atoms > 1 || value.compound {
			value.text = "(" + value.text + ")"
		}

		value.atoms = 1

		return value, ok
	case '}', '^', '_', '$', '#', '\x00':
		return mathValue{}, false
	case '&':
		// 환경 없이 쓴 정렬 표시는 화면 평문에서 위치 의미가 없다.
		return mathValue{}, true
	case '~':
		return mathValue{text: " "}, true
	case ':':
		if p.pos < len(p.input) && p.input[p.pos] == '=' {
			p.pos++

			return mathValue{text: " := ", compound: true}, true
		}
	}

	text := string(char)
	if char >= '0' && char <= '9' {
		text = p.number(p.pos - size)
	}

	if strings.ContainsRune("+-=<>≤≥≈≠×÷·∪∩∈∉⊂⊃⊆⊇", char) {
		return mathValue{text: " " + text + " ", compound: true}, true
	}

	return mathValue{text: text, atoms: 1}, true
}

// 분수의 끝과 다음 항이 붙어 다른 숫자가 되지 않도록 경계를 유지한다.
func fractionSeparator(previous, current mathValue) string {
	if current.text == "" {
		return ""
	}

	if previous.fraction && current.atoms > 0 && !startsWithAny(current.text, ",;:)]}|%!'‖⟩⌋⌉°′") {
		return " · "
	}

	if current.fraction && previous.text != "" {
		last := previous.text[len(previous.text)-1]
		if last >= '0' && last <= '9' {
			return " "
		}
	}

	return ""
}

func (p *mathParser) number(start int) string {
	for p.pos < len(p.input) && (p.input[p.pos] >= '0' && p.input[p.pos] <= '9' || p.input[p.pos] == '.') {
		p.pos++
	}

	return p.input[start:p.pos]
}

func (p *mathParser) argument(depth int) (mathValue, bool) {
	p.skipSpaces()

	if p.pos >= len(p.input) {
		return mathValue{}, false
	}

	if p.input[p.pos] == '{' {
		p.pos++
		return p.sequence('}', depth+1)
	}

	// 중괄호가 없으면 숫자 묶음도 TeX 토큰 하나만 인자로 소비한다.
	if p.input[p.pos] >= '0' && p.input[p.pos] <= '9' {
		char := p.input[p.pos : p.pos+1]
		p.pos++

		return mathValue{text: char, atoms: 1}, true
	}

	return p.atom(depth + 1)
}

func (p *mathParser) skipSpaces() {
	for p.pos < len(p.input) {
		char, size := utf8.DecodeRuneInString(p.input[p.pos:])
		if !unicode.IsSpace(char) {
			return
		}

		p.pos += size
	}
}

func (p *mathParser) rawGroup() (string, bool) {
	p.skipSpaces()

	if p.pos >= len(p.input) || p.input[p.pos] != '{' {
		return "", false
	}

	p.pos++

	start, depth := p.pos, 1

	for p.pos < len(p.input) {
		char := p.input[p.pos]
		p.pos++

		if char == '\\' && p.pos < len(p.input) {
			p.pos++
			continue
		}

		if char == '{' {
			depth++
		}

		if depth > maxMathDepth {
			return "", false
		}

		if char == '}' {
			depth--
			if depth == 0 {
				return p.input[start : p.pos-1], true
			}
		}
	}

	return "", false
}

func groupedFraction(value mathValue) string {
	if value.compound || value.atoms > 1 || value.textMode && utf8.RuneCountInString(value.text) > 1 {
		return "(" + value.text + ")"
	}

	return value.text
}

func startsWithAny(value, chars string) bool {
	first, _ := utf8.DecodeRuneInString(value)

	return strings.ContainsRune(chars, first)
}

// PercentIsLiteral은 숫자 바로 뒤 %를 TeX 주석이 아닌 백분율 기호로 볼지 판정한다.
// 같은 줄의 나머지가 비었거나 closeMarker로 수식이 같은 줄에서 닫히면, 주석으로 읽을 때 기호나 닫는 구분자가 사라진다.
func PercentIsLiteral(input string, index int, closeMarker string) bool {
	if index == 0 || input[index-1] < '0' || input[index-1] > '9' {
		return false
	}

	rest, _, _ := strings.Cut(input[index+1:], "\n")

	return strings.TrimSpace(rest) == "" || closeMarker != "" && strings.Contains(rest, closeMarker)
}
