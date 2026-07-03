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

// DDL은 session_metadata 테이블과 인덱스를 생성하는 SQL이다.
const DDL = `
CREATE TABLE IF NOT EXISTS session_metadata (
    session_id  TEXT        PRIMARY KEY,
    room_id     TEXT        NOT NULL,
    user_id     TEXT        NOT NULL,
    thread_id   TEXT        NOT NULL DEFAULT '',
    seq         INT         NOT NULL,
    preview     TEXT,
    summary     TEXT,
    turn_count  INT         NOT NULL DEFAULT 0,
    pinned      BOOLEAN     NOT NULL DEFAULT false,
    model       TEXT        NOT NULL DEFAULT '',
    temperature DOUBLE PRECISION,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (room_id, user_id, seq)
);

CREATE INDEX IF NOT EXISTS idx_session_meta_user
    ON session_metadata (room_id, user_id, updated_at DESC);

CREATE INDEX IF NOT EXISTS idx_session_meta_pinned
    ON session_metadata (room_id, user_id) WHERE pinned = true;

CREATE TABLE IF NOT EXISTS session_sequence_counters (
    room_id  TEXT NOT NULL,
    user_id  TEXT NOT NULL,
    next_seq INT  NOT NULL,
    PRIMARY KEY (room_id, user_id)
);
`

// 쌍 단위 가드: 전역 NOT EXISTS면 유실된 쌍이 재생성되지 않아 NextSeq가 낮은 seq를 재발급 → UNIQUE(room_id,user_id,seq) 충돌.
const sequenceCounterBackfill = `
INSERT INTO session_sequence_counters (room_id, user_id, next_seq)
SELECT room_id, user_id, COALESCE(MAX(seq), 0) + 1
FROM session_metadata
WHERE NOT EXISTS (
    SELECT 1 FROM session_sequence_counters c
    WHERE c.room_id = session_metadata.room_id AND c.user_id = session_metadata.user_id
)
GROUP BY room_id, user_id
ON CONFLICT (room_id, user_id)
DO UPDATE SET next_seq = GREATEST(session_sequence_counters.next_seq, EXCLUDED.next_seq);
`

// ErrMetadataNotFound는 요청한 메타데이터가 없을 때 반환한다.
var ErrMetadataNotFound = errors.New("session metadata not found")

// PGMetadataRepo는 PostgreSQL 기반 MetadataRepo 구현이다.
type PGMetadataRepo struct {
	pool *pgxpool.Pool
}

// NewPGMetadataRepo는 PostgreSQL metadata repo를 생성한다.
func NewPGMetadataRepo(pool *pgxpool.Pool) *PGMetadataRepo {
	return &PGMetadataRepo{pool: pool}
}

func (r *PGMetadataRepo) Bootstrap(ctx context.Context) error {
	if _, err := r.pool.Exec(ctx, DDL); err != nil {
		return fmt.Errorf("bootstrap session_metadata: %w", err)
	}

	if _, err := r.pool.Exec(ctx, sequenceCounterBackfill); err != nil {
		return fmt.Errorf("backfill session_sequence_counters: %w", err)
	}

	return nil
}

func (r *PGMetadataRepo) Upsert(ctx context.Context, meta *SessionMetadata) error {
	const query = `
		INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq, preview, summary, turn_count, pinned, model, temperature, created_at, updated_at)
		VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10, $11, $12, $13)
		ON CONFLICT (session_id) DO UPDATE SET
			thread_id   = COALESCE(NULLIF(EXCLUDED.thread_id, ''), session_metadata.thread_id),
			preview     = COALESCE(NULLIF(EXCLUDED.preview, ''), session_metadata.preview),
			summary     = COALESCE(NULLIF(EXCLUDED.summary, ''), session_metadata.summary),
			turn_count  = EXCLUDED.turn_count,
			model       = EXCLUDED.model,
			temperature = EXCLUDED.temperature,
			updated_at  = EXCLUDED.updated_at
	`

	now := time.Now().UTC()

	if meta.CreatedAt.IsZero() {
		meta.CreatedAt = now
	}

	if meta.UpdatedAt.IsZero() {
		meta.UpdatedAt = now
	}

	if _, err := r.pool.Exec(ctx, query,
		meta.SessionID, meta.RoomID, meta.UserID, meta.ThreadID,
		meta.Seq, meta.Preview, meta.Summary, meta.TurnCount,
		meta.Pinned, meta.Model, meta.Temperature,
		meta.CreatedAt, meta.UpdatedAt,
	); err != nil {
		return fmt.Errorf("upsert session metadata: %w", err)
	}

	return nil
}

