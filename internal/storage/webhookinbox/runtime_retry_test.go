package webhookinbox

import (
	"testing"
	"time"

	"github.com/stretchr/testify/require"
)

func TestRuntimeRetryDelayDoublesFromBaseAndCapsAt256x(t *testing.T) {
	t.Parallel()

	runtime := &Runtime{config: RuntimeConfig{RetryBaseDelay: time.Second}}

	for _, test := range []struct {
		attempt int
		want    time.Duration
	}{
		{attempt: 0, want: time.Second},
		{attempt: 1, want: time.Second},
		{attempt: 2, want: 2 * time.Second},
		{attempt: 9, want: 256 * time.Second},
		{attempt: 10, want: 256 * time.Second},
	} {
		require.Equal(t, test.want, runtime.retryDelay(test.attempt), "attempt %d", test.attempt)
	}
}
