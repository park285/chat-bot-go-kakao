package agentmemory

import (
	"os"
	"strings"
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

func TestClampPruneRetention(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name string
		in   time.Duration
		want time.Duration
	}{
		{"below minimum clamps up", 30 * time.Minute, MinPruneRetention},
		{"just below minimum clamps up", MinPruneRetention - time.Nanosecond, MinPruneRetention},
		{"exactly minimum kept", MinPruneRetention, MinPruneRetention},
		{"above minimum kept", 180 * 24 * time.Hour, 180 * 24 * time.Hour},
		{"zero stays disabled", 0, 0},
		{"negative stays disabled", -time.Hour, -time.Hour},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := clampPruneRetention(tc.in); got != tc.want {
				t.Fatalf("clampPruneRetention(%v) = %v, want %v", tc.in, got, tc.want)
			}
		})
	}
}

func TestPruneExpiredQueryUsesStableTieBreaker(t *testing.T) {
	t.Parallel()

	raw, err := os.ReadFile("queries/prune_expired_memories.sql")
	if err != nil {
		t.Fatalf("read prune query: %v", err)
	}

	query := string(raw)
	if !strings.Contains(query, "ORDER BY updated_at ASC, id ASC") {
		t.Fatalf("prune query must order by updated_at ASC, id ASC for stable batched deletes, got:\n%s", query)
	}
}
