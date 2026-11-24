package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestVerifyRequiredSchemaDetectsMissingMentionInboxFailedState(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(t.Context(), `
		ALTER TABLE mention_digest_claims
			DROP CONSTRAINT mention_digest_claims_state_valid;
		ALTER TABLE mention_digest_claims
			ADD CONSTRAINT mention_digest_claims_state_valid
			CHECK (state IN ('preparing', 'ready', 'delivered'))`); err != nil {
		t.Fatalf("replace claim state constraint: %v", err)
	}

	err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want missing failed state failure")
	}

	if !strings.Contains(err.Error(), "mention_digest_claims_state_valid") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want claim state constraint", err)
	}
}

func TestVerifyRequiredSchemaDetectsMissingPermanentFailureResolution(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(t.Context(), `
		ALTER TABLE mention_inbox_items
			DROP CONSTRAINT mention_inbox_items_resolution_reason_valid;
		ALTER TABLE mention_inbox_items
			ADD CONSTRAINT mention_inbox_items_resolution_reason_valid
			CHECK (resolution_reason IN ('', 'recent_return', 'expired', 'delivered'))`); err != nil {
		t.Fatalf("replace item resolution constraint: %v", err)
	}

	err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want missing permanent_failure resolution")
	}

	if !strings.Contains(err.Error(), "mention_inbox_items_resolution_reason_valid") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want item resolution constraint", err)
	}
}

func TestVerifyRequiredSchemaDetectsMissingFailedClaimConsistency(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(t.Context(), `
		ALTER TABLE mention_digest_claims
			DROP CONSTRAINT mention_digest_claims_state_consistent;
		ALTER TABLE mention_digest_claims
			ADD CONSTRAINT mention_digest_claims_state_consistent CHECK (
				(state = 'preparing' AND markdown_body IS NULL AND body_sha256 IS NULL AND completed_at IS NULL)
				OR (state = 'ready' AND markdown_body IS NOT NULL AND body_sha256 IS NOT NULL AND completed_at IS NULL)
				OR (state = 'delivered' AND markdown_body IS NOT NULL AND body_sha256 IS NOT NULL AND completed_at IS NOT NULL)
			)`); err != nil {
		t.Fatalf("replace claim consistency constraint: %v", err)
	}

	err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want missing failed consistency")
	}

	if !strings.Contains(err.Error(), "mention_digest_claims_state_consistent") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want claim consistency constraint", err)
	}
}

func TestVerifyRequiredSchemaDetectsMissingPermanentFailureItemConsistency(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(t.Context(), `
		ALTER TABLE mention_inbox_items
			DROP CONSTRAINT mention_inbox_items_state_consistent;
		ALTER TABLE mention_inbox_items
			ADD CONSTRAINT mention_inbox_items_state_consistent CHECK (
				(state = 'pending' AND claim_id IS NULL AND consumed_at IS NULL AND resolution_reason = '')
				OR (state = 'claimed' AND claim_id IS NOT NULL AND consumed_at IS NULL AND resolution_reason = '')
				OR (state = 'delivered' AND claim_id IS NOT NULL AND consumed_at IS NOT NULL AND resolution_reason = 'delivered')
				OR (state = 'ignored' AND claim_id IS NULL AND consumed_at IS NOT NULL AND resolution_reason IN ('recent_return', 'expired'))
			)`); err != nil {
		t.Fatalf("replace item consistency constraint: %v", err)
	}

	err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want missing permanent_failure consistency")
	}

	if !strings.Contains(err.Error(), "mention_inbox_items_state_consistent") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want item consistency constraint", err)
	}
}
