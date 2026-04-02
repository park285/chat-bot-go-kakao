package bot

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

type ValkeyPendingImageStore struct {
	client valkey.Client
	ttl    time.Duration
	logger *slog.Logger
	now    func() time.Time
}

func NewValkeyPendingImageStore(client valkey.Client, ttl time.Duration, logger *slog.Logger) *ValkeyPendingImageStore {
	if ttl <= 0 {
		ttl = pendingImageTTL
	}

	return &ValkeyPendingImageStore{
		client: client,
		ttl:    ttl,
		logger: logger,
		now:    time.Now,
	}
}

func (s *ValkeyPendingImageStore) Store(ctx context.Context, prompt string, meta *messageContext) error {
	key := pendingImageKey(meta)
	if key == "" || s == nil || s.client == nil {
		return nil
	}

	record := newPendingImageRecord(prompt, meta, s.now())

	raw, err := jsonx.Marshal(record)
	if err != nil {
		return fmt.Errorf("encode pending image record: %w", err)
	}

	resp := s.client.Do(ctx, s.client.B().Set().Key(key).Value(string(raw)).Px(s.ttl).Build())
	if err := resp.Error(); err != nil {
		return fmt.Errorf("store pending image record: %w", err)
	}

	return nil
}

//nolint:nilnil,revive // 저장소 계약상 bool=false가 미존재를 의미한다.
func (s *ValkeyPendingImageStore) Take(ctx context.Context, meta *messageContext) (*pendingImageQuestion, bool, error) {
	if s == nil || s.client == nil {
		return nil, false, nil
	}

	for _, key := range pendingImageLookupScopes(meta) {
		raw, ok, err := s.getAndDelete(ctx, key)
		if err != nil {
			return nil, false, fmt.Errorf("take pending image record: %w", err)
		}

		if !ok {
			continue
		}

		var record pendingImageRecord
		if err := jsonx.Unmarshal([]byte(raw), &record); err != nil {
			return nil, false, fmt.Errorf("decode pending image record: %w", err)
		}

		if s.ttl > 0 && s.now().Sub(record.StoredAt) > s.ttl {
			return nil, false, nil
		}

		return record.toQuestion(), true, nil
	}

	return nil, false, nil
}

//nolint:gocritic // 반환 형태가 호출부와 자연스럽게 맞물린다.
func (s *ValkeyPendingImageStore) getAndDelete(ctx context.Context, key string) (string, bool, error) {
	resp := s.client.Do(ctx, s.client.B().Getdel().Key(key).Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return "", false, nil
		}

		return "", false, fmt.Errorf("get pending image record: %w", respErr)
	}

	raw, stringErr := resp.ToString()
	if stringErr != nil {
		if valkey.IsValkeyNil(stringErr) {
			return "", false, nil
		}

		return "", false, fmt.Errorf("read pending image record: %w", stringErr)
	}

	return raw, true, nil
}
