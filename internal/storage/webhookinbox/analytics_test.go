package webhookinbox

import (
	"context"
	"log/slog"
	"sync/atomic"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v4/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

type analyticsRecorder struct{ observations chan analytics.Observation }

func (r analyticsRecorder) Record(_ context.Context, o analytics.Observation) { r.observations <- o }
func (analyticsRecorder) Prune(context.Context) error                         { return nil }

func TestAnalyticsWaitsForChildAndKeepsFailedProcessing(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	store.claims = [][]Item{{{ID: 4, MessageID: "private-message", Message: webhook.Message{Msg: "private body", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now()}}}

	handler := &trackedChildHandler{started: make(chan struct{}), done: make(chan func(workerpool.JobOutcome), 1)}
	recorder := analyticsRecorder{observations: make(chan analytics.Observation, 2)}
	config := testRuntimeConfig()

	config.Analytics = recorder

	runtime, err := NewRuntime(t.Context(), store, handler, config)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	finish := <-handler.done

	select {
	case <-recorder.observations:
		t.Fatal("recorded before child completion")
	default:
	}

	finish(JobOutcomeFailed)
	finish(workerpool.JobOutcomeSuccess)

	select {
	case o := <-recorder.observations:
		if o.Outcome != "failed" || o.Operation != "request" || o.Model != "webhook" || o.Duration <= 0 {
			t.Fatalf("observation=%+v", o)
		}
	case <-time.After(time.Second):
		t.Fatal("no analytics after child completion")
	}
}

type countingAnalyticsStore struct {
	analyticsRecorder

	prunes atomic.Int32
}

func (s *countingAnalyticsStore) Prune(context.Context) error {
	s.prunes.Add(1)

	return nil
}

// 보존 정리(analytics)는 30일 경계를 스캔해 한 번에 1000행까지 지우므로, lease 회수 주기(최대 30초)마다
// 돌 필요가 없다. 그래서 terminal prune과 같은 PruneInterval 간격으로만 실행한다.
func TestRuntimeMaintenancePrunesAnalyticsOnPruneInterval(t *testing.T) {
	t.Parallel()

	analyticsStore := &countingAnalyticsStore{}
	runtime := &Runtime{
		store: newFakeStore(),
		config: RuntimeConfig{
			ProcessingLease:   90 * time.Second,
			MaxQueueAge:       time.Hour,
			MaxAttempts:       3,
			TerminalRetention: time.Hour,
			PruneInterval:     5 * time.Minute,
			PruneBatchSize:    2,
			PruneMaxBatches:   3,
			Analytics:         analyticsStore,
		},
		logger:      slog.New(slog.DiscardHandler),
		transitions: make(map[TransitionKind]uint64),
		deadReasons: make(map[DeadReason]uint64),
	}

	started := time.Now()

	for _, offset := range []time.Duration{0, 30 * time.Second, 4 * time.Minute, 5 * time.Minute} {
		runtime.runMaintenance(t.Context(), started.Add(offset))
	}

	if got := analyticsStore.prunes.Load(); got != 2 {
		t.Fatalf("analytics prunes = %d, want 2 (start and after PruneInterval)", got)
	}
}
