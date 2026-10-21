package dbmigrate_test

import (
	"os"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

const (
	schemaGoldenPath = "testdata/schema_snapshot.golden.sql"
	schemaUpdateEnv  = "SCHEMA_SNAPSHOT_UPDATE"
	schemaRegenCmd   = "SCHEMA_SNAPSHOT_UPDATE=1 DB_TESTS_ONLY=true DB_TEST_PKGS=./internal/storage/dbmigrate bash scripts/ci/pre-push-gate.sh"
)

// TestSchemaSnapshotGolden은 manifest 전체를 fresh DB에 적용한 catalog를 커밋된 golden과 비교한다.
// 스키마를 바꾸는 변경은 golden 재생성 diff로 드러나야 하며, 인덱스·제약·트리거 제거 같은 회귀도
// 여기서 기계적으로 잡힌다. 운영 catalog와의 대조 절차는 docs/current/runbooks/schema-snapshot.md에 있다.
func TestSchemaSnapshotGolden(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	pool := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(ctx, pool); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	got, err := dbtest.SchemaSnapshot(ctx, pool)
	if err != nil {
		t.Fatalf("SchemaSnapshot() error = %v", err)
	}

	again, err := dbtest.SchemaSnapshot(ctx, pool)
	if err != nil {
		t.Fatalf("SchemaSnapshot() determinism pass error = %v", err)
	}

	if got != again {
		t.Fatal("schema snapshot is non-deterministic: two snapshots of the same database differ")
	}

	if os.Getenv(schemaUpdateEnv) == "1" {
		if writeErr := os.WriteFile(schemaGoldenPath, []byte(got), 0o600); writeErr != nil {
			t.Fatalf("write golden %s: %v", schemaGoldenPath, writeErr)
		}

		t.Logf("updated golden %s (%d bytes)", schemaGoldenPath, len(got))

		return
	}

	want, err := os.ReadFile(schemaGoldenPath)
	if err != nil {
		t.Fatalf("read golden %s: %v\nregenerate: %s", schemaGoldenPath, err, schemaRegenCmd)
	}

	if got == string(want) {
		return
	}

	t.Fatalf("schema drift: fresh migration chain differs from %s\n%s\nif the change is intentional, regenerate and review the golden diff:\n  %s",
		schemaGoldenPath, schemaLineDiff(string(want), got), schemaRegenCmd)
}

// schemaLineDiff는 golden에만 있는 줄(-)과 현재 스냅샷에만 있는 줄(+)을 보여준다.
// 스냅샷 한 줄이 객체 하나이므로 줄 단위 집합 차이만으로 바뀐 객체를 특정할 수 있다.
func schemaLineDiff(want, got string) string {
	wantLines := lineSet(want)
	gotLines := lineSet(got)

	var b strings.Builder

	for line := range strings.SplitSeq(want, "\n") {
		if _, ok := gotLines[line]; !ok {
			b.WriteString("- " + line + "\n")
		}
	}

	for line := range strings.SplitSeq(got, "\n") {
		if _, ok := wantLines[line]; !ok {
			b.WriteString("+ " + line + "\n")
		}
	}

	if b.Len() == 0 {
		return "(same lines in a different order: column order or snapshot ordering changed)"
	}

	return b.String()
}

func lineSet(text string) map[string]struct{} {
	set := make(map[string]struct{})

	for line := range strings.SplitSeq(text, "\n") {
		set[line] = struct{}{}
	}

	return set
}
