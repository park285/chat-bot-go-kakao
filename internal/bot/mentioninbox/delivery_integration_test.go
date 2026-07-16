package mentioninbox_test

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

func TestPostgresRepositoryRecordDeliveryStartKeepsFirstAttempt(t *testing.T) {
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
