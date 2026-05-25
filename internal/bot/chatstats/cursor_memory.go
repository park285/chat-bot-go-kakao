package chatstats

import (
	"context"
	"sync"
)

type InMemoryCursorStore struct {
	mu      sync.Mutex
	cursors map[Scope]int64
}

func NewInMemoryCursorStore() *InMemoryCursorStore {
	return &InMemoryCursorStore{cursors: map[Scope]int64{}}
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

	s.cursors[scope] = cursor

	return nil
}
