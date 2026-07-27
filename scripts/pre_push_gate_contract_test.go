package scripts

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestPrePushGateRunsPartitionRaceSuiteWithPostgres(t *testing.T) {
	path := filepath.Join(repoRoot(t), "scripts", "ci", "pre-push-gate.sh")

	data, err := os.ReadFile(path) //nolint:gosec // 테스트가 저장소의 고정 경로만 읽는다.
	if err != nil {
		t.Fatalf("read pre-push gate: %v", err)
	}

	script := string(data)

	provision := strings.LastIndex(script, "\nprovision_db_for_tests\n")
	raceCommand := strings.Index(script, "\ngo test -race -count=1 -p=1 \\\n  ./internal/bot/... \\\n  ./internal/config/... \\\n  ./internal/cliproxy/... \\\n  ./internal/storage/webhookinbox/...\n")
	cleanup := strings.LastIndex(script, "\ncleanup_ephemeral_postgres\n")

	if provision < 0 || raceCommand < 0 || cleanup < 0 {
		t.Fatal("pre-push gate must provision PostgreSQL, run the partition race suite, and clean up")
	}

	if provision >= raceCommand || raceCommand >= cleanup {
		t.Fatal("partition race suite must run while ephemeral PostgreSQL is available")
	}
}
