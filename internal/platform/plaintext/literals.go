package plaintext

import (
	"strings"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func protectCodeFences(input string, store *markdownPlaceholderStore, format func(kakaoformat.CodeRange, string) string) string {
	var output strings.Builder

	last := 0

	for _, code := range kakaoformat.CodeRanges(input) {
		if !code.Block {
			continue
		}

		output.WriteString(input[last:code.Start])

		value := input[code.Start:code.End]
		if format != nil && code.Fenced && !code.Container {
			value = format(code, input)
		}

		output.WriteString(store.Put(strings.TrimSuffix(value, "\n")))

		if strings.HasSuffix(input[code.Start:code.End], "\n") {
			output.WriteByte('\n')
		}

		last = code.End
	}

	output.WriteString(input[last:])

	return output.String()
}

func protectInlineCodeSpans(input string, store *markdownPlaceholderStore) string {
	var output strings.Builder

	last := 0

	for _, code := range kakaoformat.CodeRanges(input) {
		if code.Block {
			continue
		}

		output.WriteString(input[last:code.Start])
		output.WriteString(store.Put(input[code.Start:code.End]))

		last = code.End
	}

	output.WriteString(input[last:])

	return output.String()
}

func isEscaped(input string, index int) bool {
	count := 0

	for index--; index >= 0 && input[index] == '\\'; index-- {
		count++
	}

	return count%2 != 0
}
