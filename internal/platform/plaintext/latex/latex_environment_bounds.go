package latex

import "strings"

func EnvironmentEnds(input string) map[int]int {
	scan := environmentScan{input: input, ends: make(map[int]int)}

	for i := 0; i < len(input); i++ {
		switch {
		case input[i] == '%' && len(scan.stack) > 0 && !PercentIsLiteral(input, i, ""):
			for i < len(input) && input[i] != '\n' {
				i++
			}
		case strings.HasPrefix(input[i:], `\begin{`):
			i = scan.command(i, `\begin`)
		case strings.HasPrefix(input[i:], `\end{`):
			i = scan.command(i, `\end`)
		case input[i] == '\\':
			i++
		}
	}

	return scan.ends
}

type openEnvironment struct {
	start int
	name  string
}

type environmentScan struct {
	input string
	ends  map[int]int
	stack []openEnvironment
}

func (s *environmentScan) command(start int, prefix string) int {
	p := mathParser{input: s.input, pos: start + len(prefix)}

	name, ok := p.rawGroup()
	if !ok {
		s.stack = s.stack[:0]

		return start + 1
	}

	switch {
	case prefix == `\begin`:
		if len(s.stack) >= maxMathDepth {
			s.stack = s.stack[:0]
		}

		s.stack = append(s.stack, openEnvironment{start: start, name: name})
	case len(s.stack) == 0 || s.stack[len(s.stack)-1].name != name:
		s.stack = s.stack[:0]
	default:
		opened := s.stack[len(s.stack)-1]

		s.stack = s.stack[:len(s.stack)-1]

		scripts := mathParser{input: s.input, pos: p.pos}
		if _, valid := scripts.scripts(mathValue{atoms: 1}, 0); valid {
			s.ends[opened.start] = scripts.pos
		}
	}

	return p.pos - 1
}

func environmentClosing(input, name string) (int, int, bool) {
	stack := []string{name}

	for i := 0; i < len(input); i++ {
		if input[i] == '%' {
			if PercentIsLiteral(input, i, "") {
				continue
			}

			for i < len(input) && input[i] != '\n' {
				i++
			}

			continue
		}

		if input[i] != '\\' {
			continue
		}

		prefix := ""

		if strings.HasPrefix(input[i:], `\begin{`) {
			prefix = `\begin`
		}

		if strings.HasPrefix(input[i:], `\end{`) {
			prefix = `\end`
		}

		if prefix == "" {
			i++
			continue
		}

		p := mathParser{input: input, pos: i + len(prefix)}
		current, ok := p.rawGroup()

		if !ok {
			return 0, 0, false
		}

		if prefix == `\begin` {
			stack = append(stack, current)
			if len(stack) > maxMathDepth {
				return 0, 0, false
			}

			i = p.pos - 1

			continue
		}

		if stack[len(stack)-1] != current {
			return 0, 0, false
		}

		stack = stack[:len(stack)-1]
		if len(stack) == 0 {
			return i, p.pos, true
		}

		i = p.pos - 1
	}

	return 0, 0, false
}
