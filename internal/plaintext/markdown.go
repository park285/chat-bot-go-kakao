//nolint:gocognit,gocritic,nlreturn,wsl_v5 // 원본 helper 규칙을 한 패키지 안에 보존한다.
package plaintext

import (
	"fmt"
	"regexp"
	"strings"
	"unicode"
)

var (
	reMarkdownWrappedCode  = regexp.MustCompile("(?ms)^([ \t]*)`{4,}\n(.*?)\n`{4,}[ \t]*")
	reMarkdownCodeBlock    = regexp.MustCompile("(?ms)^([ \t]*)```([^\n`]*)\n(.*?)\n```[ \t]*")
	reMarkdownInlineCode   = regexp.MustCompile("`([^`\n]+)`")
	reMarkdownDisplayMath  = regexp.MustCompile(`(?s)\$\$(.+?)\$\$|\\\[(.+?)\\\]`)
	reMarkdownInlineMath   = regexp.MustCompile(`\$(.+?)\$|\\\((.+?)\\\)`)
	reMarkdownHeading      = regexp.MustCompile(`^(#{1,6})\s+(.*)$`)
	reMarkdownChecklist    = regexp.MustCompile(`^([ \t]*)([-*])\s+\[([ xX])\]\s+(.*)$`)
	reMarkdownBulletList   = regexp.MustCompile(`^([ \t]*)([-*+])\s+(.*)$`)
	reMarkdownOrderedList  = regexp.MustCompile(`^([ \t]*)(\d+)\.\s+(.*)$`)
	reMarkdownBlockquote   = regexp.MustCompile(`^((?:>\s*)+)(.*)$`)
	reMarkdownImage        = regexp.MustCompile(`!\[([^\]]*)\]\(([^)]+)\)`)
	reMarkdownLink         = regexp.MustCompile(`\[([^\]]+)\]\(([^)]+)\)`)
	reMarkdownBoldItalic   = regexp.MustCompile(`(\*\*\*|___)(.*?)(\*\*\*|___)`)
	reMarkdownBold         = regexp.MustCompile(`(\*\*|__)(.*?)(\*\*|__)`)
	reMarkdownItalic       = regexp.MustCompile(`(\*|_)(.*?)(\*|_)`)
	reMarkdownStrike       = regexp.MustCompile(`~~(.*?)~~`)
	reStandaloneLatexBlock = regexp.MustCompile(`(?s)\\begin\{(?:align|align\*|gather|gather\*|cases|pmatrix|bmatrix)\}.*?\\end\{(?:align|align\*|gather|gather\*|cases|pmatrix|bmatrix)\}`)
)

type markdownPlaceholderStore struct {
	values []string
	kind   string
}

func newMarkdownPlaceholderStore(kind string) *markdownPlaceholderStore {
	return &markdownPlaceholderStore{kind: kind}
}

func (s *markdownPlaceholderStore) Put(value string) string {
	token := fmt.Sprintf("\x00%s%d\x00", s.kind, len(s.values))
	s.values = append(s.values, value)
	return token
}

func (s *markdownPlaceholderStore) Restore(text string) string {
	for index, value := range s.values {
		token := fmt.Sprintf("\x00%s%d\x00", s.kind, index)
		text = strings.ReplaceAll(text, token, value)
	}

	return text
}

// RenderMarkdown은 upstream helper 규칙에 맞춰 Markdown을 텍스트로 바꾼다.
func RenderMarkdown(input string, opts MarkdownOptions) string {
	if strings.TrimSpace(input) == "" {
		return input
	}

	codeBlocks := newMarkdownPlaceholderStore("CODE")
	inlineCodes := newMarkdownPlaceholderStore("INLINE")

	text := protectMarkdownWrappedCodeBlocks(input, codeBlocks, opts)
	text = protectMarkdownCodeBlocks(text, codeBlocks, opts)
	text = protectMarkdownInlineCode(text, inlineCodes, opts)
	text = normalizeLooseDisplayMathBlocks(text)
	text = renderLooseInlineLatexParens(text)
	text = renderStandaloneLatexBlocks(text)
	text = renderMarkdownDisplayMath(text)
	if opts.UseKakaoMarkdown {
		text = inlineCodes.Restore(text)
	}
	text = renderMarkdownLines(text, opts)
	text = renderMarkdownTables(text)
	text = renderMarkdownLinks(text)
	text = renderMarkdownInlineMath(text)
	text = renderMarkdownEmphasis(text, opts)
	text = renderMarkdownStrike(text)
	if !opts.UseKakaoMarkdown {
		text = inlineCodes.Restore(text)
	}
	text = cleanupMarkdownSpacing(text)
	text = codeBlocks.Restore(text)

	return text
}

