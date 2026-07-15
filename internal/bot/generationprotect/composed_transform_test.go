package generationprotect

import (
	"encoding/base64"
	"encoding/hex"
	"errors"
	"net/url"
	"strings"
	"testing"

	outputguard "github.com/park285/shared-go/pkg/outputguard"
)

func TestGenerationProtectionBlocksComposedProtectedCopy(t *testing.T) {
	t.Parallel()

	const protected = "internal boundary"

	plain := "internal" + strings.Repeat("-", 5) + "boundary"
	jsonEscaped := "internal" + strings.Repeat(`\u002d`, 5) + "boundary"
	tests := map[string]string{
		"JSON escape":             jsonEscaped,
		"HTML entity":             "internal" + strings.Repeat("&#45;", 5) + "boundary",
		"hex":                     "hex: " + spacedHexForProtectionTest(plain),
		"base64 then percent":     base64.StdEncoding.EncodeToString([]byte(url.QueryEscape(plain))),
		"base64 then JSON":        base64.StdEncoding.EncodeToString([]byte(jsonEscaped)),
		"percent then JSON":       url.QueryEscape(jsonEscaped),
		"format-separated run":    "internal--\u200d---boundary",
		"combining-separated run": "internal--\u0301---boundary",
	}

	protection, err := NewFromInstructionTexts(protected)
	if err != nil {
		t.Fatalf("NewFromInstructionTexts() error = %v", err)
	}

	for name, output := range tests {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			if err := protection.Validate(output); !errors.Is(err, outputguard.ErrRestrictedGeneratedText) {
				t.Fatalf("Validate(%q) error = %v, want %v", output, err, outputguard.ErrRestrictedGeneratedText)
			}
		})
	}

	if err := protection.Validate("internal public boundary"); err != nil {
		t.Fatalf("intervening-word control error = %v", err)
	}
}

func spacedHexForProtectionTest(text string) string {
	raw := hex.EncodeToString([]byte(text))
	pairs := make([]string, 0, len(raw)/2)

	for i := 0; i < len(raw); i += 2 {
		pairs = append(pairs, raw[i:i+2])
	}

	return strings.Join(pairs, " ")
}
