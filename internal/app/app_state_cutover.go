package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"
	"uuid"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func requireStateCutover(ctx context.Context, db *pgxpool.Pool) error {
	var ready bool

	if err := pgxdb.QueryRow(ctx, db, requireStateCutoverSQL).Scan(&ready); err != nil {
		return fmt.Errorf("read Valkey cutover receipt: %w", err)
	}

	if !ready {
		return errors.New("fresh state initialization is incomplete; writer cannot start")
	}

	return nil
}

func InitializeFreshState(ctx context.Context, cfg *config.Config, targetID string) (result error) {
	if target, err := uuid.Parse(targetID); err != nil || target.String() != targetID || target == uuid.Nil() {
		return errors.New("verified PostgreSQL target UUID is required")
	}

	ctx, cancel := context.WithTimeout(ctx, 14*time.Minute)

	defer cancel()

	db, _, err := openVerifiedMetadataRepo(ctx, cfg.DatabaseURL, cfg, slog.Default())
	if err != nil {
		return errors.New("open or verify cutover database failed")
	}
	defer db.Close()

	tx, err := db.Begin(ctx)
	if err != nil {
		return errors.New("begin cutover transaction failed")
	}

	defer func() { result = closeCutoverTx(ctx, tx, result) }()

	if writeErr := writeFreshCutover(ctx, tx, targetID); writeErr != nil {
		return writeErr
	}

	if err = tx.Commit(ctx); err != nil {
		return cutoverCommitFailure(err)
	}

	return nil
}

func closeCutoverTx(ctx context.Context, tx pgx.Tx, result error) error {
	if err := pgxdb.Rollback(ctx, tx); err != nil {
		return errors.Join(result, errors.New("cutover transaction cleanup unconfirmed"))
	}

	return result
}

func cutoverCommitFailure(err error) error {
	if errors.Is(err, pgx.ErrTxCommitRollback) {
		return errors.New("cutover transaction rolled back")
	}

	if pg, ok := errors.AsType[*pgconn.PgError](err); ok && (strings.HasPrefix(pg.Code, "23") || pg.Code == "40001" || pg.Code == "40P01") {
		return errors.New("cutover transaction rejected at commit")
	}

	return errors.New("cutover commit outcome unknown; verify the receipt on the approved database before recovery")
}

func writeFreshCutover(ctx context.Context, tx pgx.Tx, targetID string) error {
	var target, status string

	if err := pgxdb.QueryRow(ctx, tx, selectValkeyCutoverSQL).Scan(&target, &status); err != nil {
		return errors.New("cannot lock cutover receipt")
	}

	if target != targetID {
		return errors.New("cutover database is not the approved target")
	}

	if status != "pending_fresh" {
		return errors.New("fresh initialization requires a newly created unclaimed database")
	}

	if err := lockCutoverTables(ctx, tx); err != nil {
		return err
	}

	tag, err := pgxdb.Exec(ctx, tx, updateValkeyCutoverSQL, "fresh", nil, "{}", targetID, nil)
	if err != nil || tag.RowsAffected() != 1 {
		return errors.New("record cutover result failed")
	}

	return nil
}

func lockCutoverTables(ctx context.Context, tx pgx.Tx) error {
	rows, err := pgxdb.Query(ctx, tx, listCutoverTablesSQL)
	if err != nil {
		return errors.New("cannot identify cutover tables")
	}

	tables, err := pgx.CollectRows(rows, pgx.RowTo[string])
	if err != nil || len(tables) == 0 {
		return errors.New("cannot verify cutover table inventory")
	}

	for _, name := range tables {
		table := pgx.Identifier{"public", name}.Sanitize()
		if _, err := tx.Exec(ctx, strings.ReplaceAll(lockCutoverTableTemplateSQL, "{{table}}", table)); err != nil { //nolint:forbidigo // DB가 알려 준 테이블을 pgx.Identifier로 감싼 실행 시점 SQL이다.
			return errors.New("cannot exclude concurrent destination writes")
		}

		var occupied bool

		if err := tx.QueryRow(ctx, strings.ReplaceAll(cutoverTableOccupiedTemplateSQL, "{{table}}", table)).Scan(&occupied); err != nil || occupied { //nolint:forbidigo // DB가 알려 준 테이블을 pgx.Identifier로 감싼 실행 시점 SQL이다.
			return errors.New("expected empty application state or absent destination writer lease")
		}
	}

	return nil
}
