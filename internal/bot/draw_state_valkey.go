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

var errDrawStateBackendUnavailable = errors.New("draw state backend unavailable")

type ValkeyDrawStateStore struct {
	client valkey.Client
	ttl    time.Duration
	logger *slog.Logger
	now    func() time.Time
}

type drawStateRawCandidate struct {
	raw   string
	found bool
}

func NewValkeyDrawStateStore(client valkey.Client, ttl time.Duration, logger *slog.Logger) *ValkeyDrawStateStore {
	if ttl <= 0 {
		ttl = drawStateTTL
	}

	return &ValkeyDrawStateStore{
		client: client,
		ttl:    ttl,
		logger: logger,
		now:    time.Now,
	}
}

func (s *ValkeyDrawStateStore) Store(ctx context.Context, state *drawImageState, meta *messageContext) error {
	keys, err := drawStateStoreKeys(meta)
	if err != nil {
		return fmt.Errorf("resolve draw state keys: %w", err)
	}

	if s == nil || s.client == nil {
		return errDrawStateBackendUnavailable
	}

	record := newDrawStateRecord(state, meta, s.now())

	raw, err := jsonx.Marshal(record)
	if err != nil {
		return fmt.Errorf("encode draw state record: %w", err)
	}

	if err := s.storeEncodedRecord(ctx, keys, string(raw)); err != nil {
		return fmt.Errorf("store encoded draw state record: %w", err)
	}

	return nil
}

func (s *ValkeyDrawStateStore) storeEncodedRecord(ctx context.Context, keys []string, raw string) error {
	for _, key := range keys {
		resp := s.client.Do(ctx, s.client.B().Set().Key(key).Value(raw).Px(s.ttl).Build())
		if err := resp.Error(); err != nil {
			return fmt.Errorf("store draw state record: %w", err)
		}
	}

	return nil
}

//nolint:nilnil,revive // bool=false는 미존재를 뜻하고 내부 저장소 타입은 내부 계약으로만 소비된다.
func (s *ValkeyDrawStateStore) Get(ctx context.Context, meta *messageContext) (*drawImageState, bool, error) {
	keys, err := drawStateLookupScopes(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve draw state scopes: %w", err)
	}

	if s == nil || s.client == nil {
		return nil, false, errDrawStateBackendUnavailable
	}

	for _, key := range keys {
		candidate, getErr := s.getOne(ctx, key)
		if getErr != nil {
			return nil, false, fmt.Errorf("get draw state candidate: %w", getErr)
		}

		if !candidate.found {
			continue
		}

		var record drawStateRecord
		if err := jsonx.Unmarshal([]byte(candidate.raw), &record); err != nil {
			return nil, false, fmt.Errorf("decode draw state record: %w", err)
		}

		if s.ttl > 0 && s.now().Sub(record.StoredAt) > s.ttl {
			continue
		}

		return record.toState(), true, nil
	}

	return nil, false, nil
}

func (s *ValkeyDrawStateStore) getOne(ctx context.Context, key string) (drawStateRawCandidate, error) {
	resp := s.client.Do(ctx, s.client.B().Get().Key(key).Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return drawStateRawCandidate{}, nil
		}

		return drawStateRawCandidate{}, fmt.Errorf("get draw state record: %w", respErr)
	}

	raw, strErr := resp.ToString()
	if strErr != nil {
		if valkey.IsValkeyNil(strErr) {
			return drawStateRawCandidate{}, nil
		}

		return drawStateRawCandidate{}, fmt.Errorf("read draw state record: %w", strErr)
	}

	return drawStateRawCandidate{raw: raw, found: true}, nil
}
