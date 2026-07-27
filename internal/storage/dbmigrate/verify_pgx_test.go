package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func newTempPool(t *testing.T, dsn string) *pgxpool.Pool {
	t.Helper()

	pool, err := pgxpool.New(t.Context(), dsn)
	if err != nil {
		t.Fatalf("pgxpool.New() error = %v", err)
	}

	t.Cleanup(pool.Close)

	return pool
}

func TestVerifyRequiredSchemaPGXFailsBeforeApply(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	_, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())
	pool := newTempPool(t, tempDSN)

	err := dbmigrate.VerifyRequiredSchemaPGX(t.Context(), pool)
	if err == nil {
		t.Fatal("VerifyRequiredSchemaPGX() error = nil, want missing schema failure")
	}

	if !strings.Contains(err.Error(), "run cmd/db-migrate before service start") {
		t.Fatalf("VerifyRequiredSchemaPGX() error = %v, want db-migrate guidance", err)
	}
}

func TestVerifyRequiredSchemaPGXPassesAfterApply(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	pool := newTempPool(t, tempDSN)

	if err := dbmigrate.VerifyRequiredSchemaPGX(t.Context(), pool); err != nil {
		t.Fatalf("VerifyRequiredSchemaPGX() error = %v", err)
	}
}

func TestVerifyRequiredSchemaPGXNilDatabase(t *testing.T) {
	t.Parallel()

	if err := dbmigrate.VerifyRequiredSchemaPGX(t.Context(), nil); err == nil {
		t.Fatal("VerifyRequiredSchemaPGX(nil) error = nil, want error")
	}
}
