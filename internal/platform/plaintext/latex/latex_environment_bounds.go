package latex

import "strings"

// EnvironmentEnd는 입력 시작의 중첩 LaTeX 환경과 이어진 첨자가 끝나는 바이트 위치를 반환한다.
// 환경 이름의 짝·첨자 구문·깊이 제한이 맞지 않으면 false를 반환하며 입력을 변경하지 않는다.
func EnvironmentEnd(input string) (int, bool) {
	if !strings.HasPrefix(input, `\begin`) {
		return 0, false
	}

	p := mathParser{input: input, pos: len(`\begin`)}
	name, ok := p.rawGroup()

	if !ok {
		return 0, false
	}

	_, end, ok := environmentClosing(input[p.pos:], name)
	if !ok {
		return 0, false
	}

	p.pos += end

	_, ok = p.scripts(mathValue{atoms: 1}, 0)

	return p.pos, ok
}

func environmentClosing(input, name string) (int, int, bool) {
	stack := []string{name}

	for i := 0; i < len(input); i++ {
		if input[i] == '%' {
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