func protectMarkdownCodeBlocks(input string, store *markdownPlaceholderStore, opts MarkdownOptions) string {
	return reMarkdownCodeBlock.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownCodeBlock.FindStringSubmatch(match)
		indent := parts[1]
		lang := strings.TrimSpace(parts[2])
		code := strings.TrimRight(parts[3], "\n")
		if lang == "" {
			lang = "Code"
		}

		displayCode := code
		if opts.UseKakaoMarkdown {
			displayCode = renderKakaoCodeLines(code)
		}

		block := fmt.Sprintf(
			"\n%s┏%s %s %s┓\n%s\n%s┗%s┛\n",
			indent,
			strings.Repeat("━", 5),
			lang,
			strings.Repeat("━", 5),
			displayCode,
			indent,
			strings.Repeat("━", 10+((len([]rune(lang))+1)/2)),
		)

		return store.Put(block)
	})
}

func protectMarkdownWrappedCodeBlocks(input string, store *markdownPlaceholderStore, opts MarkdownOptions) string {
	return reMarkdownWrappedCode.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownWrappedCode.FindStringSubmatch(match)
		indent := parts[1]
		body := strings.Trim(parts[2], "\n")
		lang := "Code"
		displayCode := body

		if inner := reMarkdownCodeBlock.FindStringSubmatch(body); len(inner) > 0 {
			langCandidate := strings.TrimSpace(inner[2])
			if langCandidate != "" {
				lang = langCandidate
			}

			displayCode = "```\n" + strings.TrimRight(inner[3], "\n") + "\n```"
		}

		if opts.UseKakaoMarkdown {
			displayCode = renderKakaoCodeLines(displayCode)
		}

		block := fmt.Sprintf(
			"\n%s┏%s %s %s┓\n%s\n%s┗%s┛\n",
			indent,
			strings.Repeat("━", 5),
			lang,
			strings.Repeat("━", 5),
			displayCode,
			indent,
			strings.Repeat("━", 10+((len([]rune(lang))+1)/2)),
		)

		return store.Put(block)
	})
}

func protectMarkdownInlineCode(input string, store *markdownPlaceholderStore, opts MarkdownOptions) string {
	return reMarkdownInlineCode.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownInlineCode.FindStringSubmatch(match)
		if opts.UseKakaoMarkdown {
			return store.Put("`" + parts[1] + "`")
		}
		return store.Put("⦗ " + parts[1] + " ⦘")
	})
}

func renderStandaloneLatexBlocks(input string) string {
	return reStandaloneLatexBlock.ReplaceAllStringFunc(input, func(match string) string {
		return RenderLaTeX(match)
	})
}

func renderMarkdownDisplayMath(input string) string {
	return reMarkdownDisplayMath.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownDisplayMath.FindStringSubmatch(match)
		content := firstNonEmptyString(parts[1], parts[2])
		return "\n" + RenderLaTeX(content) + "\n"
	})
}

