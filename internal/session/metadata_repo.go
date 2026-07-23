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

// PGMetadataRepo는 PostgreSQL 기반 MetadataRepo 구현이다.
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

	if _, err := r.pool.Exec(ctx, queryUpsertMetadata,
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

	rows, err := r.pool.Query(ctx, queryGetMetadataByIDs, sessionIDs)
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

// GetLatestByThread는 정확히 일치하는 방·사용자·쓰레드 범위의 최신 세션을 조회한다.
func (r *PGMetadataRepo) GetLatestByThread(ctx context.Context, roomID, userID, threadID string) (*SessionMetadata, error) {
	meta, err := scanSingleMetadata(r.pool.QueryRow(ctx, queryGetLatestByThread, roomID, userID, threadID))
	if err != nil {
		if errors.Is(err, pgx.ErrNoRows) {
			return nil, ErrMetadataNotFound
		}

		return nil, fmt.Errorf("get latest session metadata by thread: %w", err)
	}

	return meta, nil
}

// GetBySeq는 특정 (room, user, seq) 조합의 메타데이터를 조회한다.
func (r *PGMetadataRepo) GetBySeq(ctx context.Context, roomID, userID string, seq int) (*SessionMetadata, error) {
	meta, err := scanSingleMetadata(r.pool.QueryRow(ctx, queryGetMetadataBySeq, roomID, userID, seq))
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
	if _, err := r.pool.Exec(ctx, queryDeleteMetadata, sessionID); err != nil {
		return fmt.Errorf("delete session metadata: %w", err)
	}

	return nil
}

// SetPinned는 세션의 핀 상태를 변경한다.
func (r *PGMetadataRepo) SetPinned(ctx context.Context, sessionID string, pinned bool) error {
	if _, err := r.pool.Exec(ctx, querySetPinned, sessionID, pinned); err != nil {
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

	if err := r.pool.QueryRow(ctx, queryNextSeq, roomID, userID).Scan(&seq); err != nil {
		return 0, fmt.Errorf("allocate next session seq: %w", err)
	}

	return seq, nil
}

// UpdateModel은 세션의 모델을 변경한다.
func (r *PGMetadataRepo) UpdateModel(ctx context.Context, sessionID, model string) error {
	if _, err := r.pool.Exec(ctx, queryUpdateModel, sessionID, model); err != nil {
		return fmt.Errorf("update model session metadata: %w", err)
	}

	return nil
}

// UpdateTemperature는 세션의 temperature를 변경한다.
func (r *PGMetadataRepo) UpdateTemperature(ctx context.Context, sessionID string, temperature *float64) error {
	if _, err := r.pool.Exec(ctx, queryUpdateTemperature, sessionID, temperature); err != nil {
		return fmt.Errorf("update temperature session metadata: %w", err)
	}

	return nil
}

// IncrementTurnCount는 세션의 turn_count를 1 증가시키고, preview를 최신 사용자 메시지로 갱신한다.
// Preview는 최근 사용자 메시지 40자 미리보기로 유지한다.
func (r *PGMetadataRepo) IncrementTurnCount(ctx context.Context, sessionID, preview string) error {
	if _, err := r.pool.Exec(ctx, queryIncrementTurnCount, sessionID, truncatePreview(preview, 40)); err != nil {
		return fmt.Errorf("increment turn count session metadata: %w", err)
	}

	return nil
}

// IncrementTurnCountOnce는 canonical message별로 managed session의 turn_count를 한 번만 반영한다.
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

	if err := r.pool.QueryRow(ctx, queryIncrementTurnCountOnce,
		sessionID, canonicalMessageID, truncatePreview(preview, 40),
	).Scan(&result.SessionFound, &result.Applied); err != nil {
		return TurnCountApplyResult{}, fmt.Errorf("increment turn count once session metadata: %w", err)
	}

	return result, nil
}

// UpdateSummary는 세션의 압축 요약을 갱신한다.
func (r *PGMetadataRepo) UpdateSummary(ctx context.Context, sessionID, summary string) error {
	if _, err := r.pool.Exec(ctx, queryUpdateSummary, sessionID, summary); err != nil {
		return fmt.Errorf("update summary session metadata: %w", err)
	}

	return nil
}

// ResetTurnCount는 세션의 turn_count를 0으로 초기화하고 summary를 비운다.
func (r *PGMetadataRepo) ResetTurnCount(ctx context.Context, sessionID string) error {
	if _, err := r.pool.Exec(ctx, queryResetTurnCount, sessionID); err != nil {
		return fmt.Errorf("reset turn count session metadata: %w", err)
	}

	return nil
}

// CountPinned는 특정 (room, user)의 핀된 세션 수를 반환한다.
func (r *PGMetadataRepo) CountPinned(ctx context.Context, roomID, userID string) (int, error) {
	var count int

	if err := r.pool.QueryRow(ctx, queryCountPinned, roomID, userID).Scan(&count); err != nil {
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
