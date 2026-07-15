package mentioninbox_test

import (
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgtype"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

func TestPostgresRepositoryFailClaimReleasesActiveClaimAndAllowsNextReturn(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"target"},
	}, nil)
	repository := mentioninbox.NewPostgresRepository(pool, nil)
	returnedAt := time.Date(2026, 7, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture-a", "1", "100", "sender", "민수", "target"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return-a", "1", "200", "target", nil), returnedAt)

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
	claim, err = repository.PrepareClaim(t.Context(), claim.ID, body, mentioninbox.MarkdownSHA256(body))
	if err != nil {
		t.Fatalf("PrepareClaim() error = %v", err)
	}

	failedAt := returnedAt.Add(time.Minute)
	if err := repository.FailClaim(t.Context(), claim.ID, failedAt); err != nil {
		t.Fatalf("FailClaim() error = %v", err)
	}
	if err := repository.FailClaim(t.Context(), claim.ID, failedAt.Add(time.Minute)); err != nil {
		t.Fatalf("idempotent FailClaim() error = %v", err)
	}

	var (
		claimState  string
		completedAt time.Time
		itemState   string
		claimID     pgtype.Text
		reason      string
		consumedAt  time.Time
	)
	if err := pool.QueryRow(t.Context(), `
		SELECT state, completed_at
		FROM mention_digest_claims
		WHERE id = $1`, claim.ID).Scan(&claimState, &completedAt); err != nil {
		t.Fatalf("load failed claim: %v", err)
	}
	if err := pool.QueryRow(t.Context(), `
		SELECT state, claim_id, resolution_reason, consumed_at
		FROM mention_inbox_items
		WHERE source_message_id = '100'`).Scan(&itemState, &claimID, &reason, &consumedAt); err != nil {
		t.Fatalf("load permanently resolved item: %v", err)
	}
	if claimState != mentioninbox.ClaimStateFailed || !completedAt.Equal(failedAt) {
		t.Fatalf("failed claim state/time = %q/%v, want failed/%v", claimState, completedAt, failedAt)
	}
	if itemState != mentioninbox.ItemStateIgnored || claimID.Valid || reason != mentioninbox.ResolutionPermanentFailure || !consumedAt.Equal(failedAt) {
		t.Fatalf(
			"failed item = state %q claim %v reason %q consumed %v",
			itemState,
			claimID,
			reason,
			consumedAt,
		)
	}
	if active, ok, err := repository.LoadActiveClaim(t.Context(), "1", "target"); err != nil || ok {
		t.Fatalf("LoadActiveClaim() after failure = %#v, %v, %v, want no active claim", active, ok, err)
	}

	secondMentionAt := returnedAt.Add(2 * time.Minute)
	secondReturnAt := returnedAt.Add(20 * time.Minute)
	applyAdmission(t, pool, recorder, mentionWebhook("capture-b", "1", "101", "sender", "민수", "target"), secondMentionAt)
	applyAdmission(t, pool, recorder, returnWebhook("return-b", "1", "201", "target", nil), secondReturnAt)

	nextClaim, ok, err := repository.LoadActiveClaim(t.Context(), "1", "target")
	if err != nil || !ok {
		t.Fatalf("LoadActiveClaim(next) = %#v, %v, %v", nextClaim, ok, err)
	}
	if nextClaim.ID != mentioninbox.ClaimID("1", "target", "201") || nextClaim.ID == claim.ID {
		t.Fatalf("next claim ID = %q, want a new return-scoped claim", nextClaim.ID)
	}
}

func TestPostgresRepositoryFailClaimSupportsPreparingClaimWithoutBody(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:       true,
		TargetUserIDs: []string{"target"},
	}, nil)
	repository := mentioninbox.NewPostgresRepository(pool, nil)
	returnedAt := time.Date(2026, 7, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture", "1", "100", "sender", "민수", "target"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return", "1", "200", "target", nil), returnedAt)

	claim, ok, err := repository.LoadActiveClaim(t.Context(), "1", "target")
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
