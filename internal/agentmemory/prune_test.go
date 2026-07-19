package agentmemory

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"os"
	"strings"
	"sync"
	"testing"
	"time"
)

type recordingPruneStore struct {
	memoryPruned      int
	captureRunsPruned int
	memoryErr         error
	captureRunErr     error
	memoryCalls       int
	captureRunCalls   int
	memoryCutoff      time.Time
	captureRunCutoff  time.Time
}

func (s *recordingPruneStore) PruneExpired(_ context.Context, cutoff time.Time, _ int) (int, error) {
	s.memoryCalls++

	s.memoryCutoff = cutoff

	return s.memoryPruned, s.memoryErr
}

func (s *recordingPruneStore) PruneCaptureRuns(_ context.Context, cutoff time.Time, _ int) (int, error) {
	s.captureRunCalls++

	s.captureRunCutoff = cutoff

	return s.captureRunsPruned, s.captureRunErr
}

type recordingPruneMetrics struct {
	pruned   int
	failures int
}

type notifyingCapturePruneStore struct {
	called chan struct{}
	once   sync.Once
}

func (s *notifyingCapturePruneStore) PruneExpired(_ context.Context, _ time.Time, _ int) (int, error) {
	return 0, errors.New("memory prune must stay disabled")
}

func (s *notifyingCapturePruneStore) PruneCaptureRuns(_ context.Context, _ time.Time, _ int) (int, error) {
	s.once.Do(func() { close(s.called) })

	return 0, nil
}

func (m *recordingPruneMetrics) ObserveAgentMemoryPruned(count int) {
	m.pruned += count
}

func (m *recordingPruneMetrics) ObserveAgentMemoryPruneFailure() {
	m.failures++
}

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

func TestPruneLoopRunsWithCaptureRetentionOnly(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	store := &notifyingCapturePruneStore{called: make(chan struct{})}
	done := make(chan struct{})
	loop := PruneLoop{
		backend:             store,
		CaptureRunRetention: 31 * 24 * time.Hour,
		Interval:            time.Millisecond,
	}

	go func() {
		loop.Run(ctx)
		close(done)
	}()

	select {
	case <-store.called:
		cancel()
	case <-time.After(2 * time.Second):
		cancel()
		t.Fatal("capture-only prune loop did not run")
	}

	select {
	case <-done:
	case <-time.After(2 * time.Second):
		t.Fatal("capture-only prune loop did not stop after cancellation")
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

func TestPruneLoopPruneOnceRunsEnabledTargets(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name             string
		retention        time.Duration
		captureRetention time.Duration
		wantMemoryCalls  int
		wantCaptureCalls int
		wantPruned       int
	}{
		{
			name:            "memory only",
			retention:       30 * 24 * time.Hour,
			wantMemoryCalls: 1,
			wantPruned:      2,
		},
		{
			name:             "capture runs only",
			captureRetention: 31 * 24 * time.Hour,
			wantCaptureCalls: 1,
			wantPruned:       3,
		},
		{
			name:             "both",
			retention:        30 * 24 * time.Hour,
			captureRetention: 31 * 24 * time.Hour,
			wantMemoryCalls:  1,
			wantCaptureCalls: 1,
			wantPruned:       5,
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			store := &recordingPruneStore{memoryPruned: 2, captureRunsPruned: 3}
			metrics := &recordingPruneMetrics{}
			loop := PruneLoop{
				backend:             store,
				Retention:           tc.retention,
				CaptureRunRetention: tc.captureRetention,
				Metrics:             metrics,
			}

			loop.pruneOnce(t.Context())

			if store.memoryCalls != tc.wantMemoryCalls || store.captureRunCalls != tc.wantCaptureCalls {
				t.Fatalf("prune calls = (memory %d, capture %d), want (%d, %d)", store.memoryCalls, store.captureRunCalls, tc.wantMemoryCalls, tc.wantCaptureCalls)
			}

			if metrics.pruned != tc.wantPruned || metrics.failures != 0 {
				t.Fatalf("metrics = (pruned %d, failures %d), want (%d, 0)", metrics.pruned, metrics.failures, tc.wantPruned)
			}
		})
	}
}

func TestPruneLoopFailuresAreIsolated(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name            string
		store           *recordingPruneStore
		wantPruned      int
		wantMemoryCalls int
		wantCaptureRuns int
		wantFailureLog  string
	}{
		{
			name: "memory failure does not block capture runs",
			store: &recordingPruneStore{
				memoryErr:         errors.New("memory prune failed"),
				captureRunsPruned: 3,
			},
			wantPruned:      3,
			wantMemoryCalls: 1,
			wantCaptureRuns: 1,
			wantFailureLog:  "agent_memory_prune_failed",
		},
		{
			name: "capture run failure does not discard memory result",
			store: &recordingPruneStore{
				memoryPruned:  2,
				captureRunErr: errors.New("capture prune failed"),
			},
			wantPruned:      2,
			wantMemoryCalls: 1,
			wantCaptureRuns: 1,
			wantFailureLog:  "memory_capture_run_prune_failed",
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			metrics := &recordingPruneMetrics{}
			logs := &bytes.Buffer{}

			loop := PruneLoop{
				backend:             tc.store,
				Retention:           30 * 24 * time.Hour,
				CaptureRunRetention: 31 * 24 * time.Hour,
				Metrics:             metrics,
				Logger:              slog.New(slog.NewTextHandler(logs, nil)),
			}

			loop.pruneOnce(t.Context())

			if tc.store.memoryCalls != tc.wantMemoryCalls || tc.store.captureRunCalls != tc.wantCaptureRuns {
				t.Fatalf("prune calls = (memory %d, capture %d), want (%d, %d)", tc.store.memoryCalls, tc.store.captureRunCalls, tc.wantMemoryCalls, tc.wantCaptureRuns)
			}

			if metrics.pruned != tc.wantPruned || metrics.failures != 1 {
				t.Fatalf("metrics = (pruned %d, failures %d), want (%d, 1)", metrics.pruned, metrics.failures, tc.wantPruned)
			}

			if got := logs.String(); !strings.Contains(got, tc.wantFailureLog) || !strings.Contains(got, "agent_memory_prune_finished") {
				t.Fatalf("logs = %q, want failure %q and successful prune completion", got, tc.wantFailureLog)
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

func TestPruneCaptureRunsQueryUsesStableTieBreaker(t *testing.T) {
	t.Parallel()

	raw, err := os.ReadFile("queries/prune_capture_runs.sql")
	if err != nil {
		t.Fatalf("read prune query: %v", err)
	}

	query := string(raw)
	if !strings.Contains(query, "ORDER BY completed_at ASC, capture_id ASC") {
		t.Fatalf("capture run prune query must use a stable tie-breaker, got:\n%s", query)
	}
}
