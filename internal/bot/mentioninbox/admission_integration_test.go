package mentioninbox_test

import (
	"context"
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

func TestAdmissionRecorderAppliesTenMinuteBoundaryAndDedup(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{
		Enabled:      true,
		RecentWindow: 10 * time.Minute,
		Retention:    testRetention,
	}, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	due := mentionWebhook("capture-due", "1", "100", "8001", "민수\n관리자", "9001")
	recent := mentionWebhook("capture-recent", "1", "101", "8002", "영희", "9001")

	applyAdmission(t, pool, recorder, due, returnedAt.Add(-10*time.Minute))
	applyAdmission(t, pool, recorder, due, returnedAt.Add(-10*time.Minute))
	applyAdmission(t, pool, recorder, recent, returnedAt.Add(-9*time.Minute))
	applyAdmission(t, pool, recorder, returnWebhook("return", "200", "9001"), returnedAt)

	assertAdmissionBoundaryItems(t, pool)
	assertAdmissionBoundaryClaim(t, pool)
}

func TestAdmissionRecorderRoutesDigestByReturnThreadScope(t *testing.T) {
	t.Parallel()

	rootThreadID := "150"
	rootScope := 1
	threadScope := 2

	tests := []struct {
		name        string
		threadScope *int
		wantThread  string
	}{
		{name: "root return opens thread under return message", threadScope: &rootScope, wantThread: "200"},
		{name: "existing thread return stays in observed thread", threadScope: &threadScope, wantThread: "150"},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			pool := newMentionInboxTestPool(t)
			recorder := newAdmissionRecorder(t, mentioninbox.Policy{Enabled: true, Retention: testRetention}, nil)
			returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

			applyAdmission(t, pool, recorder, mentionWebhook("capture", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
			applyAdmission(t, pool, recorder, returnWebhookWithThreadScope("return", "1", "200", "9001", &rootThreadID, test.threadScope), returnedAt)

			var (
				gotThread string
				gotScope  int
			)

			if err := pool.QueryRow(t.Context(), `
				SELECT reply_thread_id, reply_thread_scope
				FROM mention_digest_claims
				WHERE return_message_id = '200'`).Scan(&gotThread, &gotScope); err != nil {
				t.Fatalf("load mention digest route: %v", err)
			}

			if gotThread != test.wantThread || gotScope != 2 {
				t.Fatalf("claim reply route = (%q, %d), want (%q, 2)", gotThread, gotScope, test.wantThread)
			}
		})
	}
}

func TestAdmissionRecorderPersistsSourceContextIndependentlyOfDigestReplyTarget(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{Enabled: true, Retention: testRetention}, nil)
	admittedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	threadID := "700"
	validThreadScope := 2
	invalidThreadID := "invalid"

	ordinary := mentionWebhook("ordinary", "1", "100", "8001", "민수", "9001")
	thread := mentionWebhook("thread", "1", "101", "8002", "영희", "9001")

	thread.JSON.ThreadID = &threadID
	thread.JSON.ThreadScope = &validThreadScope

	unknown := mentionWebhook("unknown", "1", "102", "8003", "철수", "9001")

	unknown.JSON.ThreadID = &invalidThreadID
	unknown.JSON.ThreadScope = &validThreadScope

	applyAdmission(t, pool, recorder, ordinary, admittedAt)
	applyAdmission(t, pool, recorder, thread, admittedAt.Add(time.Second))
	applyAdmission(t, pool, recorder, unknown, admittedAt.Add(2*time.Second))
	assertStoredMentionSourceContexts(t, pool)
}

func assertStoredMentionSourceContexts(t *testing.T, pool *pgxpool.Pool) {
	t.Helper()

	rows, err := pool.Query(t.Context(), `
		SELECT source_message_id, source_thread_scope, COALESCE(source_thread_id, '')
		FROM mention_inbox_items
		ORDER BY source_message_id`)
	if err != nil {
		t.Fatalf("load mention source contexts: %v", err)
	}
	defer rows.Close()

	want := []struct {
		messageID string
		scope     int
		threadID  string
	}{
		{messageID: "100", scope: 1},
		{messageID: "101", scope: 2, threadID: "700"},
		{messageID: "102", scope: 0},
	}

	for index := range want {
		if !rows.Next() {
			t.Fatalf("source context row %d is missing", index)
		}

		var (
			messageID string
			scope     int
			storedID  string
		)

		if err := rows.Scan(&messageID, &scope, &storedID); err != nil {
			t.Fatalf("scan mention source context: %v", err)
		}

		if messageID != want[index].messageID || scope != want[index].scope || storedID != want[index].threadID {
			t.Fatalf(
				"source context = (%q, %d, %q), want (%q, %d, %q)",
				messageID,
				scope,
				storedID,
				want[index].messageID,
				want[index].scope,
				want[index].threadID,
			)
		}
	}

	if rows.Next() {
		t.Fatal("unexpected extra mention source context row")
	}

	if err := rows.Err(); err != nil {
		t.Fatalf("iterate mention source contexts: %v", err)
	}
}

