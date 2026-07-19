package agentmemory

import (
	"errors"
	"sync"
	"testing"
	"time"
)

func captureTestRecord(id string, scope Scope, title string) Record {
	return Record{
		ID: id, ScopeKey: scope.Key(), RoomID: scope.RoomID, UserID: scope.UserID, ThreadID: scope.ThreadID,
		Title: title, Summary: title + " summary", Body: title + " body", Importance: 0.5, SourceKind: testSourceKindChatTurn,
	}
}

//nolint:wsl_v5 // 최초 commit과 divergent retry 결과를 한 흐름에서 비교한다.
func TestApplyCaptureCommitsRecordsAndCompletionOnceIntegration(t *testing.T) {
	env := newIntegrationStore(t, "capture-once")
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-capture"}
	captureID := env.recordID("capture")
	first := []Record{
		captureTestRecord(env.recordID("record-1"), scope, "first-1"),
		captureTestRecord(env.recordID("record-2"), scope, "first-2"),
	}

	applied, err := env.store.ApplyCapture(t.Context(), captureID, scope, first)
	if err != nil || !applied {
		t.Fatalf("ApplyCapture(first) = %v, %v, want applied", applied, err)
	}
	var recordCount int
	countErr := env.pool.QueryRow(t.Context(), `SELECT record_count FROM memory_capture_runs WHERE capture_id = $1`, captureID).Scan(&recordCount)
	if countErr != nil || recordCount != 2 {
		t.Fatalf("capture record_count = %d, %v, want 2", recordCount, countErr)
	}

	// 두 번째 후보만 첫 위치로 재추출된 reordered/fewer retry를 흉내낸다.
	retry := []Record{captureTestRecord(env.recordID("record-2"), scope, "different-and-fewer")}
	applied, err = env.store.ApplyCapture(t.Context(), captureID, scope, retry)
	if err != nil || applied {
		t.Fatalf("ApplyCapture(retry) = %v, %v, want completed no-op", applied, err)
	}

	got, err := env.store.List(t.Context(), scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}
	if len(got) != 2 {
		t.Fatalf("records = %#v, want original two records", got)
	}
	for _, record := range got {
		if record.Title == "different-and-fewer" {
			t.Fatalf("committed capture overwritten by retry: %#v", got)
		}
	}
}

//nolint:wsl_v5 // empty completion의 marker 상태를 인접 검증한다.
func TestApplyCaptureCompletesEmptyRunIntegration(t *testing.T) {
	env := newIntegrationStore(t, "capture-empty")
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-empty"}
	captureID := env.recordID("capture")

	applied, err := env.store.ApplyCapture(t.Context(), captureID, scope, nil)
	if err != nil || !applied {
		t.Fatalf("ApplyCapture(empty) = %v, %v, want applied", applied, err)
	}
	completed, err := env.store.CaptureCompleted(t.Context(), captureID)
	if err != nil || !completed {
		t.Fatalf("CaptureCompleted() = %v, %v, want true", completed, err)
	}
	var recordCount int
	countErr := env.pool.QueryRow(t.Context(), `SELECT record_count FROM memory_capture_runs WHERE capture_id = $1`, captureID).Scan(&recordCount)
	if countErr != nil || recordCount != 0 {
		t.Fatalf("empty capture record_count = %d, %v, want 0", recordCount, countErr)
	}
}

