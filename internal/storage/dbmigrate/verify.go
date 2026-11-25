package dbmigrate

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
)

func (r release) verifyRequired(ctx context.Context, db pgxdb.Querier, through int) error {
	if db == nil {
		return errors.New("database is nil")
	}

	var missing []string

	for _, query := range baselineRequiredQueries {
		queryMissing, err := collectMissing(ctx, db, query)
		if err != nil {
			return fmt.Errorf("collect missing schema objects: %w", err)
		}

		missing = append(missing, queryMissing...)
	}

	for _, check := range r.checks {
		if check.index >= through {
			break
		}

		rows, err := db.Query(ctx, check.query) //nolint:forbidigo // 릴리스에 담긴 migration 요구 조건 파일을 실행한다.
		if err != nil {
			return fmt.Errorf("verify required schema: %w", err)
		}

		queryMissing, err := scanMissing(rows)
		if err != nil {
			return err
		}

		missing = append(missing, queryMissing...)
	}

	if len(missing) > 0 {
		return errors.New(missingSchemaDetail(missing))
	}

	return nil
}

func collectMissing(ctx context.Context, db pgxdb.Querier, query pgxdb.Statement) ([]string, error) {
	rows, err := pgxdb.Query(ctx, db, query)
	if err != nil {
		return nil, fmt.Errorf("verify required schema: %w", err)
	}

	return scanMissing(rows)
}

func scanMissing(rows pgx.Rows) ([]string, error) {
	defer rows.Close()

	var missing []string

	for rows.Next() {
		var name string

		if scanErr := rows.Scan(&name); scanErr != nil {
			return nil, fmt.Errorf("scan required schema verification: %w", scanErr)
		}

		missing = append(missing, name)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate required schema verification: %w", err)
	}

	return missing, nil
}

func missingSchemaDetail(missing []string) string {
	return fmt.Sprintf("required database schema is missing (%s); run cmd/db-migrate before service start", strings.Join(missing, ", "))
}