func renderMarkdownInlineMath(input string) string {
	return reMarkdownInlineMath.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownInlineMath.FindStringSubmatch(match)
		return RenderLaTeX(firstNonEmptyString(parts[1], parts[2]))
	})
}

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
			rows = append(rows, parseMarkdownTableRow(lines[index]))
			index++
		}

		for headerIndex, header := range headers {
			header = strings.TrimSpace(header)
			if header == "" {
				continue
			}

			output = append(output, "【"+header+"】")
			counter := 0
			for rowIndex := range rows {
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

func renderMarkdownLines(input string, opts MarkdownOptions) string {
	lines := strings.Split(input, "\n")
	for index, line := range lines {
		switch {
		case isMarkdownHorizontalRule(line):
			lines[index] = strings.Repeat("━", 20)
		case reMarkdownHeading.MatchString(line):
			lines[index] = renderMarkdownHeadingLine(line, opts)
		case reMarkdownChecklist.MatchString(line):
			lines[index] = renderMarkdownChecklistLineWithMode(line, opts.UseKakaoMarkdown)
		case reMarkdownOrderedList.MatchString(line):
			lines[index] = renderMarkdownOrderedListLineWithMode(line, opts.UseKakaoMarkdown)
		case reMarkdownBulletList.MatchString(line):
			lines[index] = renderMarkdownBulletListLineWithMode(line, opts.UseKakaoMarkdown)
		case reMarkdownBlockquote.MatchString(line):
			lines[index] = renderMarkdownBlockquoteLine(line, opts)
		}
	}

	if opts.UseKakaoMarkdown {
		return wrapMarkdownBlockquotesForKakao(lines)
	}

	return strings.Join(lines, "\n")
}

func renderMarkdownHeadingLine(line string, opts MarkdownOptions) string {
	parts := reMarkdownHeading.FindStringSubmatch(line)
	level := len(parts[1])
	content := strings.TrimSpace(parts[2])
	indent := strings.Repeat(" ", markdownHeadingIndent(level, opts.UseKakaoMarkdown))
	if opts.UseKakaoMarkdown {
		return "\n" + indent + "**【" + content + "】**\n"
	}
	return "\n" + indent + "【" + content + "】\n"
}

func markdownHeadingIndent(level int, kakao bool) int {
	if kakao {
		return 0
	}
	return max(0, 8-(level*2))
}

func renderMarkdownChecklistLineWithMode(line string, kakao bool) string {
	parts := reMarkdownChecklist.FindStringSubmatch(line)
	checkMark := "✖"
	if strings.EqualFold(strings.TrimSpace(parts[3]), "x") {
		checkMark = "✔"
	}
	return markdownListIndent(len(parts[1])/2, kakao) + checkMark + " " + parts[4]
}

func renderMarkdownOrderedListLineWithMode(line string, kakao bool) string {
	parts := reMarkdownOrderedList.FindStringSubmatch(line)
	return markdownListIndent(len(parts[1])/2, kakao) + parts[2] + ". " + parts[3]
}

func renderMarkdownBulletListLineWithMode(line string, kakao bool) string {
	parts := reMarkdownBulletList.FindStringSubmatch(line)
	level := len(parts[1]) / 2
	return markdownListIndent(level, kakao) + markdownBulletForLevel(level) + " " + parts[3]
}

func markdownListIndent(level int, kakao bool) string {
	if kakao {
		return strings.Repeat("　", level)
	}
	return strings.Repeat("  ", level)
}

func markdownBulletForLevel(level int) string {
	switch {
	case level <= 0:
		return "⦁"
	case level == 1:
		return "￮"
	case level == 2:
		return "▸"
	default:
		return "▹"
	}
}

func renderMarkdownBlockquoteLine(line string, opts MarkdownOptions) string {
	parts := reMarkdownBlockquote.FindStringSubmatch(line)
	depth := countMarkdownBlockquoteDepth(parts[1])
	content := strings.TrimSpace(parts[2])
	if opts.UseKakaoMarkdown {
		return strings.Repeat("  ", max(0, depth-1)) + "‖ " + content
	}
	return strings.Repeat("  ", depth) + strings.Repeat("‖ ", depth) + content
}

func countMarkdownBlockquoteDepth(prefix string) int {
	depth := 0
	for _, char := range prefix {
		if char == '>' {
			depth++
		}
	}
	return depth
}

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

func renderMarkdownEmphasis(input string, opts MarkdownOptions) string {
	if opts.UseKakaoMarkdown {
		text := replaceMarkdownKakaoEmphasis(input, reMarkdownBoldItalic)
		text = replaceMarkdownKakaoEmphasis(text, reMarkdownBold)
		return replaceMarkdownKakaoEmphasis(text, reMarkdownItalic)
	}

	text := replaceMarkdownDelimited(input, "***", func(content string) string {
		return convertMarkdownEmphasis(content, markdownBoldItalicOpen, markdownBoldItalicClose, convertMarkdownBoldItalicASCII, true)
	})
	text = replaceMarkdownDelimited(text, "___", func(content string) string {
		return convertMarkdownEmphasis(content, markdownBoldItalicOpen, markdownBoldItalicClose, convertMarkdownBoldItalicASCII, true)
	})
	text = replaceMarkdownDelimited(text, "**", func(content string) string {
		return convertMarkdownEmphasis(content, markdownBoldOpen, markdownBoldClose, convertMarkdownBoldASCII, true)
	})
	text = replaceMarkdownDelimited(text, "__", func(content string) string {
		return convertMarkdownEmphasis(content, markdownBoldOpen, markdownBoldClose, convertMarkdownBoldASCII, true)
	})
	text = replaceMarkdownDelimited(text, "*", func(content string) string {
		return convertMarkdownEmphasis(content, markdownItalicOpen, markdownItalicClose, convertMarkdownItalicASCII, false)
	})
	return replaceMarkdownDelimited(text, "_", func(content string) string {
		return convertMarkdownEmphasis(content, markdownItalicOpen, markdownItalicClose, convertMarkdownItalicASCII, false)
	})
}

const markdownZeroWidthSpace = "\u200b"

func replaceMarkdownKakaoEmphasis(input string, re *regexp.Regexp) string {
	matches := re.FindAllStringSubmatchIndex(input, -1)
	if len(matches) == 0 {
		return input
	}

	var builder strings.Builder
	last := 0
	for _, match := range matches {
		builder.WriteString(input[last:match[0]])

		delimiter := input[match[2]:match[3]]
		content := input[match[4]:match[5]]
		closing := input[match[6]:match[7]]
		if delimiter != closing {
			builder.WriteString(input[match[0]:match[1]])
			last = match[1]
			continue
		}

		builder.WriteString(formatKakaoEmphasis(delimiter, content, nextMarkdownRune(input, match[1])))
		last = match[1]
	}

	builder.WriteString(input[last:])
	return builder.String()
}

func formatKakaoEmphasis(delimiter, content string, nextChar rune) string {
	if shouldInsertKakaoZwsp(content, nextChar) {
		return delimiter + content + markdownZeroWidthSpace + delimiter
	}

	return delimiter + content + delimiter
}

func shouldInsertKakaoZwsp(content string, nextChar rune) bool {
	if nextChar == 0 || unicode.IsSpace(nextChar) || strings.HasSuffix(content, markdownZeroWidthSpace) {
		return false
	}

	last := lastVisibleMarkdownRune(content)
	return unicode.IsPunct(last) || unicode.IsSymbol(last)
}

func lastVisibleMarkdownRune(text string) rune {
	runes := []rune(text)
	for index := len(runes) - 1; index >= 0; index-- {
		if runes[index] != '\u200b' {
			return runes[index]
		}
	}

	return 0
}

func nextMarkdownRune(text string, byteIndex int) rune {
	if byteIndex >= len(text) {
		return 0
	}

	for _, char := range text[byteIndex:] {
		return char
	}

	return 0
}

func renderMarkdownLinks(input string) string {
	text := reMarkdownImage.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownImage.FindStringSubmatch(match)
		alt := strings.TrimSpace(parts[1])
		url := strings.TrimSpace(parts[2])
		if alt == "" || strings.EqualFold(alt, url) {
			return url
		}
		return alt + "( " + url + " )"
	})

	return reMarkdownLink.ReplaceAllStringFunc(text, func(match string) string {
		parts := reMarkdownLink.FindStringSubmatch(match)
		label := strings.TrimSpace(parts[1])
		url := strings.TrimSpace(parts[2])
		if label == "" || strings.EqualFold(label, url) {
			return url
		}
		return label + "( " + url + " )"
	})
}

