package memoryv2

import "testing"

const (
	whitespaceOnlyTestValue = "   "
	testContextWindow       = 32000
)

func TestLookupContextWindowKnownModelFamilies(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		model string
		want  int
	}{
		{name: "claude opus prefix", model: "claude-opus-4-1-20260514", want: 200000},
		{name: "claude sonnet prefix", model: "claude-sonnet-4-5-20260601", want: 200000},
		{name: "gemini claude sonnet prefix", model: "gemini-claude-sonnet-4-5", want: 200000},
		{name: "gpt codex spark exact", model: "gpt-5.3-codex-spark", want: 272000},
		{name: "gpt codex spark trimmed case", model: " GPT-5.3-CODEX-SPARK ", want: 272000},
		{name: "gpt 5.6 sol exact", model: "gpt-5.6-sol", want: 257000},
		{name: "gpt 5.6 terra exact", model: "gpt-5.6-terra", want: 257000},
		{name: "gpt 5.6 luna exact", model: "gpt-5.6-luna", want: 257000},
		{name: "gpt 5.6 prefix", model: "gpt-5.6-future-variant", want: 257000},
	}

	resolver := NewContextWindowResolver(nil, 0)

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got, source := resolver.Lookup(tt.model)
			if got != tt.want || source != ContextWindowSourceKnown {
				t.Fatalf("Lookup(%q) = (%d, %q), want (%d, %q)", tt.model, got, source, tt.want, ContextWindowSourceKnown)
			}
		})
	}
}

func TestContextWindowResolverUsesOverride(t *testing.T) {
	t.Parallel()

	resolver := NewContextWindowResolver(map[string]int{
		"gpt-5.6-terra":       372000,
		"gpt-5.3-codex-spark": 123456,
		"claude-opus-4-1":     654321,
	}, 0)

	tests := []struct {
		name  string
		model string
		want  int
	}{
		{name: "exact override beats known model", model: "gpt-5.3-codex-spark", want: 123456},
		{name: "case insensitive override", model: " CLAUDE-OPUS-4-1 ", want: 654321},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got, source := resolver.Lookup(tt.model)
			if got != tt.want || source != ContextWindowSourceOverride {
				t.Fatalf("Lookup(%q) = (%d, %q), want (%d, %q)", tt.model, got, source, tt.want, ContextWindowSourceOverride)
			}
		})
	}
}

func TestContextWindowResolverGPT56CannotBeOverridden(t *testing.T) {
	t.Parallel()

	resolver := NewContextWindowResolver(map[string]int{
		"gpt-5.6-terra": 372000,
		"gpt-5.3":       123456,
	}, 0)

	window, source := resolver.Lookup("gpt-5.6-terra")
	if window != contextWindowGPT56 || source != ContextWindowSourceKnown {
		t.Fatalf("Lookup(gpt-5.6-terra) = (%d, %q), want (%d, %q)", window, source, contextWindowGPT56, ContextWindowSourceKnown)
	}

	window, source = resolver.Lookup("gpt-5.3")
	if window != 123456 || source != ContextWindowSourceOverride {
		t.Fatalf("Lookup(gpt-5.3) = (%d, %q), want (123456, %q)", window, source, ContextWindowSourceOverride)
	}
}

func TestContextWindowResolverUnknownModelFallbackZeroReturnsZero(t *testing.T) {
	t.Parallel()

	resolver := NewContextWindowResolver(nil, 0)

	for _, model := range []string{"unknown-model", "", whitespaceOnlyTestValue} {
		got, source := resolver.Lookup(model)
		if got != 0 {
			t.Fatalf("Lookup(%q) = (%d, %q), want (0, %q)", model, got, source, ContextWindowSourceFallback)
		}

		if source != ContextWindowSourceFallback {
			t.Fatalf("Lookup(%q) source = %q, want %q", model, source, ContextWindowSourceFallback)
		}
	}
}

func TestContextWindowResolverUnknownModelUsesExplicitFallback(t *testing.T) {
	t.Parallel()

	resolver := NewContextWindowResolver(nil, 54321)

	got, source := resolver.Lookup("unknown-model")
	if got != 54321 || source != ContextWindowSourceFallback {
		t.Fatalf("Lookup(unknown-model) = (%d, %q), want (54321, %q)", got, source, ContextWindowSourceFallback)
	}

	got, source = resolver.Lookup("")
	if got != 54321 || source != ContextWindowSourceFallback {
		t.Fatalf("Lookup(empty) = (%d, %q), want (54321, %q)", got, source, ContextWindowSourceFallback)
	}
}
