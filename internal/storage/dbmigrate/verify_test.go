package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func newTempDBAndPool(t *testing.T, dsn string) (*pgxpool.Pool, *pgxpool.Pool) {
	t.Helper()

	pool := dbtest.NewTempDB(t, dsn, t.Name())

	return pool, pool
}

func TestVerifyRequiredSchemaFailsBeforeApply(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	_, pool := newTempDBAndPool(t, dsn)

	err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want missing schema failure")
	}

	if !strings.Contains(err.Error(), "run cmd/db-migrate before service start") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want db-migrate guidance", err)
	}
}

func TestVerifyRequiredSchemaPassesAfterApply(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	_, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err != nil {
		t.Fatalf("VerifyRequiredSchema() error = %v", err)
	}
}

func TestVerifyRequiredSchemaNilDatabase(t *testing.T) {
	t.Parallel()

	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), nil); err == nil {
		t.Fatal("VerifyRequiredSchema(nil) error = nil, want error")
	}
}
