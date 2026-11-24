package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

//nolint:gocyclo,maintidx,wsl_v5 // legacy migration, constraints, verifier mutation을 한 disposable DB에서 검증한다.
func TestQuestionReplyNoticeMigrationRepairsLegacySchemaAndEnforcesNoEffects(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)
	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(t.Context(), `
		ALTER TABLE question_reply_outbox DROP COLUMN reply_kind CASCADE;
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text,
			input_tokens, output_tokens, total_tokens, cached_input_tokens,
			reasoning_output_tokens, model
		) VALUES (
			'message:legacy-answer-kind', 'legacy-user', 'legacy-room', '', 0,
			'legacy-request', 'legacy answer', '', 0, 0, 0, 0, 0, ''
		)`); err != nil {
		t.Fatalf("install legacy 24-column fixture: %v", err)
	}
	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err == nil || !strings.Contains(err.Error(), "exact payload") {
		t.Fatalf("VerifyRequiredSchema() legacy schema error = %v, want exact payload failure", err)
	}

	migration := readMigrationSQL(t, "0039_question_reply_notice_kind.sql")
	if _, err := db.Exec(t.Context(), migration); err != nil {
		t.Fatalf("apply notice migration: %v", err)
	}
	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err != nil {
		t.Fatalf("VerifyRequiredSchema() after notice migration = %v", err)
	}

	var legacyKind string
	if err := db.QueryRow(t.Context(), `
		SELECT reply_kind
		FROM question_reply_outbox
		WHERE canonical_message_id = 'message:legacy-answer-kind'`).Scan(&legacyKind); err != nil {
		t.Fatalf("read legacy reply kind: %v", err)
	}
	if legacyKind != "answer" {
		t.Fatalf("legacy reply kind = %q, want answer", legacyKind)
	}

	if _, err := db.Exec(t.Context(), `
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text,
			input_tokens, output_tokens, total_tokens, cached_input_tokens,
			reasoning_output_tokens, model, reply_kind
		) VALUES (
			'message:valid-notice-kind', 'notice-user', 'notice-room', 'notice-thread', 2,
			'notice-request', 'preparation failed', '', 0, 0, 0, 0, 0, '', 'notice'
		)`); err != nil {
		t.Fatalf("insert valid notice: %v", err)
	}

	for name, mutation := range map[string]string{
		"storage":        "storage_text = 'must not persist'",
		"usage":          "total_tokens = 1",
		"model":          "model = 'must-not-run'",
		"active session": "active_session_id = 'session-1'",
		"session thread": "session_thread_id = 'thread-1'",
	} {
		t.Run(name, func(t *testing.T) {
			if _, err := db.Exec(t.Context(), `UPDATE question_reply_outbox SET `+mutation+` WHERE canonical_message_id = 'message:valid-notice-kind'`); err == nil {
				t.Fatalf("database accepted notice side effect mutation %q", mutation)
			}
		})
	}

	if _, err := db.Exec(t.Context(), `UPDATE question_reply_outbox SET reply_kind = 'other' WHERE canonical_message_id = 'message:valid-notice-kind'`); err == nil {
		t.Fatal("database accepted unknown reply kind")
	}

	if _, err := db.Exec(t.Context(), `
		ALTER TABLE question_reply_outbox DROP CONSTRAINT question_reply_outbox_notice_no_effects;
		ALTER TABLE question_reply_outbox ADD CONSTRAINT question_reply_outbox_notice_no_effects CHECK (
			(
				reply_kind <> 'notice'
				OR (
					storage_text = ''
					AND artifact_format = ''
					AND artifact_file_name = ''
					AND artifact_content_type = ''
					AND octet_length(artifact_content) = 0
					AND input_tokens = 0
					AND output_tokens = 0
					AND total_tokens = 0
					AND cached_input_tokens = 0
					AND reasoning_output_tokens = 0
					AND model = ''
					AND active_session_id = ''
					AND session_thread_id = ''
				)
			)
			OR TRUE
		)`); err != nil {
		t.Fatalf("install weak notice constraint fixture: %v", err)
	}
	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err == nil || !strings.Contains(err.Error(), "notice no effects contract") {
		t.Fatalf("VerifyRequiredSchema() weak notice constraint error = %v, want no-effects contract failure", err)
	}

	if _, err := db.Exec(t.Context(), `
		ALTER TABLE question_reply_outbox DROP CONSTRAINT question_reply_outbox_notice_no_effects;
		ALTER TABLE question_reply_outbox ADD CONSTRAINT question_reply_outbox_notice_no_effects CHECK (
			(reply_kind <> 'notice' OR storage_text = '')
			AND artifact_format = ''
			AND artifact_file_name = ''
			AND artifact_content_type = ''
			AND octet_length(artifact_content) = 0
			AND input_tokens = 0
			AND output_tokens = 0
			AND total_tokens = 0
			AND cached_input_tokens = 0
			AND reasoning_output_tokens = 0
			AND model = ''
			AND active_session_id = ''
			AND session_thread_id = ''
		)`); err != nil {
		t.Fatalf("install regrouped notice constraint fixture: %v", err)
	}
	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err == nil || !strings.Contains(err.Error(), "notice no effects contract") {
		t.Fatalf("VerifyRequiredSchema() regrouped notice constraint error = %v, want no-effects contract failure", err)
	}

	if _, err := db.Exec(t.Context(), `
		ALTER TABLE question_reply_outbox DROP CONSTRAINT question_reply_outbox_notice_no_effects;
		ALTER TABLE question_reply_outbox ADD CONSTRAINT question_reply_outbox_notice_no_effects CHECK (
			reply_kind <> 'NOTICE'
			OR (
				storage_text = ''
				AND artifact_format = ''
				AND artifact_file_name = ''
				AND artifact_content_type = ''
				AND octet_length(artifact_content) = 0
				AND input_tokens = 0
				AND output_tokens = 0
				AND total_tokens = 0
				AND cached_input_tokens = 0
				AND reasoning_output_tokens = 0
				AND model = ''
				AND active_session_id = ''
				AND session_thread_id = ''
			)
		)`); err != nil {
		t.Fatalf("install case-changed notice constraint fixture: %v", err)
	}
	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err == nil || !strings.Contains(err.Error(), "notice no effects contract") {
		t.Fatalf("VerifyRequiredSchema() case-changed notice constraint error = %v, want no-effects contract failure", err)
	}

	if _, err := db.Exec(t.Context(), `
		ALTER TABLE question_reply_outbox DROP CONSTRAINT question_reply_outbox_kind_valid;
		ALTER TABLE question_reply_outbox ADD CONSTRAINT question_reply_outbox_kind_valid
			CHECK (reply_kind IN ('answer', 'notice', 'other'))
	`); err != nil {
		t.Fatalf("install extra notice kind fixture: %v", err)
	}
	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err == nil || !strings.Contains(err.Error(), "notice kind contract") {
		t.Fatalf("VerifyRequiredSchema() extra notice kind error = %v, want exact kind contract failure", err)
	}
}
