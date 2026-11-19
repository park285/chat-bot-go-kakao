package main

import (
	"context"
	"crypto/tls"
	"errors"
	"io"
	"net/url"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/core/envutil"
	"github.com/park285/shared-go/postgres/pgxdb"
)

func checkDatabaseTransport(selector string) error {
	var (
		key, host string
		port      uint16
	)

	switch selector {
	case "runtime":
		key, host, port = "DATABASE_URL", "chatbotgo-pgbouncer", 6432
	case "migration":
		key, host, port = "DATABASE_MIGRATION_URL", "postgres", 5432
	default:
		return errors.New("database transport preflight: invalid selector")
	}

	dsn, err := envutil.StringOrSecretFile(key)
	if err != nil {
		return errors.New("database transport preflight: credential input unavailable")
	}

	return validateDatabaseTransport(dsn, host, port)
}

func validateDatabaseTransport(dsn, host string, port uint16) error {
	cfg, err := pgxdb.ParseConfig(dsn)
	if err != nil {
		return errors.New("database transport preflight: invalid connection configuration or unreadable CA")
	}

	return validateParsedTransport(cfg, host, port)
}

func validateParsedTransport(cfg *pgx.ConnConfig, host string, port uint16) error {
	if cfg.Host != host || cfg.Port != port || len(cfg.Fallbacks) != 0 {
		return errors.New("database transport preflight: endpoint does not match selected credential")
	}

	tlsConfig := cfg.TLSConfig
	if tlsConfig == nil || tlsConfig.InsecureSkipVerify || tlsConfig.ServerName != host || tlsConfig.RootCAs == nil {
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

func verifiedPeerTLS(conn *pgx.Conn, host string) bool {
	peer, ok := conn.PgConn().Conn().(*tls.Conn)
	if !ok {
		return false
	}

	state := peer.ConnectionState()

	return state.HandshakeComplete && len(state.VerifiedChains) > 0 && state.ServerName == host
}

func verifyInstalledRuntime(ctx context.Context) (err error) {
	dsn, err := envutil.StringOrSecretFile("DATABASE_URL")
	if err != nil {
		return errors.New("installed runtime credential unavailable")
	}

	cfg, err := pgxdb.ParseConfig(dsn)
	if err != nil {
		return errors.New("installed runtime connection configuration rejected")
	}

	if !installedURLPrincipal(dsn, cfg, "chatbot_runtime") {
		return errors.New("installed runtime requires the pooled runtime identity")
	}

	if transportErr := validateParsedTransport(cfg, "chatbotgo-pgbouncer", 6432); transportErr != nil {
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

	if !verifiedPeerTLS(conn, "chatbotgo-pgbouncer") {
		return errors.New("installed runtime frontend TLS identity rejected")
	}

	err = pgx.BeginTxFunc(ctx, conn, pgx.TxOptions{AccessMode: pgx.ReadOnly}, func(tx pgx.Tx) error {
		var verified bool

		if scanErr := tx.QueryRow(ctx, installedRuntimeSQL).Scan(&verified); scanErr != nil || !verified {
			return errors.New("installed runtime backend identity rejected")
		}

		return nil
	})
	if err != nil {
		return errors.New("installed runtime read-only backend verification failed")
	}

	return nil
}

func requireInstalledVerifier(verifyOnly bool, runtimeRole string, cfg *pgx.ConnConfig, dsn string, approved io.Reader) error {
	if !verifyOnly || runtimeRole != "chatbot_runtime" || !installedURLPrincipal(dsn, cfg, "chatbot_migrator") {
		return errors.New("installed verification requires the direct migration identity")
	}

	if err := validateParsedTransport(cfg, "postgres", 5432); err != nil {
		return err
	}

	expected, err := io.ReadAll(io.LimitReader(approved, int64(len(dsn))+1))
	if err != nil || string(expected) != dsn {
		return errors.New("installed migration credential differs from the approved endpoint")
	}

	return nil
}
