package dbmigrate_test

import (
	"io/fs"
	"os"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

func TestManifestOrder(t *testing.T) {
	got, err := dbmigrate.Manifest()
	if err != nil {
		t.Fatalf("Manifest() error = %v", err)
	}

	want := []string{
		"0002_user_preferences.sql",
		"0003_session_metadata.sql",
		"0004_chat_summary_cursors.sql",
		"0005_image_quota_usage.sql",
		"0007_agent_memory.sql",
		"0008_chatbotgo_observed_rooms.sql",
		"0009_pg18_autovacuum_policy.sql",
		"0010_nickname_projection.sql",
		"0011_final_query_optimization.sql",
		"0012_agent_memory_retention_index.sql",
		"0013_recall_projection_indexes.sql",
		"0014_projection_autovacuum.sql",
		"0015_drop_nickname_history.sql",
		"0016_drop_unused_memories_indexes.sql",
		"0017_memories_prune_updated_at_id.sql",
		"0018_nickname_projection_events_pk_user.sql",
		"0019_memories_id_not_empty.sql",
		"0020_memories_integrity_constraints.sql",
		"0021_memories_integrity_constraints_validate.sql",
		"0022_webhook_inbox.sql",
		"0023_webhook_inbox_terminal_retention_index.sql",
		"0024_mention_inbox.sql",
		"0025_mention_digest_first_attempt.sql",
		"0026_question_status_dashboard.sql",
		"0027_webhook_inbox_ordering_partition.sql",
		"0028_question_reply_artifacts.sql",
	}

	if len(got) != len(want) {
		t.Fatalf("Manifest() = %v, want %v", got, want)
	}

	for i := range want {
		if got[i] != want[i] {
			t.Errorf("Manifest()[%d] = %q, want %q", i, got[i], want[i])
		}
	}
}

// TestManifestCoversAllEmbeddedSQL은 임베드된 모든 .sql이 manifest에 등재되고
// manifest의 모든 엔트리가 실제 임베드 파일로 존재함을 보장한다. 신규 SQL을
// 추가하면서 manifest 갱신을 빠뜨리면 러너가 조용히 건너뛰는 silent-miss를 막는다.
func TestManifestCoversAllEmbeddedSQL(t *testing.T) {
	entries, err := dbmigrate.Manifest()
	if err != nil {
		t.Fatalf("Manifest() error = %v", err)
	}

	inManifest := make(map[string]bool, len(entries))
	for _, e := range entries {
		inManifest[e] = true
	}

	sqlFiles, err := fs.Glob(migrations.FS, "*.sql")
	if err != nil {
		t.Fatalf("glob embedded sql: %v", err)
	}

	for _, f := range sqlFiles {
		if !inManifest[f] {
			t.Errorf("embedded SQL %q is not listed in manifest.txt (would be silently skipped)", f)
		}
	}

	for _, e := range entries {
		if _, openErr := migrations.FS.Open(e); openErr != nil {
			t.Errorf("manifest entry %q has no embedded file: %v", e, openErr)
		}
	}
}

func TestApplyIdempotent(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("first Apply() error = %v", err)
	}

	first, err := dbtest.SchemaSnapshot(ctx, db, "public")
	if err != nil {
		t.Fatalf("first snapshot error = %v", err)
	}

	if err = dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("second Apply() error = %v", err)
	}

	second, err := dbtest.SchemaSnapshot(ctx, db, "public")
	if err != nil {
		t.Fatalf("second snapshot error = %v", err)
	}

	if first != second {
		t.Errorf("schema changed after re-apply:\n--- first ---\n%s\n--- second ---\n%s", first, second)
	}
}

func TestVerifyRequiredSchemaFailsBeforeApply(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	db := dbtest.NewTempDB(t, dsn, t.Name())

	err := dbmigrate.VerifyRequiredSchema(ctx, db)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want missing schema failure")
	}

	if !strings.Contains(err.Error(), "run cmd/db-migrate before service start") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want db-migrate guidance", err)
	}
}

func TestVerifyRequiredSchemaPassesAfterApplyWithoutMaintenanceIndexes(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	db := dbtest.NewTempDB(t, dsn, t.Name())
	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if err := dbmigrate.VerifyRequiredSchema(ctx, db); err != nil {
		t.Fatalf("VerifyRequiredSchema() error = %v", err)
	}
}

func TestVerifyRequiredSchemaCoversRuntimeObjects(t *testing.T) {
	raw, err := os.ReadFile("queries/verify_required_schema.sql")
	if err != nil {
		t.Fatalf("read verifier SQL: %v", err)
	}

	query := string(raw)
	want := []string{
		"pg_trgm",
		"chatbotgo_observed_rooms",
		"chat_summary_cursors",
		"image_quota_usage",
		"memories",
		"nickname_projection_events",
		"nickname_projection_negative_queries",
		"nickname_projection_sync_state",
		"session_metadata",
		"session_sequence_counters",
		"user_preferences",
		"webhook_inbox",
		"idx_webhook_inbox_claim",
		"idx_webhook_inbox_ordering",
		"idx_webhook_inbox_ordering_partition",
		"idx_webhook_inbox_processing_lease",
		"'message_id'",
		"'ordering_key'",
		"'ordering_partition'",
		"'payload'",
		"'status'",
		"'completed_at'",
		"'last_error'",
		"'updated_at'",
		"webhook_inbox_message_id_unique",
		"webhook_inbox_ordering_partition_not_blank",
		"webhook_inbox_payload_object",
		"webhook_inbox_status_valid",
		"column memories.scope_key",
		"column session_metadata.thread_id",
		"information_schema.columns",
		"pg_get_constraintdef",
		"pg_get_indexdef",
		"indisvalid",
		"indisready",
	}

	for _, fragment := range want {
		if !strings.Contains(query, fragment) {
			t.Errorf("verify_required_schema.sql missing %q", fragment)
		}
	}

	forbidden := []string{
		"idx_memories_title_expr_trgm",
		"idx_memories_summary_expr_trgm",
		"idx_memories_body_expr_trgm",
		"idx_memories_search_document_expr_trgm",
		"pg_am",
		"amname",
	}
	for _, fragment := range forbidden {
		if strings.Contains(query, fragment) {
			t.Errorf("verify_required_schema.sql still requires maintenance-only object %q", fragment)
		}
	}
}

func TestMemoryRecallExpressionIndexesStayInMaintenance(t *testing.T) {
	raw, err := os.ReadFile("../../scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql")
	if err != nil {
		t.Fatalf("read maintenance SQL: %v", err)
	}

	query := string(raw)
	want := []string{
		"CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_title_expr_trgm",
		"CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_summary_expr_trgm",
		"CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_body_expr_trgm",
		"CREATE INDEX CONCURRENTLY IF NOT EXISTS idx_memories_search_document_expr_trgm",
	}

	for _, fragment := range want {
		if !strings.Contains(query, fragment) {
			t.Errorf("maintenance SQL missing %q", fragment)
		}
	}
}

func TestMigration0017AddsStablePruneIndex(t *testing.T) {
	raw, err := os.ReadFile("../../scripts/migrations/0017_memories_prune_updated_at_id.sql")
	if err != nil {
		t.Fatalf("read 0017 migration: %v", err)
	}

	query := string(raw)

	for _, fragment := range []string{
		"CREATE INDEX IF NOT EXISTS idx_memories_updated_at_id",
		"ON memories (updated_at, id)",
	} {
		if !strings.Contains(query, fragment) {
			t.Errorf("0017 migration missing %q", fragment)
		}
	}
}
