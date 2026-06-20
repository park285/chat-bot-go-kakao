package agentmemory

import (
	"context"
	"encoding/json"
	"errors"
	"fmt"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
)

const recallCandidateMultiplier = 5

const memoryColumns = `id, scope_key, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, created_at, updated_at`

const memorySearchDocumentSQL = `coalesce(title, '') || E'\n' || coalesce(summary, '') || E'\n' || coalesce(body, '')`

// Store는 PG18 memories 테이블과 user_preferences를 다루는 agent memory 저장소다.
type Store struct {
	pool    *pgxpool.Pool
	metrics StoreMetrics
}

// StoreMetrics는 agent memory 저장소가 기록하는 메트릭 계약이다.
type StoreMetrics interface {
	ObserveAgentMemoryUpsertBatchSize(size int)
}

// NewStore는 pgxpool 기반 agent memory store를 생성한다.
func NewStore(pool *pgxpool.Pool) *Store {
	return NewStoreWithMetrics(pool, nil)
}

// NewStoreWithMetrics는 metrics를 함께 주입하는 agent memory store를 생성한다.
func NewStoreWithMetrics(pool *pgxpool.Pool, metrics StoreMetrics) *Store {
	return &Store{pool: pool, metrics: metrics}
}

const upsertMemorySQL = `
	INSERT INTO memories (id, scope_key, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, created_at, updated_at)
	VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10, $11, $12, $13)
	ON CONFLICT (id) DO UPDATE SET
		scope_key   = EXCLUDED.scope_key,
		room_id     = EXCLUDED.room_id,
		user_id     = EXCLUDED.user_id,
		thread_id   = EXCLUDED.thread_id,
		title       = EXCLUDED.title,
		summary     = EXCLUDED.summary,
		body        = EXCLUDED.body,
		tags        = EXCLUDED.tags,
		importance  = EXCLUDED.importance,
		source_kind = EXCLUDED.source_kind,
		updated_at  = EXCLUDED.updated_at
`

func normalizeRecord(record Record, now time.Time) (Record, []byte, error) {
	if record.CreatedAt.IsZero() {
		record.CreatedAt = now
	}

	if record.UpdatedAt.IsZero() {
		record.UpdatedAt = record.CreatedAt
	}

	if strings.TrimSpace(record.ScopeKey) == "" {
		record.ScopeKey = Scope{RoomID: record.RoomID, UserID: record.UserID}.Key()
	}

	tagList := cloneTags(record.Tags)
	if tagList == nil {
		tagList = []string{}
	}

	tags, err := json.Marshal(tagList)
	if err != nil {
		return Record{}, nil, fmt.Errorf("marshal memory tags: %w", err)
	}

	return record, tags, nil
}

func upsertArgs(record Record, tags []byte) []any {
	return []any{
		record.ID, record.ScopeKey, record.RoomID, record.UserID, record.ThreadID,
		record.Title, record.Summary, record.Body, tags, record.Importance,
		record.SourceKind, record.CreatedAt, record.UpdatedAt,
	}
}

func (s *Store) Upsert(ctx context.Context, record Record) error {
	if s == nil || s.pool == nil {
		return errors.New("agentmemory store unavailable")
	}

	normalized, tags, err := normalizeRecord(record, time.Now().UTC())
	if err != nil {
		return fmt.Errorf("normalize memory: %w", err)
	}

	if _, err := s.pool.Exec(ctx, upsertMemorySQL, upsertArgs(normalized, tags)...); err != nil {
		return fmt.Errorf("upsert memory: %w", err)
	}

	return nil
}

