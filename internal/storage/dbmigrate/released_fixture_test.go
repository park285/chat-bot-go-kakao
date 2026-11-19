package dbmigrate_test

import (
	"archive/zip"
	"bytes"
	"context"
	"fmt"
	"io/fs"
	"os/exec"
	"testing"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	shareddb "github.com/park285/shared-go/v2/pkg/dbmigrate"
)

const releasedCommit = "3ece00ad477541918829de72899e2c4027f21c8d"

func releasedArchive(t *testing.T) fs.FS {
	t.Helper()

	raw, err := exec.CommandContext(t.Context(), "git", "-C", "../../..", "archive", "--format=zip", releasedCommit, "scripts/migrations", "internal/storage/dbmigrate/testdata/applied_migrations.sha256").Output()
	if err != nil {
		t.Fatalf("export published ChatBotGo v12.0.1 test input: %v", err)
	}

	archive, err := zip.NewReader(bytes.NewReader(raw), int64(len(raw)))
	if err != nil {
		t.Fatal(err)
	}

	return archive
}

func releasedMigrations(t *testing.T) fs.FS {
	t.Helper()

	files, err := fs.Sub(releasedArchive(t), "scripts/migrations")
	if err != nil {
		t.Fatal(err)
	}

	return files
}

func readReleasedFile(t *testing.T, path string) ([]byte, error) {
	t.Helper()

	raw, err := fs.ReadFile(releasedArchive(t), path)
	if err != nil {
		return nil, fmt.Errorf("read v12.0.1:%s: %w", path, err)
	}

	return raw, nil
}

func readReleasedMigration(t *testing.T, name string) ([]byte, error) {
	t.Helper()

	return readReleasedFile(t, "scripts/migrations/"+name)
}

func releasedManifest(t *testing.T) ([]string, error) {
	t.Helper()

	names, err := shareddb.Manifest(releasedMigrations(t))
	if err != nil {
		return nil, fmt.Errorf("read released manifest: %w", err)
	}

	return names, nil
}

type releasedDB interface {
	Exec(context.Context, string, ...any) (pgconn.CommandTag, error)
	QueryRow(context.Context, string, ...any) pgx.Row
}

type releasedQuerier struct{ db releasedDB }

func (q releasedQuerier) QueryRow(ctx context.Context, sql string, args ...any) shareddb.Row {
	return q.db.QueryRow(ctx, sql, args...)
}

func applyReleased(t *testing.T, db releasedDB, names ...string) error {
	t.Helper()

	execSQL := func(ctx context.Context, sql string, args ...any) error {
		if _, err := db.Exec(ctx, sql, args...); err != nil {
			return fmt.Errorf("execute released SQL: %w", err)
		}

		return nil
	}

	if err := shareddb.Apply(t.Context(), releasedMigrations(t), execSQL, shareddb.ApplyOptions{
		Only: names, Ledger: &shareddb.Ledger{}, LedgerQuerier: releasedQuerier{db},
	}); err != nil {
		return fmt.Errorf("apply released SQL: %w", err)
	}

	return nil
}
