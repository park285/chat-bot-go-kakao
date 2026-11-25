package app

import (
	"bytes"
	"context"
	"crypto/sha256"
	"encoding/hex"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"maps"
	"strings"
	"time"
	"uuid"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/valkeyimport"
)

func requireStateCutover(ctx context.Context, db *pgxpool.Pool) error {
	var ready bool

	if err := pgxdb.QueryRow(ctx, db, requireStateCutoverSQL).Scan(&ready); err != nil {
		return fmt.Errorf("read Valkey cutover receipt: %w", err)
	}

	if !ready {
		return errors.New("legacy Valkey state cutover is incomplete; writer cannot start")
	}

	return nil
}

func validateCutoverSelection(targetID, sourceID string, fresh bool) error {
	if target, err := uuid.Parse(targetID); err != nil || target.String() != targetID || target == uuid.Nil() {
		return errors.New("verified PostgreSQL target UUID is required")
	}

	if !fresh {
		if _, err := hex.DecodeString(sourceID); err != nil || len(sourceID) != 40 || sourceID != strings.ToLower(sourceID) {
			return errors.New("expected source run_id is required")
		}
	} else if sourceID != "" {
		return errors.New("fresh state must not specify a source")
	}

	return nil
}

func VerifyValkeySource(ctx context.Context, cfg *config.Config, targetID, sourceID string) (result error) {
	if err := validateCutoverSelection(targetID, sourceID, false); err != nil {
		return err
	}

	if err := requireImportCredentials(cfg.ValkeyConfig); err != nil {
		return err
	}

	ctx, cancel := context.WithTimeout(ctx, 2*time.Minute)

	defer cancel()

	db, _, err := openVerifiedMetadataRepo(ctx, cfg.DatabaseURL, cfg, slog.Default())
	if err != nil {
		return errors.New("open or verify cutover database failed")
	}
	defer db.Close()

	tx, err := db.BeginTx(ctx, pgx.TxOptions{AccessMode: pgx.ReadOnly})
	if err != nil {
		return errors.New("cannot verify cutover database")
	}

	defer func() { result = closeCutoverTx(ctx, tx, result) }()

	var (
		matches bool
		stored  []byte
	)

	if readErr := pgxdb.QueryRow(ctx, tx, verifyValkeySourceSQL, targetID, sourceID).Scan(&matches, &stored); readErr != nil || !matches {
		return errors.New("cutover database or disposition does not match the selected source")
	}

	src, err := runtimekit.NewValkeyClient(cfg.ValkeyConfig)
	if err != nil {
		return errors.New("connect to cutover source failed")
	}
	defer src.Close()

	proof, err := checkCutoverSource(ctx, src, tx, sourceID)
	if err != nil {
		return err
	}

	if stored != nil {
		fence, err := cutoverFence(proof.writes)
		if err != nil || !bytes.Equal(stored, fence) {
			return errors.New("source changed after the PostgreSQL receipt was issued")
		}
	}

	return nil
}

func closeCutoverTx(ctx context.Context, tx pgx.Tx, result error) error {
	if err := pgxdb.Rollback(ctx, tx); err != nil {
		return errors.Join(result, errors.New("cutover transaction cleanup unconfirmed"))
	}

	return result
}

