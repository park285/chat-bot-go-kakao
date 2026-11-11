package app

import (
	"context"
	"log/slog"
	"testing"
	"time"
)

func TestAnalyticsPruneLoopPrunesAtStartAndEachInterval(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name     string
		interval time.Duration
		prunes   int
	}{
		{name: "start", interval: time.Hour, prunes: 1},
		{name: "interval", interval: time.Millisecond, prunes: 2},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			ctx, cancel := context.WithCancel(t.Context())
			pruned := make(chan struct{}, tc.prunes)
			done := make(chan struct{})

			go func() {
				defer close(done)

				runAnalyticsPruneLoop(ctx, tc.interval, func(context.Context) error {
					select {
					case pruned <- struct{}{}:
					default:
					}

					return nil
				}, slog.New(slog.DiscardHandler))
			}()

			for range tc.prunes {
				select {
				case <-pruned:
				case <-time.After(5 * time.Second):
					t.Fatal("analytics prune loop did not prune")
				}
			}

			cancel()
			<-done
		})
	}
}
