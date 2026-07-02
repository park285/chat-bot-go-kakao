package agentmemory

import (
	"testing"
	"time"
)

func TestPruneLoopDisabledIsNoOp(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name string
		loop PruneLoop
	}{
		{"zero retention", PruneLoop{Store: &Store{}, Retention: 0, Interval: time.Hour}},
		{"zero interval", PruneLoop{Store: &Store{}, Retention: time.Hour, Interval: 0}},
		{"nil store", PruneLoop{Store: nil, Retention: time.Hour, Interval: time.Hour}},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			done := make(chan struct{})

			go func() {
				tc.loop.Run(t.Context())
				close(done)
			}()

			select {
			case <-done:
			case <-time.After(2 * time.Second):
				t.Fatal("Run did not return for disabled loop")
			}
		})
	}
}
