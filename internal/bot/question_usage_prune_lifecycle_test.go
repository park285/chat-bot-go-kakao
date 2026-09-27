package bot

import (
	"bytes"
	"context"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

// noopReplyOutbox는 outbox 동작을 검증하지 않는 usage double이 필수 저장소 계약을 채우게 한다.
type noopReplyOutbox struct{}

func (noopReplyOutbox) LoadReply(context.Context, string) (usage.StagedReply, bool, error) {
	return usage.StagedReply{}, false, nil
}

func (noopReplyOutbox) StageReply(_ context.Context, staged usage.StagedReply) (usage.StagedReply, error) {
	return staged, nil
}

func (noopReplyOutbox) MarkReplyDelivered(context.Context, string) error { return nil }

func (noopReplyOutbox) ClearReply(context.Context, string) error { return nil }

func (noopReplyOutbox) BlockReply(context.Context, string) error { return nil }

type maintenanceUsageRepo struct {
	noopReplyOutbox

	mu         sync.Mutex
	calls      int
	alwaysFull bool
	block      bool
	started    chan struct{}
}

type questionUsagePruneSaturationMetrics struct {
	noopBotMetrics

	saturations int
}

func (m *questionUsagePruneSaturationMetrics) ObserveQuestionUsagePruneSaturation() {
	m.saturations++
}

func (*maintenanceUsageRepo) Get(context.Context, string) (usage.DailyUsage, error) {
	return usage.DailyUsage{}, nil
}

func (r *maintenanceUsageRepo) PruneBefore(ctx context.Context, _ time.Time, limit int) (int64, error) {
	r.mu.Lock()

	r.calls++
	r.mu.Unlock()

	if r.started != nil {
		select {
		case r.started <- struct{}{}:
		default:
		}
	}

	if r.block {
		<-ctx.Done()

		return 0, fmt.Errorf("blocked prune canceled: %w", ctx.Err())
	}

	if r.alwaysFull {
		return int64(limit), nil
	}

	return 0, nil
}

func (r *maintenanceUsageRepo) callCount() int {
	r.mu.Lock()
	defer r.mu.Unlock()

	return r.calls
}

func TestQuestionUsagePrunePassDrainsOnlyBoundedBatches(t *testing.T) {
	repo := &maintenanceUsageRepo{alwaysFull: true}
	svc := testUsagePruneService(repo, time.Second)
	metrics := &questionUsagePruneSaturationMetrics{}

	var logs bytes.Buffer

	svc.metrics = metrics
	svc.logger = slog.New(slog.NewTextHandler(&logs, nil))

	if err := svc.questionStatus.ExecutePrunePass(t.Context(), time.Now(), questionUsageLogger(svc), questionUsageObserver(svc)); err != nil {
		t.Fatalf("executeQuestionUsagePrunePass() error = %v", err)
	}

	if got := repo.callCount(); got != 4 {
		t.Fatalf("prune batch calls = %d, want bounded %d", got, 4)
	}

	if metrics.saturations != 1 {
		t.Fatalf("prune saturation metric = %d, want 1", metrics.saturations)
	}

	if got := strings.Count(logs.String(), "question_usage_prune_saturated"); got != 1 {
		t.Fatalf("prune saturation warning count = %d, want 1: %q", got, logs.String())
	}

	for _, marker := range []string{"batches=4", "batch_size=1000"} {
		if !strings.Contains(logs.String(), marker) {
			t.Fatalf("prune saturation log = %q, want marker %q", logs.String(), marker)
		}
	}
}

func TestQuestionUsagePrunePassDoesNotSignalSaturationWhenBatchDrains(t *testing.T) {
	repo := &maintenanceUsageRepo{}
	svc := testUsagePruneService(repo, time.Second)
	metrics := &questionUsagePruneSaturationMetrics{}

	var logs bytes.Buffer

	svc.metrics = metrics
	svc.logger = slog.New(slog.NewTextHandler(&logs, nil))

	if err := svc.questionStatus.ExecutePrunePass(t.Context(), time.Now(), questionUsageLogger(svc), questionUsageObserver(svc)); err != nil {
		t.Fatalf("executeQuestionUsagePrunePass() error = %v", err)
	}

	if got := repo.callCount(); got != 1 {
		t.Fatalf("prune batch calls = %d, want 1", got)
	}

	if metrics.saturations != 0 {
		t.Fatalf("prune saturation metric = %d, want 0", metrics.saturations)
	}

	if strings.Contains(logs.String(), "question_usage_prune_saturated") {
		t.Fatalf("normal prune log = %q, want no saturation event", logs.String())
	}
}

func TestQuestionUsagePrunerRunsImmediatelyAndPeriodicallyWhileIdle(t *testing.T) {
	repo := &maintenanceUsageRepo{started: make(chan struct{}, 4)}
	svc := testUsagePruneService(repo, time.Second)
	lifecycle := svc.questionStatus.StartPruner(questionUsageLogger(svc), questionUsageObserver(svc), 10*time.Millisecond)

	if lifecycle == nil {
		t.Fatal("startQuestionUsagePruner() = nil")
	}

	for range 2 {
		select {
		case <-repo.started:
		case <-time.After(time.Second):
			t.Fatal("idle usage pruner did not run immediate and periodic passes")
		}
	}

	if err := lifecycle.Stop(t.Context()); err != nil {
		t.Fatalf("stop() error = %v", err)
	}
}

func TestServiceCloseContextCancelsAndWaitsForUsagePruner(t *testing.T) {
	repo := &maintenanceUsageRepo{block: true, started: make(chan struct{}, 1)}
	svc := testUsagePruneService(repo, time.Minute)

	svc.serviceAsyncDeps = &serviceAsyncDeps{}

	pruner := svc.questionStatus.StartPruner(questionUsageLogger(svc), questionUsageObserver(svc), time.Hour)

	if pruner == nil {
		t.Fatal("startQuestionUsagePruner() = nil")
	}

	svc.questionPruner = pruner

	select {
	case <-repo.started:
	case <-time.After(time.Second):
		t.Fatal("usage pruner did not start immediate pass")
	}

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	if err := svc.CloseContext(ctx); err != nil {
		t.Fatalf("CloseContext() error = %v", err)
	}

	select {
	case <-pruner.Done():
	default:
		t.Fatal("CloseContext() returned before usage pruner exited")
	}
}

func testUsagePruneService(repo question.Repository, timeout time.Duration) *Service {
	return &Service{
		serviceCoreDeps: &serviceCoreDeps{},
		questionStatus: question.State{
			Usage:         repo,
			RetentionDays: 30,
			LookupTimeout: timeout,
		},
		serviceRuntimeConfig: &serviceRuntimeConfig{},
	}
}
