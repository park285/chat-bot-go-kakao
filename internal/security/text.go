package security

import (
	"encoding/base64"
	"errors"
	"fmt"
	"strings"
	"unicode"
	"unicode/utf8"

	"github.com/mtibben/confusables"
	"github.com/ymw0407/jamo/pkg/jamo"
	"golang.org/x/text/unicode/norm"
)

type Views struct {
	Raw    string
	Norm   string
	Joined string
}

type base64Candidate struct {
	value string
	next  int
}

var jamoTable = &unicode.RangeTable{
	R16: []unicode.Range16{
		{Lo: 0x1100, Hi: 0x11FF, Stride: 1},
		{Lo: 0x3130, Hi: 0x318F, Stride: 1},
		{Lo: 0xA960, Hi: 0xA97F, Stride: 1},
		{Lo: 0xD7B0, Hi: 0xD7FF, Stride: 1},
	},
}

var hangulTable = &unicode.RangeTable{
	R16: []unicode.Range16{
		{Lo: 0xAC00, Hi: 0xD7A3, Stride: 1},
	},
}

func normalizeViews(text string) Views {
	raw := sanitizeUTF8(text)

	raw = composeJamoSequences(raw)

	normalized := normalizeCore(raw)
	joined := joinShortSeparators(normalized, 4)

	return Views{
		Raw:    raw,
		Norm:   normalized,
		Joined: joined,
	}
}

func normalizeCore(text string) string {
	nfkcText := norm.NFKC.String(text)
	normalized := normalizeWithKoreanPreserved(nfkcText)

	normalized = stripControlChars(normalized)
	normalized = strings.ToLower(normalized)
	normalized = collapseWhitespace(normalized)

	return strings.TrimSpace(normalized)
}

func normalizeWithKoreanPreserved(text string) string {
	var (
		result          strings.Builder
		nonKoreanBuffer strings.Builder
	)

	result.Grow(len(text))

	flushNonKorean := func() {
		if nonKoreanBuffer.Len() == 0 {
			return
		}

		skeleton := confusables.Skeleton(nonKoreanBuffer.String())
		result.WriteString(norm.NFKC.String(skeleton))
		nonKoreanBuffer.Reset()
	}

	for _, r := range text {
		if unicode.Is(hangulTable, r) || unicode.Is(jamoTable, r) {
			flushNonKorean()
			result.WriteRune(r)

			continue
		}

		nonKoreanBuffer.WriteRune(r)
	}

	flushNonKorean()

	return result.String()
}

func stripControlChars(text string) string {
	var builder strings.Builder
	builder.Grow(len(text))

	for _, r := range text {
		if unicode.Is(unicode.Cf, r) || unicode.Is(unicode.Cc, r) {
			continue
		}

		builder.WriteRune(r)
	}

	return builder.String()
}

func collapseWhitespace(text string) string {
	var builder strings.Builder
	builder.Grow(len(text))

	lastSpace := false

	for _, r := range text {
		if unicode.IsSpace(r) || unicode.Is(unicode.Z, r) {
			if !lastSpace {
				builder.WriteByte(' ')

				lastSpace = true
			}

			continue
		}

		builder.WriteRune(r)

		lastSpace = false
	}

	return builder.String()
}

func sanitizeUTF8(text string) string {
	if utf8.ValidString(text) {
		return text
	}

	var builder strings.Builder
	builder.Grow(len(text))

	for text != "" {
		r, size := utf8.DecodeRuneInString(text)
		builder.WriteRune(r)

		text = text[size:]
	}

	return builder.String()
}

func joinShortSeparators(text string, maxRun int) string {
	runes := []rune(text)
	if len(runes) == 0 {
		return ""
	}

	out := make([]rune, 0, len(runes))
	for i := 0; i < len(runes); {
		next, joined := consumeSeparatorRun(runes, i, maxRun, out)
		if joined {
			i = next
			continue
		}

		if next == i {
			out = append(out, runes[i])
			i++

			continue
		}

		appendSingleSpace(&out)

		i = next
	}

	return strings.TrimSpace(string(out))
}

func consumeSeparatorRun(runes []rune, start, maxRun int, out []rune) (int, bool) {
	if !isJoinSeparator(runes[start]) {
		return start, false
	}

	end := nextSeparatorRunEnd(runes, start)
	if shouldJoinSeparatorRun(runes, start, end, maxRun) {
		return end, true
	}

	if len(out) == 0 || out[len(out)-1] != ' ' {
		return end, true
	}

	return end, true
}

func nextSeparatorRunEnd(runes []rune, start int) int {
	end := start + 1
	for end < len(runes) && isJoinSeparator(runes[end]) {
		end++
	}

	return end
}

func shouldJoinSeparatorRun(runes []rune, start, end, maxRun int) bool {
	prevWord := start > 0 && isWordish(runes[start-1])
	nextWord := end < len(runes) && isWordish(runes[end])

	return prevWord && nextWord && (end-start) <= maxRun
}

