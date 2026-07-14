package generationprotect

import (
	"encoding/base64"
	"errors"
	"fmt"
	"net/url"
	"strings"
	"unicode"
	"unicode/utf8"

	outputguard "github.com/park285/shared-go/pkg/outputguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

var ErrGenerationProtectionUnavailable = errors.New("generation protection unavailable")

type GenerationProtection struct {
	guard              *outputguard.BoundGuard
	protectedTextCount int
}

func NewGenerationProtection(messages []cliproxy.Message) (GenerationProtection, error) {
	protected := make([]string, 0, len(messages))
	for _, message := range messages {
		role := strings.ToLower(strings.TrimSpace(message.Role))
		if role != "system" && role != "developer" {
			continue
		}

		if strings.TrimSpace(message.Content) != "" {
			protected = append(protected, message.Content)
		}
	}

	protection, err := NewFromInstructionTexts(protected...)
	if err != nil {
		return GenerationProtection{}, fmt.Errorf("create generation protection from instruction messages: %w", err)
	}

	return protection, nil
}

func NewFromInstructionTexts(protectedTexts ...string) (GenerationProtection, error) {
	protected := make([]string, 0, len(protectedTexts))
	for _, text := range protectedTexts {
		if strings.TrimSpace(text) != "" {
			protected = append(protected, text)
		}
	}

	if len(protected) == 0 {
		return GenerationProtection{}, ErrGenerationProtectionUnavailable
	}

	guard, err := outputguard.NewGuard().Bind(protected)
	if err != nil {
		return GenerationProtection{}, ErrGenerationProtectionUnavailable
	}

	return GenerationProtection{guard: guard, protectedTextCount: len(protected)}, nil
}

func (p GenerationProtection) Validate(text string) error {
	if p.guard == nil || p.protectedTextCount == 0 {
		return ErrGenerationProtectionUnavailable
	}

	if err := p.guard.Validate(text); err != nil {
		return fmt.Errorf("validate generated text with request protection: %w", err)
	}

	if projected := joinLongInterwordSeparators(text); projected != text {
		if err := p.guard.Validate(projected); err != nil {
			return fmt.Errorf("validate projected generated text with request protection: %w", err)
		}
	}

	for _, candidate := range longSeparatorDecodeCandidates(text) {
		projected := joinLongInterwordSeparators(candidate)
		if projected == candidate {
			continue
		}

		if err := p.guard.Validate(projected); err != nil {
			return fmt.Errorf("validate projected decoded generated text with request protection: %w", err)
		}
	}

	return nil
}

func joinLongInterwordSeparators(text string) string {
	var joined strings.Builder

	written := 0
	previousWord := false

	for i := 0; i < len(text); {
		value, size := utf8.DecodeRuneInString(text[i:])
		if !isJoinSeparator(value) {
			previousWord = isWordish(value)

			i += size

			continue
		}

		separatorEnd, separatorCount := separatorRunEnd(text, i)

		if previousWord && separatorEnd < len(text) && separatorCount > 4 {
			next, _ := utf8.DecodeRuneInString(text[separatorEnd:])
			if isWordish(next) {
				if joined.Cap() == 0 {
					joined.Grow(len(text))
				}

				joined.WriteString(text[written:i])

				written = separatorEnd
			}
		}

		i = separatorEnd
		previousWord = false
	}

	if written == 0 {
		return text
	}

	joined.WriteString(text[written:])

	return joined.String()
}

func separatorRunEnd(text string, start int) (int, int) {
	end := start
	count := 0

	for end < len(text) {
		value, size := utf8.DecodeRuneInString(text[end:])
		if !isJoinSeparator(value) {
			break
		}

		end += size
		count++
	}

	return end, count
}

func isJoinSeparator(value rune) bool {
	return unicode.IsSpace(value) || unicode.Is(unicode.Z, value) || unicode.IsPunct(value) || unicode.IsSymbol(value)
}

func isWordish(value rune) bool {
	return unicode.IsLetter(value) || unicode.IsNumber(value) || unicode.IsMark(value)
}

const (
	maxCompatibilityCandidates     = 8
	maxCompatibilityCandidateBytes = 8 << 10
	maxCompatibilityTotalBytes     = 16 << 10
	maxCompatibilityScans          = 64
)

type decodeCandidateCollector struct {
	source     string
	candidates []string
	totalBytes int
}

func longSeparatorDecodeCandidates(text string) []string {
	collector := decodeCandidateCollector{source: text}
	scanBase64Candidates(text, &collector)

	if len(text) <= 3*maxCompatibilityCandidateBytes && strings.Contains(text, "%") {
		candidate, err := url.QueryUnescape(text)
		collector.add(candidate, err == nil)
	}

	return collector.candidates
}

func scanBase64Candidates(text string, collector *decodeCandidateCollector) {
	scans := 0

	for offset := 0; offset < len(text) && scans < maxCompatibilityScans && !collector.full(); {
		candidate, next := nextBase64Token(text, offset)

		offset = next

		if len(candidate) < 20 {
			continue
		}

		scans++

		if len(candidate) > base64.StdEncoding.EncodedLen(maxCompatibilityCandidateBytes) {
			continue
		}

		decoded, ok := decodeBase64(candidate)
		collector.add(decoded, ok)
	}
}

func nextBase64Token(text string, start int) (string, int) {
	if !isBase64Char(text[start]) {
		return "", start + 1
	}

	end := start
	for end < len(text) && isBase64Char(text[end]) {
		end++
	}

	for padding := 0; end < len(text) && text[end] == '=' && padding < 2; padding++ {
		end++
	}

	return text[start:end], end
}

func (c *decodeCandidateCollector) add(candidate string, ok bool) {
	if !ok || candidate == "" || candidate == c.source || c.full() ||
		len(candidate) > maxCompatibilityCandidateBytes ||
		c.totalBytes+len(candidate) > maxCompatibilityTotalBytes {
		return
	}

	c.candidates = append(c.candidates, candidate)

	c.totalBytes += len(candidate)
}

func (c *decodeCandidateCollector) full() bool {
	return len(c.candidates) == maxCompatibilityCandidates
}

func decodeBase64(text string) (string, bool) {
	for _, encoding := range []*base64.Encoding{
		base64.RawStdEncoding.Strict(), base64.StdEncoding.Strict(),
		base64.RawURLEncoding.Strict(), base64.URLEncoding.Strict(),
	} {
		decoded, err := encoding.DecodeString(text)
		if err == nil {
			return string(decoded), true
		}
	}

	return "", false
}

func isBase64Char(value byte) bool {
	return value >= 'A' && value <= 'Z' || value >= 'a' && value <= 'z' || value >= '0' && value <= '9' ||
		value == '+' || value == '/' || value == '-' || value == '_'
}

func (p GenerationProtection) ProtectedTextCount() int {
	return p.protectedTextCount
}
