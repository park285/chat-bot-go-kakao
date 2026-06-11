package dbpool

import (
	"database/sql"
	"testing"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib"
)

func openTestDB(t *testing.T) *sql.DB {
	t.Helper()

	db, err := sql.Open("pgx", "host=localhost dbname=nonexistent")
	if err != nil {
		t.Fatalf("sql.Open() error = %v", err)
	}

	t.Cleanup(func() {
		if closeErr := db.Close(); closeErr != nil {
			t.Fatalf("db.Close() error = %v", closeErr)
		}
	})

	return db
}

func TestConfigure_AppliesPoolSettings(t *testing.T) {
	t.Parallel()

	db := openTestDB(t)

	Configure(db, PoolConfig{
		MaxOpenConns:    42,
		MaxIdleConns:    10,
		ConnMaxLifetime: 5 * time.Minute,
		ConnMaxIdleTime: 2 * time.Minute,
	})

	stats := db.Stats()
	if stats.MaxOpenConnections != 42 {
		t.Fatalf("MaxOpenConnections = %d, want 42", stats.MaxOpenConnections)
	}
}

func TestConfigure_NilDBDoesNotPanic(t *testing.T) {
	t.Parallel()

	Configure(nil, PoolConfig{MaxOpenConns: 10})
}

func TestConfigure_ZeroConfigPreservesAllDefaults(t *testing.T) {
	t.Parallel()

	db := openTestDB(t)

	// 명시적으로 설정 후 zero config를 적용 — 기존 값이 유지되어야 한다.
	db.SetMaxOpenConns(99)
	db.SetMaxIdleConns(7)
	db.SetConnMaxLifetime(3 * time.Minute)
	db.SetConnMaxIdleTime(1 * time.Minute)

	Configure(db, PoolConfig{})

	stats := db.Stats()
	if stats.MaxOpenConnections != 99 {
		t.Fatalf("MaxOpenConnections = %d, want 99 (zero config should preserve)", stats.MaxOpenConnections)
	}

	if stats.MaxIdleClosed != 0 {
		t.Fatalf("MaxIdleClosed = %d, want 0 (zero config should not reduce idle conns)", stats.MaxIdleClosed)
	}
}

func TestConfigure_PartialConfigOnlyAppliesSetFields(t *testing.T) {
	t.Parallel()

	db := openTestDB(t)
	db.SetMaxOpenConns(50)

	// MaxIdleConns만 설정, MaxOpenConns는 zero → 기존 값 유지
	Configure(db, PoolConfig{MaxIdleConns: 5, MaxIdleConnsSet: true})

	stats := db.Stats()
	if stats.MaxOpenConnections != 50 {
		t.Fatalf("MaxOpenConnections = %d, want 50 (unset field should preserve)", stats.MaxOpenConnections)
	}
}

func TestResolveMaxIdleConns_ExplicitZeroApplies(t *testing.T) {
	t.Parallel()

	value, apply := resolveMaxIdleConns(PoolConfig{MaxIdleConns: 0, MaxIdleConnsSet: true})
	if !apply || value != 0 {
		t.Fatalf("resolveMaxIdleConns(explicit 0) = (%d, %v), want (0, true)", value, apply)
	}
}

func TestResolveMaxIdleConns_UnsetZeroDoesNotApply(t *testing.T) {
	t.Parallel()

	_, apply := resolveMaxIdleConns(PoolConfig{MaxIdleConns: 0})
	if apply {
		t.Fatal("resolveMaxIdleConns(unset 0) apply = true, want false")
	}
}

func TestResolveMaxIdleConns_PositiveAppliesEvenWhenUnsetFlag(t *testing.T) {
	t.Parallel()

	value, apply := resolveMaxIdleConns(PoolConfig{MaxIdleConns: 5})
	if !apply || value != 5 {
		t.Fatalf("resolveMaxIdleConns(positive, no flag) = (%d, %v), want (5, true)", value, apply)
	}
}
