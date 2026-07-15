package mentioninbox_test

import (
	"context"
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
)

func TestAdmissionRecorderAppliesTenMinuteBoundaryAndDedup(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"target"},
	}, nil)
	returnedAt := time.Date(2026, 7, 15, 12, 0, 0, 0, time.UTC)

	due := mentionWebhook("capture-due", "1", "100", "sender-1", "민수\n관리자", "target")
	recent := mentionWebhook("capture-recent", "1", "101", "sender-2", "영희", "target")
	applyAdmission(t, pool, recorder, due, returnedAt.Add(-10*time.Minute))
	applyAdmission(t, pool, recorder, due, returnedAt.Add(-10*time.Minute))
	applyAdmission(t, pool, recorder, recent, returnedAt.Add(-9*time.Minute))
	applyAdmission(t, pool, recorder, returnWebhook("return", "1", "200", "target", nil), returnedAt)

	var itemCount int
	if err := pool.QueryRow(t.Context(), "SELECT count(*) FROM mention_inbox_items").Scan(&itemCount); err != nil {
		t.Fatalf("count mention inbox items: %v", err)
	}
	if itemCount != 2 {
		t.Fatalf("mention inbox item count = %d, want 2", itemCount)
	}

	var dueState, recentState, recentReason string
	if err := pool.QueryRow(t.Context(), "SELECT state FROM mention_inbox_items WHERE source_message_id = '100'").Scan(&dueState); err != nil {
		t.Fatalf("load exact-boundary item: %v", err)
	}
	if err := pool.QueryRow(t.Context(), "SELECT state, resolution_reason FROM mention_inbox_items WHERE source_message_id = '101'").Scan(&recentState, &recentReason); err != nil {
		t.Fatalf("load recent item: %v", err)
	}
	if dueState != mentioninbox.ItemStateClaimed {
		t.Fatalf("exact ten-minute item state = %q, want claimed", dueState)
	}
	if recentState != mentioninbox.ItemStateIgnored || recentReason != mentioninbox.ResolutionRecentReturn {
		t.Fatalf("recent item state/reason = %q/%q, want ignored/recent_return", recentState, recentReason)
	}

	var threadID string
	var scope int
	var remaining int
	if err := pool.QueryRow(t.Context(), `
		SELECT reply_thread_id, reply_thread_scope, remaining_count
		FROM mention_digest_claims
		WHERE state = 'preparing'`).Scan(&threadID, &scope, &remaining); err != nil {
		t.Fatalf("load mention digest claim: %v", err)
	}
	if threadID != "200" || scope != 2 || remaining != 0 {
		t.Fatalf("claim reply target = thread %q scope %d remaining %d, want 200/2/0", threadID, scope, remaining)
	}

	var snapshot string
	if err := pool.QueryRow(t.Context(), "SELECT sender_name_snapshot FROM mention_inbox_items WHERE source_message_id = '100'").Scan(&snapshot); err != nil {
		t.Fatalf("load sender snapshot: %v", err)
	}
	if snapshot != "민수 관리자" {
		t.Fatalf("sender snapshot = %q, want sanitized bounded name", snapshot)
	}
}

func TestAdmissionRecorderDoesNotConsumeMentionAdmittedAfterReturnTimestamp(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"target"},
	}, nil)
	returnedAt := time.Date(2026, 7, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("future-capture", "1", "150", "sender", "민수", "target"), returnedAt.Add(time.Second))
	applyAdmission(t, pool, recorder, returnWebhook("return-before-capture", "1", "200", "target", nil), returnedAt)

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

