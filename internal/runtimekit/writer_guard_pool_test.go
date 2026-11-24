package runtimekit

import (
	"testing"
	"time"

	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
)

func TestWriterGuardUsesReservedCapacityWithoutPinningAConnection(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	db := migrateddb.New(t)

	pool, err := pgxdb.OpenPoolDSN(ctx, db.Config().ConnConfig.ConnString(), pgxdb.Options{
		Pool:          pgxdb.PoolConfig{MaxConns: 2},
		Ping:          pgxdb.PingConfig{PingTimeout: 5 * time.Second},
		AcquirePolicy: &pgxdb.AcquirePolicy{ReservedConns: 1, Timeout: 250 * time.Millisecond},
	})
	if err != nil {
		t.Fatal(err)
	}
	defer pool.Close()

	ordinary, err := pool.Acquire(ctx)
	if err != nil {
		t.Fatal(err)
	}
	defer ordinary.Release()

	lease, err := AcquireWriterGuard(ctx, pool, time.Minute)
	if err != nil {
		t.Fatal(err)
	}

	defer func() {
		if err := lease.CloseContext(ctx); err != nil {
			t.Error(err)
		}
	}()

	if err := lease.renewNow(ctx); err != nil {
		t.Fatalf("renew with ordinary traffic at capacity: %v", err)
	}

	if got := pool.Stat().AcquiredConns(); got != 1 {
		t.Fatalf("held connections = %d, want only the ordinary caller", got)
	}
}
