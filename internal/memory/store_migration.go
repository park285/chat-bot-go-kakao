package memory

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/google/uuid"
)

func (s *Store) MigrateScope(ctx context.Context, fromScope, toScope string) (MigrationResult, error) {
	result, shouldMigrate, err := normalizeMigrationRequest(fromScope, toScope)
	if err != nil {
		return result, fmt.Errorf("normalize memory scope migration request: %w", err)
	}

	if !shouldMigrate {
		return result, nil
	}

	rows, err := listScopeRows(ctx, s.db, result.FromScope)
	if err != nil {
		return result, fmt.Errorf("list memory scope rows: %w", err)
	}

	if len(rows) == 0 {
		return result, nil
	}

	now := time.Now().UTC()

	result, err = executeScopeMigration(ctx, s.db, rows, result, now)
	if err != nil {
		return result, fmt.Errorf("migrate memory scope: %w", err)
	}

	return result, nil
}

func normalizeMigrationRequest(fromScope, toScope string) (MigrationResult, bool, error) {
	result := MigrationResult{
		FromScope: strings.TrimSpace(fromScope),
		ToScope:   strings.TrimSpace(toScope),
	}
	if result.FromScope == "" || result.ToScope == "" {
		return result, false, errors.New("fromScope and toScope are required")
	}

	if result.FromScope == result.ToScope {
		return result, false, nil
	}

	return result, true, nil
}

func listScopeRows(ctx context.Context, db *sql.DB, scopeKey string) ([]memoryModel, error) {
	rows, err := db.QueryContext(
		ctx,
		fmt.Sprintf(`SELECT id, scope_key, content_hash, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, embed_model, index_model, embedding, created_at, updated_at
			FROM %s
			WHERE scope_key = $1`, memoryTableName),
		scopeKey,
	)
	if err != nil {
		return nil, fmt.Errorf("list legacy semantic memories: %w", err)
	}
	defer rows.Close() //nolint:errcheck // Read-only query cleanup.

	out := make([]memoryModel, 0)

	for rows.Next() {
		row, scanErr := scanMemoryModel(rows)
		if scanErr != nil {
			return nil, fmt.Errorf("scan legacy semantic memory: %w", scanErr)
		}

		out = append(out, row)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate legacy semantic memories: %w", err)
	}

	return out, nil
}

func executeScopeMigration(ctx context.Context, db *sql.DB, rows []memoryModel, result MigrationResult, now time.Time) (MigrationResult, error) {
	tx, err := db.BeginTx(ctx, nil)
	if err != nil {
		return result, fmt.Errorf("begin scope migration transaction: %w", err)
	}
	defer rollbackTx(tx)

	processed, migrateErr := migrateScopeRows(ctx, tx, rows, result.ToScope, now)
	if migrateErr != nil {
		return result, fmt.Errorf("migrate scope rows: %w", migrateErr)
	}

	result.Processed = processed

	deleted, deleteErr := deleteScopeRows(ctx, tx, result.FromScope)
	if deleteErr != nil {
		return result, fmt.Errorf("delete source scope rows: %w", deleteErr)
	}

	result.Deleted = deleted

	if err := tx.Commit(); err != nil {
		return result, fmt.Errorf("commit scope migration transaction: %w", err)
	}

	return result, nil
}

func migrateScopeRows(ctx context.Context, tx *sql.Tx, rows []memoryModel, toScope string, now time.Time) (int, error) {
	const batchSize = 50

	migrated := make([]memoryModel, 0, len(rows))
	for i := range rows {
		migrated = append(migrated, migratedMemoryModel(&rows[i], toScope, now))
	}

	for start := 0; start < len(migrated); start += batchSize {
		end := min(start+batchSize, len(migrated))
		batch := migrated[start:end]

		if err := insertMemoryModels(ctx, tx, batch); err != nil {
			return start, fmt.Errorf("batch upsert migrated semantic memories: %w", err)
		}
	}

	return len(migrated), nil
}

func migratedMemoryModel(row *memoryModel, toScope string, now time.Time) memoryModel {
	if row == nil {
		return memoryModel{}
	}

	resolvedRow := *row

	resolvedRow.ID = uuid.NewString()
	resolvedRow.ScopeKey = toScope
	resolvedRow.ContentHash = hashContent(toScope, resolvedRow.Title, resolvedRow.Summary, resolvedRow.Body)
	resolvedRow.UpdatedAt = now

	return resolvedRow
}

func deleteScopeRows(ctx context.Context, tx *sql.Tx, scopeKey string) (int64, error) {
	result, err := tx.ExecContext(ctx, fmt.Sprintf("DELETE FROM %s WHERE scope_key = $1", memoryTableName), scopeKey)
	if err != nil {
		return 0, fmt.Errorf("delete legacy semantic memories: %w", err)
	}

	rowsAffected, err := result.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("rows affected delete legacy semantic memories: %w", err)
	}

	return rowsAffected, nil
}
