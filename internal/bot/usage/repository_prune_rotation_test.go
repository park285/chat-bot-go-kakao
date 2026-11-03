package usage

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
)

type recordingPruneExecutor struct {
	queries []string
}

type pruneCountRow struct{}

func (pruneCountRow) Scan(dest ...any) error {
	if len(dest) != 1 {
		return errors.New("prune count requires one destination")
	}

	count, ok := dest[0].(*int64)
	if !ok || count == nil {
		return errors.New("prune count requires a non-nil int64 destination")
	}

	*count = 0

	return nil
}

func (e *recordingPruneExecutor) Exec(_ context.Context, sql string, _ ...any) (pgconn.CommandTag, error) {
	e.queries = append(e.queries, sql)
	return pgconn.NewCommandTag("DELETE 0"), nil
}

// Begin은 만료 draw 정리 transaction을 흉내 낸다. 잠근 draw가 없으므로 잠금 조회 하나만 기록된다.
func (e *recordingPruneExecutor) Begin(context.Context) (pgx.Tx, error) {
	return &recordingPruneTx{executor: e}, nil
}

type recordingPruneTx struct {
	pgx.Tx

	executor *recordingPruneExecutor
}

func (tx *recordingPruneTx) Query(_ context.Context, sql string, _ ...any) (pgx.Rows, error) {
	tx.executor.queries = append(tx.executor.queries, sql)

	return emptyPruneRows{}, nil
}

func (*recordingPruneTx) Commit(context.Context) error { return nil }

func (*recordingPruneTx) Rollback(context.Context) error { return nil }

type emptyPruneRows struct{ pgx.Rows }

func (emptyPruneRows) Close()                                       {}
func (emptyPruneRows) Err() error                                   { return nil }
func (emptyPruneRows) Next() bool                                   { return false }
func (emptyPruneRows) CommandTag() pgconn.CommandTag                { return pgconn.NewCommandTag("SELECT 0") }
func (emptyPruneRows) FieldDescriptions() []pgconn.FieldDescription { return nil }

func (e *recordingPruneExecutor) QueryRow(_ context.Context, sql string, _ ...any) pgx.Row {
	e.queries = append(e.queries, sql)
	return pruneCountRow{}
}

func TestPruneTargetsCoverEveryRetentionTable(t *testing.T) {
	targets := pruneTargets(time.Now())
	queries := make(map[string]struct{}, len(targets))

	for _, target := range targets {
		if target.expireDraws {
			continue
		}

		if target.name == "" || target.query == "" || target.boundary == nil {
			t.Fatalf("incomplete prune target: %+v", target)
		}

		if _, duplicate := queries[target.query]; duplicate {
			t.Fatalf("prune target query %q is listed twice", target.name)
		}

		queries[target.query] = struct{}{}
	}

	for _, required := range []string{pruneRepliesBeforeSQL, pruneSessionTurnApplicationsBeforeSQL, pruneSessionDeletionsBeforeSQL, pruneBeforeSQL, pruneImageQuotaBeforeSQL} {
		if _, ok := queries[required]; !ok {
			t.Fatal("a retention query dropped out of the prune rotation")
		}
	}
}

func TestPruneBeforeRotatesTheExecutedOrder(t *testing.T) {
	executor := &recordingPruneExecutor{}
	repo := &Repository{db: executor, now: time.Now}
	targets := pruneTargets(time.Now())
	firstOfPass := make([]string, 0, len(targets))

	for range targets {
		executor.queries = nil

		if _, err := repo.PruneBefore(t.Context(), time.Now().AddDate(0, 0, -30), MaxPruneBatch); err != nil {
			t.Fatalf("PruneBefore() error = %v", err)
		}

		if len(executor.queries) != len(targets) {
			t.Fatalf("pass executed %d statements, want %d", len(executor.queries), len(targets))
		}

		firstOfPass = append(firstOfPass, executor.queries[0])
	}

	distinct := make(map[string]struct{}, len(firstOfPass))
	for _, query := range firstOfPass {
		distinct[query] = struct{}{}
	}

	if len(distinct) != len(targets) {
		t.Fatalf("only %d of %d targets ever ran first across %d passes; the last one starves under a shared pass budget", len(distinct), len(targets), len(targets))
	}
}
