package dbmigrate

import (
	"context"
	"errors"
	"fmt"

	"github.com/jackc/pgx/v5"

	"github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

type DB interface {
	BeginTx(context.Context, pgx.TxOptions) (pgx.Tx, error)
}

var errEmptyDatabase = errors.New("empty database; run cmd/db-migrate before service start")

func Apply(ctx context.Context, db DB) error {
	_, err := VerifyInstallation(ctx, db)
	if !errors.Is(err, errEmptyDatabase) {
		return err
	}

	return pgx.BeginTxFunc(ctx, db, pgx.TxOptions{IsoLevel: pgx.Serializable}, func(tx pgx.Tx) error {
		var state string
		if err := tx.QueryRow(ctx, installationCatalogSQL).Scan(&state); err != nil {
			return fmt.Errorf("inspect bootstrap catalog: %w", err)
		}
		if state != "empty" {
			return fmt.Errorf("bootstrap catalog changed: %s", state)
		}
		if _, err := tx.Exec(ctx, migrations.Baseline); err != nil {
			return fmt.Errorf("execute %s: %w", migrations.BaselineName, err)
		}
		if _, err := tx.Exec(ctx, "INSERT INTO public.schema_migrations (filename) VALUES ($1)", migrations.BaselineName); err != nil {
			return fmt.Errorf("record executed baseline: %w", err)
		}

		_, err := verifyHead(ctx, tx)
		return err
	})
}

func VerifyInstallation(ctx context.Context, db DB) (string, error) {
	var lineage string
	err := pgx.BeginTxFunc(ctx, db, pgx.TxOptions{IsoLevel: pgx.RepeatableRead, AccessMode: pgx.ReadOnly}, func(tx pgx.Tx) error {
		var state string
		if err := tx.QueryRow(ctx, installationCatalogSQL).Scan(&state); err != nil {
			return fmt.Errorf("inspect installation catalog: %w", err)
		}
		switch state {
		case "empty":
			return errEmptyDatabase
		case "ledger":
			var err error
			lineage, err = verifyHead(ctx, tx)
			return err
		default:
			return fmt.Errorf("unrecognized installation: %s", state)
		}
	})
	if err != nil {
		return "", err
	}
	return lineage, nil
}

func verifyHead(ctx context.Context, tx pgx.Tx) (string, error) {
	var lineage string
	if err := tx.QueryRow(ctx, installationLineageSQL).Scan(&lineage); err != nil {
		return "", fmt.Errorf("read migration receipts: %w", err)
	}
	if lineage != "baseline" && lineage != "legacy" {
		return "", fmt.Errorf("refusing installation: %s; inspect the released migration history before recovery", lineage)
	}
	if err := VerifyRequiredSchema(ctx, tx); err != nil {
		return "", err
	}
	missing, err := collectMissing(ctx, tx, verifyInstallationContractSQL)
	if err != nil {
		return "", err
	}
	if len(missing) != 0 {
		return "", errors.New(missingSchemaDetail(missing))
	}

	return lineage, nil
}
