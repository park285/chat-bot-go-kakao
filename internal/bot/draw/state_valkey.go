package draw

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// ValkeyDrawStateStore는 draw 편집 상태를 Valkey에 저장한다. 전역·사용자별 상한은 SCAN 대신 쓰기와 같은 MULTI에서
// 갱신하는 인덱스로 계산하므로, chatbot:writer-guard 소유자 하나가 standalone·sentinel Valkey에 쓰는 것을 전제한다.
type ValkeyDrawStateStore struct {
	mu     sync.Mutex
	client valkey.Client
	ttl    time.Duration
	logger *slog.Logger
	now    func() time.Time
	limits drawStateLimits
}

type drawStateRawCandidate struct {
	raw   string
	found bool
}

type decodedValkeyDrawStateCandidate struct {
	record      *drawStateRecord
	effectiveAt time.Time
	expired     bool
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
		limits: defaultDrawStateLimits(),
	}
}

func (s *ValkeyDrawStateStore) Store(ctx context.Context, state *ImageState, meta *types.MessageContext) error {
	limits := s.limits

	prepared, err := prepareDrawStateRecord(state, meta, s.now(), s.ttl, limits)
	if err != nil {
		return fmt.Errorf("prepare draw state record: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := s.now()

	usage, err := s.indexedUsage(ctx, drawStateReplacementSet(prepared.keys), prepared.userKey, limits, now)
	if err != nil {
		return fmt.Errorf("measure draw state usage: %w", err)
	}

	if err := validateDrawStateCapacity(usage, prepared, limits); err != nil {
		return fmt.Errorf("validate draw state capacity: %w", err)
	}

	commands := storeDrawStateCommands(s.client.B(), prepared.keys, string(prepared.raw), s.ttl, now)
	if err := s.runTransaction(ctx, commands); err != nil {
		return fmt.Errorf("store encoded draw state record: %w", err)
	}

	return nil
}

func drawStateKeyUserPart(key string) string {
	_, user, found := strings.CutLast(key, ":")
	if !found || user == "" {
		return ""
	}

	return user
}

//nolint:nilnil // bool=false는 미존재를 뜻하고 내부 저장소 타입은 내부 계약으로만 소비된다.
func (s *ValkeyDrawStateStore) Get(ctx context.Context, meta *types.MessageContext) (*ImageState, bool, error) {
	keys, err := drawStateKeys(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve draw state scopes: %w", err)
	}

	limits := s.limits
	if err := validateDrawStateTTL(s.ttl, limits); err != nil {
		return nil, false, fmt.Errorf("validate draw state TTL: %w", err)
	}

	var (
		found   *drawStateRecord
		foundAt time.Time
	)

	invalid := make([]error, 0, len(keys))
	now := s.now()

	for _, key := range keys {
		candidate, getErr := s.getOne(ctx, key)
		if getErr != nil {
			return nil, false, fmt.Errorf("get draw state candidate: %w", getErr)
		}

		if !candidate.found {
			continue
		}

		decoded, decodeErr := decodeValkeyDrawStateCandidate(candidate.raw, now, s.ttl, limits)
		if decodeErr != nil {
			invalid = append(invalid, decodeErr)

			continue
		}

		if decoded.expired {
			continue
		}

		if found == nil || decoded.effectiveAt.After(foundAt) {
			found = decoded.record
			foundAt = decoded.effectiveAt
		}
	}

	if found == nil {
		if len(invalid) > 0 {
			return nil, false, fmt.Errorf("%w: %w", ErrNoValidDrawStateCandidate, errors.Join(invalid...))
		}

		return nil, false, nil
	}

	if len(invalid) > 0 && s.logger != nil {
		s.logger.Warn("draw_state_invalid_candidates_ignored", slog.Int("count", len(invalid)))
	}

	return found.toState(), true, nil
}

func decodeValkeyDrawStateCandidate(
	raw string,
	now time.Time,
	ttl time.Duration,
	limits drawStateLimits,
) (decodedValkeyDrawStateCandidate, error) {
	if len(raw) > limits.maxEncodedRecordBytes {
		return decodedValkeyDrawStateCandidate{}, fmt.Errorf(
			"%w: %s",
			ErrDrawStateLimitExceeded,
			drawStateLimitDetail("encoded record bytes", len(raw), limits.maxEncodedRecordBytes),
		)
	}

	var record drawStateRecord

	if err := jsonv2.Unmarshal([]byte(raw), &record); err != nil {
		return decodedValkeyDrawStateCandidate{}, errors.New("decode draw state record")
	}

	if record.StoredAt.IsZero() || record.StoredAt.After(now.Add(drawStateMaxFutureSkew)) {
		return decodedValkeyDrawStateCandidate{}, errors.New("stored draw state timestamp is invalid")
	}

	if ttl > 0 && now.Sub(record.StoredAt) > ttl {
		return decodedValkeyDrawStateCandidate{expired: true}, nil
	}

	if err := validateDrawStateRecord(&record, limits); err != nil {
		return decodedValkeyDrawStateCandidate{}, fmt.Errorf("validate draw state record: %w", err)
	}

	return decodedValkeyDrawStateCandidate{
		record:      &record,
		effectiveAt: drawStateEffectiveStoredAt(record.StoredAt, now),
	}, nil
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
