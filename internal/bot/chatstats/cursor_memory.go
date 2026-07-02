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
	if s == nil {
		return nil
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	scope = NormalizeScope(scope)
	if scope.RoomID == "" || scope.UserID == "" || cursor <= 0 {
		return nil
	}

	if s.cursors == nil {
		s.cursors = map[Scope]int64{}
	}

	if existing, exists := s.cursors[scope]; exists {
		if existing >= cursor {
			return nil
		}
	} else {
		s.evictIfFull()

		s.order = append(s.order, scope)
	}

	s.cursors[scope] = cursor

	if s.metrics != nil {
		s.metrics.SetChatStatsCursorEntries(len(s.cursors))
	}

	return nil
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
