package dbmigrate

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5"

	"github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

type Queryer interface {
	Query(ctx context.Context, sql string, args ...any) (pgx.Rows, error)
}

func VerifyRequiredSchema(ctx context.Context, db Queryer) error {
	r, err := loadRelease(migrations.FS, queryFS)
	if err != nil {
		return err
	}

	return r.verifyRequired(ctx, db, len(r.names))
}

func (r release) verifyRequired(ctx context.Context, db Queryer, through int) error {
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

		queryMissing, err := collectMissing(ctx, db, check.query)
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

func collectMissing(ctx context.Context, db Queryer, query string) ([]string, error) {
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
