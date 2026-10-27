package webhookinbox

import (
	"errors"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/irisdurable/pgstore"
)

// claim 뒤 단계가 실패하면 runtime에 넘기는 항목만 processing으로 남고, 나머지는 같은 token으로 즉시
// pending에 반납돼야 한다. keep을 잘못 만들면 처리 중인 행이 다시 claim되어 답장이 두 번 나가고,
// 반납을 빠뜨리면 lease 만료까지 같은 ordering key가 막힌다.

func TestRepositoryClaimReleasesAllRowsWhenTraceLookupFails(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	admitTransitionRows(t, repo, "first", "second", "third")

	// 한 행의 trace metadata를 지워 claim 뒤 trace 조회만 실패하게 한다. claim 문은 metadata를 읽지 않는다.
	execClaimReleaseFixture(t, db, `DELETE FROM chatbot_webhook_inbox_metadata WHERE inbox_id = (SELECT id FROM iris_webhook_inbox WHERE message_id = 'message:second')`)

	claim, err := repo.Claim(t.Context(), 3)
	if err == nil || !strings.Contains(err.Error(), "metadata missing") {
		t.Fatalf("Claim() error = %v, want trace lookup failure", err)
	}

	if len(claim.Items) != 0 {
		t.Fatalf("Claim() items = %#v, want none after trace lookup failure", claim.Items)
	}

	assertClaimReleaseRows(t, db, claim.Items, 3)
}

func TestRepositoryClaimKeepsReturnedItemsWhenManualReviewTransitionFails(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	admitTransitionRows(t, repo, "first", "corrupt", "third")

	execClaimReleaseFixture(t, db, `UPDATE iris_webhook_inbox SET payload = '{"msg": 123}'::jsonb WHERE message_id = 'message:corrupt'`)
	execClaimReleaseFixture(t, db, `CREATE FUNCTION fail_manual_review() RETURNS trigger LANGUAGE plpgsql AS $$
BEGIN
	RAISE EXCEPTION 'injected manual review failure';
END
$$`)
	execClaimReleaseFixture(t, db, `CREATE TRIGGER fail_manual_review BEFORE UPDATE ON iris_webhook_inbox
FOR EACH ROW WHEN (NEW.status = 'manual_review') EXECUTE FUNCTION fail_manual_review()`)

	claim, err := repo.Claim(t.Context(), 3)
	if err == nil {
		t.Fatal("Claim() error = nil, want manual review transition failure")
	}

	if len(claim.DecodeFailedRowIDs) != 0 {
		t.Fatalf("Claim() decode failures = %#v, want none when the manual review transition fails", claim.DecodeFailedRowIDs)
	}

	// keep 경로를 실제로 거치는지 보려면 실패 행보다 먼저 처리된 항목이 하나 이상 있어야 한다.
	if len(claim.Items) == 0 {
		t.Fatal("Claim() items = none, want rows handled before the failing row")
	}

	for _, item := range claim.Items {
		if item.MessageID == "message:corrupt" {
			t.Fatalf("Claim() returned the undecodable row %#v", item)
		}
	}

	assertClaimReleaseRows(t, db, claim.Items, 3)
}

func TestRepositoryClaimKeepsScannedItemsWhenClaimBatchScanFails(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	admitTransitionRows(t, repo, "first", "broken", "third")

	// claim UPDATE는 commit되지만 broken 행의 RETURNING 값이 Go 쪽 scan에서 실패하게 한다.
	execClaimReleaseFixture(t, db, `ALTER TABLE iris_webhook_inbox ALTER COLUMN created_at DROP NOT NULL`)
	execClaimReleaseFixture(t, db, `UPDATE iris_webhook_inbox SET created_at = NULL WHERE message_id = 'message:broken'`)

	claim, err := repo.Claim(t.Context(), 3)
	if _, ok := errors.AsType[*pgstore.ClaimBatchError](err); !ok {
		t.Fatalf("Claim() error = %v, want ClaimBatchError", err)
	}

	// keep 경로를 실제로 거치는지 보려면 실패 행보다 먼저 처리된 항목이 하나 이상 있어야 한다.
	if len(claim.Items) == 0 {
		t.Fatal("Claim() items = none, want rows handled before the failing row")
	}

	for _, item := range claim.Items {
		if item.MessageID == "message:broken" {
			t.Fatalf("Claim() returned the unscanned row %#v", item)
		}
	}

	assertClaimReleaseRows(t, db, claim.Items, 3)
}

func execClaimReleaseFixture(t *testing.T, db *pgxpool.Pool, statement string) {
	t.Helper()

	if _, err := db.Exec(t.Context(), statement); err != nil {
		t.Fatalf("fixture %q: %v", statement, err)
	}
}

// assertClaimReleaseRows는 kept 항목만 같은 claim token으로 processing에 남고 나머지 행은 attempts가 원복된
// pending인지 확인한다.
func assertClaimReleaseRows(t *testing.T, db *pgxpool.Pool, kept []Item, wantRows int) {
	t.Helper()

	keptByID := make(map[int64]Item, len(kept))
	for i := range kept {
		keptByID[kept[i].ID] = kept[i]
	}

	rows, err := db.Query(t.Context(), `SELECT id, status, attempts, coalesce(claim_token, '') FROM iris_webhook_inbox ORDER BY id`)
	if err != nil {
		t.Fatalf("read inbox rows: %v", err)
	}
	defer rows.Close()

	seen := 0

	for rows.Next() {
		var (
			id         int64
			status     string
			attempts   int
			claimToken string
		)

		if err := rows.Scan(&id, &status, &attempts, &claimToken); err != nil {
			t.Fatalf("scan inbox row: %v", err)
		}

		seen++

		if item, ok := keptByID[id]; ok {
			if status != "processing" || attempts != 1 || claimToken != item.ClaimToken {
				t.Fatalf("kept row %d = (%s, attempts %d, token %q), want processing attempts 1 with token %q", id, status, attempts, claimToken, item.ClaimToken)
			}

			continue
		}

		if status != testInboxStatusPending || attempts != 0 || claimToken != "" {
			t.Fatalf("released row %d = (%s, attempts %d, token %q), want pending attempts 0 without token", id, status, attempts, claimToken)
		}
	}

	if err := rows.Err(); err != nil {
		t.Fatalf("iterate inbox rows: %v", err)
	}

	if seen != wantRows {
		t.Fatalf("inbox rows = %d, want %d", seen, wantRows)
	}
}
