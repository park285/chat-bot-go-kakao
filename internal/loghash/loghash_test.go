package loghash

import "testing"

func TestHasherDeterministicForSameKey(t *testing.T) {
	t.Parallel()

	h := New([]byte("key-one"))
	if got, want := h.Hash("부당해고"), h.Hash("부당해고"); got != want {
		t.Fatalf("same key+input not deterministic: %q != %q", got, want)
	}

	other := New([]byte("key-one"))
	if got, want := h.Hash("부당해고"), other.Hash("부당해고"); got != want {
		t.Fatalf("equal keys diverged: %q != %q", got, want)
	}
}

func TestHasherDiffersByKey(t *testing.T) {
	t.Parallel()

	a := New([]byte("key-one"))
	b := New([]byte("key-two"))

	if a.Hash("부당해고") == b.Hash("부당해고") {
		t.Fatal("different keys produced the same hash; HMAC key is not applied")
	}
}

func TestHasherNormalizesAndShortCircuitsEmpty(t *testing.T) {
	t.Parallel()

	h := New([]byte("key"))

	if got, want := h.Hash("  부당  해고 "), h.Hash("부당 해고"); got != want {
		t.Fatalf("normalization mismatch: %q != %q", got, want)
	}

	for _, blank := range []string{"", "   ", "\n\t "} {
		if got := h.Hash(blank); got != "" {
			t.Fatalf("Hash(%q) = %q, want empty", blank, got)
		}
	}
}

func TestHashLengthMatchesSHA256Hex(t *testing.T) {
	t.Parallel()

	if got := len(New([]byte("key")).Hash("부당해고")); got != 64 {
		t.Fatalf("hash hex length = %d, want 64", got)
	}
}

func TestFromEnvUsesConfiguredKey(t *testing.T) {
	t.Setenv(KeyEnv, "operator-supplied-key")

	a := fromEnv()
	b := fromEnv()

	if got, want := a.Hash("부당해고"), b.Hash("부당해고"); got != want {
		t.Fatalf("configured key not deterministic across constructions: %q != %q", got, want)
	}

	if got, want := a.Hash("부당해고"), New([]byte("operator-supplied-key")).Hash("부당해고"); got != want {
		t.Fatalf("fromEnv ignored configured key: %q != %q", got, want)
	}
}

func TestFromEnvRandomWhenUnset(t *testing.T) {
	t.Setenv(KeyEnv, "")

	a := fromEnv()
	b := fromEnv()

	if a.Hash("부당해고") == b.Hash("부당해고") {
		t.Fatal("unset key produced a stable hash; expected a process-random key per construction")
	}

	if a.Hash("부당해고") == "" {
		t.Fatal("unset key produced an empty hash; expected a usable random-keyed hash")
	}
}
