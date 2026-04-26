package bot

import (
	"context"
	"sync"
)

type inMemoryChatSummaryCursorStore struct {
	mu      sync.Mutex
	cursors map[chatSummaryScope]int64
}

func newInMemoryChatSummaryCursorStore() *inMemoryChatSummaryCursorStore {
	return &inMemoryChatSummaryCursorStore{cursors: map[chatSummaryScope]int64{}}
}

//nolint:gocritic // 커서 조회는 map lookup처럼 값, 존재 여부, 오류를 함께 반환한다.
func (s *inMemoryChatSummaryCursorStore) Load(_ context.Context, scope chatSummaryScope) (int64, bool, error) {
	if s == nil {
		return 0, false, nil
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	scope = normalizeChatSummaryScope(scope)
	if scope.RoomID == "" || scope.UserID == "" {
		return 0, false, nil
	}

	value, ok := s.cursors[scope]

	return value, ok, nil
}

func (s *inMemoryChatSummaryCursorStore) Store(_ context.Context, scope chatSummaryScope, cursor int64) error {
	if s == nil {
		return nil
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	scope = normalizeChatSummaryScope(scope)
	if scope.RoomID == "" || scope.UserID == "" || cursor <= 0 {
		return nil
	}

	if s.cursors == nil {
		s.cursors = map[chatSummaryScope]int64{}
	}

	s.cursors[scope] = cursor

	return nil
}
