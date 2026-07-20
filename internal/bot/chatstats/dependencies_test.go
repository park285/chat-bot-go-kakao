package chatstats

import (
	"testing"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestTruncatedHash(t *testing.T) {
	t.Parallel()

	if got, want := bottypes.TruncatedHash("abc"), "ba7816bf8f01cfea414140de5dae2223"; got != want {
		t.Fatalf("bottypes.TruncatedHash(abc) = %q, want %q", got, want)
	}

	if got, want := bottypes.TruncatedHash(""), "e3b0c44298fc1c149afbf4c8996fb924"; got != want {
		t.Fatalf("bottypes.TruncatedHash(empty) = %q, want %q", got, want)
	}

	if bottypes.TruncatedHash(" abc ") == bottypes.TruncatedHash("abc") {
		t.Fatal("bottypes.TruncatedHash(padded) must differ from bottypes.TruncatedHash(trimmed)")
	}
}
