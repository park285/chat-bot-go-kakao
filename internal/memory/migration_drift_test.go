package memory

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
)

// TestDriftMemoryTables는 SQL 파일(0001~0002)과 인라인 bootstrapStatements()가
// 동일한 memory 스키마를 만드는지 catalog 스냅샷으로 대조한다.
func TestDriftMemoryTables(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	sqlDB := dbtest.NewTempDB(t, dsn, t.Name()+"_sql")
	if err := dbmigrate.Apply(ctx, sqlDB,
		dbmigrate.WithOnly("0001_memory_models.sql", "0002_user_preferences.sql"),
	); err != nil {
		t.Fatalf("apply sql files: %v", err)
	}

	inlineDB := dbtest.NewTempDB(t, dsn, t.Name()+"_inline")

	for _, stmt := range bootstrapStatements() {
		if _, err := inlineDB.ExecContext(ctx, stmt); err != nil {
			t.Fatalf("inline memory DDL %q: %v", stmt, err)
		}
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
		t.Errorf("schema drift between SQL files and inline memory DDL:\n--- sql files ---\n%s\n--- inline ---\n%s", sqlSnap, inlineSnap)
	}
}
