package bot

import "testing"

func TestTruncatedHash(t *testing.T) {
	t.Parallel()

	if got := truncatedHash(""); got != "" {
		t.Fatalf("truncatedHash(empty) = %q, want empty", got)
	}

	if got := truncatedHash("   "); got != "" {
		t.Fatalf("truncatedHash(blank) = %q, want empty", got)
	}

	if got, want := truncatedHash(" a  b "), "c8687a08aa5d6ed2044328fa6a697ab8"; got != want {
		t.Fatalf("truncatedHash(padded) = %q, want %q", got, want)
	}

	if got, want := truncatedHash("a b"), truncatedHash(" a  b "); got != want {
		t.Fatalf("truncatedHash normalization mismatch: %q != %q", got, want)
	}
}
