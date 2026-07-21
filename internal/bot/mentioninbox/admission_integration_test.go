package mentioninbox_test

import (
	"context"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

func TestAdmissionRecorderAppliesTenMinuteBoundaryAndDedup(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"9001"},
		RecentWindow:  10 * time.Minute,
	}, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	due := mentionWebhook("capture-due", "1", "100", "8001", "민수\n관리자", "9001")
	recent := mentionWebhook("capture-recent", "1", "101", "8002", "영희", "9001")

	applyAdmission(t, pool, recorder, due, returnedAt.Add(-10*time.Minute))
	applyAdmission(t, pool, recorder, due, returnedAt.Add(-10*time.Minute))
	applyAdmission(t, pool, recorder, recent, returnedAt.Add(-9*time.Minute))
	applyAdmission(t, pool, recorder, returnWebhook("return", "1", "200", "9001", nil), returnedAt)

	assertAdmissionBoundaryItems(t, pool)
	assertAdmissionBoundaryClaim(t, pool)
}

func TestAdmissionRecorderDoesNotConsumeMentionAdmittedAfterReturnTimestamp(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"9001"},
	}, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("future-capture", "1", "150", "8001", "민수", "9001"), returnedAt.Add(time.Second))
	applyAdmission(t, pool, recorder, returnWebhook("return-before-capture", "1", "200", "9001", nil), returnedAt)

	var state string

	if err := pool.QueryRow(t.Context(), "SELECT state FROM mention_inbox_items WHERE source_message_id = '150'").Scan(&state); err != nil {
		t.Fatalf("load future mention state: %v", err)
	}

	if state != mentioninbox.ItemStatePending {
		t.Fatalf("future mention state = %q, want pending", state)
	}

	var claimCount int

	if err := pool.QueryRow(t.Context(), "SELECT count(*) FROM mention_digest_claims").Scan(&claimCount); err != nil {
		t.Fatalf("count claims after earlier return: %v", err)
	}

	if claimCount != 0 {
		t.Fatalf("claim count = %d, want 0 for a later-admitted mention", claimCount)
	}
}

func TestAdmissionRecorderZeroRecentWindowClaimsImmediateMention(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"9001"},
		RecentWindow:  0,
	}, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture-immediate", "1", "150", "8001", "민수", "9001"), returnedAt.Add(-time.Second))
	applyAdmission(t, pool, recorder, returnWebhook("return-immediate", "1", "200", "9001", nil), returnedAt)

	var state string

	if err := pool.QueryRow(t.Context(), "SELECT state FROM mention_inbox_items WHERE source_message_id = '150'").Scan(&state); err != nil {
		t.Fatalf("load immediate mention state: %v", err)
	}

	if state != mentioninbox.ItemStateClaimed {
		t.Fatalf("immediate mention state = %q, want claimed", state)
	}
}

func TestAdmissionRecorderClaimsAtMostFiftyAndKeepsOneActiveClaim(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"9001"},
	}, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	admitMentionBatch(t, pool, recorder, returnedAt, 55)
	admitConcurrentReturns(t, pool, recorder, returnedAt)
	assertBoundedClaimCounts(t, pool)
}

func TestAdmissionRecorderUsesDeterministicLocksAcrossCaptureAndReturnScopes(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"9001", "9002"},
	}, nil)
	admittedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	messages := []*webhook.Message{
		mentionWebhook("cross-a", "1", "3000", "9001", "A", "9002"),
		mentionWebhook("cross-b", "1", "3001", "9002", "B", "9001"),
	}

	ctx, cancel := context.WithTimeout(t.Context(), 5*time.Second)
	defer cancel()

	var wait sync.WaitGroup

	errorsCh := make(chan error, len(messages))

	for _, message := range messages {
		wait.Add(1)

		go func(message *webhook.Message) {
			defer wait.Done()

			tx, err := pool.Begin(ctx)
			if err != nil {
				errorsCh <- err
				return
			}

			defer func() { _ = tx.Rollback(context.WithoutCancel(ctx)) }()

			if _, err := recorder.RecordAdmission(ctx, tx, message, admittedAt); err != nil {
				errorsCh <- err
				return
			}

			if err := tx.Commit(ctx); err != nil {
				errorsCh <- err
			}
		}(message)
	}

	wait.Wait()
	close(errorsCh)

	for err := range errorsCh {
		if err != nil {
			t.Fatalf("cross capture/return admission: %v", err)
		}
	}

	var itemCount int

	if err := pool.QueryRow(t.Context(), "SELECT count(*) FROM mention_inbox_items").Scan(&itemCount); err != nil {
		t.Fatalf("count cross mention inbox items: %v", err)
	}

	if itemCount != 2 {
		t.Fatalf("cross mention inbox item count = %d, want 2", itemCount)
	}
}

func TestPostgresRepositoryKeepsPreparedBodyImmutableAndCompletesAtomically(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"9001"},
	}, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return", "1", "200", "9001", nil), returnedAt)

	repository := mentioninbox.NewPostgresRepository(pool, nil)
	prepared, body := prepareStoredClaim(t, repository)

	assertPreparedClaimImmutable(t, repository, prepared.ID, body)
	completePreparedClaim(t, repository, prepared.ID, returnedAt)
	assertDeliveredClaim(t, pool, prepared.ID)
}
