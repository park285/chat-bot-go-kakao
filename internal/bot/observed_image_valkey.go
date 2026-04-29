package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

var errObservedImageBackendUnavailable = errors.New("observed image backend unavailable")

type ValkeyObservedImageStore struct {
	client valkey.Client
	ttl    time.Duration
	logger *slog.Logger
	now    func() time.Time
}

func NewValkeyObservedImageStore(client valkey.Client, ttl time.Duration, logger *slog.Logger) *ValkeyObservedImageStore {
	if ttl <= 0 {
		ttl = observedImageTTL
	}

	return &ValkeyObservedImageStore{
		client: client,
		ttl:    ttl,
		logger: logger,
		now:    time.Now,
	}
}

func (s *ValkeyObservedImageStore) Store(ctx context.Context, meta *messageContext, imageURL string) error {
	key, err := observedImageStoreKey(meta)
	if err != nil {
		return fmt.Errorf("resolve observed image key: %w", err)
	}

	if s == nil || s.client == nil {
		return errObservedImageBackendUnavailable
	}

	record := newObservedImageRecord(imageURL, meta, s.now())

	raw, err := jsonx.Marshal(record)
	if err != nil {
		return fmt.Errorf("encode observed image record: %w", err)
	}

	resp := s.client.Do(ctx, s.client.B().Set().Key(key).Value(string(raw)).Px(s.ttl).Build())
	if respErr := resp.Error(); respErr != nil {
		return fmt.Errorf("store observed image record: %w", respErr)
	}

	return nil
}

//nolint:gocritic // bool=false로 미존재를 표현하는 저장소 계약이다.
func (s *ValkeyObservedImageStore) Get(ctx context.Context, meta *messageContext) (string, bool, error) {
	key, err := observedImageLookupKey(meta)
	if err != nil {
		return "", false, fmt.Errorf("resolve observed image lookup key: %w", err)
	}

	if s == nil || s.client == nil {
		return "", false, errObservedImageBackendUnavailable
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

	var record observedImageRecord
	if err := jsonx.Unmarshal([]byte(raw), &record); err != nil {
		return "", false, fmt.Errorf("decode observed image record: %w", err)
	}

	if s.ttl > 0 && s.now().Sub(record.StoredAt) > s.ttl {
		return "", false, nil
	}

	return record.ImageURL, true, nil
}
