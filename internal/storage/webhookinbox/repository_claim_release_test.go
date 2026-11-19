package webhookinbox

import (
	"errors"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgstore"
)

func TestRepositoryClaimReleasesAllRowsWhenTraceLookupFails(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	admitTransitionRows(t, repo, "first", "second", "third")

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

	execClaimReleaseFixture(t, db, `ALTER TABLE iris_webhook_inbox ALTER COLUMN created_at DROP NOT NULL`)
	execClaimReleaseFixture(t, db, `UPDATE iris_webhook_inbox SET created_at = NULL WHERE message_id = 'message:broken'`)

	claim, err := repo.Claim(t.Context(), 3)
	if _, ok := errors.AsType[*pgstore.ClaimBatchError](err); !ok {
		t.Fatalf("Claim() error = %v, want ClaimBatchError", err)
	}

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
