package dbmigrate_test

import (
	"io/fs"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

func TestManifestCoversAllEmbeddedSQL(t *testing.T) {
	t.Parallel()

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
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(ctx, pool); err != nil {
		t.Fatalf("first Apply() error = %v", err)
	}

	first, err := dbtest.SchemaSnapshot(ctx, db)
	if err != nil {
		t.Fatalf("first snapshot error = %v", err)
	}

	if err = dbmigrate.Apply(ctx, pool); err != nil {
		t.Fatalf("second Apply() error = %v", err)
	}

	second, err := dbtest.SchemaSnapshot(ctx, db)
	if err != nil {
		t.Fatalf("second snapshot error = %v", err)
	}

	if first != second {
		t.Errorf("schema changed after re-apply:\n--- first ---\n%s\n--- second ---\n%s", first, second)
	}
}
