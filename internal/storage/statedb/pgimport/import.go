package pgimport

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

const HandoffLeaseOwner = "sqlite-handoff"

var (
	ErrReceiptNotSettled = errors.New("pgimport: PostgreSQL state receipt is not fresh or imported")
	ErrTargetMismatch    = errors.New("pgimport: PostgreSQL state receipt target differs from the requested target")
	ErrWriterLeaseHeld   = errors.New("pgimport: a live runtime holds the PostgreSQL writer lease")
	ErrStateNotEmpty     = errors.New("pgimport: SQLite state database is not empty")
	ErrOutcomeUnknown    = errors.New("pgimport: SQLite commit outcome is unknown; the PostgreSQL handoff fence stays held")

	errRehearsalRollback = errors.New("pgimport: rehearsal discards the copied state")
)

type Result struct {
	SourceTargetID        string
	Rows                  map[string]int64
	MillisecondCollisions map[string]int64
}

func Import(ctx context.Context, pool *pgxpool.Pool, db *statedb.DB, targetID string) (Result, error) {
	if err := requireEmptyOrigin(ctx, db); err != nil {
		return Result{}, err
	}

	if err := requireSettledReceipt(ctx, pool, targetID); err != nil {
		return Result{}, err
	}

	refenced, err := fenceWriterLease(ctx, pool)
	if err != nil {
		return Result{}, err
	}

	result, err := copyState(ctx, pool, db, targetID, true)
	if err == nil {
		return result, nil
	}

	if settleErr := settleFailedCopy(ctx, pool, db, targetID, refenced, err); settleErr != nil {
		return Result{}, settleErr
	}

	return result, nil
}

func Rehearse(ctx context.Context, pool *pgxpool.Pool, db *statedb.DB, targetID string) (Result, error) {
	if err := requireEmptyOrigin(ctx, db); err != nil {
		return Result{}, err
	}

	if err := requireSettledReceipt(ctx, pool, targetID); err != nil {
		return Result{}, err
	}

	result, err := copyState(ctx, pool, db, targetID, false)
	if !errors.Is(err, errRehearsalRollback) {
		return Result{}, errors.Join(err, errors.New("pgimport: rehearsal did not roll back"))
	}

	return result, nil
}

func settleFailedCopy(ctx context.Context, pool *pgxpool.Pool, db *statedb.DB, targetID string, refenced bool, copyErr error) error {
	origin, readErr := statedb.ReadOrigin(context.WithoutCancel(ctx), db)

	switch {
	case readErr == nil && origin.SourceTargetID.String == targetID:
		return nil
	case readErr != nil && !errors.Is(readErr, statedb.ErrOriginMissing):
		return errors.Join(ErrOutcomeUnknown, copyErr, readErr)
	case refenced:
		return copyErr
	default:
		return errors.Join(copyErr, releaseWriterLease(ctx, pool))
	}
}

func requireEmptyOrigin(ctx context.Context, db *statedb.DB) error {
	_, err := statedb.ReadOrigin(ctx, db)

	switch {
	case errors.Is(err, statedb.ErrOriginMissing):
		return nil
	case err != nil:
		return fmt.Errorf("pgimport: %w", err)
	default:
		return ErrStateNotEmpty
	}
}

func requireSettledReceipt(ctx context.Context, pool *pgxpool.Pool, targetID string) error {
	var (
		receiptTarget string
		settled       bool
	)

	err := pgxdb.QueryRow(ctx, pool, readStateReceiptSQL).Scan(&receiptTarget, &settled)

	switch {
	case errors.Is(err, pgx.ErrNoRows):
		return ErrReceiptNotSettled
	case err != nil:
		return fmt.Errorf("pgimport: read PostgreSQL state receipt: %w", err)
	case !settled:
		return ErrReceiptNotSettled
	case receiptTarget != targetID:
		return ErrTargetMismatch
	default:
		return nil
	}
}

