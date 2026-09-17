package latex

import "strings"

func (p *mathParser) scripts(value mathValue, depth int) (mathValue, bool) {
	value = p.operatorLimits(value)

	var (
		sub, sup       string
		hasSub, hasSup bool
	)

	first := true

	for {
		saved := p.pos
		p.skipSpaces()

		if p.pos >= len(p.input) || p.input[p.pos] != '^' && p.input[p.pos] != '_' {
			p.pos = saved
			break
		}

		kind := p.input[p.pos]
		p.pos++

		arg, ok := p.argument(depth)

		if !ok || value.atoms == 0 {
			return mathValue{}, false
		}

		converted := renderScript(arg.text, kind)
		if arg.textMode && strings.ContainsAny(arg.text, " \t\n") {
			converted = string(kind) + "(" + arg.text + ")"
		}

		if first {
			value = groupScriptBase(value)
			first = false
		}

		if kind == '^' {
			if hasSup {
				return mathValue{}, false
			}

			sup = converted
			hasSup = true
		} else {
			if hasSub {
				return mathValue{}, false
			}

			sub = converted
			hasSub = true
		}

		if !value.limit {
			value.text += converted
		}
	}

	if value.limit && (sub != "" || sup != "") {
		value.text += "[" + sup + sub + "]"
	}

	return value, true
}

// limits 계열은 연산자의 첨자 배치만 바꾸며 일반 변수 뒤에서는 미지원 원문으로 남긴다.
func (p *mathParser) operatorLimits(value mathValue) mathValue {
	if !value.operator {
		return value
	}

	saved := p.pos
	p.skipSpaces()

	for _, name := range []string{`\limits`, `\nolimits`, `\displaylimits`} {
		if !strings.HasPrefix(p.input[p.pos:], name) {
			continue
		}

		end := p.pos + len(name)
		if end < len(p.input) && isCommandLetter(p.input[end]) {
			continue
		}

		p.pos = end
		value.limit = name != `\nolimits`

		return value
	}

	p.pos = saved

	return value
}

func groupScriptBase(value mathValue) mathValue {
	if !value.limit && (value.compound || value.atoms > 1) {
		value.text = "(" + value.text + ")"
	}

	return value
}

func renderScript(input string, kind byte) string {
	mapping := latexSuperscriptMap

	if kind == '_' {
		mapping = latexSubscriptMap
	}

	var output strings.Builder

	for _, char := range strings.ReplaceAll(input, " ", "") {
		mapped, ok := mapping[char]
		if !ok {
			return string(kind) + "(" + input + ")"
		}

		output.WriteRune(mapped)
	}

	return output.String()
}
