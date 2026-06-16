package app

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"log/slog"
	"math"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/dbpool"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// 검증을 건너뛴 경로에서 quota 풀이 무제한 연결로 떨어지지 않도록 하는 방어용 하한값.
const defaultQuotaMaxOpenConns = 4

func resolveQuotaMaxOpenConns(configured int) int {
	if configured <= 0 {
		return defaultQuotaMaxOpenConns
	}

	return configured
}

func openQuotaDB(ctx context.Context, databaseURL string, cfg *config.Config, logger *slog.Logger) *sql.DB {
	if databaseURL == "" {
		return nil
	}

	db, err := sql.Open("pgx", databaseURL)
	if err != nil {
		logger.Warn("quota_db_open_failed", slog.Any("error", err))

		return nil
	}

	dbpool.Configure(db, dbpool.PoolConfig{
		MaxOpenConns:    resolveQuotaMaxOpenConns(cfg.DatabaseQuotaMaxOpenConns),
		MaxIdleConns:    1,
		MaxIdleConnsSet: true,
		ConnMaxLifetime: cfg.DatabaseConnMaxLifetime,
		ConnMaxIdleTime: cfg.DatabaseConnMaxIdleTime,
	})

	if pingErr := db.PingContext(ctx); pingErr != nil {
		logger.Warn("quota_db_ping_failed", slog.Any("error", pingErr))

		if closeErr := db.Close(); closeErr != nil {
			logger.Warn("quota_db_close_failed", slog.Any("error", closeErr))
		}

		return nil
	}

	return db
}

func openMetadataRepo(ctx context.Context, databaseURL string, cfg *config.Config, logger *slog.Logger) (*pgxpool.Pool, *session.PGMetadataRepo, error) {
	if databaseURL == "" {
		return nil, nil, errors.New("DATABASE_URL is required for bot session metadata")
	}

	poolCfg, err := pgxpool.ParseConfig(databaseURL)
	if err != nil {
		return nil, nil, fmt.Errorf("parse metadata database url: %w", err)
	}

	if cfg.DatabaseMaxOpenConns > 0 {
		poolCfg.MaxConns = clampPoolConns(cfg.DatabaseMaxOpenConns)
	}

	if cfg.DatabaseConnMaxLifetime > 0 {
		poolCfg.MaxConnLifetime = cfg.DatabaseConnMaxLifetime
		poolCfg.MaxConnLifetimeJitter = cfg.DatabaseConnMaxLifetime / 5
	}

	if cfg.DatabaseConnMaxIdleTime > 0 {
		poolCfg.MaxConnIdleTime = cfg.DatabaseConnMaxIdleTime
	}

	// agentmemory recall의 % 연산자가 기존 similarity > 0.1 필터와 등가가 되도록 세션 고정(서버 기본 0.3).
	poolCfg.AfterConnect = func(ctx context.Context, conn *pgx.Conn) error {
		if _, execErr := conn.Exec(ctx, "SET pg_trgm.similarity_threshold = 0.1"); execErr != nil {
			return fmt.Errorf("set pg_trgm.similarity_threshold: %w", execErr)
		}

		return nil
	}

	pool, err := pgxpool.NewWithConfig(ctx, poolCfg)
	if err != nil {
		return nil, nil, fmt.Errorf("open metadata database pool: %w", err)
	}

	repo := session.NewPGMetadataRepo(pool)

	if cfg.DatabaseBootstrapEnabled {
		if bootstrapErr := repo.Bootstrap(ctx); bootstrapErr != nil {
			pool.Close()

			return nil, nil, fmt.Errorf("bootstrap metadata repository: %w", bootstrapErr)
		}
	}

	logger.Info("session_metadata_repo_ready")

	return pool, repo, nil
}

func clampPoolConns(value int) int32 {
	if value < 0 {
		return 0
	}

	if value > math.MaxInt32 {
		return math.MaxInt32
	}

	return int32(value)
}
