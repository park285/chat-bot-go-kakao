package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/runtime/lifecycle"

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

func openRuntimePool(ctx context.Context, databaseURL string, maxConns int, cfg *config.Config, logger *slog.Logger) (*pgxpool.Pool, error) {
	pool, err := pgxdb.OpenPoolDSN(ctx, databaseURL, pgxdb.Options{
		Logger: logger,
		Pool: pgxdb.PoolConfig{
			MaxConns:        maxConns,
			ConnMaxLifetime: cfg.DatabaseConnMaxLifetime,
			ConnMaxIdleTime: cfg.DatabaseConnMaxIdleTime,
		},
		AfterConnect: func(ctx context.Context, conn *pgx.Conn) error {
			if _, execErr := conn.Exec(ctx, "SET statement_timeout = '"+runtimeStatementTimeout+"'"); execErr != nil {
				return fmt.Errorf("set statement_timeout: %w", execErr)
			}

			return nil
		},
	})
	if err != nil {
		return nil, fmt.Errorf("open runtime database pool: %w", err)
	}

	return pool, nil
}

func openQuotaPool(ctx context.Context, databaseURL string, cfg *config.Config, logger *slog.Logger) (*pgxpool.Pool, error) {
	if databaseURL == "" {
		return nil, errors.New("DATABASE_URL is required for usage and reply outbox storage")
	}

	pool, err := openRuntimePool(ctx, databaseURL, resolveQuotaMaxOpenConns(cfg.DatabaseQuotaMaxOpenConns), cfg, logger)
	if err != nil {
		return nil, fmt.Errorf("open quota database pool: %w", err)
	}

	return pool, nil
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

	pool, err := openRuntimePool(ctx, databaseURL, cfg.DatabaseMaxOpenConns, cfg, logger)
	if err != nil {
		return nil, nil, fmt.Errorf("open metadata database pool: %w", err)
	}

	repo := session.NewPGMetadataRepo(pool)

	logger.Info("session_metadata_repo_ready")

	return pool, repo, nil
}

func poolCloseStep(name string, pool *pgxpool.Pool) lifecycle.CloseStep {
	return lifecycle.CloseStep{
		Name: name,
		Close: func(ctx context.Context) error {
			// pgxpool.Close는 사용 중인 커넥션이 모두 반납될 때까지 블록하고 ctx 변종이 없다.
			// 그대로 호출하면 이 단계가 stage 예산을 넘겨 뒤따르는 close step들을 굶긴다.
			closed := make(chan struct{})

			go func() {
				defer close(closed)

				pool.Close()
			}()

			select {
			case <-closed:
				return nil
			case <-ctx.Done():
				return fmt.Errorf("wait for %s connections to return: %w", name, ctx.Err())
			}
		},
	}
}
