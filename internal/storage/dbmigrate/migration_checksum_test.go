package dbmigrate_test

import (
	"crypto/sha256"
	"fmt"
	"io/fs"
	"os"
	"strings"
	"testing"

	shareddb "github.com/park285/shared-go/v2/pkg/dbmigrate"

	"github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

const migrationChecksumPath = "testdata/applied_migrations.sha256"

func TestAppliedMigrationChecksumsPinned(t *testing.T) {
	t.Parallel()

	pin, err := os.ReadFile(migrationChecksumPath)
	if err != nil {
		t.Fatal(err)
	}

	names, err := shareddb.Manifest(migrations.FS)
	if err != nil {
		t.Fatal(err)
	}

	var got strings.Builder

	for _, name := range names {
		raw, err := migrations.FS.ReadFile(name)
		if err != nil {
			t.Fatal(err)
		}

		fmt.Fprintf(&got, "%x  %s\n", sha256.Sum256(raw), name)
	}

	if string(pin) != got.String() {
		t.Fatalf("applied migration bytes changed: got %s, want %s", got.String(), pin)
	}
}

func TestReleasedMigrationBytes(t *testing.T) {
	t.Parallel()

	files := releasedMigrations(t)

	names, err := shareddb.Manifest(files)
	if err != nil {
		t.Fatal(err)
	}

	pins, err := readReleasedFile(t, "internal/storage/dbmigrate/"+migrationChecksumPath)
	if err != nil {
		t.Fatal(err)
	}

	var got strings.Builder

	for _, name := range names {
		raw, err := fs.ReadFile(files, name)
		if err != nil {
			t.Fatal(err)
		}

		fmt.Fprintf(&got, "%x  %s\n", sha256.Sum256(raw), name)
	}

	if len(names) != 52 || got.String() != string(pins) {
		t.Fatal("v12.0.1 migration bytes differ from its published 52-file checksum ledger")
	}
}
