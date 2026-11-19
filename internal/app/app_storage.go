package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/park285/shared-go/v2/pkg/runtime/lifecycle"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
)

func openRuntimePool(ctx context.Context, databaseURL string, maxConns int, poolName string, cfg *config.Config, logger *slog.Logger) (*pgxpool.Pool, error) {
	opts, err := cfg.RuntimePoolOptions(maxConns, poolName)
	if err != nil {
		return nil, fmt.Errorf("prepare runtime database options: %w", err)
	}

	opts.Logger = logger

	pool, err := pgxdb.OpenPoolDSN(ctx, databaseURL, opts)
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
	pool, repo, err := openMetadataRepo(ctx, databaseURL, cfg, logger)
	if err != nil {
		return nil, nil, fmt.Errorf("open session metadata repo: %w", err)
	}

	if _, verifyErr := dbmigrate.VerifyInstallation(ctx, pool, pool.Config().ConnConfig.User); verifyErr != nil {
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
