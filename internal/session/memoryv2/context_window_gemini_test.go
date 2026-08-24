package memoryv2

import "testing"

func TestContextWindowResolverKnowsGemini3Family(t *testing.T) {
	t.Parallel()

	resolver := NewContextWindowResolver(nil, 0)

	for _, model := range []string{"gemini-3.7-flash", "gemini-3.5-flash", "gemini-3.1-pro-preview", " GEMINI-3.7-FLASH "} {
		window, source := resolver.Lookup(model)
		if window != contextWindowGemini3 || source != ContextWindowSourceKnown {
			t.Fatalf("Lookup(%q) = (%d, %s), want (%d, known)", model, window, source, contextWindowGemini3)
		}
	}
}

func TestContextWindowResolverKeepsGeminiClaudeAliasWindow(t *testing.T) {
	t.Parallel()

	resolver := NewContextWindowResolver(nil, 0)

	for _, model := range []string{"gemini-claude-opus-4-1", "gemini-claude-sonnet-4-5"} {
		window, source := resolver.Lookup(model)
		if window != 200000 || source != ContextWindowSourceKnown {
			t.Fatalf("Lookup(%q) = (%d, %s), want (200000, known)", model, window, source)
		}
	}
}