func fenceWriterLease(ctx context.Context, pool *pgxpool.Pool) (bool, error) {
	var refenced bool

	err := pgxdb.QueryRow(ctx, pool, fenceWriterLeaseSQL, HandoffLeaseOwner).Scan(&refenced)
	if errors.Is(err, pgx.ErrNoRows) {
		return false, ErrWriterLeaseHeld
	}

	if err != nil {
		return false, fmt.Errorf("pgimport: fence PostgreSQL writer lease: %w", err)
	}

	return refenced, nil
}

func releaseWriterLease(ctx context.Context, pool *pgxpool.Pool) error {
	if _, err := pgxdb.Exec(context.WithoutCancel(ctx), pool, releaseWriterLeaseSQL, HandoffLeaseOwner); err != nil {
		return fmt.Errorf("pgimport: release PostgreSQL handoff fence: %w", err)
	}

	return nil
}

func copyState(ctx context.Context, pool *pgxpool.Pool, db *statedb.DB, targetID string, commit bool) (result Result, err error) {
	source, err := pool.BeginTx(ctx, pgx.TxOptions{IsoLevel: pgx.RepeatableRead, AccessMode: pgx.ReadOnly})
	if err != nil {
		return Result{}, fmt.Errorf("pgimport: begin PostgreSQL snapshot: %w", err)
	}
	defer pgxdb.RollbackDeferred(ctx, source, &err)

	sourceSchema, err := readPostgresSchema(ctx, source)
	if err != nil {
		return Result{}, fmt.Errorf("pgimport: %w", err)
	}

	result = Result{SourceTargetID: targetID, Rows: make(map[string]int64), MillisecondCollisions: make(map[string]int64)}

	err = statedb.Write(ctx, db, func(tx *statedb.Tx) error {
		if importErr := importTables(ctx, source, tx, sourceSchema, &result); importErr != nil || commit {
			return importErr
		}

		return errRehearsalRollback
	})
	if err != nil {
		return result, fmt.Errorf("pgimport: %w", err)
	}

	return result, nil
}

func importTables(ctx context.Context, source pgx.Tx, tx *statedb.Tx, sourceSchema map[string]map[string]string, result *Result) error {
	destination, err := readSQLiteSchema(ctx, tx)
	if err != nil {
		return err
	}

	if setErr := checkTableSets(sourceSchema, destination); setErr != nil {
		return setErr
	}

	triggers, err := suspendTriggers(ctx, tx)
	if err != nil {
		return err
	}

	for _, table := range tableOrder {
		if copyErr := copyTable(ctx, source, tx, table, sourceSchema[table], destination[table], result); copyErr != nil {
			return copyErr
		}
	}

	if restoreErr := restoreTriggers(ctx, tx, triggers); restoreErr != nil {
		return restoreErr
	}

	counts, err := jsonv2.Marshal(result.Rows, jsonv2.Deterministic(true))
	if err != nil {
		return fmt.Errorf("encode imported row counts: %w", err)
	}

	if err := statedb.RecordImportedOrigin(ctx, tx, result.SourceTargetID, string(counts)); err != nil {
		return fmt.Errorf("record import origin: %w", err)
	}

	return nil
}

func copyTable(
	ctx context.Context, source pgx.Tx, tx *statedb.Tx, table string,
	sourceColumns map[string]string, destination sqliteTable, result *Result,
) error {
	plan, err := planTable(table, sourceColumns, destination.columns)
	if err != nil {
		return err
	}

	if existing, countErr := countRows(ctx, tx, table); countErr != nil || existing != 0 {
		return errors.Join(countErr, fmt.Errorf("%w: %s has %d rows", ErrStateNotEmpty, table, existing))
	}

	copied, err := copyRows(ctx, source, tx, table, plan)
	if err != nil {
		return err
	}

	if stored, countErr := countRows(ctx, tx, table); countErr != nil || stored != copied {
		return errors.Join(countErr, fmt.Errorf("%s: copied %d rows but stored %d", table, copied, stored))
	}

	result.Rows[table] = copied

	for _, column := range plan.timestamps {
		collisions, err := countCollisions(ctx, source, table, column)
		if err != nil {
			return err
		}

		if collisions != 0 {
			result.MillisecondCollisions[table+"."+column] = collisions
		}
	}

	if destination.autoincrement {
		return raiseSequence(ctx, source, tx, table, destination.columns)
	}

	return nil
}

