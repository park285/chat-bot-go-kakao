package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestVerifyRequiredSchemaDetectsMissingMentionInboxIndex(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(t.Context(), "DROP INDEX idx_mention_digest_claims_one_active"); err != nil {
		t.Fatalf("drop mention inbox index: %v", err)
	}

	err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want missing index failure")
	}

	if !strings.Contains(err.Error(), "idx_mention_digest_claims_one_active") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want mention inbox index", err)
	}
}

func TestVerifyRequiredSchemaDetectsAlteredMentionInboxIndexContract(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(t.Context(), `
		DROP INDEX idx_mention_digest_claims_one_active;
		CREATE UNIQUE INDEX idx_mention_digest_claims_one_active
			ON mention_digest_claims (room_id, target_user_id)
			WHERE state = 'ready'`); err != nil {
		t.Fatalf("replace mention inbox index with altered contract: %v", err)
	}

	err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want altered index contract failure")
	}

	if !strings.Contains(err.Error(), "idx_mention_digest_claims_one_active") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want altered mention inbox index", err)
	}
}

func TestVerifyRequiredSchemaDetectsMissingMentionDigestFirstAttemptTrigger(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(
		t.Context(),
		"DROP TRIGGER trg_mention_digest_first_attempt_at ON mention_digest_claims",
	); err != nil {
		t.Fatalf("drop mention digest first attempt trigger: %v", err)
	}

	err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want missing trigger failure")
	}

	if !strings.Contains(err.Error(), "trg_mention_digest_first_attempt_at") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want first attempt trigger", err)
	}
}
