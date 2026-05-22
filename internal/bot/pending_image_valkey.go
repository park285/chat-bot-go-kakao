package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

var errPendingImageBackendUnavailable = errors.New("pending image backend unavailable")

const pendingImageTakeLua = `
local val = nil
for i, key in ipairs(KEYS) do
  local v = redis.call("GET", key)
  if v and not val then
    val = v
  end
end
for i, key in ipairs(KEYS) do
  redis.call("DEL", key)
end
return val
`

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
	if err := s.StoreWithKind(ctx, prompt, parse.CommandAskImage, meta); err != nil {
		return fmt.Errorf("store pending image: %w", err)
	}

	return nil
}

func (s *ValkeyPendingImageStore) StoreWithKind(ctx context.Context, prompt string, kind parse.CommandKind, meta *messageContext) error {
	keys, err := pendingImageStoreKeys(meta)
	if err != nil {
		return fmt.Errorf("resolve pending image keys: %w", err)
	}

	if s == nil || s.client == nil {
		return errPendingImageBackendUnavailable
	}

	record := newPendingImageRecord(prompt, kind, meta, s.now())

	raw, err := jsonx.Marshal(record)
	if err != nil {
		return fmt.Errorf("encode pending image record: %w", err)
	}

	for _, key := range keys {
		resp := s.client.Do(ctx, s.client.B().Set().Key(key).Value(string(raw)).Px(s.ttl).Build())
		if err := resp.Error(); err != nil {
			return fmt.Errorf("store pending image record: %w", err)
		}
	}

	return nil
}

//nolint:nilnil,revive // bool=false는 미존재를 뜻하고 내부 저장소 타입은 내부 계약으로만 소비된다.
func (s *ValkeyPendingImageStore) Take(ctx context.Context, meta *messageContext) (*pendingImageQuestion, bool, error) {
	keys, err := pendingImageTakeScopes(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve pending image scopes: %w", err)
	}

	if s == nil || s.client == nil {
		return nil, false, errPendingImageBackendUnavailable
	}

	raw, found, evalErr := s.evalTakeScript(ctx, keys)
	if evalErr != nil {
		return nil, false, fmt.Errorf("take pending image record: %w", evalErr)
	}

	if !found {
		return nil, false, nil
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

//nolint:gocritic // 반환값 이름을 붙이면 nonamedreturns 규칙과 충돌하고 가독성이 나빠진다.
func (s *ValkeyPendingImageStore) evalTakeScript(ctx context.Context, keys []string) (string, bool, error) {
	// EVAL script numkeys key [key ...]
	args := make([]string, 0, 2+len(keys))

	args = append(args, pendingImageTakeLua, strconv.Itoa(len(keys)))
	args = append(args, keys...)

	cmd := s.client.B().Arbitrary("EVAL").Args(args...).Build()
	resp := s.client.Do(ctx, cmd)

	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return "", false, nil
		}

		return "", false, fmt.Errorf("eval pending image take: %w", respErr)
	}

	raw, strErr := resp.ToString()
	if strErr != nil {
		if valkey.IsValkeyNil(strErr) {
			return "", false, nil
		}

		return "", false, fmt.Errorf("read pending image take result: %w", strErr)
	}

	return raw, true, nil
}