func copyRows(ctx context.Context, source pgx.Tx, tx *statedb.Tx, table string, plan tablePlan) (copied int64, err error) {
	insert, err := tx.PrepareContext(ctx, plan.insertSQL)
	if err != nil {
		return 0, fmt.Errorf("prepare %s insert: %w", table, err)
	}

	defer func() { err = errors.Join(err, insert.Close()) }()

	rows, err := source.Query(ctx, plan.selectSQL) //nolint:forbidigo // planTable이 두 카탈로그에서 확인한 표·열 이름만 인용해 만든 SELECT다.
	if err != nil {
		return 0, fmt.Errorf("select %s: %w", table, err)
	}
	defer rows.Close()

	for rows.Next() {
		values, err := rows.Values()
		if err != nil {
			return copied, fmt.Errorf("decode %s row %d: %w", table, copied+1, err)
		}

		if _, err := insert.ExecContext(ctx, values...); err != nil {
			return copied, fmt.Errorf("insert %s row %d: %w", table, copied+1, err)
		}

		copied++
	}

	if err := rows.Err(); err != nil {
		return copied, fmt.Errorf("read %s: %w", table, err)
	}

	return copied, nil
}

func countRows(ctx context.Context, tx *statedb.Tx, table string) (int64, error) {
	var count int64

	if err := tx.QueryRowContext(ctx, "SELECT count(*) FROM "+quoteSQLite(table)).Scan(&count); err != nil {
		return 0, fmt.Errorf("count %s: %w", table, err)
	}

	return count, nil
}

func countCollisions(ctx context.Context, source pgx.Tx, table, column string) (int64, error) {
	statement := strings.NewReplacer("{{TABLE}}", quotePostgres(table), "{{COLUMN}}", pgx.Identifier{column}.Sanitize()).
		Replace(countMillisecondCollisionsSQL)

	var collisions int64

	if err := source.QueryRow(ctx, statement).Scan(&collisions); err != nil { //nolint:forbidigo // 두 카탈로그에서 확인한 표·열 이름만 인용해 채운 고정 SQL이다.
		return 0, fmt.Errorf("count %s.%s millisecond collisions: %w", table, column, err)
	}

	return collisions, nil
}

func raiseSequence(ctx context.Context, source pgx.Tx, tx *statedb.Tx, table string, columns []sqliteColumn) error {
	var key []string

	for _, column := range columns {
		if column.primaryKey {
			key = append(key, column.name)
		}
	}

	if len(key) != 1 {
		return fmt.Errorf("%s: AUTOINCREMENT table needs one key column, found %v", table, key)
	}

	var (
		owned, readable bool
		lastValue       int64
	)

	if err := pgxdb.QueryRow(ctx, source, sequenceLastValueSQL, table, key[0]).Scan(&owned, &readable, &lastValue); err != nil {
		return fmt.Errorf("read %s sequence: %w", table, err)
	}

	switch {
	case !owned:
		return fmt.Errorf("%s.%s has no owned PostgreSQL sequence", table, key[0])
	case !readable:
		return fmt.Errorf("%s.%s sequence is not readable by this PostgreSQL role", table, key[0])
	}

	return storeSequence(ctx, tx, table, lastValue)
}

func storeSequence(ctx context.Context, tx *statedb.Tx, table string, lastValue int64) error {
	raised, err := tx.ExecContext(ctx, raiseSequenceSQL, table, lastValue)
	if err != nil {
		return fmt.Errorf("raise %s sequence: %w", table, err)
	}

	changed, err := raised.RowsAffected()
	if err != nil {
		return fmt.Errorf("raise %s sequence: %w", table, err)
	}

	if changed != 0 {
		return nil
	}

	if _, err := tx.ExecContext(ctx, insertSequenceSQL, table, lastValue); err != nil {
		return fmt.Errorf("insert %s sequence: %w", table, err)
	}

	return nil
}
