package dbmigrate_test

import (
	"slices"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func installationReceipts(t *testing.T, pool dbtest.Querier) string {
	t.Helper()

	var rows string

	if err := pool.QueryRow(t.Context(), `SELECT jsonb_agg(to_jsonb(r) ORDER BY filename)::text
		FROM public.schema_migrations r`).Scan(&rows); err != nil {
		t.Fatal(err)
	}

	return rows
}

func TestReleasedHeadNeedsNoWriteAuthority(t *testing.T) {
	t.Parallel()

	pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	if err := applyReleased(t, pool); err != nil {
		t.Fatal(err)
	}

	before := installationReceipts(t, pool)

	conn, err := pool.Acquire(t.Context())
	if err != nil {
		t.Fatal(err)
	}
	defer conn.Release()

	if _, err = conn.Exec(t.Context(), "SET default_transaction_read_only = on"); err != nil {
		t.Fatal(err)
	}

	baselineOnly, verify := candidate(t)
	if err = baselineOnly(t.Context(), conn); err != nil {
		t.Fatalf("read-only adoption: %v", err)
	}

	lineage, err := verify(t.Context(), conn)
	if err != nil || lineage != legacyOrigin {
		t.Fatalf("verified lineage = %q, %v", lineage, err)
	}

	if got := installationReceipts(t, conn); before != got {
		t.Fatalf("adoption changed released receipts: got %s, want %s", got, before)
	}
}

func TestPartialBeforeTruncatePreservesProjection(t *testing.T) {
	t.Parallel()

	pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())

	names, err := releasedManifest(t)
	if err != nil {
		t.Fatal(err)
	}

	stop := slices.Index(names, "0018_nickname_projection_events_pk_user.sql")
	if stop < 1 {
		t.Fatal("released input lacks the destructive PK transition")
	}

	if err := applyReleased(t, pool, names[:stop]...); err != nil {
		t.Fatal(err)
	}

	if _, err := pool.Exec(t.Context(), `INSERT INTO nickname_projection_events(room_id,user_id,source_log_id)
		VALUES ('before','transition',42)`); err != nil {
		t.Fatal(err)
	}

	before := installationReceipts(t, pool)
	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err == nil || !strings.Contains(err.Error(), "partial legacy ledger before 0018") {
		t.Fatalf("Apply() on released prefix: %v", err)
	}

	if got := installationReceipts(t, pool); before != got {
		t.Fatalf("prefix receipts changed: got %s, want %s", got, before)
	}

	var id int64

	if err := pool.QueryRow(t.Context(), "SELECT source_log_id FROM nickname_projection_events").Scan(&id); err != nil || id != 42 {
		t.Fatalf("partial installation replayed TRUNCATE: id=%d, error=%v", id, err)
	}
}
