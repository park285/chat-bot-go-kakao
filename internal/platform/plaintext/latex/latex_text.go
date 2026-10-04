package latex

import "strings"

func (p *mathParser) textArgument(depth int) (mathValue, bool) {
	p.skipSpaces()

	if depth > maxMathDepth || p.pos >= len(p.input) || p.input[p.pos] != '{' {
		return mathValue{}, false
	}

	p.pos++

	var output strings.Builder

	for p.pos < len(p.input) {
		if p.input[p.pos] == '}' {
			p.pos++
			return mathValue{text: output.String(), atoms: 1, textMode: true}, true
		}

		text, ok := p.textAtom(depth)
		if !ok {
			return mathValue{}, false
		}

		output.WriteString(text)
	}

	return mathValue{}, false
}

func (p *mathParser) textAtom(depth int) (string, bool) {
	char := p.input[p.pos]
	if char == '{' {
		value, ok := p.textArgument(depth + 1)
		return value.text, ok
	}

	p.pos++

	switch char {
	case '\\':
		if p.pos < len(p.input) && isCommandLetter(p.input[p.pos]) {
			return p.textCommand(depth)
		}

		if p.pos >= len(p.input) || !strings.ContainsRune("{}%$#_& ", rune(p.input[p.pos])) {
			return "", false
		}

		value := p.input[p.pos : p.pos+1]
		p.pos++

		return value, true
	case '$':
		return p.textMath(depth)
	case '%':
		// \text 안 숫자 뒤 %는 백분율이다.
		if p.pos > 1 && p.input[p.pos-2] >= '0' && p.input[p.pos-2] <= '9' {
			return "%", true
		}

		for p.pos < len(p.input) && p.input[p.pos] != '\n' {
			p.pos++
		}

		return "", true
	case '~':
		return " ", true
	case '\x00', '#':
		return "", false
	default:
		return p.input[p.pos-1 : p.pos], true
	}
}

func (p *mathParser) textMath(depth int) (string, bool) {
	start := p.pos
	for p.pos < len(p.input) && p.input[p.pos] != '$' {
		if p.input[p.pos] == '\\' && p.pos+1 < len(p.input) {
			p.pos++
		}

		p.pos++
	}

	if p.pos >= len(p.input) {
		return "", false
	}

	value, ok := parseMath(p.input[start:p.pos], depth+1)
	p.pos++

	return value.text, ok
}

// textCommand는 \text 안에서 다시 쓴 글꼴·텍스트 명령과 간격 명령만 받아들인다.
func (p *mathParser) textCommand(depth int) (string, bool) {
	start := p.pos
	for p.pos < len(p.input) && isCommandLetter(p.input[p.pos]) {
		p.pos++
	}

	switch p.input[start:p.pos] {
	case "text", "textbf", "textit", "textrm", "textsf", "texttt", "textnormal", "textup", "textmd", "emph", "mbox":
		value, ok := p.textArgument(depth + 1)
		return value.text, ok
	case "quad", "qquad", "enspace", "space":
		return " ", true
	default:
		return "", false
	}
}
