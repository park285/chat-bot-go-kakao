package statedb_test

import (
	"errors"
	"fmt"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func exec(t *testing.T, db *statedb.DB, statement string, args ...any) error {
	t.Helper()

	err := statedb.Write(t.Context(), db, func(tx *statedb.Tx) error {
		_, err := tx.ExecContext(t.Context(), statement, args...)

		return err //nolint:wrapcheck // the test inspects the driver error
	})
	if err != nil {
		return fmt.Errorf("exec %q: %w", statement, err)
	}

	return nil
}

func TestOriginIsRequiredAndSealed(t *testing.T) {
	db := statedbtest.Open(t)

	if err := statedb.RequireOrigin(t.Context(), db); !errors.Is(err, statedb.ErrOriginMissing) {
		t.Fatalf("require origin on an empty database = %v", err)
	}

	if err := statedb.RecordFreshOrigin(t.Context(), db); err != nil {
		t.Fatalf("record fresh origin: %v", err)
	}

	if err := statedb.RequireOrigin(t.Context(), db); err != nil {
		t.Fatalf("require origin: %v", err)
	}

	if err := statedb.RecordFreshOrigin(t.Context(), db); !statedb.IsUnique(err) {
		t.Fatalf("a second origin = %v, want a unique violation", err)
	}

	for _, statement := range []string{
		"UPDATE chatbot_state_origin SET disposition = 'fresh'",
		"DELETE FROM chatbot_state_origin",
	} {
		if err := exec(t, db, statement); !statedb.IsConstraint(err) {
			t.Fatalf("%s = %v, want the seal to reject it", statement, err)
		}
	}
}

func TestNumericIdentifierChecksMatchThePostgresPattern(t *testing.T) {
	db := statedbtest.Open(t)

	insert := "INSERT INTO mention_digest_claims (id, room_id, target_user_id, return_message_id, reply_thread_id, returned_at, created_at, updated_at) " +
		"VALUES (?1, ?2, 'user', '1', '1', 0, 0, 0)"
	digest := func(c byte) string {
		b := make([]byte, 64)
		for i := range b {
			b[i] = c
		}

		return string(b)
	}

	cases := []struct {
		id, room string
		ok       bool
	}{
		{digest('a'), "1", true},
		{digest('b'), "9007199254740993", true},
		{digest('c'), "0", false},
		{digest('d'), "01", false},
		{digest('e'), "", false},
		{digest('f'), "1a", false},
		{digest('0'), "-1", false},
		{digest('1'), "1 ", false},
		{digest('A'), "2", false},
		{digest('a')[:63], "3", false},
		{digest('a') + "0", "4", false},
		{digest('g'), "5", false},
	}

	for _, tc := range cases {
		err := exec(t, db, insert, tc.id, tc.room)
		if tc.ok && err != nil {
			t.Fatalf("id %q room %q rejected: %v", tc.id, tc.room, err)
		}

		if !tc.ok && !statedb.IsConstraint(err) {
			t.Fatalf("id %q room %q = %v, want a check violation", tc.id, tc.room, err)
		}
	}
}

func TestDateColumnsRejectNonCalendarText(t *testing.T) {
	db := statedbtest.Open(t)

	for date, ok := range map[string]bool{
		"2026-11-27":          true,
		"2026-02-29":          false,
		"2026-1-27":           false,
		"2026-11-27 00:00:00": false,
		"":                    false,
	} {
		err := exec(t, db, "INSERT INTO image_quota_usage (user_id, used_date) VALUES (?1, ?2)", "user-"+date, date)
		if ok && err != nil {
			t.Fatalf("%q rejected: %v", date, err)
		}

		if !ok && !statedb.IsConstraint(err) {
			t.Fatalf("%q = %v, want a check violation", date, err)
		}
	}
}

func TestSessionMetadataThreadGuard(t *testing.T) {
	db := statedbtest.Open(t)

	insert := "INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq, created_at, updated_at) VALUES (?1, 'room', 'user', ?2, ?3, 0, 0)"

	if err := exec(t, db, insert, "s1", "thread", 1); err != nil {
		t.Fatalf("first session: %v", err)
	}

	if err := exec(t, db, insert, "s2", "thread", 2); !statedb.IsTriggerRejection(err, "PTB01") {
		t.Fatalf("a second session on the same thread = %v, want PTB01", err)
	}

	if err := exec(t, db, "UPDATE session_metadata SET thread_id = thread_id WHERE session_id = 's1'"); !statedb.IsConstraint(err) {
		t.Fatalf("thread update = %v, want the guard to reject it", err)
	}
}

func TestInboxResolutionRequiresManualReview(t *testing.T) {
	db := statedbtest.Open(t)

	if err := exec(t, db, "INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, available_at, created_at, updated_at) "+
		"VALUES ('chatbotgo', 'm1', 'room', '{\"k\":1}', 0, 0, 0)"); err != nil {
		t.Fatalf("admit: %v", err)
	}

	resolve := "INSERT INTO chatbot_webhook_inbox_metadata (inbox_id, resolved_at, resolved_by, resolution_disposition) VALUES (1, 1, ?1, 'closed_without_replay')"

	if err := exec(t, db, resolve, "operator"); !statedb.IsConstraint(err) {
		t.Fatalf("resolution of a pending row = %v, want rejection", err)
	}

	if err := exec(t, db, "UPDATE iris_webhook_inbox SET status = 'manual_review', payload = '{}', terminal_at = 1, terminal_reason = 'dead' WHERE id = 1"); err != nil {
		t.Fatalf("manual review: %v", err)
	}

	if err := exec(t, db, resolve, " operator"); !statedb.IsConstraint(err) {
		t.Fatalf("untrimmed resolver = %v, want rejection", err)
	}

	if err := exec(t, db, resolve, "operator"); err != nil {
		t.Fatalf("resolution: %v", err)
	}

	if err := exec(t, db, "UPDATE iris_webhook_inbox SET status = 'pending', terminal_at = NULL, terminal_reason = NULL WHERE id = 1"); !statedb.IsConstraint(err) {
		t.Fatalf("reopening a resolved row = %v, want rejection", err)
	}
}
