package chatstats

import (
	"context"
	"sync"
)

const defaultCursorStoreCap = 4096

// CursorStoreMetrics는 in-memory cursor store의 capacity 계측 계약이다.
type CursorStoreMetrics interface {
	ObserveChatStatsCursorEviction()
	SetChatStatsCursorEntries(n int)
}

type InMemoryCursorStore struct {
	mu      sync.Mutex
	cursors map[Scope]int64
	// order는 cap 초과 시 evict 대상(가장 먼저 삽입된 scope)을 고르기 위한 FIFO 삽입 순서다.
	order      []Scope
	maxEntries int
	metrics    CursorStoreMetrics
}

func NewInMemoryCursorStore() *InMemoryCursorStore {
	return NewInMemoryCursorStoreWithMetrics(defaultCursorStoreCap, nil)
}

func NewInMemoryCursorStoreWithMetrics(maxEntries int, metrics CursorStoreMetrics) *InMemoryCursorStore {
	if maxEntries <= 0 {
		maxEntries = defaultCursorStoreCap
	}

	return &InMemoryCursorStore{
		cursors:    map[Scope]int64{},
		order:      make([]Scope, 0, maxEntries),
		maxEntries: maxEntries,
		metrics:    metrics,
	}
}

func (s *InMemoryCursorStore) Len() int {
	if s == nil {
		return 0
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	return len(s.cursors)
}

func (s *InMemoryCursorStore) Load(_ context.Context, scope Scope) (int64, bool, error) {
	if s == nil {
		return 0, false, nil
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	scope = NormalizeScope(scope)
	if scope.RoomID == "" || scope.UserID == "" {
		return 0, false, nil
	}

	value, ok := s.cursors[scope]

	return value, ok, nil
}

func (s *InMemoryCursorStore) Store(_ context.Context, scope Scope, cursor int64) error {
	s.store(scope, cursor, false)

	return nil
}

// Rebase는 Iris 메시지 시퀀스 회귀가 확인된 범위의 커서를 새 기준점으로 교체한다.
func (s *InMemoryCursorStore) Rebase(_ context.Context, scope Scope, cursor int64) error {
	s.store(scope, cursor, true)

	return nil
}

func (s *InMemoryCursorStore) store(scope Scope, cursor int64, rebase bool) {
	if s == nil {
		return
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	scope = NormalizeScope(scope)
	if scope.RoomID == "" || scope.UserID == "" || cursor <= 0 {
		return
	}

	if s.cursors == nil {
		s.cursors = map[Scope]int64{}
	}

	if existing, exists := s.cursors[scope]; exists {
		if !rebase && existing >= cursor {
			return
		}
	} else {
		s.evictIfFull()

		s.order = append(s.order, scope)
	}

	s.cursors[scope] = cursor

	if s.metrics != nil {
		s.metrics.SetChatStatsCursorEntries(len(s.cursors))
	}
}

func (s *InMemoryCursorStore) evictIfFull() {
	capacity := s.maxEntries
	if capacity <= 0 {
		capacity = defaultCursorStoreCap
	}

	for len(s.cursors) >= capacity && len(s.order) > 0 {
		oldest := s.order[0]

		s.order = s.order[1:]

		if _, ok := s.cursors[oldest]; !ok {
			continue
		}

		delete(s.cursors, oldest)

		if s.metrics != nil {
			s.metrics.ObserveChatStatsCursorEviction()
		}
	}
}
