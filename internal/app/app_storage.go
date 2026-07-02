package app

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"log/slog"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/pkg/db/pgxdb"
	"github.com/park285/shared-go/pkg/db/sqldb"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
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

	sqldb.Configure(db, sqldb.PoolConfig{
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

	pool, err := pgxdb.OpenPoolDSN(ctx, databaseURL, pgxdb.Options{
		Logger: logger,
		Pool: pgxdb.PoolConfig{
			MaxConns:        cfg.DatabaseMaxOpenConns,
			ConnMaxLifetime: cfg.DatabaseConnMaxLifetime,
			ConnMaxIdleTime: cfg.DatabaseConnMaxIdleTime,
		},
		// agentmemory recall의 % 연산자가 기존 similarity > 0.1 필터와 등가가 되도록 세션 고정(서버 기본 0.3).
		AfterConnect: func(ctx context.Context, conn *pgx.Conn) error {
			if _, execErr := conn.Exec(ctx, "SET pg_trgm.similarity_threshold = 0.1"); execErr != nil {
				return fmt.Errorf("set pg_trgm.similarity_threshold: %w", execErr)
			}

			return nil
		},
	})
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
