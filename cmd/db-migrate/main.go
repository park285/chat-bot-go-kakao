package main

import (
	"context"
	"errors"
	"fmt"
	"log"
	"os"
	"os/signal"
	"syscall"
	"time"

	"github.com/jackc/pgx/v5"
	sharedmigrate "github.com/park285/shared-go/v2/pkg/dbmigrate"
	"github.com/park285/shared-go/v2/pkg/envutil"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
)

const (
	dbMigrateAdvisoryLockKey int64 = 0x4342474b44424d01

	defaultDBMigrateCommandTimeout      = 5 * time.Minute
	defaultDBMigrateAdvisoryLockTimeout = 30 * time.Second
	defaultDBMigrateLockTimeout         = 10 * time.Second
	defaultDBMigrateStatementTimeout    = 4 * time.Minute

	dbMigrateSessionCloseTimeout = 5 * time.Second
)

type dbMigrateRuntimeConfig struct {
	CommandTimeout      time.Duration
	AdvisoryLockTimeout time.Duration
	LockTimeout         time.Duration
	StatementTimeout    time.Duration
}

func main() {
	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)
	if err := run(ctx); err != nil {
		log.Print(err)
		stop()
		os.Exit(1)
	}

	stop()
}

func run(ctx context.Context) (err error) {
	runtimeCfg := loadDBMigrateRuntimeConfig()

	ctx, cancel := context.WithTimeout(ctx, runtimeCfg.CommandTimeout)
	defer cancel()

	cfg, err := config.LoadDatabaseMigrateContext(ctx)
	if err != nil {
		return fmt.Errorf("load db migrate config: %w", err)
	}

	if cfg.DatabaseURL == "" {
		return errors.New("DATABASE_MIGRATION_URL is required for schema migration")
	}

	conn, err := pgx.Connect(ctx, cfg.DatabaseURL)
	if err != nil {
		return fmt.Errorf("open migration session: %w", err)
	}

	defer func() {
		closeCtx, closeCancel := context.WithTimeout(context.WithoutCancel(ctx), dbMigrateSessionCloseTimeout)
		defer closeCancel()

		if closeErr := conn.Close(closeCtx); err == nil && closeErr != nil {
			err = fmt.Errorf("close migration session: %w", closeErr)
		}
	}()

	if applyErr := applyMigrationsWithSessionGuard(ctx, conn, runtimeCfg); applyErr != nil {
		return fmt.Errorf("apply schema migrations: %w", applyErr)
	}

	log.Print("schema migration completed")

	return nil
}

func loadDBMigrateRuntimeConfig() dbMigrateRuntimeConfig {
	return dbMigrateRuntimeConfig{
		CommandTimeout:      envDuration("DB_MIGRATE_COMMAND_TIMEOUT", defaultDBMigrateCommandTimeout),
		AdvisoryLockTimeout: envDuration("DB_MIGRATE_ADVISORY_LOCK_TIMEOUT", defaultDBMigrateAdvisoryLockTimeout),
		LockTimeout:         envDuration("DB_MIGRATE_LOCK_TIMEOUT", defaultDBMigrateLockTimeout),
		StatementTimeout:    envDuration("DB_MIGRATE_STATEMENT_TIMEOUT", defaultDBMigrateStatementTimeout),
	}
}

func applyMigrationsWithSessionGuard(ctx context.Context, conn *pgx.Conn, cfg dbMigrateRuntimeConfig) error {
	var (
		migrationStarted bool
		migrationErr     error
		unlockErr        error
	)

	lockErr := sharedmigrate.WithAdvisoryLock(ctx, pgxLockSession{conn: conn}, sharedmigrate.LockConfig{
		Key:     dbMigrateAdvisoryLockKey,
		Acquire: cfg.AdvisoryLockTimeout,
		OnUnlockError: func(err error) {
			if migrationErr != nil {
				log.Print(err)

				return
			}

			unlockErr = err
		},
	}, func(lockCtx context.Context) error {
		migrationStarted = true

		migrationErr = dbmigrate.Apply(lockCtx, conn, sharedmigrate.WithSession(sharedmigrate.SessionConfig{
			LockTimeout:      cfg.LockTimeout,
			StatementTimeout: cfg.StatementTimeout,
		}))
		if migrationErr != nil {
			return migrationErr //nolint:wrapcheck // 호출자가 apply schema migrations로 감싼다.
		}

		return nil
	})
	if lockErr != nil {
		if !migrationStarted {
			return fmt.Errorf("acquire migration advisory lock: %w", lockErr)
		}

		return lockErr //nolint:wrapcheck // 호출자가 apply schema migrations로 감싼다.
	}

	if unlockErr != nil {
		return unlockErr
	}

	return nil
}

type pgxLockSession struct {
	conn *pgx.Conn
}

var _ sharedmigrate.UnlockFailureEvicter = pgxLockSession{}

func (s pgxLockSession) TryAdvisoryLock(ctx context.Context, key int64) (bool, error) {
	var acquired bool

	if err := s.conn.QueryRow(ctx, queryTryAdvisoryLock, key).Scan(&acquired); err != nil {
		return false, fmt.Errorf("try advisory lock: %w", err)
	}

	return acquired, nil
}

func (s pgxLockSession) AdvisoryUnlock(ctx context.Context, key int64) (bool, error) {
	var released bool

	if err := s.conn.QueryRow(ctx, queryAdvisoryUnlock, key).Scan(&released); err != nil {
		return false, fmt.Errorf("advisory unlock: %w", err)
	}

	return released, nil
}

func (s pgxLockSession) EvictAfterUnlockFailure() error {
	closeCtx, cancel := context.WithTimeout(context.Background(), dbMigrateSessionCloseTimeout)
	defer cancel()

	if err := s.conn.Close(closeCtx); err != nil {
		return fmt.Errorf("close evicted migration connection: %w", err)
	}

	return nil
}

func envDuration(key string, fallback time.Duration) time.Duration {
	if parsed := envutil.Duration(key, fallback); parsed > 0 {
		return parsed
	}

	return fallback
}
