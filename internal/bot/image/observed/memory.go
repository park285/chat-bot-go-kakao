package observed

import (
	"context"
	"fmt"
	"strings"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type InMemoryStore struct {
	mu    sync.Mutex
	items map[string]*Record
	now   func() time.Time
}

func NewInMemoryStore() *InMemoryStore {
	return &InMemoryStore{
		items: make(map[string]*Record),
		now:   time.Now,
	}
}

func (s *InMemoryStore) Store(ctx context.Context, meta *types.MessageContext, imageURL string) error {
	source, err := media.NewURLSource(imageURL)
	if err != nil {
		return fmt.Errorf("create observed URL source: %w", err)
	}

	if err := s.StoreSources(ctx, meta, []media.ImageSource{source}); err != nil {
		return fmt.Errorf("store observed URL source: %w", err)
	}

	return nil
}

func (s *InMemoryStore) StoreSources(_ context.Context, meta *types.MessageContext, sources []media.ImageSource) error {
	key, err := StoreKey(meta)
	if err != nil {
		return fmt.Errorf("resolve observed image key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := s.now()
	for candidate, item := range s.items {
		if now.Sub(item.StoredAt) > TTL {
			delete(s.items, candidate)
		}
	}

	record, err := NewSourceRecord(sources, meta, now)
	if err != nil {
		return fmt.Errorf("create observed image record: %w", err)
	}

	s.items[key] = &record

	return nil
}

func (s *InMemoryStore) Get(ctx context.Context, meta *types.MessageContext) (string, bool, error) {
	sources, ok, err := s.GetSources(ctx, meta)
	if err != nil {
		return "", false, fmt.Errorf("get observed image sources: %w", err)
	}

	if !ok || len(sources) != 1 || strings.TrimSpace(sources[0].URL) == "" {
		return "", false, nil
	}

	return strings.TrimSpace(sources[0].URL), true, nil
}

func (s *InMemoryStore) GetSources(_ context.Context, meta *types.MessageContext) ([]media.ImageSource, bool, error) {
	key, err := LookupKey(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve observed image lookup key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	record, ok := s.items[key]
	if !ok || record == nil {
		return nil, false, nil
	}

	if s.now().Sub(record.StoredAt) > TTL {
		delete(s.items, key)

		return nil, false, nil
	}

	sources, err := record.ImageSources()
	if err != nil {
		return nil, false, fmt.Errorf("decode observed image sources: %w", err)
	}

	return sources, true, nil
}

func (s *InMemoryStore) SetNow(fn func() time.Time) {
	s.now = fn
}
