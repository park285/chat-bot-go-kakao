package dbmigrate

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"strings"
)

type SQLQueryer interface {
	QueryContext(context.Context, string, ...any) (*sql.Rows, error)
}

func VerifyRequiredSchema(ctx context.Context, db SQLQueryer) error {
	if db == nil {
		return errors.New("database is nil")
	}

	rows, err := db.QueryContext(ctx, queryVerifyRequiredSchema)
	if err != nil {
		return fmt.Errorf("verify required schema: %w", err)
	}

	defer func() { _ = rows.Close() }()

	var missing []string

	for rows.Next() {
		var name string

		if scanErr := rows.Scan(&name); scanErr != nil {
			return fmt.Errorf("scan required schema verification: %w", scanErr)
		}

		missing = append(missing, name)
	}

	if err = rows.Err(); err != nil {
		return fmt.Errorf("iterate required schema verification: %w", err)
	}

	if len(missing) > 0 {
		return fmt.Errorf("required database schema is missing (%s); run cmd/db-migrate and required maintenance SQL before service start", strings.Join(missing, ", "))
	}

	return nil
}