func TestAdmissionRecorderClaimsAtMostFiftyAndKeepsOneActiveClaim(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"target"},
	}, nil)
	returnedAt := time.Date(2026, 7, 15, 12, 0, 0, 0, time.UTC)

	for index := 0; index < 55; index++ {
		message := mentionWebhook(
			fmt.Sprintf("capture-%d", index),
			"1",
			fmt.Sprintf("%d", 1000+index),
			fmt.Sprintf("sender-%d", index),
			"보낸 사람",
			"target",
		)
		applyAdmission(t, pool, recorder, message, returnedAt.Add(-time.Hour-time.Duration(index)*time.Second))
	}

	returns := []*webhook.Message{
		returnWebhook("return-a", "1", "2000", "target", nil),
		returnWebhook("return-b", "1", "2001", "target", nil),
	}
	var wait sync.WaitGroup
	errorsCh := make(chan error, len(returns))
	for index, message := range returns {
		wait.Add(1)
		go func(index int, message *webhook.Message) {
			defer wait.Done()

			tx, err := pool.Begin(t.Context())
			if err != nil {
				errorsCh <- err
				return
			}
			defer func() { _ = tx.Rollback(context.Background()) }()

			hook, err := recorder.RecordAdmission(t.Context(), tx, message, returnedAt.Add(time.Duration(index)*time.Second))
			if err != nil {
				errorsCh <- err
				return
			}
			if err := tx.Commit(t.Context()); err != nil {
				errorsCh <- err
				return
			}
			if hook != nil {
				hook()
			}
		}(index, message)
	}
	wait.Wait()
	close(errorsCh)
	for err := range errorsCh {
		if err != nil {
			t.Fatalf("concurrent return admission: %v", err)
		}
	}

	var activeClaims, claimedItems, pendingItems, remaining int
	if err := pool.QueryRow(t.Context(), "SELECT count(*) FROM mention_digest_claims WHERE state IN ('preparing', 'ready')").Scan(&activeClaims); err != nil {
		t.Fatalf("count active claims: %v", err)
	}
	if err := pool.QueryRow(t.Context(), "SELECT count(*) FROM mention_inbox_items WHERE state = 'claimed'").Scan(&claimedItems); err != nil {
		t.Fatalf("count claimed items: %v", err)
	}
	if err := pool.QueryRow(t.Context(), "SELECT count(*) FROM mention_inbox_items WHERE state = 'pending'").Scan(&pendingItems); err != nil {
		t.Fatalf("count pending items: %v", err)
	}
	if err := pool.QueryRow(t.Context(), "SELECT remaining_count FROM mention_digest_claims WHERE state = 'preparing'").Scan(&remaining); err != nil {
		t.Fatalf("load remaining count: %v", err)
	}

	if activeClaims != 1 || claimedItems != mentioninbox.MaxClaimItems || pendingItems != 5 || remaining != 5 {
		t.Fatalf("claim counts = active %d claimed %d pending %d remaining %d, want 1/50/5/5", activeClaims, claimedItems, pendingItems, remaining)
	}
}

