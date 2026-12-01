package statedbtest

import (
	"context"
	"log/slog"
	"path/filepath"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func Path(tb testing.TB) string {
	tb.Helper()

	return filepath.Join(tb.TempDir(), "state", "chatbot.db")
}

func Open(tb testing.TB) *statedb.DB {
	tb.Helper()

	db, err := statedb.Open(tb.Context(), Path(tb), slog.New(slog.DiscardHandler))
	if err != nil {
		tb.Fatalf("open state database: %v", err)
	}

	tb.Cleanup(func() {
		if closeErr := db.Close(context.WithoutCancel(tb.Context())); closeErr != nil {
			tb.Errorf("close state database: %v", closeErr)
		}
	})

	return db
}

func Exec(tb testing.TB, db *statedb.DB, statement string, args ...any) int64 {
	tb.Helper()

	result, err := db.Writer().ExecContext(tb.Context(), statement, args...)
	if err != nil {
		tb.Fatalf("exec %q: %v", statement, err)
	}

	affected, err := result.RowsAffected()
	if err != nil {
		tb.Fatalf("rows affected %q: %v", statement, err)
	}

	return affected
}

func QueryPlan(tb testing.TB, db *statedb.DB, query string, args ...any) []string {
	tb.Helper()

	rows, err := db.Reader().QueryContext(tb.Context(), "EXPLAIN QUERY PLAN "+query, args...)
	if err != nil {
		tb.Fatalf("explain query plan: %v", err)
	}
	defer rows.Close()

	var plan []string

	for rows.Next() {
		var (
			id, parent, unused int
			detail             string
		)

		if err := rows.Scan(&id, &parent, &unused, &detail); err != nil {
			tb.Fatalf("scan query plan: %v", err)
		}

		plan = append(plan, detail)
	}

	if err := rows.Err(); err != nil {
		tb.Fatalf("read query plan: %v", err)
	}

	return plan
}
