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
	"github.com/park285/shared-go/core/envutil"
	"github.com/park285/shared-go/postgres/pgxdb"
	sharedmigrate "github.com/park285/shared-go/v2/pkg/dbmigrate"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
)

const (
	defaultDBMigrateCommandTimeout      = 5 * time.Minute
	defaultDBMigrateAdvisoryLockTimeout = 30 * time.Second
	defaultDBMigrateLockTimeout         = 10 * time.Second
	defaultDBMigrateStatementTimeout    = 4 * time.Minute

	dbMigrateSessionCloseTimeout = 5 * time.Second
)

type dbMigrateRuntimeConfig struct {
	RuntimeRole         string
	CommandTimeout      time.Duration
	AdvisoryLockTimeout time.Duration
	LockTimeout         time.Duration
	StatementTimeout    time.Duration
}

func main() {
	verifyOnly := len(os.Args) == 2 && os.Args[1] == "--verify"
	if len(os.Args) > 1 && !verifyOnly {
		if len(os.Args) == 2 && os.Args[1] == "--verify-installed-runtime" {
			if err := verifyInstalledRuntime(context.Background()); err != nil {
				log.Print(err)
				os.Exit(1)
			}

			log.Print("verified installed runtime: frontend TLS/SCRAM, PostgreSQL 18 TLS/SCRAM, read-only runtime session")

			return
		}

		if len(os.Args) != 3 || os.Args[1] != "--check-database-transport" {
			log.Print("usage: db-migrate [--verify | --verify-installed-runtime | --check-database-transport runtime|migration]")
			os.Exit(1)
		}

		if err := checkDatabaseTransport(os.Args[2]); err != nil {
			log.Print(err)
			os.Exit(1)
		}

		return
	}

	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)
	if err := run(ctx, verifyOnly); err != nil {
		log.Print(err)
		stop()
		os.Exit(1)
	}

	stop()
}

func run(ctx context.Context, verifyOnly bool) (err error) {
	runtimeCfg, err := loadDBMigrateRuntimeConfig()
	if err != nil {
		return fmt.Errorf("load db migrate runtime config: %w", err)
	}

	ctx, cancel := context.WithTimeout(ctx, runtimeCfg.CommandTimeout)
	defer cancel()

	installed := os.Getenv("DB_MIGRATE_VERIFY_INSTALLED") == "1"
	cfg, err := config.LoadDatabaseMigrateContext(ctx)
	if err != nil {
		if installed {
			return errors.New("installed migration credential unavailable")
		}

		return fmt.Errorf("load db migrate config: %w", err)
	}

	if cfg.DatabaseURL == "" {
		return errors.New("DATABASE_MIGRATION_URL is required for schema migration")
	}

	connConfig, err := pgxdb.ParseConfig(cfg.DatabaseURL)
	if err != nil {
		if installed {
			return errors.New("installed migration connection configuration rejected")
		}

		return fmt.Errorf("configure migration session: %w", err)
	}

	if installed {
		if err := requireInstalledVerifier(verifyOnly, runtimeCfg.RuntimeRole, connConfig, cfg.DatabaseURL, os.Stdin); err != nil {
			return err
		}

		connConfig.RequireAuth = "scram-sha-256"
		connConfig.RuntimeParams["default_transaction_read_only"] = "on"
	}

	conn, err := pgx.ConnectConfig(ctx, connConfig)
	if err != nil {
		if installed {
			return errors.New("installed migration TLS/SCRAM connection rejected")
		}

		return fmt.Errorf("open migration session: %w", err)
	}

	defer func() {
		closeCtx, closeCancel := context.WithTimeout(context.WithoutCancel(ctx), dbMigrateSessionCloseTimeout)
		defer closeCancel()

		if closeErr := conn.Close(closeCtx); err == nil && closeErr != nil {
			err = fmt.Errorf("close migration session: %w", closeErr)
		}
	}()

	if runtimeCfg.RuntimeRole == "" {
		return errors.New("DB_MIGRATE_RUNTIME_ROLE is required for role verification")
	}

	if installed {
		if !verifiedPeerTLS(conn, "postgres") {
			return errors.New("installed migration TLS identity rejected")
		}

		lineage, receipt, err := dbmigrate.VerifyInstalledReceipt(ctx, conn, runtimeCfg.RuntimeRole)
		if err != nil {
			return fmt.Errorf("verify installed migration receipt: %w", err)
		}

		log.Printf("verified schema lineage: %s receipt=%s", lineage, receipt)

		return nil
	}

	if verifyOnly {
		lineage, err := dbmigrate.VerifyInstallation(ctx, conn, runtimeCfg.RuntimeRole)
		if err != nil {
			return fmt.Errorf("verify schema installation: %w", err)
		}

		log.Printf("verified schema lineage: %s", lineage)

		return nil
	}

	if applyErr := applyMigrationsWithSessionGuard(ctx, conn, runtimeCfg); applyErr != nil {
		return fmt.Errorf("apply schema migrations: %w", applyErr)
	}

	log.Print("schema ready")

	return nil
}

