package main

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"log"
	"os"
	"os/signal"
	"strings"
	"syscall"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib" // sql.Open("pgx", ...) 드라이버 등록.
	"github.com/park285/shared-go/pkg/db/sqldb"
	sharedmigrate "github.com/park285/shared-go/pkg/dbmigrate"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
)

const (
	dbMigrateAdvisoryLockKey int64 = 0x4342474b44424d01

	defaultDBMigrateCommandTimeout      = 5 * time.Minute
	defaultDBMigrateAdvisoryLockTimeout = 30 * time.Second
	defaultDBMigrateLockTimeout         = 10 * time.Second
	defaultDBMigrateStatementTimeout    = 4 * time.Minute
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

func run(ctx context.Context) error {
	runtimeCfg := loadDBMigrateRuntimeConfig()

	ctx, cancel := context.WithTimeout(ctx, runtimeCfg.CommandTimeout)
	defer cancel()

	cfg, err := config.LoadMemoryMigrateContext(ctx)
	if err != nil {
		return fmt.Errorf("load db migrate config: %w", err)
	}

	if cfg.DatabaseURL == "" {
		return errors.New("DATABASE_URL is required for schema migration")
	}

	db, err := sql.Open("pgx", cfg.DatabaseURL)
	if err != nil {
		return fmt.Errorf("open database: %w", err)
	}

	defer func() { _ = db.Close() }()

	sqldb.Configure(db, sqldb.PoolConfig{
		MaxOpenConns:    cfg.DatabaseMaxOpenConns,
		MaxIdleConns:    cfg.DatabaseMaxIdleConns,
		ConnMaxLifetime: cfg.DatabaseConnMaxLifetime,
		ConnMaxIdleTime: cfg.DatabaseConnMaxIdleTime,
	})

	if pingErr := db.PingContext(ctx); pingErr != nil {
		return fmt.Errorf("ping database: %w", pingErr)
	}

	if err := applyMigrationsWithSessionGuard(ctx, db, runtimeCfg); err != nil {
		return fmt.Errorf("apply schema migrations: %w", err)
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

func applyMigrationsWithSessionGuard(ctx context.Context, db *sql.DB, cfg dbMigrateRuntimeConfig) (err error) {
	conn, err := db.Conn(ctx)
	if err != nil {
		return fmt.Errorf("open migration session: %w", err)
	}

	defer func() {
		if closeErr := conn.Close(); err == nil && closeErr != nil {
			err = fmt.Errorf("close migration session: %w", closeErr)
		}
	}()

	if configureErr := configureMigrationSession(ctx, conn, cfg); configureErr != nil {
		return fmt.Errorf("configure migration session: %w", configureErr)
	}

	var (
		migrationStarted bool
		migrationErr     error
		unlockErr        error
	)

	lockErr := sharedmigrate.WithAdvisoryLock(ctx, sharedmigrate.SQLLockSession(conn), sharedmigrate.LockConfig{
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

		migrationErr = dbmigrate.Apply(lockCtx, conn)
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

func configureMigrationSession(ctx context.Context, conn *sql.Conn, cfg dbMigrateRuntimeConfig) error {
	if _, err := conn.ExecContext(ctx, "SELECT set_config('lock_timeout', $1, false)", postgresTimeoutValue(cfg.LockTimeout)); err != nil {
		return fmt.Errorf("set lock_timeout: %w", err)
	}

	if _, err := conn.ExecContext(ctx, "SELECT set_config('statement_timeout', $1, false)", postgresTimeoutValue(cfg.StatementTimeout)); err != nil {
		return fmt.Errorf("set statement_timeout: %w", err)
	}

	return nil
}

func envDuration(key string, fallback time.Duration) time.Duration {
	value := strings.TrimSpace(os.Getenv(key))
	if value == "" {
		return fallback
	}

	parsed, err := time.ParseDuration(value)
	if err != nil || parsed <= 0 {
		return fallback
	}

	return parsed
}

func postgresTimeoutValue(d time.Duration) string {
	if d <= 0 {
		d = time.Millisecond
	}

	ms := (d + time.Millisecond - 1) / time.Millisecond

	return fmt.Sprintf("%dms", ms)
}