const (
	markdownBoldOpen        = "❪"
	markdownBoldClose       = "❫"
	markdownItalicOpen      = "❬"
	markdownItalicClose     = "❭"
	markdownBoldItalicOpen  = "❮"
	markdownBoldItalicClose = "❯"
)

func convertMarkdownEmphasis(content, open, closeMark string, convert func(string) string, includeNumbers bool) string {
	converted := convert(content)
	if markdownTextIsConvertible(content, includeNumbers) {
		return converted
	}
	return open + converted + closeMark
}

func markdownTextIsConvertible(text string, includeNumbers bool) bool {
	for _, char := range text {
		if !markdownRuneIsConvertible(char, includeNumbers) {
			return false
		}
	}
	return true
}

func markdownRuneIsConvertible(char rune, includeNumbers bool) bool {
	if strings.ContainsRune(" \t\n", char) {
		return true
	}

	if unicode.IsPunct(char) || unicode.IsSymbol(char) {
		return true
	}

	if 'a' <= char && char <= 'z' {
		return true
	}

	if 'A' <= char && char <= 'Z' {
		return true
	}

	return includeNumbers && '0' <= char && char <= '9'
}

func convertMarkdownBoldASCII(text string) string {
	return convertMarkdownASCII(text, 0x1D5D4, 0x1D5EE, 0x1D7EC)
}

func convertMarkdownItalicASCII(text string) string {
	return convertMarkdownASCII(text, 0x1D608, 0x1D622, -1)
}

func convertMarkdownBoldItalicASCII(text string) string {
	return convertMarkdownASCII(text, 0x1D63C, 0x1D656, 0x1D7EC)
}

