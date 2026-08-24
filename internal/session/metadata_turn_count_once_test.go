package session

import (
	"context"
	"sync"
	"testing"
	"time"
)

//nolint:wsl_v5 // DB 적용/재시도 결과를 순서대로 검증한다.
func TestIncrementTurnCountOnceAppliesCanonicalMessageOnlyOnceIntegration(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	stamp := time.Now().UTC().Format("20060102150405.000000000")
	metadata := &SessionMetadata{
		SessionID: "session-turn-once-" + stamp,
		RoomID:    "room-turn-once-" + stamp,
		UserID:    "user-turn-once",
		Seq:       1,
	}
	cleanupCtx := context.WithoutCancel(t.Context())
	t.Cleanup(func() {
		execCleanup(cleanupCtx, t, pool, `DELETE FROM session_metadata WHERE session_id = $1`, metadata.SessionID)
	})

	if err := repo.Upsert(t.Context(), metadata); err != nil {
		t.Fatalf("Upsert() error = %v", err)
	}

	first, err := repo.IncrementTurnCountOnce(t.Context(), metadata.SessionID, "message:turn-once", "first preview")
	if err != nil {
		t.Fatalf("first IncrementTurnCountOnce() error = %v", err)
	}
	if !first.SessionFound || !first.Applied {
		t.Fatalf("first IncrementTurnCountOnce() = %#v, want found and applied", first)
	}

	retry, err := repo.IncrementTurnCountOnce(t.Context(), metadata.SessionID, "message:turn-once", "retry preview")
	if err != nil {
		t.Fatalf("retry IncrementTurnCountOnce() error = %v", err)
	}
	if !retry.SessionFound || retry.Applied {
		t.Fatalf("retry IncrementTurnCountOnce() = %#v, want found duplicate", retry)
	}

	var turnCount int
	var preview string
	if queryErr := pool.QueryRow(t.Context(), `SELECT turn_count, preview FROM session_metadata WHERE session_id = $1`, metadata.SessionID).Scan(&turnCount, &preview); queryErr != nil {
		t.Fatalf("read session metadata: %v", queryErr)
	}
	if turnCount != 1 || preview != "first preview" {
		t.Fatalf("session metadata turn_count=%d preview=%q, want 1 and first preview", turnCount, preview)
	}

	other := &SessionMetadata{
		SessionID: "session-turn-once-other-" + stamp,
		RoomID:    metadata.RoomID,
		UserID:    metadata.UserID,
		Seq:       2,
	}
	if upsertErr := repo.Upsert(t.Context(), other); upsertErr != nil {
		t.Fatalf("Upsert(other) error = %v", upsertErr)
	}
	t.Cleanup(func() {
		execCleanup(cleanupCtx, t, pool, `DELETE FROM session_metadata WHERE session_id = $1`, other.SessionID)
	})

	crossSessionRetry, err := repo.IncrementTurnCountOnce(t.Context(), other.SessionID, "message:turn-once", "must not apply")
	if err != nil {
		t.Fatalf("cross-session IncrementTurnCountOnce() error = %v", err)
	}
	if !crossSessionRetry.SessionFound || crossSessionRetry.Applied {
		t.Fatalf("cross-session IncrementTurnCountOnce() = %#v, want globally duplicate canonical message", crossSessionRetry)
	}
}

