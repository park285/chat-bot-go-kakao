package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"reflect"
	"slices"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

const (
	maxDeadResolutionIDs           = 8
	maxDeadResolutionOperatorRunes = 128
	deadResolutionOperatorSpace    = " \t\n\r\f\v"
	deadResolutionDisposition      = "closed_without_replay"
	deadResolutionStaged           = "staged"
	deadResolutionBlocked          = "blocked"
)

type DeadResolutionResult struct {
	TargetRows        int
	NewlyResolvedRows int
	NewlyBlockedRows  int
}

type resolutionBatch struct {
	ids      string
	count    int
	operator string
}

type resolutionTable struct {
	columns []string
	rows    [][]any
}

type resolutionSnapshot struct {
	inbox    resolutionTable
	metadata resolutionTable
	outbox   resolutionTable
}

func ResolveDead(ctx context.Context, db *statedb.DB, ids []int64, operator string) (DeadResolutionResult, error) {
	operator = strings.Trim(operator, deadResolutionOperatorSpace)

	if err := validateDeadResolution(ids, operator); err != nil {
		return DeadResolutionResult{}, err
	}

	encodedIDs, err := statedb.JSONList(ids)
	if err != nil {
		return DeadResolutionResult{}, fmt.Errorf("encode dead resolution IDs: %w", err)
	}

	batch := resolutionBatch{ids: encodedIDs, count: len(ids), operator: operator}

	var result DeadResolutionResult

	err = statedb.Write(ctx, db, func(tx *statedb.Tx) error {
		resolved, resolveErr := resolveDead(ctx, tx, batch)

		result = resolved

		return resolveErr
	})
	if err != nil {
		return DeadResolutionResult{}, fmt.Errorf("resolve webhook inbox dead rows: %w", err)
	}

	return result, nil
}

func validateDeadResolution(ids []int64, operator string) error {
	if len(ids) == 0 || len(ids) > maxDeadResolutionIDs || slices.ContainsFunc(ids, func(id int64) bool { return id <= 0 }) {
		return fmt.Errorf("dead resolution requires 1..%d positive IDs", maxDeadResolutionIDs)
	}

	unique := slices.Clone(ids)
	slices.Sort(unique)

	if len(slices.Compact(unique)) != len(ids) {
		return errors.New("dead resolution IDs must be unique")
	}

	if runes := utf8.RuneCountInString(operator); runes < 1 || runes > maxDeadResolutionOperatorRunes {
		return fmt.Errorf("dead resolution operator must contain 1..%d trimmed characters", maxDeadResolutionOperatorRunes)
	}

	return nil
}

func resolveDead(ctx context.Context, tx *statedb.Tx, batch resolutionBatch) (DeadResolutionResult, error) {
	if err := checkDeadResolution(ctx, tx, batch); err != nil {
		return DeadResolutionResult{}, err
	}

	before, err := readResolutionSnapshot(ctx, tx, batch.ids)
	if err != nil {
		return DeadResolutionResult{}, err
	}

	expected, result, err := before.resolved(tx.NowMS(), batch.operator)
	if err != nil {
		return DeadResolutionResult{}, err
	}

	result.TargetRows = batch.count

	if updateErr := execResolutionUpdate(ctx, tx, "outbox", result.NewlyBlockedRows, blockDeadResolutionOutboxSQL, batch.ids, tx.NowMS()); updateErr != nil {
		return DeadResolutionResult{}, updateErr
	}

	if updateErr := execResolutionUpdate(ctx, tx, "inbox", result.NewlyResolvedRows, resolveDeadMetadataSQL, batch.ids, tx.NowMS(), batch.operator); updateErr != nil {
		return DeadResolutionResult{}, updateErr
	}

	after, err := readResolutionSnapshot(ctx, tx, batch.ids)
	if err != nil {
		return DeadResolutionResult{}, err
	}

	if !reflect.DeepEqual(after, expected) {
		return DeadResolutionResult{}, errors.New("dead resolution postconditions failed")
	}

	return result, nil
}

func checkDeadResolution(ctx context.Context, tx *statedb.Tx, batch resolutionBatch) error {
	var (
		inboxRows, metadataRows int
		unsafe                  bool
	)

	if err := tx.QueryRowContext(ctx, checkDeadResolutionSQL, batch.ids, batch.operator).Scan(&inboxRows, &metadataRows, &unsafe); err != nil {
		return fmt.Errorf("check dead resolution rows: %w", err)
	}

	switch {
	case inboxRows != batch.count:
		return errors.New("dead resolution requires every inbox row to exist")
	case metadataRows != batch.count:
		return errors.New("dead resolution requires every inbox metadata row to exist")
	case unsafe:
		return errors.New("dead resolution preconditions failed: require dead inbox, text-only staged/blocked outbox and matching or absent resolution")
	default:
		return nil
	}
}

