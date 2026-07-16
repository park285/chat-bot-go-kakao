package mentioninbox_test

import (
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgtype"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

func TestPostgresRepositoryDeliveryAttemptLimitReleasesActiveClaimAndAllowsNextReturn(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"9001"},
	}, nil)
	repository := mentioninbox.NewPostgresRepository(pool, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture-a", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return-a", "1", "200", "9001", nil), returnedAt)

	claim, _ := prepareStoredClaim(t, repository)

	failedAt := recordFailureSequence(t, repository, claim.ID, returnedAt)

	raced, err := repository.RecordSendFailure(t.Context(), claim.ID, failedAt.Add(time.Minute))
	if err != nil || raced.Applied {
		t.Fatalf("post-terminal RecordSendFailure() = %#v, %v, want quiet unapplied pass", raced, err)
	}

	failClaimIdempotently(t, repository, claim.ID, failedAt.Add(2*time.Minute))
	assertFailedClaimState(t, pool, claim.ID, failedAt)
	assertClaimAttempts(t, pool, claim.ID, mentioninbox.MaxDeliveryAttempts)
	assertClaimAttemptTimes(t, pool, claim.ID, returnedAt.Add(time.Minute), failedAt)
	assertNoActiveClaim(t, repository)

	secondMentionAt := failedAt.Add(time.Minute)
	secondReturnAt := failedAt.Add(20 * time.Minute)

	applyAdmission(t, pool, recorder, mentionWebhook("capture-b", "1", "101", "8001", "민수", "9001"), secondMentionAt)
	applyAdmission(t, pool, recorder, returnWebhook("return-b", "1", "201", "9001", nil), secondReturnAt)

	assertNextActiveClaim(t, repository, claim.ID)
}

func recordFailureSequence(
	t *testing.T,
	repository *mentioninbox.PostgresRepository,
	claimID string,
	returnedAt time.Time,
) time.Time {
	t.Helper()

	failedAt := returnedAt

	for attempt := 1; attempt <= mentioninbox.MaxDeliveryAttempts; attempt++ {
		failedAt = returnedAt.Add(time.Duration(attempt) * time.Minute)

		result, err := repository.RecordSendFailure(t.Context(), claimID, failedAt)
		if err != nil {
			t.Fatalf("RecordSendFailure(%d) error = %v", attempt, err)
		}

		wantState := mentioninbox.ClaimStateReady

		if attempt == mentioninbox.MaxDeliveryAttempts {
			wantState = mentioninbox.ClaimStateFailed
		}

		if !result.Applied || result.Attempts != attempt || result.State != wantState {
			t.Fatalf("RecordSendFailure(%d) = %#v, want applied %d/%q", attempt, result, attempt, wantState)
		}
	}

	return failedAt
}

func TestPostgresRepositoryRecordSendFailureSerializesConcurrentCarriers(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"9001"},
	}, nil)
	metrics := &resolveMetricsRecorder{}
	repository := mentioninbox.NewPostgresRepository(pool, metrics)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture-c", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return-c", "1", "200", "9001", nil), returnedAt)

	claim, _ := prepareStoredClaim(t, repository)

	carriers := 2 * mentioninbox.MaxDeliveryAttempts
	results := make([]mentioninbox.SendFailureResult, carriers)
	errs := make([]error, carriers)

	var wait sync.WaitGroup

	for index := range carriers {
		wait.Go(func() {
			results[index], errs[index] = repository.RecordSendFailure(
				t.Context(),
				claim.ID,
				returnedAt.Add(time.Duration(index+1)*time.Second),
			)
		})
	}

	wait.Wait()

	assertConcurrentSendFailureResults(t, results, errs)
	assertClaimAttempts(t, pool, claim.ID, mentioninbox.MaxDeliveryAttempts)
	assertNoActiveClaim(t, repository)

	if got := metrics.permanentResolves(); got != 1 {
		t.Fatalf("permanent_failure resolve observations = %d, want exactly 1", got)
	}
}

