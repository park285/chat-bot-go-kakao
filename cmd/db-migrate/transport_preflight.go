package main

import (
	"context"
	"crypto/tls"
	"errors"
	"fmt"
	"io"
	"net/url"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/core/envutil"
	"github.com/park285/shared-go/postgres/pgxdb"
)

const (
	databaseHost        = "postgres"
	databasePort uint16 = 5432
)

func checkDatabaseTransport(selector string) error {
	var key, user string

	switch selector {
	case "runtime":
		key, user = "DATABASE_URL", "chatbot_runtime"
	case "migration":
		key, user = "DATABASE_MIGRATION_URL", "chatbot_migrator"
	default:
		return errors.New("database transport preflight: invalid selector")
	}

	dsn, err := envutil.StringOrSecretFile(key)
	if err != nil {
		return errors.New("database transport preflight: credential input unavailable")
	}

	return validateDatabaseTransport(dsn, user)
}

func validateDatabaseTransport(dsn, user string) error {
	cfg, err := pgxdb.ParseConfig(dsn)
	if err != nil {
		return errors.New("database transport preflight: invalid connection configuration or unreadable CA")
	}

	if cfg.User != user {
		return errors.New("database transport preflight: role does not match selected credential")
	}

	if cfg.Database != "chatbot" {
		return errors.New("database transport preflight: database does not match selected credential")
	}

	return validateParsedTransport(cfg)
}

func validateParsedTransport(cfg *pgx.ConnConfig) error {
	if cfg.Host != databaseHost || cfg.Port != databasePort || len(cfg.Fallbacks) != 0 {
		return errors.New("database transport preflight: endpoint does not match selected credential")
	}

	tlsConfig := cfg.TLSConfig
	if tlsConfig == nil || tlsConfig.InsecureSkipVerify || tlsConfig.ServerName != databaseHost || tlsConfig.RootCAs == nil {
		return errors.New("database transport preflight: verify-full with a readable CA required")
	}

	return nil
}

func installedURLPrincipal(dsn string, cfg *pgx.ConnConfig, user string) bool {
	if cfg.User != user || cfg.Database != "chatbot" || cfg.Password == "" {
		return false
	}

	u, err := url.Parse(dsn)
	if err != nil || u.User == nil || u.User.Username() != user || u.Path != "/chatbot" {
		return false
	}

	password, ok := u.User.Password()

	return ok && password == cfg.Password
}

func verifiedPeerTLS(conn *pgx.Conn) bool {
	peer, ok := conn.PgConn().Conn().(*tls.Conn)
	if !ok {
		return false
	}

	state := peer.ConnectionState()

	return state.HandshakeComplete && len(state.VerifiedChains) > 0 && state.ServerName == databaseHost
}

func installedRuntimeConnConfig(dsn string) (*pgx.ConnConfig, error) {
	parsed, err := pgxdb.ParseConfig(dsn)
	if err != nil {
		return nil, fmt.Errorf("parse installed runtime URL: %w", err)
	}

	poolCfg, err := pgxpool.ParseConfig(parsed.ConnString())
	if err != nil {
		return nil, fmt.Errorf("parse installed runtime URL as the bot pool does: %w", err)
	}

	return poolCfg.ConnConfig, nil
}

func verifyInstalledRuntime(ctx context.Context) (err error) {
	dsn, err := envutil.StringOrSecretFile("DATABASE_URL")
	if err != nil {
		return errors.New("installed runtime credential unavailable")
	}

	cfg, err := installedRuntimeConnConfig(dsn)
	if err != nil {
		return errors.New("installed runtime connection configuration rejected")
	}

	if !installedURLPrincipal(dsn, cfg, "chatbot_runtime") {
		return errors.New("installed runtime requires the runtime identity")
	}

	if transportErr := validateParsedTransport(cfg); transportErr != nil {
		return transportErr
	}

	cfg.RequireAuth = "scram-sha-256"

	ctx, cancel := context.WithTimeout(ctx, 15*time.Second)
	defer cancel()

	conn, err := pgx.ConnectConfig(ctx, cfg)
	if err != nil {
		return errors.New("installed runtime TLS/SCRAM connection rejected")
	}

	defer func() {
		closeCtx, closeCancel := context.WithTimeout(context.WithoutCancel(ctx), dbMigrateSessionCloseTimeout)
		defer closeCancel()

		if closeErr := conn.Close(closeCtx); err == nil && closeErr != nil {
			err = errors.New("installed runtime connection close failed")
		}
	}()

	if !verifiedPeerTLS(conn) {
		return errors.New("installed runtime frontend TLS identity rejected")
	}

	if verifyErr := verifyReadOnlyRuntimeBackend(ctx, conn); verifyErr != nil {
		return errors.New("installed runtime read-only backend verification failed")
	}

	return nil
}

func verifyReadOnlyRuntimeBackend(ctx context.Context, conn *pgx.Conn) (err error) {
	tx, err := conn.BeginTx(ctx, pgx.TxOptions{AccessMode: pgx.ReadOnly})
	if err != nil {
		return fmt.Errorf("begin read-only runtime verification: %w", err)
	}

	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	var verified bool

	if err = pgxdb.QueryRow(ctx, tx, installedRuntimeSQL).Scan(&verified); err != nil || !verified {
		return errors.New("installed runtime backend identity rejected")
	}

	if err = tx.Commit(ctx); err != nil {
		return fmt.Errorf("commit read-only runtime verification: %w", err)
	}

	return nil
}

func requireInstalledVerifier(verifyOnly bool, runtimeRole string, cfg *pgx.ConnConfig, dsn string, approved io.Reader) error {
	if !verifyOnly || runtimeRole != "chatbot_runtime" || !installedURLPrincipal(dsn, cfg, "chatbot_migrator") {
		return errors.New("installed verification requires the direct migration identity")
	}

	if err := validateParsedTransport(cfg); err != nil {
		return err
	}

	expected, err := io.ReadAll(io.LimitReader(approved, int64(len(dsn))+1))
	if err != nil || string(expected) != dsn {
		return errors.New("installed migration credential differs from the approved endpoint")
	}

	return nil
}
