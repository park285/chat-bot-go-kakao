package dbmigrate_test

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestLongTermMemoryObjectsAreAbsentAfterApplyIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	var retiredCount int

	if err := db.QueryRowContext(t.Context(), `
		SELECT
			(to_regclass('public.memories') IS NOT NULL)::int
		  + (to_regclass('public.memory_capture_runs') IS NOT NULL)::int
		  + (EXISTS (SELECT 1 FROM pg_extension WHERE extname = 'pg_trgm'))::int
		  + (EXISTS (
				SELECT 1 FROM information_schema.columns
				WHERE table_schema = 'public' AND table_name = 'user_preferences' AND column_name = 'memory_enabled'))::int
		  + (SELECT count(*) FROM information_schema.columns
				WHERE table_schema = 'public' AND table_name = 'question_reply_outbox'
				  AND column_name IN ('capture_thread_id', 'memory_enabled'))::int`).Scan(&retiredCount); err != nil {
		t.Fatalf("query retired schema count: %v", err)
	}

	if retiredCount != 0 {
		t.Fatalf("retired long-term-memory object count = %d, want 0", retiredCount)
	}

	if err := dbmigrate.VerifyRequiredSchema(t.Context(), db); err != nil {
		t.Fatalf("VerifyRequiredSchema() error = %v", err)
	}
}
