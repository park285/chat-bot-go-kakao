package dbmigrate

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5"
)

type SQLQueryer interface {
	QueryContext(context.Context, string, ...any) (*sql.Rows, error)
}

type PGXQueryer interface {
	Query(ctx context.Context, sql string, args ...any) (pgx.Rows, error)
}

func VerifyRequiredSchema(ctx context.Context, db SQLQueryer) error {
	if db == nil {
		return errors.New("database is nil")
	}

	var missing []string

	for _, query := range []string{queryVerifyRequiredSchema, queryVerifyMentionInboxSchema} {
		queryMissing, err := collectMissingSQL(ctx, db, query)
		if err != nil {
			return fmt.Errorf("collect missing SQL schema objects: %w", err)
		}

		missing = append(missing, queryMissing...)
	}

	if len(missing) > 0 {
		return errors.New(missingSchemaDetail(missing))
	}

	return nil
}

func collectMissingSQL(ctx context.Context, db SQLQueryer, query string) ([]string, error) {
	rows, err := db.QueryContext(ctx, query)
	if err != nil {
		return nil, fmt.Errorf("verify required schema: %w", err)
	}

	defer func() { _ = rows.Close() }()

	var missing []string

	for rows.Next() {
		var name string

		if scanErr := rows.Scan(&name); scanErr != nil {
			return nil, fmt.Errorf("scan required schema verification: %w", scanErr)
		}

		missing = append(missing, name)
	}

	if err = rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate required schema verification: %w", err)
	}

	return missing, nil
}

func VerifyRequiredSchemaPGX(ctx context.Context, db PGXQueryer) error {
	if db == nil {
		return errors.New("database is nil")
	}

	var missing []string

	for _, query := range []string{queryVerifyRequiredSchema, queryVerifyMentionInboxSchema} {
		queryMissing, err := collectMissingPGX(ctx, db, query)
		if err != nil {
			return fmt.Errorf("collect missing PGX schema objects: %w", err)
		}

		missing = append(missing, queryMissing...)
	}

	if len(missing) > 0 {
		return errors.New(missingSchemaDetail(missing))
	}

	return nil
}

func collectMissingPGX(ctx context.Context, db PGXQueryer, query string) ([]string, error) {
	rows, err := db.Query(ctx, query)
	if err != nil {
		return nil, fmt.Errorf("verify required schema: %w", err)
	}
	defer rows.Close()

	var missing []string

	for rows.Next() {
		var name string

		if scanErr := rows.Scan(&name); scanErr != nil {
			return nil, fmt.Errorf("scan required schema verification: %w", scanErr)
		}

		missing = append(missing, name)
	}

	if err = rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate required schema verification: %w", err)
	}

	return missing, nil
}

func missingSchemaDetail(missing []string) string {
	return fmt.Sprintf("required database schema is missing (%s); run cmd/db-migrate before service start", strings.Join(missing, ", "))
}
