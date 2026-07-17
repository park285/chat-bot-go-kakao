package chatstats

import "testing"

func TestTruncatedHash(t *testing.T) {
	t.Parallel()

	if got, want := truncatedHash("abc"), "ba7816bf8f01cfea414140de5dae2223"; got != want {
		t.Fatalf("truncatedHash(abc) = %q, want %q", got, want)
	}

	if got, want := truncatedHash(""), "e3b0c44298fc1c149afbf4c8996fb924"; got != want {
		t.Fatalf("truncatedHash(empty) = %q, want %q", got, want)
	}

	if truncatedHash(" abc ") == truncatedHash("abc") {
		t.Fatal("truncatedHash(padded) must differ from truncatedHash(trimmed)")
	}
}
