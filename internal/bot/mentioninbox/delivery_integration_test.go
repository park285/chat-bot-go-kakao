package mentioninbox_test

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

func TestPostgresRepositoryRecordDeliveryStartKeepsFirstAttempt(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled: true,
	}, nil)
	repository := mentioninbox.NewPostgresRepository(pool, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return", "200", "9001"), returnedAt)

	claim, _ := prepareStoredClaim(t, repository)
	firstAttemptAt := returnedAt.Add(time.Minute)
	secondAttemptAt := firstAttemptAt.Add(time.Hour)

	for _, attemptedAt := range []time.Time{firstAttemptAt, secondAttemptAt} {
		applied, err := repository.RecordDeliveryStart(t.Context(), claim.ID, attemptedAt)
		if err != nil || !applied {
			t.Fatalf("RecordDeliveryStart(%s) = %t, %v, want true/nil", attemptedAt, applied, err)
		}
	}

	var storedFirstAttemptAt time.Time

	if err := pool.QueryRow(
		t.Context(),
		"SELECT first_attempt_at FROM mention_digest_claims WHERE id = $1",
		claim.ID,
	).Scan(&storedFirstAttemptAt); err != nil {
		t.Fatalf("load first attempt time: %v", err)
	}

	if !storedFirstAttemptAt.Equal(firstAttemptAt) {
		t.Fatalf("first_attempt_at = %s, want %s", storedFirstAttemptAt, firstAttemptAt)
	}
}

func TestPreparedDigestKeepsStoredFormatOnRetry(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{Enabled: true}, nil)
	repository := mentioninbox.NewPostgresRepository(pool, nil)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)

	applyAdmission(t, pool, recorder, mentionWebhook("capture", "1", "100", "8001", "민수", "9001"), returnedAt.Add(-time.Hour))
	applyAdmission(t, pool, recorder, returnWebhook("return", "200", "9001"), returnedAt)

	claim, body := prepareStoredClaim(t, repository)
	if !claim.RichText {
		t.Fatal("new prepared digest did not persist richtext")
	}

	for _, richText := range []bool{true, false} {
		// false는 배포 전에 ready로 저장된 claim을 재현한다.
		if _, err := pool.Exec(t.Context(), "UPDATE mention_digest_claims SET rich_text = $2 WHERE id = $1", claim.ID, richText); err != nil {
			t.Fatalf("set persisted format: %v", err)
		}

		prepared, err := repository.PrepareClaim(t.Context(), claim.ID, body+"changed", mentioninbox.MarkdownSHA256(body+"changed"))
		if err != nil || prepared.RichText != richText || prepared.MarkdownBody != body {
			t.Fatalf("retry preparation changed stored payload: %#v, %v", prepared, err)
		}

		loaded, found, err := mentioninbox.NewPostgresRepository(pool, nil).LoadActiveClaim(t.Context(), "1", "9001")
		if err != nil || !found || loaded.RichText != richText || loaded.MarkdownBody != body || loaded.BodySHA256 != mentioninbox.MarkdownSHA256(body) {
			t.Fatalf("reload changed stored digest: %#v, %t, %v", loaded, found, err)
		}
	}
}
