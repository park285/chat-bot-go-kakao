package dbmigrate_test

import (
	"context"
	"io/fs"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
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

// TestDriftBotTables는 SQL 파일(0003~0011)과 인라인 Go DDL이 동일한 스키마를
// 만드는지 catalog 스냅샷으로 대조한다. 인라인 startup-DDL을 게이트 뒤로 옮긴 뒤에도
// SQL 파일이 prod SSOT로서 동등함을 보장하는 nfr-gate다.
func TestDriftBotTables(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	sqlDB := dbtest.NewTempDB(t, dsn, t.Name()+"_sql")
	applyMigrationsOnly(ctx, t, sqlDB,
		"0003_session_metadata.sql",
		"0004_chat_summary_cursors.sql",
		"0005_image_quota_usage.sql",
		"0008_chatbotgo_observed_rooms.sql",
		"0010_nickname_projection.sql",
		"0011_final_query_optimization.sql",
	)

	inlineDB := dbtest.NewTempDB(t, dsn, t.Name()+"_inline")
	if _, err := inlineDB.ExecContext(ctx, session.DDL); err != nil {
		t.Fatalf("inline session DDL: %v", err)
	}

	if err := chatstats.MigrateCursorSchema(ctx, inlineDB); err != nil {
		t.Fatalf("inline chatstats DDL: %v", err)
	}

	if err := quota.MigrateSchema(ctx, inlineDB); err != nil {
		t.Fatalf("inline quota DDL: %v", err)
	}

	if err := profile.MigrateObservedRoomsSchema(ctx, inlineDB); err != nil {
		t.Fatalf("inline observed rooms DDL: %v", err)
	}

	if err := profile.MigrateNicknameProjectionSchema(ctx, inlineDB); err != nil {
		t.Fatalf("inline nickname projection DDL: %v", err)
	}

	sqlSnap, err := dbtest.SchemaSnapshot(ctx, sqlDB, "public")
	if err != nil {
		t.Fatalf("sql snapshot: %v", err)
	}

	inlineSnap, err := dbtest.SchemaSnapshot(ctx, inlineDB, "public")
	if err != nil {
		t.Fatalf("inline snapshot: %v", err)
	}

	if sqlSnap != inlineSnap {
		t.Errorf("schema drift between SQL files and inline DDL:\n--- sql files ---\n%s\n--- inline ---\n%s", sqlSnap, inlineSnap)
	}
}

func applyMigrationsOnly(ctx context.Context, t *testing.T, db dbmigrate.Execer, names ...string) {
	t.Helper()

	for _, name := range names {
		sqlBytes, err := migrations.FS.ReadFile(name)
		if err != nil {
			t.Fatalf("read migration %s: %v", name, err)
		}

		if _, err := db.ExecContext(ctx, string(sqlBytes)); err != nil {
			t.Fatalf("exec migration %s: %v", name, err)
		}
	}
}
