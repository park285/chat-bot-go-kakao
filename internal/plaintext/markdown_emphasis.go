//nolint:nlreturn,wsl_v5 // 원본 markdown helper 규칙을 파일 분리 후에도 보존한다.
package plaintext

import (
	"regexp"
	"slices"
	"strings"
	"unicode"
	"unicode/utf8"
)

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
	for _, r := range slices.Backward(runes) {
		if r != '\u200b' {
			return r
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
	if byteIndex > len(text) {
		byteIndex = len(text)
	}

	if byteIndex <= 0 {
		return 0
	}

	r, size := utf8.DecodeLastRuneInString(text[:byteIndex])
	if size == 0 {
		return 0
	}

	return r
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
