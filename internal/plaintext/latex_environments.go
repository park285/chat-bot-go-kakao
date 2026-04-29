//nolint:nlreturn,wsl_v5 // 기존 LaTeX 변환 흐름의 compact formatting을 보존한다.
package plaintext

import "strings"

func renderLatexEnvironments(input string) string {
	text := reLatexAlignEnv.ReplaceAllStringFunc(input, func(match string) string {
		return renderLatexLinearEnvironment("align", reLatexAlignEnv.FindStringSubmatch(match)[1])
	})
	text = reLatexGatherEnv.ReplaceAllStringFunc(text, func(match string) string {
		return renderLatexLinearEnvironment("gather", reLatexGatherEnv.FindStringSubmatch(match)[1])
	})
	text = reLatexCasesEnv.ReplaceAllStringFunc(text, func(match string) string {
		return renderLatexCasesEnvironment(reLatexCasesEnv.FindStringSubmatch(match)[1])
	})
	text = reLatexPMatrixEnv.ReplaceAllStringFunc(text, func(match string) string {
		return renderLatexMatrix("p", reLatexPMatrixEnv.FindStringSubmatch(match)[1])
	})
	return reLatexBMatrixEnv.ReplaceAllStringFunc(text, func(match string) string {
		return renderLatexMatrix("b", reLatexBMatrixEnv.FindStringSubmatch(match)[1])
	})
}

func renderLatexLinearEnvironment(name, body string) string {
	lines := splitLatexRows(body)
	rendered := make([]string, 0, len(lines))
	for _, line := range lines {
		line = strings.TrimSpace(line)
		if line == "" {
			continue
		}

		if name == "align" {
			parts := strings.Split(line, "&")
			if len(parts) >= 2 {
				left := renderLatexExpression(strings.TrimSpace(parts[0]))
				right := renderLatexExpression(strings.TrimSpace(strings.Join(parts[1:], "&")))
				rendered = append(rendered, "│ "+left+" = "+right)
				continue
			}
		}

		rendered = append(rendered, "│ "+renderLatexExpression(strings.ReplaceAll(line, "&", "")))
	}

	return "┌─ " + name + " ─────\n\n\n" + strings.Join(rendered, "\n") + "\n└────────────"
}

func renderLatexCasesEnvironment(body string) string {
	lines := splitLatexRows(body)
	rendered := make([]string, 0, len(lines))
	for _, line := range lines {
		line = strings.TrimSpace(line)
		if line == "" {
			continue
		}

		parts := strings.Split(line, "&")
		expr := renderLatexExpression(strings.TrimSpace(parts[0]))
		if len(parts) == 1 {
			rendered = append(rendered, "│ "+expr)
			continue
		}

		cond := strings.TrimSpace(strings.Join(parts[1:], "&"))
		cond = strings.ReplaceAll(cond, `\text{if }`, "")
		rendered = append(rendered, "│ "+expr+" if "+renderLatexExpression(cond))
	}

	return "┌─ cases ─────\n\n\n" + strings.Join(rendered, "\n") + "\n└────────────"
}

func renderLatexMatrix(kind, body string) string {
	rows := splitLatexRows(body)
	renderedRows := make([]string, 0, len(rows))
	for _, row := range rows {
		row = strings.TrimSpace(row)
		if row == "" {
			continue
		}

		cells := strings.Split(row, "&")
		renderedCells := make([]string, 0, len(cells))
		for _, cell := range cells {
			renderedCells = append(renderedCells, renderLatexExpression(strings.TrimSpace(cell)))
		}
		renderedRows = append(renderedRows, strings.Join(renderedCells, " "))
	}

	open, closeMark := "(", ")"
	if kind == "b" {
		open, closeMark = "[", "]"
	}

	return open + " " + strings.Join(renderedRows, " | ") + " " + closeMark
}

func splitLatexRows(body string) []string {
	rows := reLatexLineBreak.Split(body, -1)
	for index := range rows {
		rows[index] = strings.Trim(rows[index], "\n")
	}
	return rows
}