func execResolutionUpdate(ctx context.Context, tx *statedb.Tx, table string, want int, query string, args ...any) error {
	result, err := tx.ExecContext(ctx, query, args...)
	if err != nil {
		return fmt.Errorf("update dead resolution %s rows: %w", table, err)
	}

	changed, err := result.RowsAffected()
	if err != nil {
		return fmt.Errorf("count dead resolution %s rows: %w", table, err)
	}

	if changed != int64(want) {
		return fmt.Errorf("dead resolution %s update count mismatch", table)
	}

	return nil
}

func readResolutionSnapshot(ctx context.Context, tx *statedb.Tx, ids string) (resolutionSnapshot, error) {
	inbox, err := readResolutionTable(ctx, tx, readDeadResolutionInboxSQL, ids)
	if err != nil {
		return resolutionSnapshot{}, err
	}

	metadata, err := readResolutionTable(ctx, tx, readDeadResolutionMetadataSQL, ids)
	if err != nil {
		return resolutionSnapshot{}, err
	}

	outbox, err := readResolutionTable(ctx, tx, readDeadResolutionOutboxSQL, ids)
	if err != nil {
		return resolutionSnapshot{}, err
	}

	return resolutionSnapshot{inbox: inbox, metadata: metadata, outbox: outbox}, nil
}

func readResolutionTable(ctx context.Context, tx *statedb.Tx, query, ids string) (resolutionTable, error) {
	rows, err := tx.QueryContext(ctx, query, ids)
	if err != nil {
		return resolutionTable{}, fmt.Errorf("read dead resolution rows: %w", err)
	}
	defer rows.Close()

	columns, err := rows.Columns()
	if err != nil {
		return resolutionTable{}, fmt.Errorf("read dead resolution columns: %w", err)
	}

	table := resolutionTable{columns: columns}

	for rows.Next() {
		values := make([]any, len(columns))
		targets := make([]any, len(columns))

		for i := range values {
			targets[i] = &values[i]
		}

		if err := rows.Scan(targets...); err != nil {
			return resolutionTable{}, fmt.Errorf("scan dead resolution row: %w", err)
		}

		table.rows = append(table.rows, values)
	}

	if err := rows.Err(); err != nil {
		return resolutionTable{}, fmt.Errorf("iterate dead resolution rows: %w", err)
	}

	return table, nil
}

func (s resolutionSnapshot) resolved(nowMS int64, operator string) (resolutionSnapshot, DeadResolutionResult, error) {
	metadata, err := s.metadata.columnIndexes("resolved_at", "resolved_by", "resolution_disposition")
	if err != nil {
		return resolutionSnapshot{}, DeadResolutionResult{}, err
	}

	outbox, err := s.outbox.columnIndexes("state", "terminal_at")
	if err != nil {
		return resolutionSnapshot{}, DeadResolutionResult{}, err
	}

	expected := resolutionSnapshot{inbox: s.inbox, metadata: s.metadata.clone(), outbox: s.outbox.clone()}

	var result DeadResolutionResult

	for _, row := range expected.metadata.rows {
		if row[metadata[0]] == nil {
			row[metadata[0]], row[metadata[1]], row[metadata[2]] = nowMS, operator, deadResolutionDisposition
			result.NewlyResolvedRows++
		}
	}

	for _, row := range expected.outbox.rows {
		if row[outbox[0]] == deadResolutionStaged {
			row[outbox[0]] = deadResolutionBlocked

			if row[outbox[1]] == nil {
				row[outbox[1]] = nowMS
			}

			result.NewlyBlockedRows++
		}
	}

	return expected, result, nil
}

func (t resolutionTable) columnIndexes(names ...string) ([]int, error) {
	indexes := make([]int, len(names))

	for i, name := range names {
		indexes[i] = slices.Index(t.columns, name)
		if indexes[i] < 0 {
			return nil, fmt.Errorf("dead resolution column %q missing", name)
		}
	}

	return indexes, nil
}

func (t resolutionTable) clone() resolutionTable {
	rows := make([][]any, len(t.rows))
	for i, row := range t.rows {
		rows[i] = slices.Clone(row)
	}

	return resolutionTable{columns: t.columns, rows: rows}
}
