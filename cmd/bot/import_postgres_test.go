package main

import (
	"bytes"
	"os"
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
)

func TestRunImportPostgresImportsIntoStatePathIntegration(t *testing.T) {
	pool := migrateddb.New(t)

	var targetID string

	if err := pool.QueryRow(t.Context(), `UPDATE public.chatbot_valkey_cutover
SET disposition = 'fresh', imported_at = clock_timestamp(), counts = '{}' WHERE singleton RETURNING target_id::text`).Scan(&targetID); err != nil {
		t.Fatal(err)
	}

	dir := filepath.Join(t.TempDir(), "state")
	if err := os.Mkdir(dir, 0o700); err != nil {
		t.Fatal(err)
	}

	t.Setenv("DATABASE_URL", pool.Config().ConnString())
	t.Setenv("STATE_DB_PATH", filepath.Join(dir, "state.db"))

	var stdout, stderr bytes.Buffer

	if code := runImportPostgres(t.Context(), nil, &stdout, &stderr); code != 2 {
		t.Fatalf("runImportPostgres() without -target-id = %d, want 2", code)
	}

	if code := runImportPostgres(t.Context(), []string{"-rehearse", "-target-id", targetID}, &stdout, &stderr); code != 0 {
		t.Fatalf("runImportPostgres(-rehearse) = %d, stderr %s", code, stderr.String())
	}

	if want := "rows user_preferences=0\nrehearsed source_target_id=" + targetID + "\n"; !strings.HasSuffix(stdout.String(), want) {
		t.Fatalf("rehearsal stdout = %q, want suffix %q", stdout.String(), want)
	}

	if entries, err := os.ReadDir(dir); err != nil || len(entries) != 0 {
		t.Fatalf("state directory after rehearsal = %v, %v; want empty", entries, err)
	}

	stdout.Reset()

	if code := runImportPostgres(t.Context(), []string{"-target-id", targetID}, &stdout, &stderr); code != 0 {
		t.Fatalf("runImportPostgres() = %d, stderr %s", code, stderr.String())
	}

	if want := "rows user_preferences=0\nimported source_target_id=" + targetID + "\n"; !strings.HasSuffix(stdout.String(), want) {
		t.Fatalf("stdout = %q, want suffix %q", stdout.String(), want)
	}

	stderr.Reset()

	if code := runImportPostgres(t.Context(), []string{"-target-id", targetID}, &stdout, &stderr); code != 1 ||
		!strings.Contains(stderr.String(), "not empty") {
		t.Fatalf("second runImportPostgres() = %d, stderr %s", code, stderr.String())
	}
}
