package app

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestReadyCacheWarmInterval(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name string
		ttl  time.Duration
		want time.Duration
	}{
		{"second halves to 500ms", time.Second, 500 * time.Millisecond},
		{"two seconds halves to one", 2 * time.Second, time.Second},
		{"sub-2ns falls back to ttl", time.Nanosecond, time.Nanosecond},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := readyCacheWarmInterval(tc.ttl); got != tc.want {
				t.Fatalf("readyCacheWarmInterval(%v) = %v, want %v", tc.ttl, got, tc.want)
			}
		})
	}
}

func TestWarmReadyCacheOnceAlwaysRecomputes(t *testing.T) {
	t.Parallel()

	app := &App{
		cfg:        &config.Config{ObservabilityConfig: config.ObservabilityConfig{ReadyCacheTTL: time.Second}},
		readyCache: newReadyStatusCache(time.Second),
	}

	app.readyCache.Store(time.Now().UTC(), admin.DependencyStatus{Valkey: true, Iris: true}, nil)

	app.warmReadyCacheOnce(t.Context())

	deps, problems, ok := app.readyCache.Load(time.Now().UTC())
	if !ok {
		t.Fatal("cache not warm after warmReadyCacheOnce")
	}

	if deps.Valkey || deps.Iris {
		t.Fatalf("stale healthy deps survived warm; want recomputed nil-dep status, got %+v", deps)
	}

	if len(problems) == 0 {
		t.Fatal("expected recomputed problems for nil dependencies, got none")
	}
}

func TestRunReadyCacheWarmLoopWarmsImmediatelyThenStops(t *testing.T) {
	t.Parallel()

	calls := 0

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	done := make(chan struct{})

	go func() {
		defer close(done)

		runReadyCacheWarmLoop(ctx, time.Hour, func(context.Context) { calls++ })
	}()

	<-done

	if calls != 1 {
		t.Fatalf("warm calls = %d, want 1 (immediate warm then stop on canceled ctx)", calls)
	}
}