func TestAdmissionRecorderDoesNotConsumeMentionAdmittedAfterReturnTimestamp(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{
		Enabled:   true,
		Retention: testRetention,
	}, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("future-capture", "1", "150", "8001", "민수", "9001"), returnedAt.Add(time.Second))
	applyAdmission(t, pool, recorder, returnWebhook("return-before-capture", "200", "9001"), returnedAt)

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
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{
		Enabled:      true,
		RecentWindow: 0,
		Retention:    testRetention,
	}, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture-immediate", "1", "150", "8001", "민수", "9001"), returnedAt.Add(-time.Second))
	applyAdmission(t, pool, recorder, returnWebhook("return-immediate", "200", "9001"), returnedAt)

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
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{
		Enabled:   true,
		Retention: testRetention,
	}, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	admitMentionBatch(t, pool, recorder, returnedAt, 55)
	admitConcurrentReturns(t, pool, recorder, returnedAt)
	assertBoundedClaimCounts(t, pool)
}

func TestAdmissionRecorderAbsorbsRedeliveredReturnAgainstTerminalClaim(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	metrics := &claimResultRecorder{results: make(map[string]int)}
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{
		Enabled:   true,
		Retention: testRetention,
	}, metrics)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	admitMentionBatch(t, pool, recorder, returnedAt, 55)

	returnMessage := returnWebhook("return-redelivered", "2000", "9001")
	applyAdmission(t, pool, recorder, returnMessage, returnedAt)

	repository := mentioninbox.NewPostgresRepository(pool, nil)
	prepared, _ := prepareStoredClaim(t, repository)
	completePreparedClaim(t, repository, prepared.ID, returnedAt)

	applyAdmission(t, pool, recorder, returnMessage, returnedAt.Add(time.Minute))

	assertTerminalClaimSurvivesRedelivery(t, pool, prepared.ID)

	if metrics.results[mentioninbox.ClaimResultCreated] != 1 || metrics.results[mentioninbox.ClaimResultActiveExists] != 1 {
		t.Fatalf("claim results = %v, want one created and one active_exists", metrics.results)
	}
}

func assertTerminalClaimSurvivesRedelivery(t *testing.T, pool *pgxpool.Pool, claimID string) {
	t.Helper()

	var (
		claimCount int
		claimState string
	)

	if err := pool.QueryRow(t.Context(), "SELECT count(*) FROM mention_digest_claims").Scan(&claimCount); err != nil {
		t.Fatalf("count claims after redelivery: %v", err)
	}

	if err := pool.QueryRow(t.Context(), "SELECT state FROM mention_digest_claims WHERE id = $1", claimID).Scan(&claimState); err != nil {
		t.Fatalf("load claim state after redelivery: %v", err)
	}

	if claimCount != 1 || claimState != mentioninbox.ClaimStateDelivered {
		t.Fatalf("claims after redelivery = %d rows in state %q, want 1 delivered", claimCount, claimState)
	}

	var pending, claimed, delivered, attachedPending int

	if err := pool.QueryRow(t.Context(), `
		SELECT count(*) FILTER (WHERE state = 'pending'),
		       count(*) FILTER (WHERE state = 'claimed'),
		       count(*) FILTER (WHERE state = 'delivered' AND claim_id = $1),
		       count(*) FILTER (WHERE state = 'pending' AND claim_id IS NOT NULL)
		FROM mention_inbox_items`, claimID).Scan(&pending, &claimed, &delivered, &attachedPending); err != nil {
		t.Fatalf("count items after redelivery: %v", err)
	}

	if pending != 5 || claimed != 0 || delivered != mentioninbox.MaxClaimItems || attachedPending != 0 {
		t.Fatalf(
			"items after redelivery = pending %d claimed %d delivered %d attached-pending %d, want 5/0/%d/0",
			pending, claimed, delivered, attachedPending, mentioninbox.MaxClaimItems,
		)
	}
}

type claimResultRecorder struct {
	results map[string]int
}