//nolint:wsl_v5 // concurrent application 결과와 최종 DB 상태를 함께 검증한다.
func TestIncrementTurnCountOnceConcurrentRetriesApplyExactlyOnceIntegration(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	stamp := time.Now().UTC().Format("20060102150405.000000000")
	metadata := &SessionMetadata{
		SessionID: "session-turn-concurrent-" + stamp,
		RoomID:    "room-turn-concurrent-" + stamp,
		UserID:    "user-turn-concurrent",
		Seq:       1,
	}
	cleanupCtx := context.WithoutCancel(t.Context())
	t.Cleanup(func() {
		execCleanup(cleanupCtx, t, pool, `DELETE FROM session_metadata WHERE session_id = $1`, metadata.SessionID)
	})
	if err := repo.Upsert(t.Context(), metadata); err != nil {
		t.Fatalf("Upsert() error = %v", err)
	}

	const calls = 16
	results := make(chan TurnCountApplyResult, calls)
	errs := make(chan error, calls)
	var wg sync.WaitGroup
	for range calls {
		wg.Go(func() {
			result, err := repo.IncrementTurnCountOnce(t.Context(), metadata.SessionID, "message:turn-concurrent", "concurrent preview")
			if err != nil {
				errs <- err

				return
			}
			results <- result
		})
	}
	wg.Wait()
	close(results)
	close(errs)

	for err := range errs {
		t.Fatalf("IncrementTurnCountOnce() concurrent error = %v", err)
	}
	applied := 0
	for result := range results {
		if !result.SessionFound {
			t.Fatalf("IncrementTurnCountOnce() concurrent result = %#v, want session found", result)
		}
		if result.Applied {
			applied++
		}
	}
	if applied != 1 {
		t.Fatalf("concurrent applied results = %d, want 1", applied)
	}

	var turnCount int
	if err := pool.QueryRow(t.Context(), `SELECT turn_count FROM session_metadata WHERE session_id = $1`, metadata.SessionID).Scan(&turnCount); err != nil {
		t.Fatalf("read concurrent turn count: %v", err)
	}
	if turnCount != 1 {
		t.Fatalf("concurrent turn_count = %d, want 1", turnCount)
	}
}

//nolint:wsl_v5 // 삭제 전후 application ledger lifecycle을 순서대로 검증한다.
func TestIncrementTurnCountOnceDoesNotApplyAfterMetadataDeletionIntegration(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	stamp := time.Now().UTC().Format("20060102150405.000000000")
	metadata := &SessionMetadata{
		SessionID: "session-turn-delete-" + stamp,
		RoomID:    "room-turn-delete-" + stamp,
		UserID:    "user-turn-delete",
		Seq:       1,
	}
	if err := repo.Upsert(t.Context(), metadata); err != nil {
		t.Fatalf("Upsert() error = %v", err)
	}
	if _, err := repo.IncrementTurnCountOnce(t.Context(), metadata.SessionID, "message:before-delete", "preview"); err != nil {
		t.Fatalf("IncrementTurnCountOnce() before delete error = %v", err)
	}
	if err := repo.Delete(t.Context(), metadata.SessionID); err != nil {
		t.Fatalf("Delete() error = %v", err)
	}

	result, err := repo.IncrementTurnCountOnce(t.Context(), metadata.SessionID, "message:after-delete", "must not apply")
	if err != nil {
		t.Fatalf("IncrementTurnCountOnce() after delete error = %v", err)
	}
	if result.SessionFound || result.Applied {
		t.Fatalf("IncrementTurnCountOnce() after delete = %#v, want missing and not applied", result)
	}

	var applications int
	if err := pool.QueryRow(t.Context(), `SELECT count(*) FROM session_turn_applications WHERE session_id = $1`, metadata.SessionID).Scan(&applications); err != nil {
		t.Fatalf("count turn applications: %v", err)
	}
	if applications != 0 {
		t.Fatalf("turn applications after metadata delete = %d, want cascade cleanup", applications)
	}
}

//nolint:wsl_v5 // 두 독립 identity validation을 함께 검증한다.
func TestIncrementTurnCountOnceRejectsBlankIdentity(t *testing.T) {
	repo := NewPGMetadataRepo(nil)

	if _, err := repo.IncrementTurnCountOnce(t.Context(), "", "message:x", "preview"); err == nil {
		t.Fatal("IncrementTurnCountOnce() blank session error = nil")
	}
	if _, err := repo.IncrementTurnCountOnce(t.Context(), "session-x", " ", "preview"); err == nil {
		t.Fatal("IncrementTurnCountOnce() blank canonical message error = nil")
	}
}