func assertConcurrentSendFailureResults(t *testing.T, results []mentioninbox.SendFailureResult, errs []error) {
	t.Helper()

	applied, terminal := 0, 0

	for index, result := range results {
		if errs[index] != nil {
			t.Fatalf("concurrent RecordSendFailure(%d) error = %v", index, errs[index])
		}

		if !result.Applied {
			continue
		}

		applied++

		if result.State == mentioninbox.ClaimStateFailed {
			terminal++
		}
	}

	if applied != mentioninbox.MaxDeliveryAttempts || terminal != 1 {
		t.Fatalf(
			"concurrent send failures = applied %d terminal %d, want %d/1",
			applied,
			terminal,
			mentioninbox.MaxDeliveryAttempts,
		)
	}
}

type resolveMetricsRecorder struct {
	mu       sync.Mutex
	resolves map[string]int
}

func (recorder *resolveMetricsRecorder) ObserveMentionInboxResolve(reason string, count int) {
	recorder.mu.Lock()
	defer recorder.mu.Unlock()

	if recorder.resolves == nil {
		recorder.resolves = make(map[string]int)
	}

	recorder.resolves[reason] += count
}

func (recorder *resolveMetricsRecorder) SetMentionDigestPending(int) {}

func (recorder *resolveMetricsRecorder) permanentResolves() int {
	recorder.mu.Lock()
	defer recorder.mu.Unlock()

	return recorder.resolves[mentioninbox.ResolutionPermanentFailure]
}

func assertClaimAttempts(t *testing.T, pool *pgxpool.Pool, claimID string, want int) {
	t.Helper()

	var attempts int

	if err := pool.QueryRow(t.Context(), "SELECT attempts FROM mention_digest_claims WHERE id = $1", claimID).Scan(&attempts); err != nil {
		t.Fatalf("load claim attempts: %v", err)
	}

	if attempts != want {
		t.Fatalf("claim attempts = %d, want %d", attempts, want)
	}
}

func assertClaimAttemptTimes(t *testing.T, pool *pgxpool.Pool, claimID string, wantFirst, wantLast time.Time) {
	t.Helper()

	var firstAttemptAt, lastAttemptAt time.Time

	if err := pool.QueryRow(
		t.Context(),
		"SELECT first_attempt_at, last_attempt_at FROM mention_digest_claims WHERE id = $1",
		claimID,
	).Scan(&firstAttemptAt, &lastAttemptAt); err != nil {
		t.Fatalf("load claim attempt times: %v", err)
	}

	if !firstAttemptAt.Equal(wantFirst) || !lastAttemptAt.Equal(wantLast) {
		t.Fatalf(
			"claim attempt times = first %s last %s, want %s/%s",
			firstAttemptAt,
			lastAttemptAt,
			wantFirst,
			wantLast,
		)
	}
}

func TestPostgresRepositoryFailClaimTransitionsReadyClaim(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"9001"},
	}, nil)
	repository := mentioninbox.NewPostgresRepository(pool, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return", "1", "200", "9001", nil), returnedAt)

	claim, _ := prepareStoredClaim(t, repository)
	failedAt := returnedAt.Add(time.Minute)

	if err := repository.FailClaim(t.Context(), claim.ID, failedAt); err != nil {
		t.Fatalf("FailClaim(ready) error = %v", err)
	}

	assertFailedClaimState(t, pool, claim.ID, failedAt)
	assertNoActiveClaim(t, repository)
}

