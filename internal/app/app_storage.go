package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/runtime/lifecycle"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// webhook handler 예산(운영 worker profile 35s)보다 짧게 잡아 지연된 statement가 예산 소진 전에 실패하게 한다.
const runtimeStatementTimeout = "10s"

func openRuntimePool(ctx context.Context, databaseURL string, maxConns int, poolName string, cfg *config.Config, logger *slog.Logger) (*pgxpool.Pool, error) {
	if maxConns < 2 || int64(maxConns) > 2147483647 {
		return nil, errors.New("runtime database max connections must be in 2..2147483647 for one reserved control connection")
	}

	pool, err := pgxdb.OpenPoolDSN(ctx, databaseURL, pgxdb.Options{
		Logger: logger,
		Pool: pgxdb.PoolConfig{
			MaxConns:           maxConns,
			ConnMaxLifetime:    cfg.DatabaseConnMaxLifetime,
			ConnMaxIdleTime:    cfg.DatabaseConnMaxIdleTime,
			AcquirePingTimeout: time.Second,
		},
		// 기동 ping 기한은 shared-go v2.18.0 이전의 숨은 기본값 5초를 명시한 값이다.
		Ping: pgxdb.PingConfig{PingTimeout: 5 * time.Second},
		RuntimeParams: map[string]string{
			"statement_timeout": runtimeStatementTimeout,
			"application_name":  poolName,
		},
		CancelRequest: &pgxdb.CancelRequestConfig{CancelRequestDelay: 0, DeadlineDelay: time.Second},
		AcquirePolicy: &pgxdb.AcquirePolicy{ReservedConns: 1, Timeout: 5 * time.Second},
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

	pool, err := openRuntimePool(ctx, databaseURL, cfg.DatabaseQuotaMaxOpenConns, "chatbotgo-quota", cfg, logger)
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

	pool, err := openRuntimePool(ctx, databaseURL, cfg.DatabaseMaxOpenConns, "chatbotgo-metadata", cfg, logger)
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
