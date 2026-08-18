package app

import (
	"context"
	"sync"
	"time"
)

type testWebhookNonceStore struct {
	mu   sync.Mutex
	seen map[string]struct{}
}

func (s *testWebhookNonceStore) IsDuplicate(_ context.Context, key string, _ time.Duration) (bool, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	if s.seen == nil {
		s.seen = make(map[string]struct{})
	}

	if _, ok := s.seen[key]; ok {
		return true, nil
	}

	s.seen[key] = struct{}{}

	return false, nil
}

func (*testWebhookNonceStore) SetOnceNonce() {}
