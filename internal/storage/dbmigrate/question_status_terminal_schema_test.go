package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

//nolint:wsl_v5 // raw migration repair 단계를 table-driven lifecycle로 검증한다.
func TestQuestionStatusTerminalSchemaIsRepairedByRawMigrationReapply(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	migration, err := readReleasedMigration(t, "0026_question_status_dashboard.sql")
	if err != nil {
		t.Fatalf("read migration: %v", err)
	}
	retirement, err := readReleasedMigration(t, "0029_drop_long_term_memory.sql")
	if err != nil {
		t.Fatalf("read retirement migration: %v", err)
	}

	tests := []struct {
		name       string
		breakSQL   string
		wantVerify string
	}{
		{
			name:       "terminal_at",
			breakSQL:   "ALTER TABLE question_reply_outbox DROP COLUMN terminal_at CASCADE",
			wantVerify: "question_reply_outbox exact payload",
		},
		{
			name:       "session_deletion_tombstones",
			breakSQL:   "DROP TABLE session_deletion_tombstones",
			wantVerify: "session_deletion_tombstones",
		},
		{
			name:       "session_deletion_state",
			breakSQL:   "ALTER TABLE session_deletion_tombstones DROP COLUMN state CASCADE",
			wantVerify: "session_deletion_tombstones contract",
		},
		{
			name:       "session_turn_applications",
			breakSQL:   "DROP TABLE session_turn_applications",
			wantVerify: "session_turn_applications",
		},
		{
			name:       "active_outbox_retention_index",
			breakSQL:   "DROP INDEX idx_question_reply_outbox_active_retention",
			wantVerify: "idx_question_reply_outbox_active_retention",
		},
		{
			name:       "session_turn_retention_index",
			breakSQL:   "DROP INDEX idx_session_turn_applications_retention",
			wantVerify: "idx_session_turn_applications_retention",
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			db, pool := newTempDBAndPool(t, dsn)
			if applyErr := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); applyErr != nil {
				t.Fatalf("Apply() error = %v", applyErr)
			}
			if _, breakErr := db.Exec(t.Context(), tc.breakSQL); breakErr != nil {
				t.Fatalf("break schema: %v", breakErr)
			}
			if verifyErr := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); verifyErr == nil || !strings.Contains(verifyErr.Error(), tc.wantVerify) {
				t.Fatalf("VerifyRequiredSchema() after break = %v, want %q", verifyErr, tc.wantVerify)
			}
			if _, reapplyErr := db.Exec(t.Context(), string(migration)); reapplyErr != nil {
				t.Fatalf("raw migration reapply: %v", reapplyErr)
			}
			if _, reapplyErr := db.Exec(t.Context(), string(retirement)); reapplyErr != nil {
				t.Fatalf("retirement migration reapply: %v", reapplyErr)
			}
			if verifyErr := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); verifyErr != nil {
				t.Fatalf("VerifyRequiredSchema() after reapply = %v", verifyErr)
			}
		})
	}
}

//nolint:wsl_v5 // legacy persisted state 철자를 포함한 파손/복구 단계를 검증한다.
func TestQuestionReplyOutboxLegacyStateConstraintIsRepairedByRawMigrationReapply(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)
	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}
	if _, err := db.Exec(t.Context(), `
		ALTER TABLE question_reply_outbox DROP CONSTRAINT question_reply_outbox_state_valid;
		ALTER TABLE question_reply_outbox DROP CONSTRAINT question_reply_outbox_delivery_time_consistent;
		ALTER TABLE question_reply_outbox DROP CONSTRAINT question_reply_outbox_terminal_time_consistent;
		ALTER TABLE question_reply_outbox ADD CONSTRAINT question_reply_outbox_state_valid
		CHECK (state IN ('staged', 'delivered', 'blocked', 'cancelled'));
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text, input_tokens, output_tokens,
			total_tokens, cached_input_tokens, reasoning_output_tokens, model,
			state, terminal_at
		) VALUES (
			'message:legacy-cancelled', 'user-legacy', 'room-legacy', '', 0,
			'request-legacy', '[canceled]', '', 0, 0, 0, 0, 0, '',
			'cancelled', now()
		)
	`); err != nil {
		t.Fatalf("install legacy state constraint: %v", err)
	}
	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err == nil || !strings.Contains(err.Error(), "terminal states") {
		t.Fatalf("VerifyRequiredSchema() legacy state error = %v", err)
	}

	migration, err := readReleasedMigration(t, "0026_question_status_dashboard.sql")
	if err != nil {
		t.Fatalf("read migration: %v", err)
	}
	if _, reapplyErr := db.Exec(t.Context(), string(migration)); reapplyErr != nil {
		t.Fatalf("raw migration reapply: %v", reapplyErr)
	}
	retirement, err := readReleasedMigration(t, "0029_drop_long_term_memory.sql")
	if err != nil {
		t.Fatalf("read retirement migration: %v", err)
	}
	if _, reapplyErr := db.Exec(t.Context(), string(retirement)); reapplyErr != nil {
		t.Fatalf("retirement migration reapply: %v", reapplyErr)
	}
	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err != nil {
		t.Fatalf("VerifyRequiredSchema() after reapply = %v", err)
	}

	var state string
	if err := db.QueryRow(t.Context(), `SELECT state FROM question_reply_outbox WHERE canonical_message_id = 'message:legacy-cancelled'`).Scan(&state); err != nil {
		t.Fatalf("read normalized terminal state: %v", err)
	}
	if state != "canceled" {
		t.Fatalf("normalized terminal state = %q, want canceled", state)
	}
}
