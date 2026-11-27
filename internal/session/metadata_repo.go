package session

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var ErrMetadataNotFound = errors.New("session metadata not found")

type StateMetadataRepo struct {
	db *statedb.DB
}

func NewStateMetadataRepo(db *statedb.DB) *StateMetadataRepo {
	return &StateMetadataRepo{db: db}
}

func (r *StateMetadataRepo) Upsert(ctx context.Context, meta *SessionMetadata) error {
	now := time.Now().UTC()

	if meta.CreatedAt.IsZero() {
		meta.CreatedAt = now
	}

	if meta.UpdatedAt.IsZero() {
		meta.UpdatedAt = now
	}

	var upserted int64

	err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		count, err := execRows(ctx, tx, upsertMetadataSQL,
			meta.SessionID, meta.RoomID, meta.UserID, meta.ThreadID,
			meta.Seq, meta.Preview, meta.TurnCount,
			meta.Pinned, meta.CreatedAt.UnixMilli(), meta.UpdatedAt.UnixMilli(),
		)

		upserted = count

		return err
	})
	if err != nil {
		return fmt.Errorf("upsert session metadata: %w", classifyThreadBindingError(err))
	}

	if upserted != 1 {
		return errPublicationBlocked
	}

	return nil
}

func (r *StateMetadataRepo) GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]SessionMetadata, error) {
	if len(sessionIDs) == 0 {
		return nil, nil
	}

	ids, err := statedb.JSONList(sessionIDs)
	if err != nil {
		return nil, fmt.Errorf("encode session metadata IDs: %w", err)
	}

	rows, err := r.db.Reader().QueryContext(ctx, getMetadataBySessionIDsSQL, ids, time.Now().UnixMilli())
	if err != nil {
		return nil, fmt.Errorf("get session metadata by IDs: %w", err)
	}
	defer rows.Close()

	metas, err := collectMetadataRows(rows)
	if err != nil {
		return nil, fmt.Errorf("collect session metadata rows: %w", err)
	}

	return metas, nil
}

func (r *StateMetadataRepo) GetBySeq(ctx context.Context, roomID, userID string, seq int) (*SessionMetadata, error) {
	var meta SessionMetadata

	err := scanMetadataInto(r.db.Reader().QueryRowContext(ctx, getMetadataBySeqSQL, roomID, userID, seq, time.Now().UnixMilli()), &meta)
	if err != nil {
		if errors.Is(err, sql.ErrNoRows) {
			return nil, ErrMetadataNotFound
		}

		return nil, fmt.Errorf("get session metadata by seq: %w", err)
	}

	return &meta, nil
}

func (r *StateMetadataRepo) Delete(ctx context.Context, sessionID string) error {
	err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		if _, err := tx.ExecContext(ctx, deleteMetadataSQL, sessionID); err != nil {
			return fmt.Errorf("delete session metadata: %w", err)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("delete session metadata: %w", err)
	}

	return nil
}

func (r *StateMetadataRepo) NextSeq(ctx context.Context, roomID, userID string) (int, error) {
	roomID = strings.TrimSpace(roomID)
	userID = strings.TrimSpace(userID)

	if roomID == "" || userID == "" {
		return 0, errors.New("next seq session metadata: room_id and user_id are required")
	}

	var seq int

	err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		return tx.QueryRowContext(ctx, nextSeqSQL, roomID, userID).Scan(&seq)
	})
	if err != nil {
		return 0, fmt.Errorf("allocate next session seq: %w", err)
	}

	return seq, nil
}

func (r *StateMetadataRepo) IncrementTurnCountOnce(
	ctx context.Context,
	sessionID, canonicalMessageID, preview string,
) (TurnCountApplyResult, error) {
	sessionID = strings.TrimSpace(sessionID)
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)

	if sessionID == "" || canonicalMessageID == "" {
		return TurnCountApplyResult{}, errors.New("increment turn count once: session id and canonical message id are required")
	}

	var result TurnCountApplyResult

	err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		applied, err := incrementTurnCountOnce(ctx, tx, sessionID, canonicalMessageID, truncatePreview(preview, 40))

		result = applied

		return err
	})
	if err != nil {
		return TurnCountApplyResult{}, fmt.Errorf("increment turn count once session metadata: %w", err)
	}

	return result, nil
}

