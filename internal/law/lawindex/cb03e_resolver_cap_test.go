package lawindex

import (
	"strings"
	"testing"
	"time"
)

func TestCB03eResolverLongQueryDoesNotExplode_855683ff(t *testing.T) {
	t.Parallel()

	resolver := NewResolver(&Index{Aliases: map[string][]string{}})

	longQuery := strings.Repeat("단어 ", 5000)

	done := make(chan struct{})

	go func() {
		_ = resolver.Resolve(longQuery)

		close(done)
	}()

	select {
	case <-done:
	case <-time.After(2 * time.Second):
		t.Fatal("Resolve did not bound work for a long query (quadratic CPU DoS)")
	}
}

func TestCB03eResolverWordCapConstant_855683ff(t *testing.T) {
	t.Parallel()

	if maxResolverWords <= 0 || maxResolverWords > 64 {
		t.Fatalf("maxResolverWords = %d, want a small positive cap", maxResolverWords)
	}
}
