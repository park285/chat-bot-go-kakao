package main

import (
	"errors"

	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/envutil"
)

// checkDatabaseTransport는 연결·마이그레이션 없이 실제 컨테이너의 DSN과 CA를 검사합니다.
func checkDatabaseTransport(selector string) error {
	var key string

	switch selector {
	case "runtime":
		key = "DATABASE_URL"
	case "migration":
		key = "DATABASE_MIGRATION_URL"
	default:
		return errors.New("database transport preflight: invalid selector")
	}

	dsn, err := envutil.StringOrSecretFile(key, "")
	if err != nil {
		return errors.New("database transport preflight: credential input unavailable")
	}

	return validateDatabaseTransport(dsn)
}

func validateDatabaseTransport(dsn string) error {
	cfg, err := pgxdb.ParseConfig(dsn)
	if err != nil {
		return errors.New("database transport preflight: invalid connection configuration or unreadable CA")
	}

	// 배포는 단일 postgres:5432 경로만 지원하며 plaintext/다중 호스트 fallback은 허용하지 않습니다.
	if cfg.Host != "postgres" || cfg.Port != 5432 || len(cfg.Fallbacks) != 0 {
		return errors.New("database transport preflight: direct postgres:5432 endpoint required")
	}

	// pgx의 실제 TLS 설정을 검사합니다. verify-ca/require는 InsecureSkipVerify를 사용합니다.
	tls := cfg.TLSConfig
	if tls == nil || tls.InsecureSkipVerify || tls.ServerName != "postgres" || tls.RootCAs == nil {
		return errors.New("database transport preflight: verify-full with a readable CA required")
	}

	return nil
}
