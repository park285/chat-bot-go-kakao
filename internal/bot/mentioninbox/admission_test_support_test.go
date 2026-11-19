package mentioninbox_test

import (
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

const testRetention = 30 * 24 * time.Hour

func newAdmissionRecorder(t *testing.T, policy mentioninbox.Policy, metrics mentioninbox.AdmissionMetrics) *mentioninbox.AdmissionRecorder {
	t.Helper()

	recorder, err := mentioninbox.NewAdmissionRecorder(policy, metrics)
	if err != nil {
		t.Fatalf("NewAdmissionRecorder() error = %v", err)
	}

	return recorder
}

func newMentionInboxTestPool(t *testing.T) *pgxpool.Pool {
	t.Helper()

	dsn := dbtest.RequireDSN(t)
	db, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db, db.Config().ConnConfig.User); err != nil {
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

	defer func() {
		if rollbackErr := pgxdb.Rollback(t.Context(), tx); rollbackErr != nil {
			t.Errorf("Rollback() error = %v", rollbackErr)
		}
	}()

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
			ChatLogID: chatLogID,
			UserID:    senderUserID,
			Mentions: []webhook.WebhookMention{{
				UserID: targetUserID,
			}},
		},
	}
}

func returnWebhook(messageID, chatLogID, targetUserID string) *webhook.Message {
	return returnWebhookWithThreadScope(messageID, "1", chatLogID, targetUserID, nil, nil)
}

func returnWebhookWithThreadScope(messageID, roomID, chatLogID, targetUserID string, threadID *string, threadScope *int) *webhook.Message {
	return &webhook.Message{
		Room: roomID,
		JSON: &webhook.MessageJSON{
			MessageID:   messageID,
			ChatLogID:   chatLogID,
			UserID:      targetUserID,
			ThreadID:    threadID,
			ThreadScope: threadScope,
		},
	}
}

func assertAdmissionBoundaryItems(t *testing.T, pool *pgxpool.Pool) {
	t.Helper()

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

	var snapshot string

	if err := pool.QueryRow(t.Context(), "SELECT sender_name_snapshot FROM mention_inbox_items WHERE source_message_id = '100'").Scan(&snapshot); err != nil {
		t.Fatalf("load sender snapshot: %v", err)
	}

	if snapshot != "민수 관리자" {
		t.Fatalf("sender snapshot = %q, want sanitized bounded name", snapshot)
	}
}

func assertAdmissionBoundaryClaim(t *testing.T, pool *pgxpool.Pool) {
	t.Helper()

	var (
		threadID  string
		scope     int
		remaining int
	)

	if err := pool.QueryRow(t.Context(), `
		SELECT reply_thread_id, reply_thread_scope, remaining_count
		FROM mention_digest_claims
		WHERE state = 'preparing'`).Scan(&threadID, &scope, &remaining); err != nil {
		t.Fatalf("load mention digest claim: %v", err)
	}

	if threadID != "200" || scope != 2 || remaining != 0 {
		t.Fatalf("claim reply target = thread %q scope %d remaining %d, want 200/2/0", threadID, scope, remaining)
	}
}

func admitMentionBatch(
	t *testing.T,
	pool *pgxpool.Pool,
	recorder *mentioninbox.AdmissionRecorder,
	returnedAt time.Time,
	count int,
) {
	t.Helper()

	for index := range count {
		message := mentionWebhook(
			fmt.Sprintf("capture-%d", index),
			"1",
			fmt.Sprintf("%d", 1000+index),
			fmt.Sprintf("%d", 8000+index),
			"보낸 사람",
			"9001",
		)
		applyAdmission(t, pool, recorder, message, returnedAt.Add(-time.Hour-time.Duration(index)*time.Second))
	}
}

