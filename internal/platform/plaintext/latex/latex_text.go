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
		if p.pos >= len(p.input) || !strings.ContainsRune("{}%$#_& ", rune(p.input[p.pos])) {
			return "", false
		}

		value := p.input[p.pos : p.pos+1]
		p.pos++

		return value, true
	case '$':
		return p.textMath(depth)
	case '%':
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
