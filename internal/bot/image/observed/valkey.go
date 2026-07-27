package observed

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	"github.com/valkey-io/valkey-go"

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
	key, err := StoreKey(meta)
	if err != nil {
		return fmt.Errorf("resolve observed image key: %w", err)
	}

	if s == nil || s.client == nil {
		return errObservedBackendUnavailable
	}

	record := NewRecord(imageURL, meta, s.now())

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
	key, err := LookupKey(meta)
	if err != nil {
		return "", false, fmt.Errorf("resolve observed image lookup key: %w", err)
	}

	if s == nil || s.client == nil {
		return "", false, errObservedBackendUnavailable
	}

	resp := s.client.Do(ctx, s.client.B().Get().Key(key).Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return "", false, nil
		}

		return "", false, fmt.Errorf("get observed image record: %w", respErr)
	}

	raw, err := resp.ToString()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return "", false, nil
		}

		return "", false, fmt.Errorf("read observed image record: %w", err)
	}

	var record Record

	if err := json.Unmarshal([]byte(raw), &record); err != nil {
		return "", false, fmt.Errorf("decode observed image record: %w", err)
	}

	if s.ttl > 0 && s.now().Sub(record.StoredAt) > s.ttl {
		return "", false, nil
	}

	return record.ImageURL, true, nil
}

func (s *ValkeyStore) SetNow(fn func() time.Time) {
	s.now = fn
}
