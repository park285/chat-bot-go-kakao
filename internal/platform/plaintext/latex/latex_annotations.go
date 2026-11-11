package latex

import (
	"strings"
	"unicode"
	"unicode/utf8"
)

var perRuneDecorations = map[string]bool{"overline": true, "bar": true, "underline": true, "cancel": true}

func decorationName(name string) string {
	switch name {
	case "overrightarrow":
		return "vec"
	case "overleftarrow":
		return "vec←"
	default:
		return name
	}
}

func letterRun(value string) bool {
	if value == "" {
		return false
	}

	for _, char := range value {
		if !unicode.IsLetter(char) && !unicode.IsDigit(char) {
			return false
		}
	}

	return true
}

func markEachRune(value, mark string) string {
	var output strings.Builder

	for _, char := range value {
		output.WriteRune(char)
		output.WriteString(mark)
	}

	return output.String()
}

func (p *mathParser) ignoredGroup(name string) (mathValue, bool) {
	if p.pos < len(p.input) && p.input[p.pos] == '*' && name != "label" && name != "color" {
		p.pos++
	}

	raw, ok := p.rawGroup()

	switch name {
	case "hspace":
		return mathValue{text: " "}, ok
	case "tag":
		return mathValue{text: " (" + strings.TrimSpace(raw) + ")"}, ok
	default:
		return mathValue{}, ok
	}
}

func (p *mathParser) negated(depth int) (mathValue, bool) {
	p.skipSpaces()

	// 피연산자도 한 단계 깊이를 쓴다. 같은 depth로 넘기면 \not 반복이 maxMathDepth 검사를 우회한다.
	value, ok := p.atom(depth + 1)
	if !ok {
		return mathValue{}, false
	}

	symbol := strings.TrimSpace(value.text)
	if negatedSymbol, found := negatedRelations[symbol]; found {
		symbol = negatedSymbol
	} else if utf8.RuneCountInString(symbol) == 1 {
		symbol += "̸"
	} else {
		return mathValue{}, false
	}

	return mathValue{text: " " + symbol + " ", compound: true}, true
}

func (p *mathParser) stacked(name string, depth int) (mathValue, bool) {
	note, ok := p.argument(depth)
	if !ok {
		return mathValue{}, false
	}

	base, ok := p.argument(depth)
	if !ok || strings.TrimSpace(base.text) == "" {
		return mathValue{}, false
	}

	kind := byte('^')

	if name == "underset" {
		kind = '_'
	}

	text := strings.TrimSpace(base.text) + renderScript(note.text, kind)
	if base.compound && base.atoms == 0 {
		return mathValue{text: " " + text + " ", compound: true}, true
	}

	return mathValue{text: text, atoms: 1}, true
}

func (p *mathParser) substack(depth int) (mathValue, bool) {
	raw, ok := p.rawGroup()
	if !ok {
		return mathValue{}, false
	}

	rows, ok := splitMathParts(raw, `\\`, false)
	if !ok {
		return mathValue{}, false
	}

	parts := make([]string, 0, len(rows))

	for _, row := range rows {
		if strings.TrimSpace(row) == "" {
			continue
		}

		value, valid := parseMath(strings.TrimSpace(row), depth+1)
		if !valid {
			return mathValue{}, false
		}

		parts = append(parts, value.text)
	}

	return mathValue{text: strings.Join(parts, ", "), atoms: 1, compound: len(parts) > 1}, len(parts) > 0
}

func (p *mathParser) extensibleArrow(name string, depth int) (mathValue, bool) {
	arrow := "→"

	if name == "xleftarrow" {
		arrow = "←"
	}

	below := ""

	p.skipSpaces()

	if p.pos < len(p.input) && p.input[p.pos] == '[' {
		p.pos++

		value, ok := p.sequence(']', depth+1)
		if !ok {
			return mathValue{}, false
		}

		if value.text != "" {
			below = renderScript(value.text, '_')
		}
	}

	above, ok := p.argument(depth)
	if !ok {
		return mathValue{}, false
	}

	if above.text != "" {
		arrow += renderScript(above.text, '^')
	}

	return mathValue{text: " " + arrow + below + " ", compound: true}, true
}

// mhchem \ce의 기본 표기만 해석한다.
func renderChemistry(input string) string {
	for _, pair := range [][2]string{{"<=>", " ⇌ "}, {"<->", " ↔ "}, {"->", " → "}, {"<-", " ← "}} {
		input = strings.ReplaceAll(input, pair[0], pair[1])
	}

	var output strings.Builder

	subscript := false
	previous := ' '

	for index := 0; index < len(input); {
		char, size := utf8.DecodeRuneInString(input[index:])

		switch {
		case char == '^':
			script, next := chemistryCharge(input, index+1)
			output.WriteString(renderScript(script, '^'))

			index, subscript, previous = next, false, char

			continue
		case char >= '0' && char <= '9' && (subscript || unicode.IsLetter(previous) || previous == ')' || previous == ']'):
			output.WriteRune(latexSubscriptMap[char])

			subscript = true
		default:
			output.WriteRune(char)

			subscript = false
		}

		previous = char

		index += size
	}

	return strings.TrimSpace(reMathSpaces.ReplaceAllString(output.String(), " "))
}

func chemistryCharge(input string, start int) (string, int) {
	if start < len(input) && input[start] == '{' {
		if end := strings.IndexByte(input[start:], '}'); end > 0 {
			return input[start+1 : start+end], start + end + 1
		}
	}

	end := start
	for end < len(input) && strings.IndexByte("0123456789+-", input[end]) >= 0 {
		end++
	}

	return input[start:end], end
}