// UpsertBatch는 여러 record를 pgx.Batch로 단일 round-trip에 upsert한다. 정규화는 Upsert와
// 동일(normalizeRecord)하며, record별 결과를 순서대로 읽어 실패한 record를 식별해 wrap한다.
func (s *Store) UpsertBatch(ctx context.Context, records []Record) error {
	if len(records) == 0 {
		return nil
	}

	if s != nil && s.metrics != nil {
		s.metrics.ObserveAgentMemoryUpsertBatchSize(len(records))
	}

	if s == nil || s.pool == nil {
		return errors.New("agentmemory store unavailable")
	}

	now := time.Now().UTC()

	batch := &pgx.Batch{}

	for i := range records {
		normalized, tags, err := normalizeRecord(records[i], now)
		if err != nil {
			return fmt.Errorf("normalize memory %d (%q): %w", i, records[i].Title, err)
		}

		batch.Queue(upsertMemorySQL, upsertArgs(normalized, tags)...)
	}

	results := s.pool.SendBatch(ctx, batch)

	defer func() { _ = results.Close() }()

	for i := range records {
		if _, err := results.Exec(); err != nil {
			return fmt.Errorf("upsert memory batch %d (%q): %w", i, records[i].Title, err)
		}
	}

	return nil
}

// List는 scope에 속한 메모리를 최신순으로 반환한다.
func (s *Store) List(ctx context.Context, scope Scope, limit int) ([]Record, error) {
	if s == nil || s.pool == nil {
		return nil, errors.New("agentmemory store unavailable")
	}

	if limit <= 0 {
		limit = 1
	}

	query := `SELECT ` + memoryColumns + ` FROM memories WHERE scope_key = $1 AND room_id = $2 ORDER BY updated_at DESC LIMIT $3`

	rows, err := s.pool.Query(ctx, query, scope.Key(), strings.TrimSpace(scope.RoomID), limit)
	if err != nil {
		return nil, fmt.Errorf("list memories: %w", err)
	}
	defer rows.Close()

	records, err := scanRecords(rows)
	if err != nil {
		return nil, fmt.Errorf("list memories: %w", err)
	}

	return records, nil
}

// Recall은 scope 내에서 query에 매칭되는 메모리를 랭킹하여 반환한다.
// Query가 비면 최신순(recency) 상위를 반환한다.
func (s *Store) Recall(ctx context.Context, scope Scope, query string, limit int) ([]Record, error) {
	if s == nil || s.pool == nil {
		return nil, errors.New("agentmemory store unavailable")
	}

	if limit <= 0 {
		limit = 1
	}

	trimmed := strings.TrimSpace(query)

	candidates, err := s.recallCandidates(ctx, scope, trimmed, limit*recallCandidateMultiplier)
	if err != nil {
		return nil, fmt.Errorf("recall candidates: %w", err)
	}

	return rankCandidates(candidates, rankOptions{
		Limit:        limit,
		QueryPresent: trimmed != "",
		Now:          time.Now().UTC(),
	}), nil
}

func shouldUseTrigramRecall(query string) bool {
	return utf8.RuneCountInString(strings.TrimSpace(query)) >= 2
}

func (s *Store) recallCandidates(ctx context.Context, scope Scope, query string, limit int) ([]rankCandidate, error) {
	if !shouldUseTrigramRecall(query) {
		recentSQL := `SELECT ` + memoryColumns + `, 0::float8 AS sim FROM memories WHERE scope_key = $1 AND room_id = $2 ORDER BY updated_at DESC LIMIT $3`

		rows, err := s.pool.Query(ctx, recentSQL, scope.Key(), strings.TrimSpace(scope.RoomID), limit)
		if err != nil {
			return nil, fmt.Errorf("recall recent memories: %w", err)
		}
		defer rows.Close()

		candidates, err := scanRankCandidates(rows)
		if err != nil {
			return nil, fmt.Errorf("recall recent memories: %w", err)
		}

		return candidates, nil
	}

	// $2 = raw query(similarity/% 계산용), $3 = LIKE 메타문자 escape된 query(ILIKE 패턴용).
	// 사용자 query의 %/_/\ 가 wildcard로 해석되지 않도록 분리한다.
	// % 연산자의 컷오프는 세션 pg_trgm.similarity_threshold(운영: AfterConnect에서 0.1 고정)를 따른다.
	// trigram 멤버십·랭킹은 컬럼별로 평가한다. 문서 단위 sim은 긴 body가 title/summary 신호를
	// 희석해 recall을 잃는다(실측: title sim 0.5, doc sim 0.029). 문서 expression은 ILIKE에만 쓴다.
	matchSQL := `
		SELECT ` + memoryColumns + `,
			GREATEST(
				similarity(coalesce(title, ''), $2),
				similarity(coalesce(summary, ''), $2),
				similarity(coalesce(body, ''), $2)
			) AS sim
		FROM memories
		WHERE scope_key = $1
			AND room_id = $5
			AND (
				(` + memorySearchDocumentSQL + `) ILIKE '%' || $3 || '%' ESCAPE E'\\'
				OR coalesce(title, '') % $2
				OR coalesce(summary, '') % $2
				OR coalesce(body, '') % $2
			)
		ORDER BY sim DESC, updated_at DESC
		LIMIT $4
	`

	rows, err := s.pool.Query(ctx, matchSQL, scope.Key(), query, escapeLikePattern(query), limit, strings.TrimSpace(scope.RoomID))
	if err != nil {
		return nil, fmt.Errorf("recall matched memories: %w", err)
	}
	defer rows.Close()

	candidates, err := scanRankCandidates(rows)
	if err != nil {
		return nil, fmt.Errorf("recall matched memories: %w", err)
	}

	return candidates, nil
}

