package dbmigrate_test

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestSessionThreadBindingSchemaDriftFailsVerification(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)
	ctx := t.Context()

	if err := dbmigrate.Apply(ctx, pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if err := dbmigrate.VerifyBaselineSchemaForTest(ctx, pool); err != nil {
		t.Fatalf("VerifyRequiredSchema() before damage error = %v", err)
	}

	if _, err := db.Exec(ctx, `
		DROP TRIGGER question_reply_outbox_thread_binding ON question_reply_outbox;
		ALTER TABLE session_thread_bindings DROP CONSTRAINT session_thread_bindings_owner_fkey;
	`); err != nil {
		t.Fatalf("damage binding schema: %v", err)
	}

	if err := dbmigrate.VerifyBaselineSchemaForTest(ctx, pool); err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want drift failure")
	}
}
