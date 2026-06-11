//nolint:nlreturn,wsl_v5 // 원본 markdown helper 규칙을 파일 분리 후에도 보존한다.
package plaintext

import (
	"regexp"
	"strings"
)

var reMarkdownBlankRun = regexp.MustCompile(`\n{3,}`)

func cleanupMarkdownSpacing(input string) string {
	lines := strings.Split(input, "\n")
	for index, line := range lines {
		leading := line[:len(line)-len(strings.TrimLeft(line, " \t"))]
		body := strings.TrimRight(line[len(leading):], " \t")
		lines[index] = leading + body
	}

	result := strings.Join(lines, "\n")
	result = reMarkdownBlankRun.ReplaceAllString(result, "\n\n")
	return result
}