func incrementTurnCountOnce(ctx context.Context, tx *statedb.Tx, sessionID, canonicalMessageID, preview string) (TurnCountApplyResult, error) {
	var result TurnCountApplyResult

	if err := tx.QueryRowContext(ctx, turnTargetExistsSQL, sessionID).Scan(&result.SessionFound); err != nil {
		return TurnCountApplyResult{}, fmt.Errorf("read turn count target: %w", err)
	}

	if !result.SessionFound {
		return result, nil
	}

	inserted, err := execRows(ctx, tx, insertTurnApplicationSQL, sessionID, canonicalMessageID, tx.NowMS())
	if err != nil {
		return TurnCountApplyResult{}, fmt.Errorf("record turn application: %w", err)
	}

	if inserted == 0 {
		return result, nil
	}

	if _, err := tx.ExecContext(ctx, incrementTurnCountSQL, sessionID, preview, tx.NowMS()); err != nil {
		return TurnCountApplyResult{}, fmt.Errorf("increment turn count: %w", err)
	}

	result.Applied = true

	return result, nil
}

func PruneTurnApplicationsBefore(ctx context.Context, db *statedb.DB, before time.Time, limit int) (int64, error) {
	var deleted int64

	err := statedb.Write(ctx, db, func(tx *statedb.Tx) error {
		count, err := execRows(ctx, tx, pruneTurnApplicationsSQL, before.UnixMilli(), limit)

		deleted = count

		return err
	})
	if err != nil {
		return 0, fmt.Errorf("prune session turn applications: %w", err)
	}

	return deleted, nil
}

func (r *StateMetadataRepo) ResetTurnCount(ctx context.Context, sessionID string) error {
	err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		if _, err := tx.ExecContext(ctx, resetTurnCountSQL, sessionID, tx.NowMS()); err != nil {
			return fmt.Errorf("reset turn count: %w", err)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("reset turn count session metadata: %w", err)
	}

	return nil
}

func (r *StateMetadataRepo) CountPinned(ctx context.Context, roomID, userID string) (int, error) {
	var count int

	if err := r.db.Reader().QueryRowContext(ctx, countPinnedSQL, roomID, userID, time.Now().UnixMilli()).Scan(&count); err != nil {
		return 0, fmt.Errorf("count pinned session metadata: %w", err)
	}

	return count, nil
}

type metadataScanner interface {
	Scan(dest ...any) error
}

func scanMetadataInto(scanner metadataScanner, meta *SessionMetadata, extra ...any) error {
	var createdAt, updatedAt int64

	dest := append([]any{
		&meta.SessionID, &meta.RoomID, &meta.UserID, &meta.ThreadID,
		&meta.Seq, &meta.Preview, &meta.TurnCount,
		&meta.Pinned, &createdAt, &updatedAt,
	}, extra...)

	if err := scanner.Scan(dest...); err != nil {
		return fmt.Errorf("scan metadata row: %w", err)
	}

	meta.CreatedAt = time.UnixMilli(createdAt).UTC()
	meta.UpdatedAt = time.UnixMilli(updatedAt).UTC()

	return nil
}

func collectMetadataRows(rows *sql.Rows) ([]SessionMetadata, error) {
	var result []SessionMetadata

	for rows.Next() {
		var meta SessionMetadata

		if err := scanMetadataInto(rows, &meta); err != nil {
			return nil, fmt.Errorf("scan session metadata row: %w", err)
		}

		result = append(result, meta)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate session metadata rows: %w", err)
	}

	return result, nil
}

func truncatePreview(s string, maxRunes int) string {
	s = strings.TrimSpace(s)

	runes := []rune(s)
	if len(runes) <= maxRunes {
		return s
	}

	return string(runes[:maxRunes])
}
