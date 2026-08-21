package memoryv2

import "testing"

func TestContextWindowResolverKnowsDeepSeekV4(t *testing.T) {
	t.Parallel()

	resolver := NewContextWindowResolver(nil, 0)

	for _, model := range []string{"deepseek-v4-flash-vision-exp", "deepseek-v4-pro", "DeepSeek-V4-Flash"} {
		window, source := resolver.Lookup(model)
		if window != 1000000 || source != ContextWindowSourceKnown {
			t.Fatalf("Lookup(%q) = (%d, %s), want (1000000, known)", model, window, source)
		}
	}
}
