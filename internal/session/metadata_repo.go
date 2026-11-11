package session

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
)

// ErrMetadataNotFound는 요청한 메타데이터가 없을 때 반환한다.
var ErrMetadataNotFound = errors.New("session metadata not found")

// PGMetadataRepo는 PostgreSQL에 세션 메타데이터를 읽고 쓴다.
type PGMetadataRepo struct {
	pool *pgxpool.Pool
}

// NewPGMetadataRepo는 PostgreSQL metadata repo를 생성한다.
func NewPGMetadataRepo(pool *pgxpool.Pool) *PGMetadataRepo {
	return &PGMetadataRepo{pool: pool}
}

func (r *PGMetadataRepo) Upsert(ctx context.Context, meta *SessionMetadata) error {
	now := time.Now().UTC()

	if meta.CreatedAt.IsZero() {
		meta.CreatedAt = now
	}

	if meta.UpdatedAt.IsZero() {
		meta.UpdatedAt = now
	}

	if _, err := r.pool.Exec(ctx, upsertMetadataSQL,
		meta.SessionID, meta.RoomID, meta.UserID, meta.ThreadID,
		meta.Seq, meta.Preview, meta.TurnCount,
		meta.Pinned, meta.CreatedAt, meta.UpdatedAt,
	); err != nil {
		return fmt.Errorf("upsert session metadata: %w", err)
	}

	return nil
}

func (r *PGMetadataRepo) GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]SessionMetadata, error) {
	if len(sessionIDs) == 0 {
		return nil, nil
	}

	rows, err := r.pool.Query(ctx, getMetadataBySessionIDsSQL, sessionIDs)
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

func (r *PGMetadataRepo) GetBySeq(ctx context.Context, roomID, userID string, seq int) (*SessionMetadata, error) {
	meta, err := scanSingleMetadata(r.pool.QueryRow(ctx, getMetadataBySeqSQL, roomID, userID, seq))
	if err != nil {
		if errors.Is(err, pgx.ErrNoRows) {
			return nil, ErrMetadataNotFound
		}

		return nil, fmt.Errorf("get session metadata by seq: %w", err)
	}

	return meta, nil
}

func (r *PGMetadataRepo) Delete(ctx context.Context, sessionID string) error {
	if _, err := r.pool.Exec(ctx, deleteMetadataSQL, sessionID); err != nil {
		return fmt.Errorf("delete session metadata: %w", err)
	}

	return nil
}

func (r *PGMetadataRepo) SetPinned(ctx context.Context, sessionID string, pinned bool) error {
	if _, err := r.pool.Exec(ctx, setPinnedSQL, sessionID, pinned); err != nil {
		return fmt.Errorf("set pinned session metadata: %w", err)
	}

	return nil
}

func (r *PGMetadataRepo) NextSeq(ctx context.Context, roomID, userID string) (int, error) {
	roomID = strings.TrimSpace(roomID)
	userID = strings.TrimSpace(userID)

	if roomID == "" || userID == "" {
		return 0, errors.New("next seq session metadata: room_id and user_id are required")
	}

	var seq int

	if err := r.pool.QueryRow(ctx, nextSeqSQL, roomID, userID).Scan(&seq); err != nil {
		return 0, fmt.Errorf("allocate next session seq: %w", err)
	}

	return seq, nil
}

func (r *PGMetadataRepo) IncrementTurnCountOnce(
	ctx context.Context,
	sessionID, canonicalMessageID, preview string,
) (TurnCountApplyResult, error) {
	sessionID = strings.TrimSpace(sessionID)
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)

	if sessionID == "" || canonicalMessageID == "" {
		return TurnCountApplyResult{}, errors.New("increment turn count once: session id and canonical message id are required")
	}

	var result TurnCountApplyResult

	if err := r.pool.QueryRow(ctx, incrementTurnCountOnceSQL,
		sessionID, canonicalMessageID, truncatePreview(preview, 40),
	).Scan(&result.SessionFound, &result.Applied); err != nil {
		return TurnCountApplyResult{}, fmt.Errorf("increment turn count once session metadata: %w", err)
	}

	return result, nil
}

// PruneTurnApplicationsBefore는 활성 inbox 행이나 재전송 대기 outbox가 남은 turn application은 지우지 않는다.
// 사용량 보존 정리가 metadata pool이 아닌 QuotaPool로 호출한다.
func PruneTurnApplicationsBefore(ctx context.Context, pool *pgxpool.Pool, before time.Time, limit int) (int64, error) {
	result, err := pool.Exec(ctx, pruneTurnApplicationsSQL, before.UTC(), limit)
	if err != nil {
		return 0, fmt.Errorf("prune session turn applications: %w", err)
	}

	return result.RowsAffected(), nil
}

func (r *PGMetadataRepo) ResetTurnCount(ctx context.Context, sessionID string) error {
	if _, err := r.pool.Exec(ctx, resetTurnCountSQL, sessionID); err != nil {
		return fmt.Errorf("reset turn count session metadata: %w", err)
	}

	return nil
}

func (r *PGMetadataRepo) CountPinned(ctx context.Context, roomID, userID string) (int, error) {
	var count int

	if err := r.pool.QueryRow(ctx, countPinnedSQL, roomID, userID).Scan(&count); err != nil {
		return 0, fmt.Errorf("count pinned session metadata: %w", err)
	}

	return count, nil
}

type metadataScanner interface {
	Scan(dest ...any) error
}

func scanMetadataInto(scanner metadataScanner, meta *SessionMetadata) error {
	if err := scanner.Scan(
		&meta.SessionID, &meta.RoomID, &meta.UserID, &meta.ThreadID,
		&meta.Seq, &meta.Preview, &meta.TurnCount,
		&meta.Pinned, &meta.CreatedAt, &meta.UpdatedAt,
	); err != nil {
		return fmt.Errorf("scan metadata row: %w", err)
	}

	return nil
}

func scanSingleMetadata(row pgx.Row) (*SessionMetadata, error) {
	var meta SessionMetadata

	if err := scanMetadataInto(row, &meta); err != nil {
		return nil, fmt.Errorf("scan session metadata: %w", err)
	}

	return &meta, nil
}

func collectMetadataRows(rows pgx.Rows) ([]SessionMetadata, error) {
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
