package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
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
	if err == nil || !strings.Contains(err.Error(), "exact payload") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want exact payload failure", err)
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
