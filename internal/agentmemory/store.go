package agentmemory

import (
	"context"
	"encoding/json"
	"errors"
	"fmt"
	"math"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
)

var ErrMemoryOwnershipConflict = errors.New("memory id belongs to a different owner scope")

const recallCandidateMultiplier = 5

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

func normalizeRecord(record Record, now time.Time) (Record, []byte, error) {
	record.ID = strings.TrimSpace(record.ID)
	record.ScopeKey = strings.TrimSpace(record.ScopeKey)
	record.RoomID = strings.TrimSpace(record.RoomID)
	record.UserID = strings.TrimSpace(record.UserID)
	record.ThreadID = strings.TrimSpace(record.ThreadID)

	if record.ID == "" {
		return Record{}, nil, errors.New("memory id must not be empty")
	}

	if record.RoomID == "" {
		return Record{}, nil, errors.New("memory room id must not be empty")
	}

	expectedScopeKey := Scope{RoomID: record.RoomID, UserID: record.UserID}.Key()
	if expectedScopeKey == "" {
		return Record{}, nil, errors.New("memory owner scope must not be empty")
	}

	if record.ScopeKey != "" && record.ScopeKey != expectedScopeKey {
		return Record{}, nil, fmt.Errorf("memory scope key %q does not match owner %q", record.ScopeKey, expectedScopeKey)
	}

	record.ScopeKey = expectedScopeKey

	if math.IsNaN(record.Importance) || math.IsInf(record.Importance, 0) || record.Importance < 0 || record.Importance > 1 {
		return Record{}, nil, fmt.Errorf("memory importance must be finite and between 0 and 1: %v", record.Importance)
	}

	if err := normalizeMemoryDocument(&record); err != nil {
		return Record{}, nil, fmt.Errorf("validate memory document: %w", err)
	}

	if record.CreatedAt.IsZero() {
		record.CreatedAt = now
	}

	if record.UpdatedAt.IsZero() {
		record.UpdatedAt = record.CreatedAt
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

	var returnedID string

	if err := s.pool.QueryRow(ctx, queryUpsertMemory, upsertArgs(normalized, tags)...).Scan(&returnedID); err != nil {
		if errors.Is(err, pgx.ErrNoRows) {
			return fmt.Errorf("upsert memory %q: %w", normalized.ID, ErrMemoryOwnershipConflict)
		}

		return fmt.Errorf("upsert memory: %w", err)
	}

	if returnedID != normalized.ID {
		return fmt.Errorf("upsert memory returned id %q, want %q", returnedID, normalized.ID)
	}

	return nil
}

// UpsertBatch는 여러 record를 pgx.Batch로 단일 transaction에 upsert한다. 정규화는 Upsert와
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
	normalizedIDs := make([]string, 0, len(records))

	for i := range records {
		normalized, tags, err := normalizeRecord(records[i], now)
		if err != nil {
			return fmt.Errorf("normalize memory %d: %w", i, err)
		}

		batch.Queue(queryUpsertMemory, upsertArgs(normalized, tags)...)

		normalizedIDs = append(normalizedIDs, normalized.ID)
	}

	tx, err := s.pool.Begin(ctx)
	if err != nil {
		return fmt.Errorf("begin memory batch: %w", err)
	}

	defer func() { _ = tx.Rollback(ctx) }()

	results := tx.SendBatch(ctx, batch)

	defer func() { _ = results.Close() }()

	for i := range records {
		var returnedID string

		if err := results.QueryRow().Scan(&returnedID); err != nil {
			if errors.Is(err, pgx.ErrNoRows) {
				return fmt.Errorf("upsert memory batch %d: %w", i, ErrMemoryOwnershipConflict)
			}

			return fmt.Errorf("upsert memory batch %d: %w", i, err)
		}

		if returnedID != normalizedIDs[i] {
			return fmt.Errorf("upsert memory batch %d returned id %q, want %q", i, returnedID, normalizedIDs[i])
		}
	}

	if err := results.Close(); err != nil {
		return fmt.Errorf("close memory batch: %w", err)
	}

	if err := tx.Commit(ctx); err != nil {
		return fmt.Errorf("commit memory batch: %w", err)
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

	rows, err := s.pool.Query(ctx, queryListMemories, scope.Key(), strings.TrimSpace(scope.RoomID), limit)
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
		rows, err := s.pool.Query(ctx, queryRecallRecentMemories, scope.Key(), strings.TrimSpace(scope.RoomID), limit)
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
	rows, err := s.pool.Query(ctx, queryRecallMatchedMemories, scope.Key(), query, escapeLikePattern(query), limit, strings.TrimSpace(scope.RoomID))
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

	if _, err := s.pool.Exec(ctx, queryResetMemories, scopeKey, strings.TrimSpace(roomID)); err != nil {
		return fmt.Errorf("reset memories: %w", err)
	}

	return nil
}

// Delete는 단일 메모리를 삭제한다(admin).
func (s *Store) Delete(ctx context.Context, id string) error {
	if s == nil || s.pool == nil {
		return errors.New("agentmemory store unavailable")
	}

	if _, err := s.pool.Exec(ctx, queryDeleteMemory, id); err != nil {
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