func admitConcurrentReturns(
	t *testing.T,
	pool *pgxpool.Pool,
	recorder *mentioninbox.AdmissionRecorder,
	returnedAt time.Time,
) {
	t.Helper()

	returns := []*webhook.Message{
		returnWebhook("return-a", "2000", "9001"),
		returnWebhook("return-b", "2001", "9001"),
	}
	errorsCh := make(chan error, 2*len(returns))

	var wait sync.WaitGroup

	for index, message := range returns {
		wait.Go(func() {
			tx, err := pool.Begin(t.Context())
			if err != nil {
				errorsCh <- err

				return
			}

			defer func() {
				if rollbackErr := pgxdb.Rollback(t.Context(), tx); rollbackErr != nil {
					errorsCh <- rollbackErr
				}
			}()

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
		})
	}

	wait.Wait()
	close(errorsCh)

	for err := range errorsCh {
		if err != nil {
			t.Fatalf("concurrent return admission: %v", err)
		}
	}
}

func assertBoundedClaimCounts(t *testing.T, pool *pgxpool.Pool) {
	t.Helper()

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

func prepareStoredClaim(t *testing.T, repository *mentioninbox.PostgresRepository) (mentioninbox.Claim, string) {
	t.Helper()

	return prepareStoredClaimFormat(t, repository, true)
}

func prepareStoredClaimFormat(t *testing.T, repository *mentioninbox.PostgresRepository, richText bool) (mentioninbox.Claim, string) {
	t.Helper()

	claim, found, err := repository.LoadActiveClaim(t.Context(), "1", "9001")
	if err != nil || !found {
		t.Fatalf("LoadActiveClaim() = %#v, %v, %v", claim, found, err)
	}

	items, err := repository.ListClaimItems(t.Context(), claim.ID)
	if err != nil {
		t.Fatalf("ListClaimItems() error = %v", err)
	}

	body, err := mentioninbox.RenderDigest(claim, items, nil)
	if err != nil {
		t.Fatalf("RenderDigest() error = %v", err)
	}

	prepared, err := repository.PrepareClaim(t.Context(), claim.ID, body, mentioninbox.MarkdownSHA256(body), richText)
	if err != nil {
		t.Fatalf("PrepareClaim() error = %v", err)
	}

	return prepared, body
}

func assertPreparedClaimImmutable(t *testing.T, repository *mentioninbox.PostgresRepository, claimID, body string) {
	t.Helper()

	if _, err := repository.PrepareClaim(t.Context(), claimID, body, mentioninbox.MarkdownSHA256(body), true); err != nil {
		t.Fatalf("idempotent PrepareClaim() error = %v", err)
	}

	raced, err := repository.PrepareClaim(t.Context(), claimID, body+"changed", "", false)
	if err != nil {
		t.Fatalf("PrepareClaim() CAS loser error = %v", err)
	}

	if raced.MarkdownBody != body || raced.BodySHA256 != mentioninbox.MarkdownSHA256(body) || !raced.RichText {
		t.Fatalf("PrepareClaim() CAS loser body/hash/richtext = %q/%q/%t, want stored immutable content", raced.MarkdownBody, raced.BodySHA256, raced.RichText)
	}
}

func completePreparedClaim(t *testing.T, repository *mentioninbox.PostgresRepository, claimID string, returnedAt time.Time) {
	t.Helper()

	if err := repository.CompleteClaim(t.Context(), claimID, returnedAt.Add(2*time.Minute)); err != nil {
		t.Fatalf("CompleteClaim() error = %v", err)
	}

	if err := repository.CompleteClaim(t.Context(), claimID, returnedAt.Add(3*time.Minute)); err != nil {
		t.Fatalf("idempotent CompleteClaim() error = %v", err)
	}
}

func assertDeliveredClaim(t *testing.T, pool *pgxpool.Pool, claimID string) {
	t.Helper()

	var claimState, itemState, reason string

	if err := pool.QueryRow(t.Context(), "SELECT state FROM mention_digest_claims WHERE id = $1", claimID).Scan(&claimState); err != nil {
		t.Fatalf("load completed claim state: %v", err)
	}

	if err := pool.QueryRow(t.Context(), "SELECT state, resolution_reason FROM mention_inbox_items WHERE claim_id = $1", claimID).Scan(&itemState, &reason); err != nil {
		t.Fatalf("load completed item state: %v", err)
	}

	if claimState != mentioninbox.ClaimStateDelivered || itemState != mentioninbox.ItemStateDelivered || reason != mentioninbox.ResolutionDelivered {
		t.Fatalf("terminal states = claim %q item %q reason %q", claimState, itemState, reason)
	}
}
