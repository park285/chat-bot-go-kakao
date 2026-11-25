package dbmigrate

import (
	"context"
	"errors"
	"fmt"
	"io/fs"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

const AdvisoryLockKey int64 = 0x4342474b44424d01

type DB interface {
	BeginTx(context.Context, pgx.TxOptions) (pgx.Tx, error)
}

type installation struct {
	lineage string
	next    int
}

func Apply(ctx context.Context, db DB, runtimeRole string) error {
	r, err := loadRelease(migrations.FS, queryFS)
	if err != nil {
		return err
	}

	r.runtimeRole = runtimeRole

	return r.apply(ctx, db)
}

func (r release) apply(ctx context.Context, db DB) (err error) {
	s, err := r.readInstallation(ctx, db, nil)
	if err != nil || s.next == len(r.names) {
		return err
	}

	tx, err := db.BeginTx(ctx, pgx.TxOptions{IsoLevel: pgx.ReadCommitted})
	if err != nil {
		return fmt.Errorf("begin migration transaction: %w", err)
	}

	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	if applyErr := r.applyLocked(ctx, tx); applyErr != nil {
		return applyErr
	}

	if err = tx.Commit(ctx); err != nil {
		return fmt.Errorf("commit migration transaction: %w", err)
	}

	return nil
}

func (r release) applyLocked(ctx context.Context, tx pgx.Tx) error {
	var locked bool

	if err := pgxdb.QueryRow(ctx, tx, tryMigrationLockSQL, AdvisoryLockKey).Scan(&locked); err != nil {
		return fmt.Errorf("lock migration transaction: %w", err)
	}

	if !locked {
		return errors.New("another migrator holds the migration advisory lock")
	}

	current, err := r.inspect(ctx, tx)
	if err != nil {
		return err
	}

	if applyErr := r.applySuffix(ctx, tx, current.next); applyErr != nil {
		return applyErr
	}

	head, err := r.inspect(ctx, tx)
	if err != nil {
		return err
	}

	return r.requireHead(head)
}

func (r release) execute(ctx context.Context, tx pgx.Tx, name string) error {
	raw, err := fs.ReadFile(r.files, name)
	if err != nil {
		return fmt.Errorf("read migration %s: %w", name, err)
	}

	block, err := stepBlock(raw)
	if err != nil {
		return fmt.Errorf("prepare migration %s: %w", name, err)
	}

	if _, err := tx.Exec(ctx, block); err != nil { //nolint:forbidigo // 릴리스에 담긴 migration 파일 본문을 실행한다.
		return fmt.Errorf("execute %s: %w", name, err)
	}

	return nil
}

func VerifyInstallation(ctx context.Context, db DB, runtimeRole string) (string, error) {
	r, err := loadRelease(migrations.FS, queryFS)
	if err != nil {
		return "", err
	}

	r.runtimeRole = runtimeRole

	return r.verify(ctx, db)
}

func VerifyInstalledReceipt(ctx context.Context, db DB, runtimeRole string) (lineage, receipt string, err error) {
	r, err := loadRelease(migrations.FS, queryFS)
	if err != nil {
		return "", "", err
	}

	r.runtimeRole = runtimeRole

	s, err := r.readInstallation(ctx, db, &receipt)
	if err != nil {
		return "", "", err
	}

	return s.lineage, receipt, nil
}

func (r release) verify(ctx context.Context, db DB) (string, error) {
	s, err := r.readInstallation(ctx, db, nil)
	if err != nil {
		return "", err
	}

	if err := r.requireHead(s); err != nil {
		return "", err
	}

	return s.lineage, nil
}

func (r release) requireHead(s installation) error {
	if s.next == 0 {
		return errors.New("empty database; run cmd/db-migrate before service start")
	}

	if s.next < len(r.names) {
		return fmt.Errorf("pending migration %s", r.names[s.next])
	}

	return nil
}

func (r release) readInstallation(ctx context.Context, db DB, receipt *string) (_ installation, err error) {
	tx, err := db.BeginTx(ctx, pgx.TxOptions{IsoLevel: pgx.RepeatableRead, AccessMode: pgx.ReadOnly})
	if err != nil {
		return installation{}, fmt.Errorf("begin installation read: %w", err)
	}

	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	s, err := r.inspect(ctx, tx)
	if err != nil {
		return installation{}, err
	}

	if receipt != nil {
		if headErr := r.requireHead(s); headErr != nil {
			return installation{}, headErr
		}

		if err = pgxdb.QueryRow(ctx, tx, installedReceiptSQL).Scan(receipt); err != nil {
			return installation{}, fmt.Errorf("read installed migration receipt: %w", err)
		}
	}

	if err = tx.Commit(ctx); err != nil {
		return installation{}, fmt.Errorf("commit installation read: %w", err)
	}

	return s, nil
}

func (r release) inspect(ctx context.Context, tx pgx.Tx) (installation, error) {
	if r.runtimeRole == "" {
		return installation{}, errors.New("migration verification requires the runtime database role")
	}

	if _, err := pgxdb.Exec(ctx, tx, setRuntimeRoleSQL, r.runtimeRole); err != nil {
		return installation{}, fmt.Errorf("bind runtime privilege checks: %w", err)
	}

	if _, err := pgxdb.Exec(ctx, tx, setMigrationSearchPathSQL); err != nil {
		return installation{}, fmt.Errorf("select application schema: %w", err)
	}

	var catalog string

	if err := pgxdb.QueryRow(ctx, tx, installationCatalogSQL).Scan(&catalog); err != nil {
		return installation{}, fmt.Errorf("inspect installation catalog: %w", err)
	}

	switch catalog {
	case "empty":
		return installation{}, nil
	case "ledger":
	default:
		return installation{}, fmt.Errorf("unrecognized installation: %s", catalog)
	}

	state, err := r.appliedPrefix(ctx, tx)
	if err != nil {
		return installation{}, err
	}

	if verifyErr := r.verifyRequired(ctx, tx, state.next); verifyErr != nil {
		return installation{}, verifyErr
	}

	missing, err := collectMissing(ctx, tx, baselineInstallationContractSQL)
	if err != nil {
		return installation{}, err
	}

	if len(missing) != 0 {
		return installation{}, errors.New(missingSchemaDetail(missing))
	}

	return state, nil
}

func (r release) appliedPrefix(ctx context.Context, tx pgx.Tx) (installation, error) {
	rows, err := pgxdb.Query(ctx, tx, installationLineageSQL)
	if err != nil {
		return installation{}, fmt.Errorf("read migration receipts: %w", err)
	}
	defer rows.Close()

	var state installation

	for rows.Next() {
		var value string

		if err := rows.Scan(&value); err != nil {
			return installation{}, fmt.Errorf("scan migration receipt: %w", err)
		}

		if state.next == 0 {
			if value != "baseline" && value != "legacy" {
				return installation{}, fmt.Errorf("refusing installation: %s; inspect the released migration history before recovery", value)
			}

			state.lineage = value
		} else if state.next == len(r.names) || value != r.names[state.next] {
			return installation{}, fmt.Errorf("unknown, mixed or gapped migration ledger at %q", value)
		}

		state.next++
	}

	if err := rows.Err(); err != nil {
		return installation{}, fmt.Errorf("read migration ledger: %w", err)
	}

	if state.next == 0 {
		return installation{}, errors.New("missing migration lineage")
	}

	return state, nil
}
