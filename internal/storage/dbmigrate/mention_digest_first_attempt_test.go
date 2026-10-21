package dbmigrate_test

import (
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestMentionDigestFirstAttemptMigrationUsesConservativeBackfill(t *testing.T) {
	t.Parallel()

	db := newMentionDigestMigrationDB(t)
	createdAt := time.Date(2026, time.July, 1, 0, 0, 0, 0, time.UTC)
	lastAttemptAt := createdAt.Add(143 * time.Hour)

	insertMentionDigestClaim(t, db, strings.Repeat("a", 64), "1", "target", createdAt, 2, &lastAttemptAt)
	applyMentionDigestFirstAttemptMigration(t, db)

	firstAttemptAt := loadMentionDigestFirstAttempt(t, db, strings.Repeat("a", 64))
	if !firstAttemptAt.Equal(createdAt) {
		t.Fatalf("first_attempt_at = %s, want conservative created_at %s", firstAttemptAt, createdAt)
	}
}

func TestMentionDigestFirstAttemptMigrationSupportsLegacyWriter(t *testing.T) {
	t.Parallel()

	db := newMentionDigestMigrationDB(t)
	createdAt := time.Date(2026, time.July, 1, 0, 0, 0, 0, time.UTC)
	claimID := strings.Repeat("c", 64)

	applyMentionDigestFirstAttemptMigration(t, db)
	insertMentionDigestClaim(t, db, claimID, "3", "legacy-target", createdAt, 0, nil)

	legacyAttemptAt := createdAt.Add(144 * time.Hour)
	if _, err := db.Exec(t.Context(), `
		UPDATE mention_digest_claims
		SET attempts = attempts + 1,
			last_attempt_at = $2,
			updated_at = $2
		WHERE id = $1
		  AND state = 'ready'`, claimID, legacyAttemptAt); err != nil {
		t.Fatalf("execute legacy record attempt after migration: %v", err)
	}

	firstAttemptAt := loadMentionDigestFirstAttempt(t, db, claimID)
	if !firstAttemptAt.Equal(legacyAttemptAt) {
		t.Fatalf("legacy first_attempt_at = %s, want %s", firstAttemptAt, legacyAttemptAt)
	}
}

func newMentionDigestMigrationDB(t *testing.T) *pgxpool.Pool {
	t.Helper()

	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if _, err := db.Exec(t.Context(), readMigrationSQL(t, "0024_mention_inbox.sql")); err != nil {
		t.Fatalf("execute 0024 mention inbox migration: %v", err)
	}

	return db
}

func applyMentionDigestFirstAttemptMigration(t *testing.T, db *pgxpool.Pool) {
	t.Helper()

	migration := readMigrationSQL(t, "0025_mention_digest_first_attempt.sql")

	for attempt := range 2 {
		if _, err := db.Exec(t.Context(), migration); err != nil {
			t.Fatalf("execute 0025 first attempt migration (%d): %v", attempt+1, err)
		}
	}
}

func insertMentionDigestClaim(
	t *testing.T,
	db *pgxpool.Pool,
	claimID string,
	roomID string,
	targetUserID string,
	createdAt time.Time,
	attempts int,
	lastAttemptAt *time.Time,
) {
	t.Helper()

	if _, err := db.Exec(t.Context(), `
		INSERT INTO mention_digest_claims (
			id, room_id, target_user_id, return_message_id, reply_thread_id,
			returned_at, state, markdown_body, body_sha256, attempts,
			last_attempt_at, created_at, updated_at
		) VALUES (
			$1, $2, $3, '4', '4',
			$4::timestamptz, 'ready', 'body', repeat('d', 64), $5,
			$6::timestamptz, $4::timestamptz, COALESCE($6::timestamptz, $4::timestamptz)
		)`, claimID, roomID, targetUserID, createdAt, attempts, lastAttemptAt); err != nil {
		t.Fatalf("insert mention digest claim: %v", err)
	}
}

func loadMentionDigestFirstAttempt(t *testing.T, db *pgxpool.Pool, claimID string) time.Time {
	t.Helper()

	var firstAttemptAt time.Time

	if err := db.QueryRow(
		t.Context(),
		"SELECT first_attempt_at FROM mention_digest_claims WHERE id = $1",
		claimID,
	).Scan(&firstAttemptAt); err != nil {
		t.Fatalf("load first attempt time: %v", err)
	}

	return firstAttemptAt
}
