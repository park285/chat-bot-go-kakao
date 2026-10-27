package chatstats

import (
	"context"
	"sync"
)

// fakeCursorStore는 요약 흐름 테스트용 map 저장소다. 운영 cursor는 PostgresCursorStore만 쓴다.
type fakeCursorStore struct {
	mu      sync.Mutex
	cursors map[Scope]int64
}

func newFakeCursorStore() *fakeCursorStore {
	return &fakeCursorStore{cursors: map[Scope]int64{}}
}

func (s *fakeCursorStore) Load(_ context.Context, scope Scope) (int64, bool, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	value, ok := s.cursors[NormalizeScope(scope)]

	return value, ok, nil
}

func (s *fakeCursorStore) Store(_ context.Context, scope Scope, cursor int64) error {
	s.mu.Lock()
	defer s.mu.Unlock()

	scope = NormalizeScope(scope)
	// PostgresCursorStore와 같이 Store는 cursor를 앞으로만 옮긴다.
	if current, ok := s.cursors[scope]; !ok || cursor > current {
		s.cursors[scope] = cursor
	}

	return nil
}

func (s *fakeCursorStore) Rebase(_ context.Context, scope Scope, cursor int64) error {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.cursors[NormalizeScope(scope)] = cursor

	return nil
}
