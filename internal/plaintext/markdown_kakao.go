//nolint:nlreturn,wsl_v5 // 원본 markdown helper 규칙을 파일 분리 후에도 보존한다.
package plaintext

import (
	"regexp"
	"strings"
)

func wrapMarkdownBlockquotesForKakao(lines []string) string {
	output := make([]string, 0, len(lines))
	hasTopLevelQuote := false
	for _, line := range lines {
		if !strings.Contains(line, "‖ ") {
			hasTopLevelQuote = false
			output = append(output, line)
			continue
		}

		renderedLine := strings.TrimRight(line, " \t")
		if hasTopLevelQuote && strings.HasPrefix(renderedLine, "‖ ") {
			renderedLine = strings.TrimPrefix(renderedLine, "‖ ")
		}
		if strings.HasPrefix(strings.TrimLeft(renderedLine, " "), "‖ ") && !strings.HasPrefix(renderedLine, "  ") {
			hasTopLevelQuote = true
		}

		output = append(output, "`"+replaceKakaoQuoteInlineCode(renderedLine)+"`")
	}

	return strings.Join(output, "\n")
}

func replaceKakaoQuoteInlineCode(line string) string {
	return reMarkdownInlineCode.ReplaceAllString(line, "⦗ $1 ⦘")
}

var reKakaoBacktickRun = regexp.MustCompile("`+")

func renderKakaoCodeLines(code string) string {
	lines := strings.Split(code, "\n")
	rendered := make([]string, 0, len(lines))
	for _, line := range lines {
		if line == "" {
			rendered = append(rendered, "")
			continue
		}

		maxBackticks := 0
		for _, segment := range reKakaoBacktickRun.FindAllString(line, -1) {
			if len(segment) > maxBackticks {
				maxBackticks = len(segment)
			}
		}

		if maxBackticks == 0 {
			rendered = append(rendered, "`"+line+"`")
			continue
		}

		fence := strings.Repeat("`", max(3, maxBackticks+1))
		rendered = append(rendered, fence+"\n"+line+"\n"+fence)
	}

	return strings.Join(rendered, "\n")
}