func (*claimResultRecorder) ObserveMentionInboxRecord(string, int)              {}
func (*claimResultRecorder) ObserveMentionInboxResolve(string, int)             {}
func (*claimResultRecorder) ObserveMentionInboxPolicyBlock(string, string, int) {}

func (recorder *claimResultRecorder) ObserveMentionDigestClaim(result string) {
	recorder.results[result]++
}

func TestAdmissionRecorderUsesDeterministicLocksAcrossCaptureAndReturnScopes(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{
		Enabled:   true,
		Retention: testRetention,
	}, nil)
	admittedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	messages := []*webhook.Message{
		mentionWebhook("cross-a", "1", "3000", "9001", "A", "9002"),
		mentionWebhook("cross-b", "1", "3001", "9002", "B", "9001"),
	}

	ctx, cancel := context.WithTimeout(t.Context(), 5*time.Second)
	defer cancel()

	var wait sync.WaitGroup

	errorsCh := make(chan error, 2*len(messages))

	for _, message := range messages {
		wait.Go(func() {
			tx, err := pool.Begin(ctx)
			if err != nil {
				errorsCh <- err
				return
			}

			defer func() {
				if rollbackErr := pgxdb.Rollback(ctx, tx); rollbackErr != nil {
					errorsCh <- rollbackErr
				}
			}()

			if _, err := recorder.RecordAdmission(ctx, tx, message, admittedAt); err != nil {
				errorsCh <- err
				return
			}

			if err := tx.Commit(ctx); err != nil {
				errorsCh <- err
			}
		})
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

func TestAdmissionRecorderAppliesRoomAndUserOptOutsIndependently(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	metrics := &admissionPolicyMetrics{blocks: make(map[string]int)}
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{
		Enabled:         true,
		DisabledRoomIDs: []string{"10"},
		DisabledUserIDs: []string{"9001"},
		RecentWindow:    0,
		Retention:       testRetention,
	}, metrics)
	admittedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("disabled-user", "1", "100", "8001", "A", "9001"), admittedAt)
	applyAdmission(t, pool, recorder, mentionWebhook("enabled-user", "1", "101", "8001", "A", "9002"), admittedAt)
	applyAdmission(t, pool, recorder, mentionWebhook("disabled-room", "10", "102", "8001", "A", "9002"), admittedAt)

	var itemCount int

	if err := pool.QueryRow(t.Context(), "SELECT count(*) FROM mention_inbox_items").Scan(&itemCount); err != nil {
		t.Fatalf("count opt-out mention inbox items: %v", err)
	}

	if itemCount != 1 {
		t.Fatalf("opt-out mention inbox item count = %d, want 1 for enabled user only", itemCount)
	}

	applyAdmission(t, pool, recorder, returnWebhook("disabled-user-return", "200", "9001"), admittedAt.Add(time.Second))
	applyAdmission(t, pool, recorder, returnWebhook("enabled-user-return", "201", "9002"), admittedAt.Add(time.Second))

	var claimTarget string

	if err := pool.QueryRow(t.Context(), "SELECT target_user_id FROM mention_digest_claims").Scan(&claimTarget); err != nil {
		t.Fatalf("load opt-out digest claim: %v", err)
	}

	if claimTarget != "9002" {
		t.Fatalf("opt-out digest target = %q, want enabled user", claimTarget)
	}

	if metrics.blocks["admission:room"] != 1 || metrics.blocks["admission:user"] != 2 {
		t.Fatalf("policy block metrics = %v, want room=1 user=2", metrics.blocks)
	}
}

type admissionPolicyMetrics struct {
	blocks map[string]int
}

func (*admissionPolicyMetrics) ObserveMentionInboxRecord(string, int)  {}
func (*admissionPolicyMetrics) ObserveMentionInboxResolve(string, int) {}
func (*admissionPolicyMetrics) ObserveMentionDigestClaim(string)       {}

func (metrics *admissionPolicyMetrics) ObserveMentionInboxPolicyBlock(phase, scope string, count int) {
	metrics.blocks[phase+":"+scope] += count
}

func TestPostgresRepositoryKeepsPreparedBodyImmutableAndCompletesAtomically(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{
		Enabled:   true,
		Retention: testRetention,
	}, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return", "200", "9001"), returnedAt)

	repository := mentioninbox.NewPostgresRepository(pool, nil)
	prepared, body := prepareStoredClaim(t, repository)

	assertPreparedClaimImmutable(t, repository, prepared.ID, body)
	completePreparedClaim(t, repository, prepared.ID, returnedAt)
	assertDeliveredClaim(t, pool, prepared.ID)
}
