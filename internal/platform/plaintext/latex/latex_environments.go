package latex

import "strings"

func (p *mathParser) environment(depth int) (mathValue, bool) {
	name, ok := p.rawGroup()
	if !ok {
		return mathValue{}, false
	}

	switch name {
	case "aligned":
		if !p.alignedPosition() {
			return mathValue{}, false
		}
	case "align", "align*", "gather", "gather*", "cases", "pmatrix", "bmatrix":
	default:
		return mathValue{}, false
	}

	end, after, valid := environmentClosing(p.input[p.pos:], name)
	if !valid {
		return mathValue{}, false
	}

	body := p.input[p.pos : p.pos+end]

	p.pos += after

	rows := splitMathParts(body, `\\`)

	var rendered []string

	for _, row := range rows {
		if strings.TrimSpace(row) == "" {
			continue
		}

		line, valid := renderEnvironmentRow(name, row, depth)
		if !valid {
			return mathValue{}, false
		}

		rendered = append(rendered, line)
	}

	if name == "pmatrix" {
		return mathValue{text: "( " + strings.Join(rendered, "; ") + " )", atoms: 1}, true
	}

	if name == "bmatrix" {
		return mathValue{text: "[ " + strings.Join(rendered, "; ") + " ]", atoms: 1}, true
	}

	name = strings.TrimSuffix(name, "*")

	return mathValue{text: "┌─ " + name + " ─────\n\n\n" + strings.Join(rendered, "\n") + "\n└────────────", atoms: 1}, true
}

// aligned의 세로 배치 옵션은 수식 내용이 아니므로 소비하고, 미지원 옵션은 원문 보존 경로로 돌린다.
func (p *mathParser) alignedPosition() bool {
	p.skipSpaces()

	if p.pos >= len(p.input) || p.input[p.pos] != '[' {
		return true
	}

	option := p.input[p.pos:]
	if len(option) < 3 || option[2] != ']' || !strings.ContainsRune("tbc", rune(option[1])) {
		return false
	}

	p.pos += 3

	return true
}

func renderEnvironmentRow(name, row string, depth int) (string, bool) {
	cells := splitMathParts(row, "&")
	values := make([]string, 0, len(cells))

	for _, cell := range cells {
		value, valid := parseMath(strings.TrimSpace(cell), depth+1)
		if !valid {
			return "", false
		}

		if name == "pmatrix" || name == "bmatrix" {
			values = append(values, groupedFraction(value))
		} else {
			values = append(values, value.text)
		}
	}

	if name == "pmatrix" || name == "bmatrix" {
		return "(" + strings.Join(values, ", ") + ")", true
	}

	if name == "cases" && len(values) > 1 {
		if len(values) != 2 {
			return "", false
		}

		condition := strings.TrimSpace(values[1])
		if condition == "otherwise" {
			return "│ " + values[0] + " otherwise", true
		}

		return "│ " + values[0] + " if " + strings.TrimPrefix(condition, "if "), true
	}

	// &는 정렬 위치이므로 관계 연산자는 입력에 있는 것만 사용한다.
	return "│ " + strings.Join(values, " "), true
}

func splitMathParts(input, separator string) []string {
	var parts []string

	start, depth, environments := 0, 0, 0

	for i := 0; i < len(input); i++ {
		if depth == 0 && environments == 0 && strings.HasPrefix(input[i:], separator) {
			parts = append(parts, input[start:i])

			i += len(separator) - 1

			start = i + 1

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

	return append(parts, input[start:])
}