func appendSingleSpace(out *[]rune) {
	if len(*out) == 0 || (*out)[len(*out)-1] != ' ' {
		*out = append(*out, ' ')
	}
}

func isJoinSeparator(r rune) bool {
	return unicode.IsSpace(r) || unicode.Is(unicode.Z, r) || unicode.IsPunct(r) || unicode.IsSymbol(r)
}

func isWordish(r rune) bool {
	return unicode.IsLetter(r) || unicode.IsNumber(r) || unicode.IsMark(r)
}

func composeJamoSequences(text string) string {
	var (
		result     strings.Builder
		jamoBuffer strings.Builder
	)

	result.Grow(len(text))

	flushJamo := func() {
		if jamoBuffer.Len() == 0 {
			return
		}

		jamoStr := jamoBuffer.String()

		composed, err := jamo.ComposeHangeul(jamoStr)
		if err == nil && len(composed) > 0 {
			result.WriteString(composed[0])
		} else {
			result.WriteString(jamoStr)
		}

		jamoBuffer.Reset()
	}

	for _, r := range text {
		if unicode.Is(jamoTable, r) {
			jamoBuffer.WriteRune(r)
			continue
		}

		flushJamo()
		result.WriteRune(r)
	}

	flushJamo()

	return result.String()
}

func containsSuspiciousBase64(input string) bool {
	for i := 0; i < len(input); {
		match := nextBase64Candidate(input, i)
		if len(match.value) < 20 {
			i = match.next
			continue
		}

		i = match.next

		decodedBytes, err := decodeBase64Candidate(match.value)
		if err != nil {
			continue
		}

		if isReadableText(decodedBytes) {
			return true
		}
	}

	return false
}

func nextBase64Candidate(input string, start int) base64Candidate {
	if !isBase64Char(input[start]) {
		return base64Candidate{next: start + 1}
	}

	next := consumeBase64Chars(input, start)

	next = consumeBase64Padding(input, next)

	return base64Candidate{
		value: input[start:next],
		next:  next,
	}
}

func consumeBase64Chars(input string, start int) int {
	end := start
	for end < len(input) && isBase64Char(input[end]) {
		end++
	}

	return end
}

func consumeBase64Padding(input string, start int) int {
	end := start

	paddingCount := 0
	for end < len(input) && input[end] == '=' && paddingCount < 2 {
		end++

		paddingCount++
	}

	return end
}

func isBase64Char(c byte) bool {
	return (c >= 'A' && c <= 'Z') ||
		(c >= 'a' && c <= 'z') ||
		(c >= '0' && c <= '9') ||
		c == '+' || c == '/' || c == '-' || c == '_'
}

func decodeBase64Candidate(s string) ([]byte, error) {
	if s == "" {
		return nil, errors.New("base64 decode: empty input")
	}

	var lastErr error

	for _, encoding := range candidateBase64Encodings(s) {
		decoded, err := encoding.DecodeString(s)
		if err == nil {
			return decoded, nil
		}

		lastErr = err
	}

	return nil, fmt.Errorf("base64 decode: %w", lastErr)
}

func candidateBase64Encodings(s string) []*base64.Encoding {
	hasPadding := strings.ContainsRune(s, '=')
	hasURLAlphabet := strings.ContainsAny(s, "-_")
	hasStdAlphabet := strings.ContainsAny(s, "+/")

	if hasPadding {
		if hasURLAlphabet && !hasStdAlphabet {
			return []*base64.Encoding{
				base64.URLEncoding.Strict(),
				base64.StdEncoding.Strict(),
			}
		}

		return []*base64.Encoding{
			base64.StdEncoding.Strict(),
			base64.URLEncoding.Strict(),
		}
	}

	if hasURLAlphabet && !hasStdAlphabet {
		return []*base64.Encoding{
			base64.RawURLEncoding.Strict(),
			base64.RawStdEncoding.Strict(),
			base64.URLEncoding.Strict(),
			base64.StdEncoding.Strict(),
		}
	}

	return []*base64.Encoding{
		base64.RawStdEncoding.Strict(),
		base64.StdEncoding.Strict(),
		base64.RawURLEncoding.Strict(),
		base64.URLEncoding.Strict(),
	}
}

func isReadableText(data []byte) bool {
	n := len(data)
	if n == 0 {
		return false
	}

	printableCount := 0
	totalChars := 0

	i := 0
	for i < n {
		r, size := utf8.DecodeRune(data[i:])
		if r == utf8.RuneError && size == 1 {
			return false
		}

		i += size
		totalChars++

		if unicode.IsPrint(r) || unicode.IsSpace(r) {
			printableCount++
		}
	}

	return totalChars > 0 && printableCount*100 > totalChars*90
}
