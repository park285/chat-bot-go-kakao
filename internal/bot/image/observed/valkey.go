package observed

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var errObservedBackendUnavailable = errors.New("observed image backend unavailable")

type ValkeyStore struct {
	client valkey.Client
	ttl    time.Duration
	logger *slog.Logger
	now    func() time.Time
}

func NewValkeyStore(client valkey.Client, ttl time.Duration, logger *slog.Logger) *ValkeyStore {
	if ttl <= 0 {
		ttl = TTL
	}

	return &ValkeyStore{
		client: client,
		ttl:    ttl,
		logger: logger,
		now:    time.Now,
	}
}

func (s *ValkeyStore) Store(ctx context.Context, meta *types.MessageContext, imageURL string) error {
	source, err := media.NewURLSource(imageURL)
	if err != nil {
		return fmt.Errorf("create observed URL source: %w", err)
	}

	if err := s.StoreSources(ctx, meta, []media.ImageSource{source}); err != nil {
		return fmt.Errorf("store observed URL source: %w", err)
	}

	return nil
}

func (s *ValkeyStore) StoreSources(ctx context.Context, meta *types.MessageContext, sources []media.ImageSource) error {
	key, err := StoreKey(meta)
	if err != nil {
		return fmt.Errorf("resolve observed image key: %w", err)
	}

	if s == nil || s.client == nil {
		return errObservedBackendUnavailable
	}

	record, err := NewSourceRecord(sources, meta, s.now())
	if err != nil {
		return fmt.Errorf("create observed image record: %w", err)
	}

	raw, err := json.Marshal(record)
	if err != nil {
		return fmt.Errorf("encode observed image record: %w", err)
	}

	resp := s.client.Do(ctx, s.client.B().Set().Key(key).Value(string(raw)).Px(s.ttl).Build())
	if respErr := resp.Error(); respErr != nil {
		return fmt.Errorf("store observed image record: %w", respErr)
	}

	return nil
}

func (s *ValkeyStore) Get(ctx context.Context, meta *types.MessageContext) (string, bool, error) {
	sources, ok, err := s.GetSources(ctx, meta)
	if err != nil {
		return "", false, fmt.Errorf("get observed image sources: %w", err)
	}

	if !ok || len(sources) != 1 || strings.TrimSpace(sources[0].URL) == "" {
		return "", false, nil
	}

	return strings.TrimSpace(sources[0].URL), true, nil
}

func (s *ValkeyStore) GetSources(ctx context.Context, meta *types.MessageContext) ([]media.ImageSource, bool, error) {
	key, err := LookupKey(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve observed image lookup key: %w", err)
	}

	if s == nil || s.client == nil {
		return nil, false, errObservedBackendUnavailable
	}

	resp := s.client.Do(ctx, s.client.B().Get().Key(key).Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return nil, false, nil
		}

		return nil, false, fmt.Errorf("get observed image record: %w", respErr)
	}

	raw, readErr := resp.ToString()
	if readErr != nil {
		if valkey.IsValkeyNil(readErr) {
			return nil, false, nil
		}

		return nil, false, fmt.Errorf("read observed image record: %w", readErr)
	}

	var record Record

	if decodeErr := json.Unmarshal([]byte(raw), &record); decodeErr != nil {
		return nil, false, fmt.Errorf("decode observed image record: %w", decodeErr)
	}

	if s.ttl > 0 && s.now().Sub(record.StoredAt) > s.ttl {
		return nil, false, nil
	}

	sources, err := record.ImageSources()
	if err != nil {
		return nil, false, fmt.Errorf("decode observed image sources: %w", err)
	}

	return sources, true, nil
}

func (s *ValkeyStore) SetNow(fn func() time.Time) {
	s.now = fn
}