func ImportValkeyState(ctx context.Context, cfg *config.Config, targetID, sourceID string, fresh bool) (result error) {
	if err := validateCutoverSelection(targetID, sourceID, fresh); err != nil {
		return err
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

	if writeErr := writeCutover(ctx, tx, cfg, targetID, sourceID, fresh); writeErr != nil {
		return writeErr
	}

	if err = tx.Commit(ctx); err != nil {
		return cutoverCommitFailure(err)
	}

	return nil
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

func writeCutover(ctx context.Context, tx pgx.Tx, cfg *config.Config, targetID, sourceID string, fresh bool) error {
	var target, status string

	if err := pgxdb.QueryRow(ctx, tx, selectValkeyCutoverSQL).Scan(&target, &status); err != nil {
		return errors.New("cannot lock cutover receipt")
	}

	if target != targetID {
		return errors.New("cutover database is not the approved target")
	}

	if fresh && status != "pending_fresh" {
		return errors.New("fresh initialization requires a newly created unclaimed database")
	}

	if !fresh && status == "pending_fresh" {
		return errors.New("legacy import requires a migrated legacy database")
	}

	if !fresh && status != "pending_legacy" {
		return errors.New("cutover already recorded; reconcile the original receipt instead of importing again")
	}

	if err := lockCutoverTables(ctx, tx, fresh); err != nil {
		return err
	}

	counts := make(map[string]int64)

	var (
		runID *string
		fence []byte
	)

	status = "fresh"

	if !fresh {
		sourceFence, err := copyLegacyState(ctx, tx, cfg.ValkeyConfig, sourceID, counts)
		if err != nil {
			return err
		}

		status, runID, fence = "imported", &sourceID, sourceFence
	}

	encoded, err := jsonv2.Marshal(counts)
	if err != nil {
		return errors.New("encode cutover counts failed")
	}

	tag, err := pgxdb.Exec(ctx, tx, updateValkeyCutoverSQL, status, runID, string(encoded), targetID, fence)
	if err != nil || tag.RowsAffected() != 1 {
		return errors.New("record cutover result failed")
	}

	return nil
}

func copyLegacyState(ctx context.Context, tx pgx.Tx, cfg config.ValkeyConfig, sourceID string, counts map[string]int64) ([]byte, error) {
	if err := requireImportCredentials(cfg); err != nil {
		return nil, err
	}

	src, err := runtimekit.NewValkeyClient(cfg)
	if err != nil {
		return nil, errors.New("connect to cutover source failed")
	}
	defer src.Close()

	return importStoppedSource(ctx, src, tx, sourceID, counts)
}

func cutoverFence(writes map[string]uint64) ([]byte, error) {
	raw, err := jsonv2.Marshal(writes, jsonv2.Deterministic(true))
	if err != nil {
		return nil, errors.New("cannot seal source write counters")
	}

	sum := sha256.Sum256(raw)

	return sum[:], nil
}

func importStoppedSource(ctx context.Context, src valkey.Client, tx pgx.Tx, sourceID string, counts map[string]int64) ([]byte, error) {
	var fence []byte

	err := src.Dedicated(func(w valkey.DedicatedClient) error {
		if err := w.Do(ctx, w.B().Watch().Key(writerGuardKey).Build()).Error(); err != nil {
			return errors.New("cannot watch old writer lease")
		}

		before, err := checkCutoverSource(ctx, src, tx, sourceID)
		if err != nil {
			return err
		}

		for _, domain := range []struct {
			name string
			copy func(context.Context, valkey.Client, pgx.Tx) (int64, error)
		}{
			{"catalog", session.ImportValkey},
			{"context", memoryv2.ImportValkey},
			{"draw", draw.ImportValkey},
			{"observed", observed.ImportValkey},
			{"audit", audit.ImportValkey},
			{"abuse", abuse.ImportValkey},
			{"nonce", importWebhookNonces},
		} {
			n, copyErr := domain.copy(ctx, src, tx)
			if copyErr != nil {
				return fmt.Errorf("%s state import refused: %s; no source data was cleared", domain.name, valkeyimport.Diagnostic(copyErr))
			}

			counts[domain.name] = n
		}

		after, err := checkCutoverSource(ctx, src, tx, sourceID)
		if err != nil {
			return err
		}

		if !before.unchanged(after) {
			return errors.New("source changed during import; writer must remain blocked")
		}

		replies := w.DoMulti(ctx, w.B().Multi().Build(), w.B().Info().Section("memory", "stats", "commandstats", "server").Build(), w.B().Exec().Build())
		if len(replies) != 3 || replies[0].Error() != nil || replies[1].Error() != nil {
			return errors.New("cannot verify writer fence")
		}

		records, err := replies[2].AsStrSlice()
		if err != nil || len(records) != 1 || !strings.Contains(records[0], "\r\nrun_id:"+sourceID+"\r\n") {
			return errors.New("old writer lease changed during import")
		}

		final, err := sourceWriteCounters(records[0])
		if err != nil || !maps.Equal(final, before.writes) {
			return errors.New("source write fence changed before commit")
		}

		fence, err = cutoverFence(final)

		return err
	})

	return fence, err
}

func importWebhookNonces(ctx context.Context, src valkey.Client, tx pgx.Tx) (int64, error) {
	var occupied bool

	if err := pgxdb.QueryRow(ctx, tx, irisNonceExistsSQL).Scan(&occupied); err != nil || occupied {
		return 0, fmt.Errorf("check nonce destination: %w", valkeyimport.Refused(valkeyimport.DestinationVerify, err))
	}

	var count int64

	sourceNow, clockErr := valkeyimport.SourceTime(ctx, src)
	if clockErr != nil {
		return 0, fmt.Errorf("check nonce clock: %w", valkeyimport.Refused(valkeyimport.SourceExpiry, clockErr))
	}

	err := valkeyimport.Scan(ctx, src, "POST\n*", func(key string) error {
		copied, copyErr := copyWebhookNonce(ctx, src, tx, key, sourceNow)
		if copied {
			count++
		}

		return copyErr
	})
	if err != nil {
		return 0, fmt.Errorf("copy nonce markers: %w", err)
	}

	return count, nil
}

func copyWebhookNonce(ctx context.Context, src valkey.Client, tx pgx.Tx, key string, sourceNow time.Time) (bool, error) {
	expires, err := src.Do(ctx, src.B().Pexpiretime().Key(key).Build()).AsInt64()
	if err != nil || expires < 0 && expires != -2 {
		return false, fmt.Errorf("read nonce expiry: %w", valkeyimport.Refused(valkeyimport.SourceExpiry, err))
	}

	if expires == -2 {
		return false, nil
	}

	value, err := src.Do(ctx, src.B().Get().Key(key).Build()).ToString()
	if valkey.IsValkeyNil(err) && valkeyimport.Expired(ctx, src, expires) {
		return false, nil
	}

	if !validReplayDeadline(key, sourceNow, time.UnixMilli(expires)) {
		return false, fmt.Errorf("check nonce deadline: %w", valkeyimport.Refused(valkeyimport.SourceExpiry, nil))
	}

	if err != nil || value != "1" {
		return false, fmt.Errorf("read nonce marker: %w", valkeyimport.Refused(valkeyimport.SourceValue, err))
	}

	var equal bool

	if err := pgxdb.QueryRow(ctx, tx, importIrisNonceSQL, replayDigest(key), time.UnixMilli(expires)).Scan(&equal); err != nil || !equal {
		return false, fmt.Errorf("store nonce marker: %w", valkeyimport.Refused(valkeyimport.DestinationWrite, err))
	}

	return true, nil
}

func validReplayDeadline(key string, sourceNow, deadline time.Time) bool {
	const skew = 2 * time.Second

	signedAt, ok := legacyReplayTimestamp(key)
	delta := deadline.Sub(signedAt)

	return ok && !deadline.After(sourceNow.Add(10*time.Minute+skew)) && delta >= 5*time.Minute-skew && delta <= 15*time.Minute+skew
}