func loadDBMigrateRuntimeConfig() (dbMigrateRuntimeConfig, error) {
	cfg := dbMigrateRuntimeConfig{RuntimeRole: os.Getenv("DB_MIGRATE_RUNTIME_ROLE")}

	err := errors.Join(
		positiveDurationEnv("DB_MIGRATE_COMMAND_TIMEOUT", defaultDBMigrateCommandTimeout, &cfg.CommandTimeout),
		positiveDurationEnv("DB_MIGRATE_ADVISORY_LOCK_TIMEOUT", defaultDBMigrateAdvisoryLockTimeout, &cfg.AdvisoryLockTimeout),
		positiveDurationEnv("DB_MIGRATE_LOCK_TIMEOUT", defaultDBMigrateLockTimeout, &cfg.LockTimeout),
		positiveDurationEnv("DB_MIGRATE_STATEMENT_TIMEOUT", defaultDBMigrateStatementTimeout, &cfg.StatementTimeout),
	)

	return cfg, err
}

func applyMigrationsWithSessionGuard(ctx context.Context, conn *pgx.Conn, cfg dbMigrateRuntimeConfig) error {
	var (
		migrationStarted bool
		migrationErr     error
		unlockErr        error
	)

	lockErr := sharedmigrate.WithAdvisoryLock(ctx, pgxLockSession{conn: conn}, sharedmigrate.LockConfig{
		Key:     dbmigrate.AdvisoryLockKey,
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

		session := sharedmigrate.SessionConfig{
			LockTimeout:      cfg.LockTimeout,
			StatementTimeout: cfg.StatementTimeout,
		}

		migrationErr = session.Configure(lockCtx, func(ctx context.Context, query string, args ...any) error {
			if _, err := conn.Exec(ctx, query, args...); err != nil {
				return fmt.Errorf("exec session statement: %w", err)
			}

			return nil
		})
		if migrationErr != nil {
			return fmt.Errorf("set migration session timeouts: %w", migrationErr)
		}

		migrationErr = dbmigrate.Apply(lockCtx, conn, cfg.RuntimeRole)
		if migrationErr != nil {
			return fmt.Errorf("apply migrations: %w", migrationErr)
		}

		return nil
	})
	if lockErr != nil {
		if !migrationStarted {
			return fmt.Errorf("acquire migration advisory lock: %w", lockErr)
		}

		return fmt.Errorf("run migrations under advisory lock: %w", lockErr)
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

	if err := s.conn.QueryRow(ctx, tryAdvisoryLockSQL, key).Scan(&acquired); err != nil {
		return false, fmt.Errorf("try advisory lock: %w", err)
	}

	return acquired, nil
}

func (s pgxLockSession) AdvisoryUnlock(ctx context.Context, key int64) (bool, error) {
	var released bool

	if err := s.conn.QueryRow(ctx, advisoryUnlockSQL, key).Scan(&released); err != nil {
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

func positiveDurationEnv(key string, def time.Duration, dst *time.Duration) error {
	value, err := envutil.DurationE(key, def)
	if err != nil {
		return fmt.Errorf("load %s: %w", key, err)
	}

	if value <= 0 {
		return fmt.Errorf("load %s: must be > 0", key)
	}

	*dst = value

	return nil
}
