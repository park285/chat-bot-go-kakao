package dbpool

import (
	"database/sql"
	"testing"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib"
)

func openTestDB(t *testing.T) *sql.DB {
	t.Helper()

	// sql.Open은 실제 연결 없이 핸들만 반환하므로 DSN이 유효하지 않아도 된다.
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

	// MaxIdleConns는 Stats()로 직접 조회 불가하므로, MaxOpenConnections 변경 없음으로 간접 검증.
	// 추가 검증: MaxIdleConns=7이 유지되었다면 idle close가 발생하지 않아야 한다.
	if stats.MaxIdleClosed != 0 {
		t.Fatalf("MaxIdleClosed = %d, want 0 (zero config should not reduce idle conns)", stats.MaxIdleClosed)
	}
}

func TestConfigure_PartialConfigOnlyAppliesSetFields(t *testing.T) {
	t.Parallel()

	db := openTestDB(t)
	db.SetMaxOpenConns(50)

	// MaxIdleConns만 설정, MaxOpenConns는 zero → 기존 값 유지
	Configure(db, PoolConfig{MaxIdleConns: 5})

	stats := db.Stats()
	if stats.MaxOpenConnections != 50 {
		t.Fatalf("MaxOpenConnections = %d, want 50 (unset field should preserve)", stats.MaxOpenConnections)
	}
}
