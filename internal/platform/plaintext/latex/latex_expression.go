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
	atoms    int
	compound bool
	limit    bool
	fraction bool
	textMode bool
}

type mathParser struct {
	input     string
	pos       int
	leftDepth int
}

func parseMath(input string, depth int) (mathValue, bool) {
	p := mathParser{input: input}
	value, ok := p.sequence(0, depth)

	return value, ok && p.pos == len(input) && p.leftDepth == 0
}

func (p *mathParser) sequence(stop byte, depth int) (mathValue, bool) {
	if depth > maxMathDepth {
		return mathValue{}, false
	}

	var output strings.Builder

	value := mathValue{}
	previous := mathValue{}

	for p.pos < len(p.input) {
		if stop != 0 && p.input[p.pos] == stop {
			p.pos++

			value.text = strings.TrimSpace(reMathSpaces.ReplaceAllString(output.String(), " "))

			return value, true
		}

		char, size := utf8.DecodeRuneInString(p.input[p.pos:])
		if char == '%' {
			for p.pos < len(p.input) && p.input[p.pos] != '\n' {
				p.pos++
			}

			continue
		}

		if unicode.IsSpace(char) {
			output.WriteByte(' ')

			p.pos += size

			continue
		}

		atom, ok := p.atom(depth)
		if !ok {
			return mathValue{}, false
		}

		atom, ok = p.scripts(atom, depth)
		if !ok {
			return mathValue{}, false
		}

		output.WriteString(fractionSeparator(previous, atom))
		output.WriteString(atom.text)

		if atom.text != "" {
			previous = atom
		}

		value.atoms += atom.atoms

		value.compound = value.compound || atom.compound
		value.textMode = value.textMode || atom.textMode
	}

	value.text = strings.TrimSpace(reMathSpaces.ReplaceAllString(output.String(), " "))

	return value, stop == 0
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
		closeByte := byte(')')

		if char == '[' {
			closeByte = ']'
		}

		value, ok := p.sequence(closeByte, depth+1)

		value.text = string(char) + value.text + string(closeByte)
		value.atoms, value.compound, value.fraction = 1, false, false

		return value, ok
	case '{':
		value, ok := p.sequence('}', depth+1)
		if value.atoms > 1 || value.compound {
			value.text = "(" + value.text + ")"
		}

		value.atoms = 1

		return value, ok
	case '}', '^', '_', '$', '&', '#', '\x00':
		return mathValue{}, false
	case '~':
		return mathValue{text: " "}, true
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

	if previous.fraction && current.atoms > 0 && !strings.ContainsAny(current.text[:1], ",;:)]}") {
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
