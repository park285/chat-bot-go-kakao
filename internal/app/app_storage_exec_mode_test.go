package app

import (
	"testing"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
)

// config.rejectQueryExecModeOverride가 막는 위험이 실재함을 고정한다: pgx가 이 DSN 키를
// 무시하게 되거나 기본 모드가 바뀌면 이 테스트가 깨져 금지 정책을 재평가하게 된다.
func TestPgxHonorsDSNQueryExecModeOverride(t *testing.T) {
	t.Parallel()

	const overrideDSN = "postgres://bot@localhost:5432/bot?default_query_exec_mode=exec"

	const plainDSN = "postgres://bot@localhost:5432/bot"

	connCfg, err := pgx.ParseConfig(overrideDSN)
	if err != nil {
		t.Fatalf("pgx.ParseConfig(override) error = %v", err)
	}

	if connCfg.DefaultQueryExecMode != pgx.QueryExecModeExec {
		t.Fatalf("pgx override DefaultQueryExecMode = %v, want %v", connCfg.DefaultQueryExecMode, pgx.QueryExecModeExec)
	}

	baseCfg, err := pgx.ParseConfig(plainDSN)
	if err != nil {
		t.Fatalf("pgx.ParseConfig(plain) error = %v", err)
	}

	if baseCfg.DefaultQueryExecMode != pgx.QueryExecModeCacheStatement {
		t.Fatalf("pgx default DefaultQueryExecMode = %v, want %v", baseCfg.DefaultQueryExecMode, pgx.QueryExecModeCacheStatement)
	}

	poolCfg, err := pgxpool.ParseConfig(overrideDSN)
	if err != nil {
		t.Fatalf("pgxpool.ParseConfig(override) error = %v", err)
	}

	if poolCfg.ConnConfig.DefaultQueryExecMode != pgx.QueryExecModeExec {
		t.Fatalf("pgxpool override DefaultQueryExecMode = %v, want %v", poolCfg.ConnConfig.DefaultQueryExecMode, pgx.QueryExecModeExec)
	}

	basePoolCfg, err := pgxpool.ParseConfig(plainDSN)
	if err != nil {
		t.Fatalf("pgxpool.ParseConfig(plain) error = %v", err)
	}

	if basePoolCfg.ConnConfig.DefaultQueryExecMode != pgx.QueryExecModeCacheStatement {
		t.Fatalf("pgxpool default DefaultQueryExecMode = %v, want %v", basePoolCfg.ConnConfig.DefaultQueryExecMode, pgx.QueryExecModeCacheStatement)
	}
}
