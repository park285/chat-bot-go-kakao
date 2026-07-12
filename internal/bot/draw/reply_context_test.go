package draw

import (
	"context"
	"errors"
	"testing"
)

func TestReplyContextPreservesJobCancellation(t *testing.T) {
	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	if err := replyContext(ctx).Err(); !errors.Is(err, context.Canceled) {
		t.Fatalf("replyContext().Err() = %v, want context.Canceled", err)
	}
}