// Reset은 (room,user) scope의 모든 메모리를 삭제한다.
func (s *Store) Reset(ctx context.Context, roomID, userID string) error {
	if s == nil || s.pool == nil {
		return errors.New("agentmemory store unavailable")
	}

	scopeKey := Scope{RoomID: roomID, UserID: userID}.Key()
	if scopeKey == "" {
		return nil
	}

	if _, err := s.pool.Exec(ctx, `DELETE FROM memories WHERE scope_key = $1`, scopeKey); err != nil {
		return fmt.Errorf("reset memories: %w", err)
	}

	return nil
}

// Delete는 단일 메모리를 삭제한다(admin).
func (s *Store) Delete(ctx context.Context, id string) error {
	if s == nil || s.pool == nil {
		return errors.New("agentmemory store unavailable")
	}

	if _, err := s.pool.Exec(ctx, `DELETE FROM memories WHERE id = $1`, id); err != nil {
		return fmt.Errorf("delete memory: %w", err)
	}

	return nil
}

func scanRecords(rows pgx.Rows) ([]Record, error) {
	var records []Record

	for rows.Next() {
		var (
			record Record
			tags   []byte
		)

		if err := rows.Scan(
			&record.ID, &record.ScopeKey, &record.RoomID, &record.UserID, &record.ThreadID,
			&record.Title, &record.Summary, &record.Body, &tags, &record.Importance,
			&record.SourceKind, &record.CreatedAt, &record.UpdatedAt,
		); err != nil {
			return nil, fmt.Errorf("scan memory: %w", err)
		}

		if err := unmarshalTags(tags, &record); err != nil {
			return nil, fmt.Errorf("scan memory: %w", err)
		}

		records = append(records, record)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate memories: %w", err)
	}

	return records, nil
}

func scanRankCandidates(rows pgx.Rows) ([]rankCandidate, error) {
	var candidates []rankCandidate

	for rows.Next() {
		var (
			record Record
			tags   []byte
			sim    float64
		)

		if err := rows.Scan(
			&record.ID, &record.ScopeKey, &record.RoomID, &record.UserID, &record.ThreadID,
			&record.Title, &record.Summary, &record.Body, &tags, &record.Importance,
			&record.SourceKind, &record.CreatedAt, &record.UpdatedAt, &sim,
		); err != nil {
			return nil, fmt.Errorf("scan memory candidate: %w", err)
		}

		if err := unmarshalTags(tags, &record); err != nil {
			return nil, fmt.Errorf("scan memory candidate: %w", err)
		}

		candidates = append(candidates, rankCandidate{record: record, text: sim})
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate memory candidates: %w", err)
	}

	return candidates, nil
}

func unmarshalTags(raw []byte, record *Record) error {
	if len(raw) == 0 {
		return nil
	}

	if err := json.Unmarshal(raw, &record.Tags); err != nil {
		return fmt.Errorf("unmarshal memory tags: %w", err)
	}

	return nil
}

// escapeLikePattern은 ILIKE 패턴에서 LIKE 메타문자(\ % _)를 escape한다.
func escapeLikePattern(s string) string {
	return strings.NewReplacer(`\`, `\\`, `%`, `\%`, `_`, `\_`).Replace(s)
}
