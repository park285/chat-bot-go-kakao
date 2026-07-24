package config

import "testing"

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
