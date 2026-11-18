package dbmigrate_test

import (
	"crypto/sha256"
	"encoding/hex"
	"os"
	"regexp"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

const migrationChecksumPath = "testdata/applied_migrations.sha256"

var sha256HexPattern = regexp.MustCompile(`^[0-9a-f]{64}$`)

func TestAppliedMigrationChecksumsPinned(t *testing.T) {
	t.Parallel()

	pinned := readMigrationPins(t)

	names, err := dbmigrate.Manifest()
	if err != nil {
		t.Fatalf("Manifest() error = %v", err)
	}

	for _, name := range names {
		raw, readErr := migrations.FS.ReadFile(name)
		if readErr != nil {
			t.Fatalf("read embedded migration %s: %v", name, readErr)
		}

		sum := sha256.Sum256(raw)
		got := hex.EncodeToString(sum[:])

		want, ok := pinned[name]
		delete(pinned, name)

		switch {
		case !ok:
			t.Errorf("migration %s is not pinned; after review append this line to %s:\n%s  %s",
				name, migrationChecksumPath, got, name)
		case want != got:
			t.Errorf("migration %s changed after it was pinned (pinned %s, embedded %s); "+
				"an applied migration must not be edited in place, add a new migration instead",
				name, want, got)
		}
	}

	for name := range pinned {
		t.Errorf("pinned migration %s is missing from manifest.txt; applied migrations must not be removed", name)
	}
}

func readMigrationPins(t *testing.T) map[string]string {
	t.Helper()

	raw, err := os.ReadFile(migrationChecksumPath)
	if err != nil {
		t.Fatalf("read %s: %v", migrationChecksumPath, err)
	}

	pins := make(map[string]string)

	for line := range strings.SplitSeq(strings.TrimSuffix(string(raw), "\n"), "\n") {
		sum, name, ok := strings.Cut(line, "  ")
		if !ok || !sha256HexPattern.MatchString(sum) || name == "" {
			t.Fatalf("%s: malformed line %q, want sha256sum format", migrationChecksumPath, line)
		}

		if _, dup := pins[name]; dup {
			t.Fatalf("%s: duplicate entry for %s", migrationChecksumPath, name)
		}

		pins[name] = sum
	}

	return pins
}