// GetBySessionIDs는 주어진 세션 ID 목록에 해당하는 메타데이터를 조회한다.
func (r *PGMetadataRepo) GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]SessionMetadata, error) {
	if len(sessionIDs) == 0 {
		return nil, nil
	}

	const query = `
		SELECT session_id, room_id, user_id, thread_id, seq, preview, summary,
			   turn_count, pinned, model, temperature, created_at, updated_at
		FROM session_metadata
		WHERE session_id = ANY($1)
		ORDER BY updated_at DESC
	`

	rows, err := r.pool.Query(ctx, query, sessionIDs)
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

// GetBySeq는 특정 (room, user, seq) 조합의 메타데이터를 조회한다.
func (r *PGMetadataRepo) GetBySeq(ctx context.Context, roomID, userID string, seq int) (*SessionMetadata, error) {
	const query = `
		SELECT session_id, room_id, user_id, thread_id, seq, preview, summary,
			   turn_count, pinned, model, temperature, created_at, updated_at
		FROM session_metadata
		WHERE room_id = $1 AND user_id = $2 AND seq = $3
	`

	meta, err := scanSingleMetadata(r.pool.QueryRow(ctx, query, roomID, userID, seq))
	if err != nil {
		if errors.Is(err, pgx.ErrNoRows) {
			return nil, ErrMetadataNotFound
		}

		return nil, fmt.Errorf("get session metadata by seq: %w", err)
	}

	return meta, nil
}

// Delete는 세션 메타데이터를 삭제한다.
func (r *PGMetadataRepo) Delete(ctx context.Context, sessionID string) error {
	if _, err := r.pool.Exec(ctx, `DELETE FROM session_metadata WHERE session_id = $1`, sessionID); err != nil {
		return fmt.Errorf("delete session metadata: %w", err)
	}

	return nil
}

// SetPinned는 세션의 핀 상태를 변경한다.
func (r *PGMetadataRepo) SetPinned(ctx context.Context, sessionID string, pinned bool) error {
	if _, err := r.pool.Exec(ctx,
		`UPDATE session_metadata SET pinned = $2, updated_at = now() WHERE session_id = $1`,
		sessionID, pinned,
	); err != nil {
		return fmt.Errorf("set pinned session metadata: %w", err)
	}

	return nil
}

// NextSeq는 특정 (room, user) 조합의 다음 seq 값을 원자적으로 할당한다.
func (r *PGMetadataRepo) NextSeq(ctx context.Context, roomID, userID string) (int, error) {
	roomID = strings.TrimSpace(roomID)
	userID = strings.TrimSpace(userID)

	if roomID == "" || userID == "" {
		return 0, errors.New("next seq session metadata: room_id and user_id are required")
	}

	var seq int

	if err := r.pool.QueryRow(ctx,
		`INSERT INTO session_sequence_counters (room_id, user_id, next_seq)
         VALUES ($1, $2, 2)
         ON CONFLICT (room_id, user_id)
         DO UPDATE SET next_seq = session_sequence_counters.next_seq + 1
         RETURNING next_seq - 1`,
		roomID, userID,
	).Scan(&seq); err != nil {
		return 0, fmt.Errorf("allocate next session seq: %w", err)
	}

	return seq, nil
}

// UpdateModel은 세션의 모델을 변경한다.
func (r *PGMetadataRepo) UpdateModel(ctx context.Context, sessionID, model string) error {
	if _, err := r.pool.Exec(ctx,
		`UPDATE session_metadata SET model = $2, updated_at = now() WHERE session_id = $1`,
		sessionID, model,
	); err != nil {
		return fmt.Errorf("update model session metadata: %w", err)
	}

	return nil
}

// UpdateTemperature는 세션의 temperature를 변경한다.
func (r *PGMetadataRepo) UpdateTemperature(ctx context.Context, sessionID string, temperature *float64) error {
	if _, err := r.pool.Exec(ctx,
		`UPDATE session_metadata SET temperature = $2, updated_at = now() WHERE session_id = $1`,
		sessionID, temperature,
	); err != nil {
		return fmt.Errorf("update temperature session metadata: %w", err)
	}

	return nil
}

// IncrementTurnCount는 세션의 turn_count를 1 증가시키고, preview를 최신 사용자 메시지로 갱신한다.
// Preview는 최근 사용자 메시지 40자 미리보기로 유지한다.
func (r *PGMetadataRepo) IncrementTurnCount(ctx context.Context, sessionID, preview string) error {
	const query = `
		UPDATE session_metadata
		SET turn_count = turn_count + 1,
			preview    = COALESCE(NULLIF($2, ''), preview),
			updated_at = now()
		WHERE session_id = $1
	`

	if _, err := r.pool.Exec(ctx, query, sessionID, truncatePreview(preview, 40)); err != nil {
		return fmt.Errorf("increment turn count session metadata: %w", err)
	}

	return nil
}

// UpdateSummary는 세션의 압축 요약을 갱신한다.
func (r *PGMetadataRepo) UpdateSummary(ctx context.Context, sessionID, summary string) error {
	if _, err := r.pool.Exec(ctx,
		`UPDATE session_metadata SET summary = $2, updated_at = now() WHERE session_id = $1`,
		sessionID, summary,
	); err != nil {
		return fmt.Errorf("update summary session metadata: %w", err)
	}

	return nil
}

// ResetTurnCount는 세션의 turn_count를 0으로 초기화하고 summary를 비운다.
func (r *PGMetadataRepo) ResetTurnCount(ctx context.Context, sessionID string) error {
	if _, err := r.pool.Exec(ctx,
		`UPDATE session_metadata SET turn_count = 0, summary = '', updated_at = now() WHERE session_id = $1`,
		sessionID,
	); err != nil {
		return fmt.Errorf("reset turn count session metadata: %w", err)
	}

	return nil
}

// CountPinned는 특정 (room, user)의 핀된 세션 수를 반환한다.
func (r *PGMetadataRepo) CountPinned(ctx context.Context, roomID, userID string) (int, error) {
	var count int

	if err := r.pool.QueryRow(ctx,
		`SELECT COUNT(*) FROM session_metadata WHERE room_id = $1 AND user_id = $2 AND pinned = true`,
		roomID, userID,
	).Scan(&count); err != nil {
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
		&meta.Seq, &meta.Preview, &meta.Summary, &meta.TurnCount,
		&meta.Pinned, &meta.Model, &meta.Temperature,
		&meta.CreatedAt, &meta.UpdatedAt,
	); err != nil {
		return fmt.Errorf("scan metadata row: %w", err)
	}

	return nil
}

// scanSingleMetadata는 단일 행을 SessionMetadata로 스캔한다.
func scanSingleMetadata(row pgx.Row) (*SessionMetadata, error) {
	var meta SessionMetadata

	if err := scanMetadataInto(row, &meta); err != nil {
		return nil, fmt.Errorf("scan session metadata: %w", err)
	}

	return &meta, nil
}

// collectMetadataRows는 여러 행을 SessionMetadata 슬라이스로 수집한다.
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

// truncatePreview는 문자열을 maxRunes 이하로 자른다.
func truncatePreview(s string, maxRunes int) string {
	s = strings.TrimSpace(s)

	runes := []rune(s)
	if len(runes) <= maxRunes {
		return s
	}

	return string(runes[:maxRunes])
}
