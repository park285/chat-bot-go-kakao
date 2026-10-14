package config

import (
	"strings"
	"testing"
)

func TestParseModelContextWindowsValid(t *testing.T) {
	t.Parallel()

	got, err := parseModelContextWindows(" GPT-5.3-CODEX-SPARK=222222 , custom-model=654321 ")
	if err != nil {
		t.Fatalf("parseModelContextWindows returned error: %v", err)
	}

	if got["gpt-5.3-codex-spark"] != 222222 || got["custom-model"] != 654321 {
		t.Fatalf("parseModelContextWindows = %#v, want normalized keys with positive windows", got)
	}
}

func TestParseModelContextWindowsEmptyReturnsNoOverrides(t *testing.T) {
	t.Parallel()

	got, err := parseModelContextWindows("   ")
	if err != nil || len(got) != 0 {
		t.Fatalf("parseModelContextWindows(empty) = (%#v, %v), want (empty map, nil)", got, err)
	}
}

func TestParseModelContextWindowsRejectsMalformed(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name string
		raw  string
	}{
		{name: "missing separator", raw: "gpt-5.3"},
		{name: "empty key", raw: "=272000"},
		{name: "non numeric window", raw: "gpt-5.3=abc"},
		{name: "zero window", raw: "gpt-5.3=0"},
		{name: "negative window", raw: "gpt-5.3=-1"},
		{name: "one bad entry among good", raw: "gpt-5.3=272000,gpt-5.4=nope"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if _, err := parseModelContextWindows(tc.raw); err == nil {
				t.Fatalf("parseModelContextWindows(%q) = nil error, want rejection", tc.raw)
			}
		})
	}
}

func TestParseModelContextWindowFallback(t *testing.T) {
	t.Parallel()

	if got, err := parseModelContextWindowFallback(" 54321 "); err != nil || got != 54321 {
		t.Fatalf("parseModelContextWindowFallback(54321) = (%d, %v), want (54321, nil)", got, err)
	}

	if got, err := parseModelContextWindowFallback(""); err != nil || got != 0 {
		t.Fatalf("parseModelContextWindowFallback(empty) = (%d, %v), want (0, nil)", got, err)
	}

	for _, raw := range []string{"abc", "0", "-5"} {
		if _, err := parseModelContextWindowFallback(raw); err == nil {
			t.Fatalf("parseModelContextWindowFallback(%q) = nil error, want rejection", raw)
		}
	}
}

// TestParseModelContextWindowsRejectsGPT56Override는 고정 window인 gpt-5.6 계열 override가 조용히 무시되지 않고
// config 로드에서 거절되는지 고정한다. 이전에는 resolver가 override를 받아 두고 Lookup에서 무시했다.
func TestParseModelContextWindowsRejectsGPT56Override(t *testing.T) {
	t.Parallel()

	for _, raw := range []string{"gpt-5.6-terra=372000", " GPT-5.6-SOL=300000 ", "custom-model=128000,gpt-5.6-future=500000"} {
		_, err := parseModelContextWindows(raw)
		if err == nil || !strings.Contains(err.Error(), "gpt-5.6 context window is fixed") {
			t.Fatalf("parseModelContextWindows(%q) error = %v, want gpt-5.6 override rejection", raw, err)
		}
	}
}

// Claude 계열은 공급자 1M 지원과 무관하게 300k로 고정하므로 override를 기동 단계에서 거절한다.
func TestParseModelContextWindowsRejectsClaudeOverride(t *testing.T) {
	t.Parallel()

	for _, raw := range []string{"claude-opus-5-5=1000000", " CLAUDE-SONNET-5-5=200000 ", "custom-model=128000,claude-haiku-5-5=500000"} {
		_, err := parseModelContextWindows(raw)
		if err == nil || !strings.Contains(err.Error(), "claude context window is fixed") {
			t.Fatalf("parseModelContextWindows(%q) error = %v, want claude override rejection", raw, err)
		}
	}
}
