package dbmigrate_test

import (
	"context"
	"database/sql"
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

	if !strings.Contains(err.Error(), "run cmd/db-migrate and required maintenance SQL") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want db-migrate and maintenance guidance", err)
	}
}

func TestVerifyRequiredSchemaFailsBeforeMaintenanceIndexes(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	db := dbtest.NewTempDB(t, dsn, t.Name())
	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	err := dbmigrate.VerifyRequiredSchema(ctx, db)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want missing maintenance indexes")
	}
	if !strings.Contains(err.Error(), "idx_memories_title_expr_trgm") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want missing maintenance index", err)
	}
}

func TestVerifyRequiredSchemaPassesAfterApplyAndMaintenance(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	db := dbtest.NewTempDB(t, dsn, t.Name())
	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}
	applyMemoryRecallIndexMaintenanceForTest(t, ctx, db)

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
		"idx_memories_title_expr_trgm",
		"idx_memories_summary_expr_trgm",
		"idx_memories_body_expr_trgm",
		"idx_memories_search_document_expr_trgm",
		"pg_index",
		"indisvalid",
		"indisready",
		"pg_am",
		"amname",
	}

	for _, fragment := range want {
		if !strings.Contains(query, fragment) {
			t.Errorf("verify_required_schema.sql missing %q", fragment)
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

func applyMemoryRecallIndexMaintenanceForTest(t *testing.T, ctx context.Context, db *sql.DB) {
	t.Helper()

	raw, err := os.ReadFile("../../scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql")
	if err != nil {
		t.Fatalf("read maintenance SQL: %v", err)
	}

	var bodyLines []string
	for _, line := range strings.Split(string(raw), "\n") {
		if strings.HasPrefix(strings.TrimSpace(line), "--") {
			continue
		}
		bodyLines = append(bodyLines, line)
	}

	for _, stmt := range strings.Split(strings.ReplaceAll(strings.Join(bodyLines, "\n"), "CREATE INDEX CONCURRENTLY", "CREATE INDEX"), ";") {
		stmt = strings.TrimSpace(stmt)
		if stmt == "" {
			continue
		}
		if _, execErr := db.ExecContext(ctx, stmt); execErr != nil {
			t.Fatalf("apply maintenance fixture %q: %v", stmt, execErr)
		}
	}
}