func TestPostgresRepositoryFailClaimSupportsPreparingClaimWithoutBody(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"9001"},
	}, nil)
	repository := mentioninbox.NewPostgresRepository(pool, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return", "1", "200", "9001", nil), returnedAt)

	claim, ok, err := repository.LoadActiveClaim(t.Context(), "1", "9001")
	if err != nil || !ok || claim.State != mentioninbox.ClaimStatePreparing {
		t.Fatalf("LoadActiveClaim() = %#v, %v, %v, want preparing claim", claim, ok, err)
	}

	if err := repository.FailClaim(t.Context(), claim.ID, returnedAt.Add(time.Minute)); err != nil {
		t.Fatalf("FailClaim(preparing) error = %v", err)
	}

	var (
		state        string
		markdownBody pgtype.Text
		bodySHA256   pgtype.Text
	)

	if err := pool.QueryRow(t.Context(), `
		SELECT state, markdown_body, body_sha256
		FROM mention_digest_claims
		WHERE id = $1`, claim.ID).Scan(&state, &markdownBody, &bodySHA256); err != nil {
		t.Fatalf("load failed preparing claim: %v", err)
	}

	if state != mentioninbox.ClaimStateFailed || markdownBody.Valid || bodySHA256.Valid {
		t.Fatalf("failed preparing claim = state %q body %v hash %v", state, markdownBody, bodySHA256)
	}
}

func failClaimIdempotently(
	t *testing.T,
	repository *mentioninbox.PostgresRepository,
	claimID string,
	failedAt time.Time,
) {
	t.Helper()

	if err := repository.FailClaim(t.Context(), claimID, failedAt); err != nil {
		t.Fatalf("FailClaim() error = %v", err)
	}

	if err := repository.FailClaim(t.Context(), claimID, failedAt.Add(time.Minute)); err != nil {
		t.Fatalf("idempotent FailClaim() error = %v", err)
	}
}

func assertFailedClaimState(t *testing.T, pool *pgxpool.Pool, claimID string, failedAt time.Time) {
	t.Helper()

	var (
		claimState  string
		completedAt time.Time
		itemState   string
		itemClaimID pgtype.Text
		reason      string
		consumedAt  time.Time
	)

	if err := pool.QueryRow(t.Context(), `
		SELECT state, completed_at
		FROM mention_digest_claims
		WHERE id = $1`, claimID).Scan(&claimState, &completedAt); err != nil {
		t.Fatalf("load failed claim: %v", err)
	}

	if err := pool.QueryRow(t.Context(), `
		SELECT state, claim_id, resolution_reason, consumed_at
		FROM mention_inbox_items
		WHERE source_message_id = '100'`).Scan(&itemState, &itemClaimID, &reason, &consumedAt); err != nil {
		t.Fatalf("load permanently resolved item: %v", err)
	}

	if claimState != mentioninbox.ClaimStateFailed || !completedAt.Equal(failedAt) {
		t.Fatalf("failed claim state/time = %q/%v, want failed/%v", claimState, completedAt, failedAt)
	}

	if itemState != mentioninbox.ItemStateIgnored || itemClaimID.Valid || reason != mentioninbox.ResolutionPermanentFailure || !consumedAt.Equal(failedAt) {
		t.Fatalf(
			"failed item = state %q claim %v reason %q consumed %v",
			itemState,
			itemClaimID,
			reason,
			consumedAt,
		)
	}
}

func assertNoActiveClaim(t *testing.T, repository *mentioninbox.PostgresRepository) {
	t.Helper()

	active, found, err := repository.LoadActiveClaim(t.Context(), "1", "9001")
	if err != nil || found {
		t.Fatalf("LoadActiveClaim() after failure = %#v, %v, %v, want no active claim", active, found, err)
	}
}

func assertNextActiveClaim(t *testing.T, repository *mentioninbox.PostgresRepository, previousClaimID string) {
	t.Helper()

	nextClaim, found, err := repository.LoadActiveClaim(t.Context(), "1", "9001")
	if err != nil || !found {
		t.Fatalf("LoadActiveClaim(next) = %#v, %v, %v", nextClaim, found, err)
	}

	if nextClaim.ID != mentioninbox.ClaimID("1", "9001", "201") || nextClaim.ID == previousClaimID {
		t.Fatalf("next claim ID = %q, want a new return-scoped claim", nextClaim.ID)
	}
}
