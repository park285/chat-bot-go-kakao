package dbmigrate_test

import (
	"io/fs"
	"os"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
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
		"0029_drop_long_term_memory.sql",
		"0030_session_thread_bindings.sql",
		"0031_session_metadata_thread_index.sql",
		"0032_session_binding_provenance.sql",
		"0033_persona_preference.sql",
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

func TestManifestCoversAllEmbeddedSQL(t *testing.T) {
	entries, err := dbmigrate.Manifest()
	if err != nil {
		t.Fatalf("Manifest() error = %v", err)
	}

	inManifest := make(map[string]bool, len(entries))
	for _, entry := range entries {
		inManifest[entry] = true
	}

	sqlFiles, err := fs.Glob(migrations.FS, "*.sql")
	if err != nil {
		t.Fatalf("glob embedded SQL: %v", err)
	}

	for _, file := range sqlFiles {
		if !inManifest[file] {
			t.Errorf("embedded SQL %q is not listed in manifest.txt", file)
		}
	}

	for _, entry := range entries {
		if _, openErr := migrations.FS.Open(entry); openErr != nil {
			t.Errorf("manifest entry %q has no embedded file: %v", entry, openErr)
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
	db := dbtest.NewTempDB(t, dsn, t.Name())

	err := dbmigrate.VerifyRequiredSchema(t.Context(), db)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want missing schema failure")
	}

	if !strings.Contains(err.Error(), "run cmd/db-migrate before service start") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want db-migrate guidance", err)
	}
}

func TestVerifyRequiredSchemaPassesAfterApply(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if err := dbmigrate.VerifyRequiredSchema(t.Context(), db); err != nil {
		t.Fatalf("VerifyRequiredSchema() error = %v", err)
	}
}

func TestRequiredSchemaVerifiersCoverDurableRuntimeAndMemoryRetirement(t *testing.T) {
	runtimeRaw, err := os.ReadFile("queries/verify_required_schema.sql")
	if err != nil {
		t.Fatalf("read runtime verifier SQL: %v", err)
	}

	runtimeQuery := string(runtimeRaw)

	for _, fragment := range []string{
		"chatbotgo_observed_rooms",
		"chat_summary_cursors",
		"image_quota_usage",
		"nickname_projection_events",
		"session_metadata",
		"user_preferences",
		"ai_usage_ledger",
		"question_reply_outbox",
		"session_thread_bindings",
		"bind_session_thread",
		"bind_explicit_session_thread",
		"session_metadata_thread_guard",
		"question_reply_outbox_thread_binding",
		"webhook_inbox",
		"idx_webhook_inbox_claim",
		"idx_webhook_inbox_ordering_partition",
		"information_schema.columns",
		"pg_get_constraintdef",
		"pg_get_indexdef",
	} {
		if !strings.Contains(runtimeQuery, fragment) {
			t.Errorf("verify_required_schema.sql missing %q", fragment)
		}
	}

	for _, fragment := range []string{
		"retired long-term memory schema absent",
		"pg_trgm",
		"memory_capture_runs",
		"memory_enabled",
		"capture_thread_id",
		"exact payload contract",
	} {
		if !strings.Contains(runtimeQuery, fragment) {
			t.Errorf("verify_required_schema.sql missing retirement contract %q", fragment)
		}
	}
}
