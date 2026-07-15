package websearch

import (
	"encoding/base64"
	"encoding/hex"
	"errors"
	"net/url"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func TestResearchBlocksComposedProtectedCopyBeforeSynthesis(t *testing.T) {
	t.Parallel()

	const protected = "internal boundary"

	plain := "internal" + strings.Repeat("-", 5) + "boundary"
	jsonEscaped := "internal" + strings.Repeat(`\u002d`, 5) + "boundary"
	tests := map[string]string{
		"JSON escape":          jsonEscaped,
		"HTML entity":          "internal" + strings.Repeat("&#45;", 5) + "boundary",
		"hex":                  "hex: " + spacedHexForResearchTest(plain),
		"base64 then percent":  base64.StdEncoding.EncodeToString([]byte(url.QueryEscape(plain))),
		"base64 then JSON":     base64.StdEncoding.EncodeToString([]byte(jsonEscaped)),
		"percent then JSON":    url.QueryEscape(jsonEscaped),
		"format-separated run": "internal--\u200d---boundary",
	}

	for name, encoded := range tests {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			raw := `{"schema_version":1,"queries":["current topic"],"sources":[{"title":"Official source","url":"https://www.iana.org/domains/reserved","excerpt":"` + encoded + `"}]}`
			generator := &researchTestGenerator{result: cliproxy.CompletionResult{Text: raw}}
			pipeline := newResearchTestPipeline(t, generator, &researchTestGuard{}, &researchTestMetrics{}, protected)

			message, err := pipeline.Research(t.Context(), "current topic")
			if !errors.Is(err, ErrOutputBlocked) {
				t.Fatalf("Research() error = %v, want %v", err, ErrOutputBlocked)
			}

			if message != FailureSynthesisMessage() || strings.Contains(message.Content, "internal") {
				t.Fatalf("protected output reached synthesis: %#v", message)
			}
		})
	}
}

func spacedHexForResearchTest(text string) string {
	raw := hex.EncodeToString([]byte(text))
	pairs := make([]string, 0, len(raw)/2)

	for i := 0; i < len(raw); i += 2 {
		pairs = append(pairs, raw[i:i+2])
	}

	return strings.Join(pairs, " ")
}
