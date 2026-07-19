package app

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"log/slog"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/jackc/pgx/v5/stdlib"
	"github.com/park285/shared-go/pkg/db/pgxdb"
	"github.com/park285/shared-go/pkg/db/sqldb"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// 검증을 건너뛴 경로에서 quota 풀이 무제한 연결로 떨어지지 않도록 하는 방어용 하한값.
const defaultQuotaMaxOpenConns = 4

// webhook handler 예산(운영 worker profile 35s)보다 짧게 잡아 지연된 statement가 예산 소진 전에 실패하게 한다.
const runtimeStatementTimeout = "10s"

func resolveQuotaMaxOpenConns(configured int) int {
	if configured <= 0 {
		return defaultQuotaMaxOpenConns
	}

	return configured
}

func openQuotaDB(ctx context.Context, databaseURL string, cfg *config.Config, logger *slog.Logger) (*sql.DB, error) {
	if databaseURL == "" {
		return nil, errors.New("DATABASE_URL is required for usage and reply outbox storage")
	}

	connCfg, err := pgx.ParseConfig(databaseURL)
	if err != nil {
		return nil, fmt.Errorf("parse usage database config: %w", err)
	}

	connCfg.RuntimeParams["statement_timeout"] = runtimeStatementTimeout

	db := stdlib.OpenDB(*connCfg)

	sqldb.Configure(db, sqldb.PoolConfig{
		MaxOpenConns:    resolveQuotaMaxOpenConns(cfg.DatabaseQuotaMaxOpenConns),
		MaxIdleConns:    1,
		MaxIdleConnsSet: true,
		ConnMaxLifetime: cfg.DatabaseConnMaxLifetime,
		ConnMaxIdleTime: cfg.DatabaseConnMaxIdleTime,
	})

	if pingErr := db.PingContext(ctx); pingErr != nil {
		if closeErr := db.Close(); closeErr != nil {
			logger.Warn("quota_db_close_failed", slog.Any("error", closeErr))
		}

		return nil, fmt.Errorf("ping usage database: %w", pingErr)
	}

	return db, nil
}

func openVerifiedMetadataRepo(ctx context.Context, databaseURL string, cfg *config.Config, logger *slog.Logger) (*pgxpool.Pool, *session.PGMetadataRepo, error) {
	pool, repo, err := openSessionMetadataRepo(ctx, databaseURL, cfg, logger)
	if err != nil {
		return nil, nil, fmt.Errorf("open session metadata repo: %w", err)
	}

	if repo == nil {
		if pool != nil {
			pool.Close()
		}

		return nil, nil, errors.New("session metadata repo must not be nil")
	}

	if verifyErr := verifyRequiredSchema(ctx, pool); verifyErr != nil {
		pool.Close()

		return nil, nil, fmt.Errorf("verify database schema: %w", verifyErr)
	}

	return pool, repo, nil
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

			if _, execErr := conn.Exec(ctx, "SET statement_timeout = '"+runtimeStatementTimeout+"'"); execErr != nil {
				return fmt.Errorf("set statement_timeout: %w", execErr)
			}

			return nil
		},
	})
	if err != nil {
		return nil, nil, fmt.Errorf("open metadata database pool: %w", err)
	}

	repo := session.NewPGMetadataRepo(pool)

	logger.Info("session_metadata_repo_ready")

	return pool, repo, nil
}
