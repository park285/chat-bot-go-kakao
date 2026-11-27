package mentioninbox_test

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestStateRepositoryRecordDeliveryStartKeepsFirstAttempt(t *testing.T) {
	db := newMentionInboxTestDB(t)
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{
		Enabled:   true,
		Retention: testRetention,
	}, nil)
	repository := mentioninbox.NewStateRepository(db, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, db, recorder, mentionWebhook("capture", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, db, recorder, returnWebhook("return", "200", "9001"), returnedAt)

	claim, _ := prepareStoredClaim(t, repository)
	firstAttemptAt := returnedAt.Add(time.Minute)
	secondAttemptAt := firstAttemptAt.Add(time.Hour)

	for _, attemptedAt := range []time.Time{firstAttemptAt, secondAttemptAt} {
		applied, err := repository.RecordDeliveryStart(t.Context(), claim.ID, attemptedAt)
		if err != nil || !applied {
			t.Fatalf("RecordDeliveryStart(%s) = %t, %v, want true/nil", attemptedAt, applied, err)
		}
	}

	var storedFirstAttemptAt int64

	if err := db.Reader().QueryRowContext(t.Context(),
		"SELECT first_attempt_at FROM mention_digest_claims WHERE id = ?1",
		claim.ID,
	).Scan(&storedFirstAttemptAt); err != nil {
		t.Fatalf("load first attempt time: %v", err)
	}

	if storedFirstAttemptAt != firstAttemptAt.UnixMilli() {
		t.Fatalf("first_attempt_at = %d, want %s", storedFirstAttemptAt, firstAttemptAt)
	}
}

func TestPreparedDigestKeepsStoredFormatOnRetry(t *testing.T) {
	db := newMentionInboxTestDB(t)
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{Enabled: true, Retention: testRetention}, nil)
	repository := mentioninbox.NewStateRepository(db, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, db, recorder, mentionWebhook("capture", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, db, recorder, returnWebhook("return", "200", "9001"), returnedAt)

	claim, body := prepareStoredClaim(t, repository)
	if !claim.RichText {
		t.Fatal("new prepared digest did not persist richtext")
	}

	for _, richText := range []bool{true, false} {
		statedbtest.Exec(t, db, "UPDATE mention_digest_claims SET rich_text = ?2 WHERE id = ?1", claim.ID, richText)

		prepared, err := repository.PrepareClaim(t.Context(), claim.ID, body+"changed", mentioninbox.MarkdownSHA256(body+"changed"), !richText)
		if err != nil || prepared.RichText != richText || prepared.MarkdownBody != body {
			t.Fatalf("retry preparation changed stored payload: %#v, %v", prepared, err)
		}

		loaded, found, err := mentioninbox.NewStateRepository(db, nil).LoadActiveClaim(t.Context(), "1", "9001")
		if err != nil || !found || loaded.RichText != richText || loaded.MarkdownBody != body || loaded.BodySHA256 != mentioninbox.MarkdownSHA256(body) {
			t.Fatalf("reload changed stored digest: %#v, %t, %v", loaded, found, err)
		}
	}
}

func TestPreparedDigestPersistsPlaintextForNonOpenChat(t *testing.T) {
	db := newMentionInboxTestDB(t)
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{Enabled: true, Retention: testRetention}, nil)
	repository := mentioninbox.NewStateRepository(db, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, db, recorder, mentionWebhook("capture", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, db, recorder, returnWebhook("return", "200", "9001"), returnedAt)

	claim, body := prepareStoredClaimFormat(t, repository, false)
	if claim.RichText {
		t.Fatal("non-open-chat digest persisted richtext")
	}

	loaded, found, err := repository.LoadActiveClaim(t.Context(), "1", "9001")
	if err != nil || !found || loaded.RichText || loaded.MarkdownBody != body {
		t.Fatalf("reload = %#v, %t, %v, want stored plaintext digest", loaded, found, err)
	}
}
