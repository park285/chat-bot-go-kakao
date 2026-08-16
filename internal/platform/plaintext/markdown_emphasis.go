package plaintext

import (
	"regexp"
	"slices"
	"strings"
	"unicode"
)

func renderMarkdownEmphasis(input string) string {
	text := replaceMarkdownKakaoEmphasis(input, reMarkdownBoldItalic)

	text = replaceMarkdownKakaoEmphasis(text, reMarkdownBold)

	return replaceMarkdownKakaoEmphasis(text, reMarkdownItalic)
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
	for _, r := range slices.Backward([]rune(text)) {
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
