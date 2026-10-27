package webhookinbox

import (
	"errors"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v4/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"
)

func TestRuntimeReleasesUnattemptedOutcomesWithoutConsumingAttempt(t *testing.T) {
	for _, outcome := range []workerpool.JobOutcome{workerpool.JobOutcomeRejected, workerpool.JobOutcomeShutdown} {
		t.Run(string(outcome), func(t *testing.T) {
			store := newFakeStore()

			runtime, err := NewRuntime(t.Context(), store, retryableFailureHandler{}, testRuntimeConfig())
			if err != nil {
				t.Fatalf("NewRuntime() error = %v", err)
			}

			t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

			item := Item{
				ID:        7,
				MessageID: "message:7",
				Message:   webhook.Message{Msg: "unattempted", Room: testInboxRoom},
				Attempts:  3,
				CreatedAt: time.Now(),
			}

			runtime.finalize(t.Context(), item, outcome, false)

			store.mu.Lock()
			defer store.mu.Unlock()

			if len(store.released) != 1 {
				t.Fatalf("released = %d, want 1", len(store.released))
			}

			if len(store.retried) != 0 {
				t.Fatalf("retried = %d, want 0 — 실행되지 않은 결과가 시도를 소비했다", len(store.retried))
			}
		})
	}
}

func TestRuntimeTrackedChildShutdownConsumesAttempt(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	store.claims = [][]Item{{{
		ID: 8, MessageID: "message:8", Message: webhook.Message{Msg: "async", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now(),
	}}}

	handler := &trackedChildHandler{started: make(chan struct{}), done: make(chan func(workerpool.JobOutcome), 1)}

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	finish := <-handler.done
	finish(workerpool.JobOutcomeShutdown)
	waitForStoreResult(t, store)

	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.retried) != 1 {
		t.Fatalf("retried=%d, want 1", len(store.retried))
	}

	if len(store.released) != 0 {
		t.Fatalf("released=%d, want 0 — 핸들러가 실행된 뒤의 shutdown이 시도를 환불했다", len(store.released))
	}
}

func TestRepositoryMarkUnattemptedRejectsStaleClaim(t *testing.T) {
	t.Parallel()

	repo, _ := newTestRepository(t)

	messageID := "staleunattempted"
	if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{
		Msg:  messageID,
		Room: testInboxRoom,
		JSON: &webhook.MessageJSON{MessageID: messageID, ThreadID: &messageID},
	}); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	claim, err := repo.Claim(t.Context(), 1)
	if err != nil || len(claim.Items) != 1 {
		t.Fatalf("Claim() items=%d error=%v, want 1", len(claim.Items), err)
	}

	stale := claim.Items[0]
	// 재청구 뒤에는 시도 횟수가 같아도 이전 token으로 소유권을 증명할 수 없다.
	stale.ClaimToken = "stale-claim-token"

	transition, err := repo.MarkUnattempted(t.Context(), stale, time.Now())
	if !errors.Is(err, ErrClaimLost) || transition.Kind != TransitionClaimLost {
		t.Fatalf("MarkUnattempted(stale) = %#v, %v, want claim_lost with ErrClaimLost", transition, err)
	}
}

func TestRepositoryMarkUnattemptedRestoresAttemptAndKeepsPayload(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)

	messageID := "unattempted"
	if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{
		Msg:  messageID,
		Room: testInboxRoom,
		JSON: &webhook.MessageJSON{MessageID: messageID, ThreadID: &messageID},
	}); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	maxAttempts := testRuntimeConfig().MaxAttempts

	for round := range maxAttempts + 2 {
		claim, err := repo.Claim(t.Context(), 1)
		if err != nil || len(claim.Items) != 1 {
			t.Fatalf("round %d: Claim() items=%d error=%v, want 1", round, len(claim.Items), err)
		}

		transition, err := repo.MarkUnattempted(t.Context(), claim.Items[0], time.Now().Add(-time.Minute))
		if err != nil || transition.Kind != TransitionReleased {
			t.Fatalf("round %d: MarkUnattempted() = %#v, %v, want released", round, transition, err)
		}
	}

	var (
		status   string
		attempts int
		payload  string
	)

	if err := db.QueryRow(t.Context(),
		`SELECT status, attempts, payload::text FROM iris_webhook_inbox WHERE message_id = $1`,
		"message:"+messageID,
	).Scan(&status, &attempts, &payload); err != nil {
		t.Fatalf("read inbox row: %v", err)
	}

	if status != testInboxStatusPending || attempts != 0 {
		t.Fatalf("status=%q attempts=%d, want pending with 0 attempts", status, attempts)
	}

	if payload == "{}" {
		t.Fatal("payload가 비워졌다 — 실행되지 않은 작업이 dead-letter로 확정됐다")
	}
}
