package latex

import (
	"regexp"
	"strconv"
	"strings"
	"unicode/utf8"
)

var rowDimension = regexp.MustCompile(`^[+-]?(?:[0-9]+(?:\.[0-9]*)?|\.[0-9]+)\s*(?:pt|pc|in|bp|cm|mm|dd|cc|sp|em|ex)$`)

var matrixDelimiters = map[string][2]string{
	"pmatrix": {"( ", " )"}, "bmatrix": {"[ ", " ]"}, "Bmatrix": {"{ ", " }"},
	"vmatrix": {"| ", " |"}, "Vmatrix": {"‖ ", " ‖"},
	"matrix": {"", ""}, "smallmatrix": {"", ""}, "array": {"", ""},
}

func (p *mathParser) environment(depth int) (mathValue, bool) {
	name, ok := p.rawGroup()
	if !ok {
		return mathValue{}, false
	}

	columns, ok := p.environmentOptions(name)
	if !ok {
		return mathValue{}, false
	}

	end, after, valid := environmentClosing(p.input[p.pos:], name)
	if !valid {
		return mathValue{}, false
	}

	body := p.input[p.pos : p.pos+end]

	p.pos += after

	if name == "equation" || name == "equation*" {
		return parseMath(body, depth+1)
	}

	rows, ok := splitMathParts(body, `\\`, name == "array")
	if !ok {
		return mathValue{}, false
	}

	var rendered []string

	for _, row := range rows {
		if strings.TrimSpace(row) == "" {
			continue
		}

		line, valid := renderEnvironmentRow(name, row, columns, depth)
		if !valid {
			return mathValue{}, false
		}

		rendered = append(rendered, line)
	}

	if delimiters, matrix := matrixDelimiters[name]; matrix {
		return mathValue{
			text:  delimiters[0] + strings.Join(rendered, "; ") + delimiters[1],
			atoms: 1, compound: delimiters[0] == "" && len(rendered) > 1,
		}, true
	}

	name = strings.TrimSuffix(name, "*")

	return mathValue{text: "┌─ " + name + " ─────\n\n\n" + strings.Join(rendered, "\n") + "\n└────────────", atoms: 1}, true
}

func (p *mathParser) environmentOptions(name string) (int, bool) {
	switch name {
	case "aligned", "gathered", "alignedat", "array":
		if !p.optionalPosition("tbc") {
			return 0, false
		}
	case "align", "align*", "gather", "gather*", "cases", "split", "equation", "equation*", "multline", "multline*", "alignat", "alignat*":
	default:
		if _, matrix := matrixDelimiters[name]; !matrix {
			return 0, false
		}
	}

	switch name {
	case "gather", "gather*", "gathered", "multline", "multline*":
		return 1, true
	case "cases", "split":
		return 2, true
	case "alignat", "alignat*", "alignedat":
		raw, ok := p.rawGroup()
		pairs, err := strconv.Atoi(strings.TrimSpace(raw))

		return pairs * 2, ok && err == nil && pairs > 0 && pairs <= len(p.input)/2
	case "array":
		raw, ok := p.rawGroup()
		if !ok {
			return 0, false
		}

		columns := 0

		for _, char := range raw {
			switch char {
			case 'l', 'c', 'r':
				columns++
			case ' ', '\t', '\n', '\r':
			default:
				return 0, false
			}
		}

		return columns, columns > 0
	}

	return 0, true
}

func (p *mathParser) optionalPosition(allowed string) bool {
	p.skipSpaces()

	if p.pos >= len(p.input) || p.input[p.pos] != '[' {
		return true
	}

	option := p.input[p.pos:]
	if len(option) < 3 || option[2] != ']' || !strings.ContainsRune(allowed, rune(option[1])) {
		return false
	}

	p.pos += 3

	return true
}

func renderEnvironmentRow(name, row string, columns, depth int) (string, bool) {
	cells, ok := splitMathParts(row, "&", false)
	if !ok || columns > 0 && len(cells) > columns {
		return "", false
	}

	values := make([]string, 0, len(cells))
	_, matrix := matrixDelimiters[name]
	conditionIsText := false

	for _, cell := range cells {
		value, valid := parseMath(strings.TrimSpace(cell), depth+1)
		if !valid {
			return "", false
		}

		conditionIsText = value.textMode

		if matrix {
			values = append(values, groupedFraction(value))
		} else {
			values = append(values, value.text)
		}
	}

	if matrix {
		return "(" + strings.Join(values, ", ") + ")", true
	}

	if name == "cases" && len(values) > 1 {
		if len(values) != 2 {
			return "", false
		}

		condition := strings.TrimSpace(values[1])
		if conditionIsText || condition == "otherwise" {
			return "│ " + values[0] + " " + condition, true
		}

		return "│ " + values[0] + " if " + strings.TrimPrefix(condition, "if "), true
	}

	switch strings.TrimSuffix(name, "*") {
	case "align", "aligned", "alignat", "alignedat", "split", "multline":
		if len(values) > 0 {
			values[0] = spacedLeadingSign(values[0])
		}
	}

	switch strings.TrimSuffix(name, "*") {
	case "align", "aligned", "alignat", "alignedat":
		pairs := make([]string, 0, (len(values)+1)/2)
		for i := 0; i < len(values); i += 2 {
			pairs = append(pairs, strings.Join(values[i:min(i+2, len(values))], " "))
		}

		return "│ " + strings.Join(pairs, " ; "), true
	}

	return "│ " + strings.Join(values, " "), true
}

func splitMathParts(input, separator string, arraySpaces bool) ([]string, bool) {
	var parts []string

	start, depth, environments := 0, 0, 0

	for i := 0; i < len(input); i++ {
		if depth == 0 && environments == 0 && strings.HasPrefix(input[i:], separator) {
			parts = append(parts, input[start:i])

			start = i + len(separator)
			if separator == `\\` {
				var ok bool

				start, ok = mathRowStart(input, start, arraySpaces)
				if !ok {
					return nil, false
				}
			}

			i = start - 1

			continue
		}

		if input[i] == '\\' {
			if strings.HasPrefix(input[i:], `\begin{`) {
				environments++
			}

			if strings.HasPrefix(input[i:], `\end{`) {
				environments--
			}

			i++

			continue
		}

		if input[i] == '{' {
			depth++
		}

		if input[i] == '}' {
			depth--
		}
	}

	return append(parts, input[start:]), true
}

func mathRowStart(input string, start int, arraySpaces bool) (int, bool) {
	p := mathParser{input: input, pos: start}

	if arraySpaces {
		p.skipSpaces()
	}

	if p.pos < len(input) && input[p.pos] == '*' {
		p.pos++
	}

	if arraySpaces {
		p.skipSpaces()
	}

	start = p.pos

	if start >= len(input) || input[start] != '[' {
		return start, true
	}

	option, _, ok := strings.Cut(input[start+1:], "]")
	if !ok || !rowDimension.MatchString(strings.TrimSpace(option)) {
		return 0, false
	}

	return start + len(option) + 2, true
}

func spacedLeadingSign(value string) string {
	sign, size := utf8.DecodeRuneInString(value)
	if !strings.ContainsRune("+-±∓", sign) || size == len(value) || value[size] == ' ' {
		return value
	}

	return value[:size] + " " + value[size:]
}