func TestAdmissionRecorderUsesDeterministicLocksAcrossCaptureAndReturnScopes(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"a", "b"},
	}, nil)
	admittedAt := time.Date(2026, 7, 15, 12, 0, 0, 0, time.UTC)
	messages := []*webhook.Message{
		mentionWebhook("cross-a", "1", "3000", "a", "A", "b"),
		mentionWebhook("cross-b", "1", "3001", "b", "B", "a"),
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
			defer func() { _ = tx.Rollback(context.Background()) }()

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
		TargetUserIDs: []string{"target"},
	}, nil)
	returnedAt := time.Date(2026, 7, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture", "1", "100", "sender", "민수", "target"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return", "1", "200", "target", nil), returnedAt)

	repository := mentioninbox.NewPostgresRepository(pool, nil)
	claim, ok, err := repository.LoadActiveClaim(t.Context(), "1", "target")
	if err != nil || !ok {
		t.Fatalf("LoadActiveClaim() = %#v, %v, %v", claim, ok, err)
	}
	items, err := repository.ListClaimItems(t.Context(), claim.ID)
	if err != nil {
		t.Fatalf("ListClaimItems() error = %v", err)
	}
	body, err := mentioninbox.RenderDigest(claim, items, nil)
	if err != nil {
		t.Fatalf("RenderDigest() error = %v", err)
	}

	prepared, err := repository.PrepareClaim(t.Context(), claim.ID, body, mentioninbox.MarkdownSHA256(body))
	if err != nil {
		t.Fatalf("PrepareClaim() error = %v", err)
	}
	if _, err := repository.PrepareClaim(t.Context(), claim.ID, body, mentioninbox.MarkdownSHA256(body)); err != nil {
		t.Fatalf("idempotent PrepareClaim() error = %v", err)
	}
	raced, err := repository.PrepareClaim(t.Context(), claim.ID, body+"changed", "")
	if err != nil {
		t.Fatalf("PrepareClaim() CAS loser error = %v", err)
	}
	if raced.MarkdownBody != body || raced.BodySHA256 != mentioninbox.MarkdownSHA256(body) {
		t.Fatalf("PrepareClaim() CAS loser body/hash = %q/%q, want stored immutable content", raced.MarkdownBody, raced.BodySHA256)
	}

	if err := repository.RecordAttempt(t.Context(), prepared.ID, returnedAt.Add(time.Minute)); err != nil {
		t.Fatalf("RecordAttempt() error = %v", err)
	}
	if err := repository.CompleteClaim(t.Context(), prepared.ID, returnedAt.Add(2*time.Minute)); err != nil {
		t.Fatalf("CompleteClaim() error = %v", err)
	}
	if err := repository.CompleteClaim(t.Context(), prepared.ID, returnedAt.Add(3*time.Minute)); err != nil {
		t.Fatalf("idempotent CompleteClaim() error = %v", err)
	}

	var claimState, itemState, reason string
	if err := pool.QueryRow(t.Context(), "SELECT state FROM mention_digest_claims WHERE id = $1", prepared.ID).Scan(&claimState); err != nil {
		t.Fatalf("load completed claim state: %v", err)
	}
	if err := pool.QueryRow(t.Context(), "SELECT state, resolution_reason FROM mention_inbox_items WHERE claim_id = $1", prepared.ID).Scan(&itemState, &reason); err != nil {
		t.Fatalf("load completed item state: %v", err)
	}
	if claimState != mentioninbox.ClaimStateDelivered || itemState != mentioninbox.ItemStateDelivered || reason != mentioninbox.ResolutionDelivered {
		t.Fatalf("terminal states = claim %q item %q reason %q", claimState, itemState, reason)
	}
}

func newMentionInboxTestPool(t *testing.T) *pgxpool.Pool {
	t.Helper()

	dsn := dbtest.RequireDSN(t)
	db, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())
	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	pool, err := pgxpool.New(t.Context(), tempDSN)
	if err != nil {
		t.Fatalf("pgxpool.New() error = %v", err)
	}
	t.Cleanup(pool.Close)

	return pool
}

func applyAdmission(t *testing.T, pool *pgxpool.Pool, recorder *mentioninbox.AdmissionRecorder, message *webhook.Message, admittedAt time.Time) {
	t.Helper()

	tx, err := pool.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin admission transaction: %v", err)
	}
	defer func() { _ = tx.Rollback(context.Background()) }()

	hook, err := recorder.RecordAdmission(t.Context(), tx, message, admittedAt)
	if err != nil {
		t.Fatalf("RecordAdmission() error = %v", err)
	}
	if err := tx.Commit(t.Context()); err != nil {
		t.Fatalf("commit admission transaction: %v", err)
	}
	if hook != nil {
		hook()
	}
}

func mentionWebhook(messageID, roomID, chatLogID, senderUserID, senderName, targetUserID string) *webhook.Message {
	return &webhook.Message{
		Room:   roomID,
		Sender: &senderName,
		JSON: &webhook.MessageJSON{
			MessageID: messageID,
			ChatID:    roomID,
			ChatLogID: chatLogID,
			UserID:    senderUserID,
			Mentions: []webhook.WebhookMention{{
				UserID: targetUserID,
			}},
		},
	}
}

func returnWebhook(messageID, roomID, chatLogID, targetUserID string, threadID *string) *webhook.Message {
	return &webhook.Message{
		Room: roomID,
		JSON: &webhook.MessageJSON{
			MessageID: messageID,
			ChatID:    roomID,
			ChatLogID: chatLogID,
			UserID:    targetUserID,
			ThreadID:  threadID,
		},
	}
}