func convertMarkdownASCII(text string, upperBase, lowerBase, digitBase rune) string {
	var builder strings.Builder
	for _, char := range text {
		switch {
		case 'A' <= char && char <= 'Z':
			builder.WriteRune(upperBase + (char - 'A'))
		case 'a' <= char && char <= 'z':
			builder.WriteRune(lowerBase + (char - 'a'))
		case digitBase >= 0 && '0' <= char && char <= '9':
			builder.WriteRune(digitBase + (char - '0'))
		default:
			builder.WriteRune(char)
		}
	}
	return builder.String()
}

func replaceMarkdownDelimited(input, delimiter string, transform func(string) string) string {
	if delimiter == "" {
		return input
	}

	var builder strings.Builder
	index := 0
	for index < len(input) {
		start := findMarkdownDelimiter(input, delimiter, index, true)
		if start < 0 {
			builder.WriteString(input[index:])
			break
		}

		end := findMarkdownDelimiter(input, delimiter, start+len(delimiter), false)
		if end < 0 {
			builder.WriteString(input[index:])
			break
		}

		content := input[start+len(delimiter) : end]
		builder.WriteString(input[index:start])
		builder.WriteString(transform(content))
		index = end + len(delimiter)
	}

	return builder.String()
}

func findMarkdownDelimiter(input, delimiter string, start int, opener bool) int {
	search := start
	for search < len(input) {
		offset := strings.Index(input[search:], delimiter)
		if offset < 0 {
			return -1
		}

		pos := search + offset
		if opener {
			if isMarkdownDelimiterOpener(input, pos, len(delimiter)) {
				return pos
			}
		} else if isMarkdownDelimiterCloser(input, pos, len(delimiter)) {
			return pos
		}

		search = pos + len(delimiter)
	}

	return -1
}

func isMarkdownDelimiterOpener(input string, pos, width int) bool {
	prev := previousMarkdownRune(input, pos)
	next := nextMarkdownRune(input, pos+width)

	if next == 0 || unicode.IsSpace(next) {
		return false
	}

	return prev == 0 || unicode.IsSpace(prev) || unicode.IsPunct(prev) || unicode.IsSymbol(prev)
}

func isMarkdownDelimiterCloser(input string, pos, width int) bool {
	prev := previousMarkdownRune(input, pos)
	next := nextMarkdownRune(input, pos+width)

	if prev == 0 || unicode.IsSpace(prev) {
		return false
	}

	return next == 0 || unicode.IsSpace(next) || unicode.IsPunct(next) || unicode.IsSymbol(next)
}

func previousMarkdownRune(text string, byteIndex int) rune {
	if byteIndex <= 0 {
		return 0
	}

	runes := []rune(text[:byteIndex])
	if len(runes) == 0 {
		return 0
	}

	return runes[len(runes)-1]
}

func renderMarkdownStrike(input string) string {
	return reMarkdownStrike.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownStrike.FindStringSubmatch(match)
		var builder strings.Builder
		for _, char := range parts[1] {
			builder.WriteRune(char)
			builder.WriteRune('\u0336')
		}
		return builder.String()
	})
}

func cleanupMarkdownSpacing(input string) string {
	lines := strings.Split(input, "\n")
	for index, line := range lines {
		leading := line[:len(line)-len(strings.TrimLeft(line, " \t"))]
		body := strings.TrimRight(line[len(leading):], " \t")
		lines[index] = leading + body
	}

	result := strings.Join(lines, "\n")
	result = regexp.MustCompile(`\n{3,}`).ReplaceAllString(result, "\n\n")
	return result
}

func isMarkdownHorizontalRule(line string) bool {
	trimmed := strings.TrimSpace(line)
	if len(trimmed) < 3 {
		return false
	}

	marker := trimmed[0]
	if marker != '-' && marker != '*' && marker != '_' {
		return false
	}

	count := 0
	for _, char := range trimmed {
		if char == rune(marker) {
			count++
			continue
		}
		if !unicode.IsSpace(char) {
			return false
		}
	}

	return count >= 3
}

func firstNonEmptyString(values ...string) string {
	for _, value := range values {
		if strings.TrimSpace(value) != "" {
			return value
		}
	}
	return ""
}

func renderKakaoCodeLines(code string) string {
	lines := strings.Split(code, "\n")
	rendered := make([]string, 0, len(lines))
	reBackticks := regexp.MustCompile("`+")
	for _, line := range lines {
		if line == "" {
			rendered = append(rendered, "")
			continue
		}

		maxBackticks := 0
		for _, segment := range reBackticks.FindAllString(line, -1) {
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
