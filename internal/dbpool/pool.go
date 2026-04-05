package dbpool

import (
	"database/sql"
	"time"
)

type PoolConfig struct {
	MaxOpenConns    int
	MaxIdleConns    int // 양수만 적용. 유휴 연결을 0으로 설정하려면 SetMaxIdleConns 직접 호출.
	ConnMaxLifetime time.Duration
	ConnMaxIdleTime time.Duration
}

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
