package observed

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var errObservedBackendUnavailable = errors.New("observed image backend unavailable")

const observedStoreScript = `
local expired = redis.call('ZRANGEBYSCORE', KEYS[1], '-inf', ARGV[1] - ARGV[2])
for _, key in ipairs(expired) do
  redis.call('DEL', key)
end
redis.call('ZREMRANGEBYSCORE', KEYS[1], '-inf', ARGV[1] - ARGV[2])
redis.call('SET', KEYS[2], ARGV[3], 'PX', ARGV[2])
redis.call('ZADD', KEYS[1], ARGV[1], KEYS[2])
local overflow = redis.call('ZCARD', KEYS[1]) - ARGV[4]
if overflow > 0 then
  local victims = redis.call('ZRANGE', KEYS[1], 0, overflow - 1)
  for _, key in ipairs(victims) do
    redis.call('DEL', key)
    redis.call('ZREM', KEYS[1], key)
  end
end
redis.call('PEXPIRE', KEYS[1], ARGV[2])
return 1
`

// observedStoreLua는 EVALSHA를 먼저 보내고 NOSCRIPT일 때만 valkey-go가 본문 EVAL로 다시 보낸다.
var observedStoreLua = valkey.NewLuaScript(observedStoreScript)

const observedIndexKey = KeyPrefix + "index"

type ValkeyStore struct {
	client     valkey.Client
	ttl        time.Duration
	logger     *slog.Logger
	now        func() time.Time
	maxRecords int
}

func NewValkeyStore(client valkey.Client, ttl time.Duration, logger *slog.Logger) *ValkeyStore {
	if ttl <= 0 {
		ttl = TTL
	}

	return &ValkeyStore{
		client:     client,
		ttl:        ttl,
		logger:     logger,
		now:        time.Now,
		maxRecords: defaultRecordCapacity,
	}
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

	raw, err := jsonv2.Marshal(record)
	if err != nil {
		return fmt.Errorf("encode observed image record: %w", err)
	}

	resp := observedStoreLua.Exec(ctx, s.client,
		[]string{observedIndexKey, key},
		[]string{
			strconv.FormatInt(s.now().UnixMilli(), 10),
			strconv.FormatInt(s.ttl.Milliseconds(), 10),
			string(raw),
			strconv.Itoa(s.maxRecords),
		})
	if respErr := resp.Error(); respErr != nil {
		return fmt.Errorf("store observed image record: %w", respErr)
	}

	return nil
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

	if decodeErr := jsonv2.Unmarshal([]byte(raw), &record); decodeErr != nil {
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
