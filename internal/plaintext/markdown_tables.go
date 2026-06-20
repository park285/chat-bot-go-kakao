//nolint:nlreturn,wsl_v5 // 원본 markdown helper 규칙을 파일 분리 후에도 보존한다.
package plaintext

import (
	"fmt"
	"strings"
)

const (
	maxTableColumns     = 32
	maxTableRows        = 200
	maxTableOutputLines = 4000
)

func renderMarkdownTables(input string) string {
	lines := strings.Split(input, "\n")
	output := make([]string, 0, len(lines))
	renderedTable := false

	for index := 0; index < len(lines); {
		if !looksLikeMarkdownTable(lines, index) {
			output = append(output, lines[index])
			index++
			continue
		}

		headers := parseMarkdownTableRow(lines[index])
		index += 2

		rows := make([][]string, 0, 4)
		for index < len(lines) && strings.Count(lines[index], "|") >= 2 {
			if len(rows) < maxTableRows {
				rows = append(rows, parseMarkdownTableRow(lines[index]))
			}
			index++
		}

		for headerIndex, header := range headers {
			if headerIndex >= maxTableColumns || len(output) >= maxTableOutputLines {
				break
			}

			header = strings.TrimSpace(header)
			if header == "" {
				continue
			}

			output = append(output, "【"+header+"】")
			counter := 0
			for rowIndex := range rows {
				if len(output) >= maxTableOutputLines {
					break
				}

				value := ""
				if headerIndex < len(rows[rowIndex]) {
					value = strings.TrimSpace(rows[rowIndex][headerIndex])
				}

				counter++
				output = append(output, fmt.Sprintf("    《%d》 %s", counter, value))
			}
			output = append(output, "-------------------------")
			renderedTable = true
		}
	}

	result := strings.Join(output, "\n")
	if renderedTable && strings.HasSuffix(result, "-------------------------") {
		return result + "\n"
	}
	return result
}

func looksLikeMarkdownTable(lines []string, index int) bool {
	if index+1 >= len(lines) {
		return false
	}
	if strings.Count(lines[index], "|") < 2 {
		return false
	}

	separator := strings.TrimSpace(lines[index+1])
	if !strings.HasPrefix(separator, "|") {
		return false
	}

	for _, char := range separator {
		if char == '|' || char == '-' || char == ':' || char == ' ' || char == '\t' {
			continue
		}
		return false
	}

	return strings.Contains(separator, "-")
}

func parseMarkdownTableRow(line string) []string {
	var (
		parts      []string
		builder    strings.Builder
		inBacktick bool
	)

	for _, char := range line {
		switch char {
		case '`':
			inBacktick = !inBacktick
			builder.WriteRune(char)
		case '|':
			if inBacktick {
				builder.WriteRune(char)
				continue
			}
			parts = append(parts, builder.String())
			builder.Reset()
		default:
			builder.WriteRune(char)
		}
	}

	parts = append(parts, builder.String())
	if len(parts) > 0 && strings.TrimSpace(parts[0]) == "" {
		parts = parts[1:]
	}
	if len(parts) > 0 && strings.TrimSpace(parts[len(parts)-1]) == "" {
		parts = parts[:len(parts)-1]
	}

	return parts
}
