package webhookinbox

import (
	"context"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

type partitionHandlerStart struct {
	id                 string
	release            chan struct{}
	firstStatusAtEntry string
	readErr            error
}

type partitionBlockingHandler struct {
	db      *statedb.DB
	started chan partitionHandlerStart
}

func (h *partitionBlockingHandler) HandleMessage(ctx context.Context, message *webhook.Message) {
	start := partitionHandlerStart{release: make(chan struct{})}

	if message != nil && message.JSON != nil {
		start.id = message.JSON.MessageID
	}

	if start.id == "second" {
		start.readErr = h.db.Reader().QueryRowContext(ctx, `SELECT status FROM iris_webhook_inbox WHERE message_id = 'message:first'`).Scan(&start.firstStatusAtEntry)
	}

	select {
	case h.started <- start:
	case <-ctx.Done():
		return
	}

	select {
	case <-start.release:
	case <-ctx.Done():
	}
}

func TestRuntimeStartsIndependentExecutionPartitionsBeforeBlockedJobCompletes(t *testing.T) {
	for _, test := range []struct {
		name       string
		secondUser string
		secondLane string
	}{
		{name: "cross user standard", secondUser: partitionTestUserB, secondLane: partitionTestStandardLane},
		{name: "same user cross lane", secondUser: partitionTestUserA, secondLane: partitionTestDrawLane},
	} {
		t.Run(test.name, func(t *testing.T) {
			fixture := startPartitionRuntime(t, test.secondUser, test.secondLane)
			a, b := fixture.awaitStart(t), fixture.awaitStart(t)

			if a.id == "second" {
				a, b = b, a
			}

			if a.id != "first" || b.id != "second" {
				t.Fatalf("started jobs = %q, %q; want both first and second", a.id, b.id)
			}

			fixture.assertRow(t, a.id, "processing", 1)
			fixture.assertRow(t, b.id, "processing", 1)
			fixture.complete(t, a)
			fixture.complete(t, b)
		})
	}
}

func TestRuntimeDoesNotStartLaterSameLaneJobBeforeFirstCompletes(t *testing.T) {
	t.Parallel()

	fixture := startPartitionRuntime(t, partitionTestUserA, partitionTestStandardLane)
	first := fixture.awaitStart(t)

	if first.id != "first" {
		t.Fatalf("first started job = %q, want first", first.id)
	}

	blocked, err := fixture.repo.Claim(t.Context(), 2)
	if err != nil || len(blocked.Items) != 0 || len(blocked.DecodeFailedRowIDs) != 0 {
		t.Fatalf("claim while first handler is blocked = %+v, %v; want no eligible job", blocked, err)
	}

	fixture.assertRow(t, "first", "processing", 1)
	fixture.assertRow(t, "second", testInboxStatusPending, 0)
	fixture.complete(t, first)

	second := fixture.awaitStart(t)
	if second.id != "second" || second.firstStatusAtEntry != testInboxStatusCompleted {
		t.Fatalf("next handler = %q, first row at entry = %q; want second after first completed", second.id, second.firstStatusAtEntry)
	}

	fixture.assertRow(t, "second", "processing", 1)
	fixture.complete(t, second)
}

type partitionRuntimeFixture struct {
	repo           *Repository
	started        <-chan partitionHandlerStart
	stopped        <-chan struct{}
	waitSettlement func(string)
}

func startPartitionRuntime(t *testing.T, secondUser, secondLane string) *partitionRuntimeFixture {
	t.Helper()

	budget := testInboxPolicy.Lease

	if deadline, ok := t.Deadline(); ok {
		budget = min(budget, time.Until(deadline))
	}

	policy := testInboxPolicy

	policy.Lease = 4 * budget

	repo, db := newTestRepositoryWithPolicy(t, policy, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	waitSettlement := observeInboxSettlement(t, db)

	ctx, cancel := context.WithTimeout(t.Context(), budget)
	t.Cleanup(cancel)

	admitPartitionMessage(t, repo, "first", partitionTestUserA, partitionTestStandardLane)
	admitPartitionMessage(t, repo, "second", secondUser, secondLane)

	config := testRuntimeConfig()

	config.Workers = 2
	config.QueueSize = 4
	config.ClaimBatchSize = 4
	config.JobTimeout = budget
	config.MaxQueueAge = budget
	config.CleanupTimeout = budget

	handler := &partitionBlockingHandler{db: repo.db, started: make(chan partitionHandlerStart)}

	runtime, err := NewRuntime(ctx, repo, handler, config)
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	return &partitionRuntimeFixture{repo: repo, started: handler.started, stopped: ctx.Done(), waitSettlement: waitSettlement}
}

func (f *partitionRuntimeFixture) awaitStart(t *testing.T) partitionHandlerStart {
	t.Helper()

	select {
	case start := <-f.started:
		if start.readErr != nil {
			t.Fatalf("read first row at handler entry: %v", start.readErr)
		}

		return start
	case <-f.stopped:
		t.Fatal("partition runtime stopped before handler start")

		return partitionHandlerStart{}
	}
}

func (f *partitionRuntimeFixture) complete(t *testing.T, start partitionHandlerStart) {
	t.Helper()
	close(start.release)
	f.waitSettlement("message:" + start.id)
	f.assertRow(t, start.id, testInboxStatusCompleted, 1)
}

func (f *partitionRuntimeFixture) assertRow(t *testing.T, id, wantStatus string, wantAttempts int) {
	t.Helper()

	var (
		status, reason string
		attempts       int
	)

	err := f.repo.db.Reader().QueryRowContext(t.Context(), `SELECT status, attempts, COALESCE(terminal_reason, '')
FROM iris_webhook_inbox WHERE message_id = ?1`, "message:"+id).Scan(&status, &attempts, &reason)
	if err != nil {
		t.Fatalf("query %s: %v", id, err)
	}

	if status != wantStatus || attempts != wantAttempts || reason != "" {
		t.Fatalf("%s status=%q attempts=%d reason=%q; want %q, %d, no reason", id, status, attempts, reason, wantStatus, wantAttempts)
	}
}