//nolint:wsl_v5 // collision 이후 row와 marker rollback을 함께 검증한다.
func TestApplyCaptureFailureRollsBackRowsAndCompletionIntegration(t *testing.T) {
	env := newIntegrationStore(t, "capture-rollback")
	originalScope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-original"}
	targetScope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-target"}
	collisionID := env.recordID("collision")
	if err := env.store.Upsert(t.Context(), captureTestRecord(collisionID, originalScope, "original")); err != nil {
		t.Fatalf("seed collision: %v", err)
	}

	captureID := env.recordID("capture")
	records := []Record{
		captureTestRecord(env.recordID("must-rollback"), targetScope, "fresh"),
		captureTestRecord(collisionID, targetScope, "collision"),
	}
	if _, err := env.store.ApplyCapture(t.Context(), captureID, targetScope, records); !errors.Is(err, ErrMemoryOwnershipConflict) {
		t.Fatalf("ApplyCapture() error = %v, want ownership conflict", err)
	}

	completed, err := env.store.CaptureCompleted(t.Context(), captureID)
	if err != nil || completed {
		t.Fatalf("CaptureCompleted() = %v, %v, want rolled back", completed, err)
	}
	got, err := env.store.List(t.Context(), targetScope, 10)
	if err != nil {
		t.Fatalf("List() after rollback: %v", err)
	}
	for _, record := range got {
		if record.ID == env.recordID("must-rollback") || (record.ID == collisionID && record.ThreadID != originalScope.ThreadID) {
			t.Fatalf("transaction left a partial write: %#v", got)
		}
	}
}

//nolint:wsl_v5 // 두 concurrent 결과와 최종 row를 한 test에서 조율한다.
func TestApplyCaptureConcurrentSameIDChoosesOneWholeResultIntegration(t *testing.T) {
	env := newIntegrationStore(t, "capture-concurrent")
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-concurrent"}
	captureID := env.recordID("capture")

	type result struct {
		name    string
		applied bool
		err     error
	}
	results := make(chan result, 2)
	var ready sync.WaitGroup
	ready.Add(2)
	start := make(chan struct{})
	for _, name := range []string{"winner-a", "winner-b"} {
		go func() {
			ready.Done()
			<-start
			applied, err := env.store.ApplyCapture(t.Context(), captureID, scope, []Record{
				captureTestRecord(env.recordID("shared"), scope, name),
			})
			results <- result{name: name, applied: applied, err: err}
		}()
	}
	ready.Wait()
	close(start)

	first, second := <-results, <-results
	if first.err != nil || second.err != nil || first.applied == second.applied {
		t.Fatalf("concurrent results = %#v, %#v, want exactly one applied", first, second)
	}
	winner := first.name
	if second.applied {
		winner = second.name
	}
	got, err := env.store.List(t.Context(), scope, 10)
	if err != nil || len(got) != 1 || got[0].Title != winner {
		t.Fatalf("committed records = %#v, %v, want whole result from %q", got, err, winner)
	}
}

//nolint:wsl_v5 // old/fresh fixture와 bounded prune 결과를 한 흐름에서 검증한다.
func TestPruneCaptureRunsUsesBoundedStableRetentionIntegration(t *testing.T) {
	env := newIntegrationStore(t, "capture-prune")
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-prune"}
	now := time.Now().UTC()
	oldIDs := []string{env.recordID("old-1"), env.recordID("old-2")}
	for _, captureID := range append(oldIDs, env.recordID("fresh")) {
		if _, err := env.store.ApplyCapture(t.Context(), captureID, scope, nil); err != nil {
			t.Fatalf("ApplyCapture(%s): %v", captureID, err)
		}
	}
	if _, err := env.pool.Exec(t.Context(), `UPDATE memory_capture_runs SET completed_at = $1 WHERE capture_id = ANY($2)`, now.Add(-40*24*time.Hour), oldIDs); err != nil {
		t.Fatalf("age capture runs: %v", err)
	}

	pruned, err := env.store.PruneCaptureRuns(t.Context(), now.Add(-31*24*time.Hour), 1)
	if err != nil || pruned != 2 {
		t.Fatalf("PruneCaptureRuns() = %d, %v, want 2", pruned, err)
	}
	completed, err := env.store.CaptureCompleted(t.Context(), env.recordID("fresh"))
	if err != nil || !completed {
		t.Fatalf("fresh CaptureCompleted() = %v, %v, want retained", completed, err)
	}
}
