package dbmigrate_test

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestApplyIdempotent(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(ctx, pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("first Apply() error = %v", err)
	}

	receipts := installationReceipts(t, pool)
	lineage, err := dbmigrate.VerifyInstallation(ctx, pool, pool.Config().ConnConfig.User)

	if err != nil || lineage != baselineOrigin {
		t.Fatalf("verified fresh lineage = %q, %v", lineage, err)
	}

	first, err := dbtest.SchemaSnapshot(ctx, db)
	if err != nil {
		t.Fatalf("first snapshot error = %v", err)
	}

	if err = dbmigrate.Apply(ctx, pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("second Apply() error = %v", err)
	}

	if got := installationReceipts(t, pool); got != receipts {
		t.Fatalf("baseline receipts changed: got %s, want %s", got, receipts)
	}

	second, err := dbtest.SchemaSnapshot(ctx, db)
	if err != nil {
		t.Fatalf("second snapshot error = %v", err)
	}

	if first != second {
		t.Errorf("schema changed after re-apply:\n--- first ---\n%s\n--- second ---\n%s", first, second)
	}
}
