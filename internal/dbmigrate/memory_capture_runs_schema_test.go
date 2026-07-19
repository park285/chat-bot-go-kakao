package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

//nolint:wsl_v5 // index/column 손상과 raw repair를 순서대로 검증한다.
func TestMemoryCaptureRunsSchemaVerificationAndRawReapplyIntegration(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())
	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}
	migration, err := migrations.FS.ReadFile("0026_question_status_dashboard.sql")
	if err != nil {
		t.Fatalf("read migration: %v", err)
	}

	if _, err := db.ExecContext(t.Context(), "DROP INDEX idx_memory_capture_runs_retention"); err != nil {
		t.Fatalf("drop retention index: %v", err)
	}
	if err := dbmigrate.VerifyRequiredSchema(t.Context(), db); err == nil || !strings.Contains(err.Error(), "idx_memory_capture_runs_retention") {
		t.Fatalf("VerifyRequiredSchema() after index drop = %v", err)
	}
	if _, err := db.ExecContext(t.Context(), string(migration)); err != nil {
		t.Fatalf("raw migration reapply after index drop: %v", err)
	}

	if _, err := db.ExecContext(t.Context(), "ALTER TABLE memory_capture_runs DROP COLUMN record_count CASCADE"); err != nil {
		t.Fatalf("drop record_count: %v", err)
	}
	if err := dbmigrate.VerifyRequiredSchema(t.Context(), db); err == nil || !strings.Contains(err.Error(), "memory_capture_runs") {
		t.Fatalf("VerifyRequiredSchema() after column drop = %v", err)
	}
	if _, err := db.ExecContext(t.Context(), string(migration)); err != nil {
		t.Fatalf("raw migration reapply after column drop: %v", err)
	}
	if _, err := db.ExecContext(t.Context(), "ALTER TABLE memory_capture_runs DROP CONSTRAINT memory_capture_runs_pkey"); err != nil {
		t.Fatalf("drop primary key: %v", err)
	}
	if err := dbmigrate.VerifyRequiredSchema(t.Context(), db); err == nil || !strings.Contains(err.Error(), "memory_capture_runs") {
		t.Fatalf("VerifyRequiredSchema() after primary key drop = %v", err)
	}
	if _, err := db.ExecContext(t.Context(), string(migration)); err != nil {
		t.Fatalf("raw migration reapply after primary key drop: %v", err)
	}
	if err := dbmigrate.VerifyRequiredSchema(t.Context(), db); err != nil {
		t.Fatalf("VerifyRequiredSchema() after repair = %v", err)
	}
}
