package pgimport

import (
	"context"
	"fmt"
	"maps"
	"slices"
	"strconv"
	"strings"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var tableOrder = []string{
	"user_preferences", "chat_summary_cursors",
	"nickname_projection_sync_state", "nickname_projection_events", "nickname_projection_negative_queries",
	"admin_ai_observations", "chatbot_admin_audit", "chatbot_abuse_state", "iris_nonce",
	"iris_webhook_inbox", "chatbot_webhook_inbox_metadata",
	"mention_digest_claims", "mention_inbox_items",
	"image_quota_usage", "draw_operations", "draw_image_context", "observed_image_context",
	"session_sequence_counters", "session_metadata", "session_thread_bindings", "session_turn_applications",
	"session_context_parts", "session_context_items", "session_catalog_index", "session_catalog_active",
	"session_deletion_tombstones", "question_reply_outbox", "ai_usage_ledger",
}

var (
	postgresOnlyTables = []string{"chatbot_valkey_cutover", "chatbot_writer_lease", "schema_migrations"}
	sqliteOnlyTables   = []string{"chatbot_state_origin", "sqlitedb_migrations"}
)

const postgresTimestamp = "timestamp with time zone"

type sqliteColumn struct {
	name       string
	storage    string
	primaryKey bool
}

type sqliteTable struct {
	columns       []sqliteColumn
	autoincrement bool
}

type tablePlan struct {
	selectSQL  string
	insertSQL  string
	timestamps []string
}

func readPostgresSchema(ctx context.Context, source pgx.Tx) (map[string]map[string]string, error) {
	rows, err := pgxdb.Query(ctx, source, listColumnsSQL)
	if err != nil {
		return nil, fmt.Errorf("list PostgreSQL columns: %w", err)
	}
	defer rows.Close()

	schema := make(map[string]map[string]string)

	for rows.Next() {
		var table, column, dataType string

		if err := rows.Scan(&table, &column, &dataType); err != nil {
			return nil, fmt.Errorf("scan PostgreSQL column: %w", err)
		}

		if schema[table] == nil {
			schema[table] = make(map[string]string)
		}

		schema[table][column] = dataType
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("read PostgreSQL columns: %w", err)
	}

	return schema, nil
}

func readSQLiteSchema(ctx context.Context, tx *statedb.Tx) (map[string]sqliteTable, error) {
	rows, err := tx.QueryContext(ctx, listTablesSQL)
	if err != nil {
		return nil, fmt.Errorf("list SQLite tables: %w", err)
	}
	defer rows.Close()

	tables := make(map[string]sqliteTable)

	for rows.Next() {
		var (
			name  string
			table sqliteTable
		)

		if err := rows.Scan(&name, &table.autoincrement); err != nil {
			return nil, fmt.Errorf("scan SQLite table: %w", err)
		}

		tables[name] = table
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("read SQLite tables: %w", err)
	}

	for name, table := range tables {
		columns, columnsErr := readSQLiteColumns(ctx, tx, name)
		if columnsErr != nil {
			return nil, columnsErr
		}

		table.columns = columns
		tables[name] = table
	}

	return tables, nil
}

func readSQLiteColumns(ctx context.Context, tx *statedb.Tx, table string) ([]sqliteColumn, error) {
	rows, err := tx.QueryContext(ctx, tableColumnsSQL, table)
	if err != nil {
		return nil, fmt.Errorf("list SQLite columns of %s: %w", table, err)
	}
	defer rows.Close()

	var columns []sqliteColumn

	for rows.Next() {
		var (
			column sqliteColumn
			pk     int
		)

		if err := rows.Scan(&column.name, &column.storage, &pk); err != nil {
			return nil, fmt.Errorf("scan SQLite column of %s: %w", table, err)
		}

		column.primaryKey = pk > 0
		columns = append(columns, column)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("read SQLite columns of %s: %w", table, err)
	}

	return columns, nil
}

func checkTableSets(postgres map[string]map[string]string, sqlite map[string]sqliteTable) error {
	wantPostgres := slices.Sorted(slices.Values(append(slices.Clone(tableOrder), postgresOnlyTables...)))
	wantSQLite := slices.Sorted(slices.Values(append(slices.Clone(tableOrder), sqliteOnlyTables...)))

	if got := slices.Sorted(maps.Keys(postgres)); !slices.Equal(got, wantPostgres) {
		return fmt.Errorf("PostgreSQL tables %v do not match the import plan %v", got, wantPostgres)
	}

	if got := slices.Sorted(maps.Keys(sqlite)); !slices.Equal(got, wantSQLite) {
		return fmt.Errorf("SQLite tables %v do not match the import plan %v", got, wantSQLite)
	}

	return nil
}

func planTable(table string, source map[string]string, destination []sqliteColumn) (tablePlan, error) {
	var (
		plan                      tablePlan
		selects, names, arguments []string
	)

	for i, column := range destination {
		dataType, ok := source[column.name]
		if !ok {
			return tablePlan{}, fmt.Errorf("SQLite column %s.%s has no PostgreSQL source", table, column.name)
		}

		expression, storage, err := sourceExpression(column.name, dataType)
		if err != nil {
			return tablePlan{}, fmt.Errorf("%s: %w", table, err)
		}

		if storage != column.storage {
			return tablePlan{}, fmt.Errorf("column %s.%s maps PostgreSQL %s to SQLite %s, want %s",
				table, column.name, dataType, column.storage, storage)
		}

		if dataType == postgresTimestamp {
			plan.timestamps = append(plan.timestamps, column.name)
		}

		selects = append(selects, expression)
		names = append(names, quoteSQLite(column.name))
		arguments = append(arguments, "?"+strconv.Itoa(i+1))
	}

	if len(source) != len(destination) {
		for _, name := range slices.Sorted(maps.Keys(source)) {
			if !slices.ContainsFunc(destination, func(column sqliteColumn) bool { return column.name == name }) {
				return tablePlan{}, fmt.Errorf("PostgreSQL column %s.%s has no SQLite destination", table, name)
			}
		}
	}

	plan.selectSQL = "SELECT " + strings.Join(selects, ", ") + " FROM " + quotePostgres(table)
	plan.insertSQL = "INSERT INTO " + quoteSQLite(table) + " (" + strings.Join(names, ", ") + ") VALUES (" +
		strings.Join(arguments, ", ") + ")"

	return plan, nil
}

func sourceExpression(column, dataType string) (string, string, error) {
	quoted := pgx.Identifier{column}.Sanitize()

	switch dataType {
	case postgresTimestamp:
		return "floor(extract(epoch FROM " + quoted + ") * 1000)::bigint", "INTEGER", nil
	case "date":
		return "to_char(" + quoted + ", 'YYYY-MM-DD')", "TEXT", nil
	case "boolean":
		return quoted + "::integer", "INTEGER", nil
	case "bigint", "integer", "smallint":
		return quoted, "INTEGER", nil
	case "double precision", "real":
		return quoted, "REAL", nil
	case "text", "character varying":
		return quoted, "TEXT", nil
	case "json", "jsonb", "uuid":
		return quoted + "::text", "TEXT", nil
	case "bytea":
		return quoted, "BLOB", nil
	}

	if strings.HasSuffix(dataType, "[]") {
		return "to_jsonb(" + quoted + ")::text", "TEXT", nil
	}

	return "", "", fmt.Errorf("column %s has unsupported PostgreSQL type %s", column, dataType)
}

func quotePostgres(table string) string {
	return pgx.Identifier{"public", table}.Sanitize()
}

func quoteSQLite(identifier string) string {
	return `"` + strings.ReplaceAll(identifier, `"`, `""`) + `"`
}
