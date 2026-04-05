// Package dbpool은 database/sql.DB에 대한 공용 pool 설정 헬퍼를 제공한다.
package dbpool

import (
	"database/sql"
	"time"
)

// PoolConfig는 database/sql.DB pool 설정 값을 묶는다.
// 모든 필드가 zero value이면 기존 DB 설정을 변경하지 않는다.
type PoolConfig struct {
	MaxOpenConns    int
	MaxIdleConns    int // 양수만 적용. 유휴 연결을 0으로 설정하려면 SetMaxIdleConns 직접 호출.
	ConnMaxLifetime time.Duration
	ConnMaxIdleTime time.Duration
}

// Configure는 DB에 pool 설정을 적용한다.
// Zero value 필드는 기존 설정을 유지한다.
// Memory store와 quota DB 등 여러 경로에서 동일한 pool 정책을 공유한다.
func Configure(db *sql.DB, cfg PoolConfig) {
	if db == nil {
		return
	}

	if cfg.MaxOpenConns > 0 {
		db.SetMaxOpenConns(cfg.MaxOpenConns)
	}

	if cfg.MaxIdleConns > 0 {
		db.SetMaxIdleConns(cfg.MaxIdleConns)
	}

	if cfg.ConnMaxLifetime > 0 {
		db.SetConnMaxLifetime(cfg.ConnMaxLifetime)
	}

	if cfg.ConnMaxIdleTime > 0 {
		db.SetConnMaxIdleTime(cfg.ConnMaxIdleTime)
	}
}
