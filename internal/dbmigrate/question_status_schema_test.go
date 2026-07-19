package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

func TestQuestionStatusMigrationReappliesAndSchemaVerificationDetectsMissingIndexes(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	for _, index := range []string{"idx_ai_usage_ledger_user_date", "idx_ai_usage_ledger_retention", "idx_question_reply_outbox_retention"} {
		t.Run(index, func(t *testing.T) {
			db := dbtest.NewTempDB(t, dsn, t.Name())
			if err := dbmigrate.Apply(ctx, db); err != nil {
				t.Fatalf("Apply() error = %v", err)
			}

			if err := dbmigrate.Apply(ctx, db); err != nil {
				t.Fatalf("reapply error = %v", err)
			}

			if _, err := db.ExecContext(ctx, "DROP INDEX "+index); err != nil {
				t.Fatalf("drop index: %v", err)
			}

			err := dbmigrate.VerifyRequiredSchema(ctx, db)
			if err == nil || !strings.Contains(err.Error(), index) {
				t.Fatalf("VerifyRequiredSchema() error = %v, want missing %s", err, index)
			}
		})
	}
}

func TestQuestionReplyOutboxSchemaVerificationDetectsMissingExactPayloadColumn(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.ExecContext(t.Context(), "ALTER TABLE question_reply_outbox DROP COLUMN client_request_id"); err != nil {
		t.Fatalf("drop client_request_id: %v", err)
	}

	err := dbmigrate.VerifyRequiredSchema(t.Context(), db)
	if err == nil || !strings.Contains(err.Error(), "question_reply_outbox exact payload") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want exact payload failure", err)
	}
}

func TestQuestionReplyOutboxSnapshotColumnsAreVerifiedAndRepairedByMigrationReapply(t *testing.T) {
	dsn := dbtest.RequireDSN(t)

	migration, err := migrations.FS.ReadFile("0026_question_status_dashboard.sql")
	if err != nil {
		t.Fatalf("read migration: %v", err)
	}

	for _, column := range []string{"active_session_id", "session_thread_id", "capture_thread_id", "memory_enabled"} {
		t.Run(column, func(t *testing.T) {
			db := dbtest.NewTempDB(t, dsn, t.Name())

			if applyErr := dbmigrate.Apply(t.Context(), db); applyErr != nil {
				t.Fatalf("Apply() error = %v", applyErr)
			}

			if _, dropErr := db.ExecContext(t.Context(), "ALTER TABLE question_reply_outbox DROP COLUMN "+column); dropErr != nil {
				t.Fatalf("drop %s: %v", column, dropErr)
			}

			if verifyErr := dbmigrate.VerifyRequiredSchema(t.Context(), db); verifyErr == nil || !strings.Contains(verifyErr.Error(), "question_reply_outbox exact payload") {
				t.Fatalf("VerifyRequiredSchema() after drop = %v, want exact payload failure", verifyErr)
			}

			if _, reapplyErr := db.ExecContext(t.Context(), string(migration)); reapplyErr != nil {
				t.Fatalf("reapply migration: %v", reapplyErr)
			}

			if verifyErr := dbmigrate.VerifyRequiredSchema(t.Context(), db); verifyErr != nil {
				t.Fatalf("VerifyRequiredSchema() after reapply = %v", verifyErr)
			}
		})
	}
}

func TestQuestionStatusMigrationPreservesLegacyUserPreferencesContract(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO user_preferences (user_id, memory_enabled, created_at, updated_at)
		VALUES ('legacy-user', false, now(), now())
		ON CONFLICT (user_id) DO UPDATE SET memory_enabled = EXCLUDED.memory_enabled, updated_at = now()
	`); err != nil {
		t.Fatalf("legacy preference write after migration: %v", err)
	}

	var enabled bool

	if err := db.QueryRowContext(t.Context(), `
		SELECT memory_enabled FROM user_preferences WHERE user_id = 'legacy-user'
	`).Scan(&enabled); err != nil {
		t.Fatalf("legacy preference read after migration: %v", err)
	}

	if enabled {
		t.Fatal("legacy memory preference = true, want false")
	}
}

func TestQuestionStatusSchemaVerificationDetectsMissingUsageConstraints(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	for _, constraint := range []string{
		"ai_usage_ledger_pkey",
		"ai_usage_ledger_message_id_not_blank",
		"ai_usage_ledger_user_id_not_blank",
		"ai_usage_ledger_token_count_positive",
	} {
		t.Run(constraint, func(t *testing.T) {
			db := dbtest.NewTempDB(t, dsn, t.Name())
			if err := dbmigrate.Apply(ctx, db); err != nil {
				t.Fatalf("Apply() error = %v", err)
			}

			if _, err := db.ExecContext(ctx, "ALTER TABLE ai_usage_ledger DROP CONSTRAINT "+constraint); err != nil {
				t.Fatalf("drop constraint: %v", err)
			}

			err := dbmigrate.VerifyRequiredSchema(ctx, db)
			if err == nil || !strings.Contains(err.Error(), constraint) {
				t.Fatalf("VerifyRequiredSchema() error = %v, want missing %s", err, constraint)
			}
		})
	}
}
