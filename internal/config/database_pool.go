package config

import (
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/postgres/pgxdb"
)

// RuntimePoolOptions는 무접속 사전 검사와 실제 연결에 동일한 풀·제어 예약·시간 예산을 제공한다.
func (c DatabaseConfig) RuntimePoolOptions(maxConns int, poolName string) (pgxdb.Options, error) {
	if maxConns < 2 || int64(maxConns) > 2147483647 {
		return pgxdb.Options{}, errors.New("runtime database max connections must be in 2..2147483647 for one reserved control connection")
	}

	return pgxdb.Options{
		Pool: pgxdb.PoolConfig{
			MaxConns:           maxConns,
			ConnMaxLifetime:    c.DatabaseConnMaxLifetime,
			ConnMaxIdleTime:    c.DatabaseConnMaxIdleTime,
			AcquirePingTimeout: time.Second,
		},
		Ping: pgxdb.PingConfig{PingTimeout: 5 * time.Second},
		RuntimeParams: map[string]string{
			// webhook handler 예산보다 짧게 잡아 지연된 statement가 먼저 실패하게 한다.
			"statement_timeout": "10s",
			"application_name":  poolName,
		},
		CancelRequest: &pgxdb.CancelRequestConfig{CancelRequestDelay: 0, DeadlineDelay: time.Second},
		AcquirePolicy: &pgxdb.AcquirePolicy{ReservedConns: 1, Timeout: 5 * time.Second},
	}, nil
}

// PreflightRuntimePools는 두 런타임 풀의 로컬 TLS·옵션·예약 용량을 연결 없이 검사한다.
func (c DatabaseConfig) PreflightRuntimePools() error {
	for _, pool := range [...]struct {
		name     string
		maxConns int
	}{
		{"chatbotgo-metadata", c.DatabaseMaxOpenConns},
		{"chatbotgo-quota", c.DatabaseQuotaMaxOpenConns},
	} {
		opts, err := c.RuntimePoolOptions(pool.maxConns, pool.name)
		if err != nil {
			return fmt.Errorf("prepare %s database options: %w", pool.name, err)
		}

		if err := pgxdb.PreflightDSN(c.DatabaseURL, opts); err != nil {
			return fmt.Errorf("preflight %s database pool: %w", pool.name, err)
		}
	}

	return nil
}
