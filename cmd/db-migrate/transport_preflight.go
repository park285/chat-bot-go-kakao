package main

import (
	"errors"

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

	if cfg.Host != host || cfg.Port != port || len(cfg.Fallbacks) != 0 {
		return errors.New("database transport preflight: endpoint does not match selected credential")
	}

	// pgx의 실제 TLS 설정을 검사합니다. verify-ca/require는 InsecureSkipVerify를 사용합니다.
	tls := cfg.TLSConfig
	if tls == nil || tls.InsecureSkipVerify || tls.ServerName != host || tls.RootCAs == nil {
		return errors.New("database transport preflight: verify-full with a readable CA required")
	}

	return nil
}
