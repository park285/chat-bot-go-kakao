package config

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
)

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
		AfterConnect: requirePublicRuntimeSchema,
		Ping:         pgxdb.PingConfig{PingTimeout: 5 * time.Second},
		RuntimeParams: map[string]string{
			"statement_timeout": "10s",
			"application_name":  poolName,
		},
		CancelRequest: &pgxdb.CancelRequestConfig{CancelRequestDelay: 0, DeadlineDelay: time.Second},
		AcquirePolicy: &pgxdb.AcquirePolicy{ReservedConns: 1, Timeout: 5 * time.Second},
	}, nil
}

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

func requirePublicRuntimeSchema(ctx context.Context, conn *pgx.Conn) error {
	var safe bool

	if err := conn.QueryRow(ctx, `SELECT pg_catalog.current_schemas(false) = ARRAY['public']::name[]`).Scan(&safe); err != nil {
		return fmt.Errorf("read runtime schema path: %w", err)
	}

	if !safe {
		return errors.New("runtime database search path must resolve only to public")
	}

	return nil
}
