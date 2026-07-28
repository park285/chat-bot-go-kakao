package draw

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var errDrawStateBackendUnavailable = errors.New("draw state backend unavailable")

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
	if s == nil || s.client == nil {
		return errDrawStateBackendUnavailable
	}

	limits := normalizeDrawStateLimits(s.limits)

	prepared, err := prepareDrawStateRecord(state, meta, s.now(), s.ttl, limits)
	if err != nil {
		return fmt.Errorf("prepare draw state record: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	usage, err := s.currentUsage(ctx, drawStateReplacementSet(prepared.keys), prepared.userKey, limits)
	if err != nil {
		return fmt.Errorf("measure draw state usage: %w", err)
	}

	if err := validateDrawStateCapacity(usage, prepared, limits); err != nil {
		return fmt.Errorf("validate draw state capacity: %w", err)
	}

	if err := s.storeEncodedRecord(ctx, prepared.keys, string(prepared.raw)); err != nil {
		return fmt.Errorf("store encoded draw state record: %w", err)
	}

	return nil
}

func (s *ValkeyDrawStateStore) currentUsage(
	ctx context.Context,
	replacements map[string]struct{},
	userKey string,
	limits drawStateLimits,
) (drawStateUsage, error) {
	keys, err := s.scanStateKeys(ctx, replacements, limits)
	if err != nil {
		return drawStateUsage{}, fmt.Errorf("scan draw state keys: %w", err)
	}

	if len(keys) == 0 {
		return drawStateUsage{}, nil
	}

	commands := make([]valkey.Completed, 0, len(keys))
	for _, key := range keys {
		commands = append(commands, s.client.B().Strlen().Key(key).Build())
	}

	values := s.client.DoMulti(ctx, commands...)
	if len(values) != len(keys) {
		return drawStateUsage{}, fmt.Errorf("draw state usage response count %d, want %d", len(values), len(keys))
	}

	encodedUserKey := escapeDrawStateKeyPart(userKey)

	var usage drawStateUsage

	for i := range keys {
		rawBytes, rawErr := values[i].AsInt64()
		if rawErr != nil {
			return drawStateUsage{}, fmt.Errorf("measure draw state usage record %q: %w", keys[i], rawErr)
		}

		if rawBytes == 0 {
			continue
		}

		if rawBytes > int64(limits.maxEncodedRecordBytes) {
			return drawStateUsage{}, fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("existing encoded record bytes", int(rawBytes), limits.maxEncodedRecordBytes))
		}

		usage.records++

		usage.encodedBytes += int(rawBytes)

		if drawStateKeyUserPart(keys[i]) == encodedUserKey {
			usage.userRecords++

			usage.userBytes += int(rawBytes)
		}
	}

	return usage, nil
}

func drawStateKeyUserPart(key string) string {
	separator := strings.LastIndexByte(key, ':')
	if separator < 0 || separator == len(key)-1 {
		return ""
	}

	return key[separator+1:]
}

func (s *ValkeyDrawStateStore) scanStateKeys(
	ctx context.Context,
	replacements map[string]struct{},
	limits drawStateLimits,
) ([]string, error) {
	seen := make(map[string]struct{}, limits.maxRecords)
	keys := make([]string, 0, limits.maxRecords)

	nodes := s.client.Nodes()
	if len(nodes) == 0 {
		nodes = map[string]valkey.Client{"default": s.client}
	}

	for nodeName, client := range nodes {
		var cursor uint64

		for {
			scan, err := client.Do(ctx, client.B().Scan().Cursor(cursor).Match(drawStateKeyPrefix+"*").Count(128).Build()).AsScanEntry()
			if err != nil {
				return nil, fmt.Errorf("scan draw state records on node %q: %w", nodeName, err)
			}

			for _, key := range scan.Elements {
				if !isTaggedDrawStateKey(key) {
					continue
				}

				if _, replaced := replacements[key]; replaced {
					continue
				}

				if _, duplicate := seen[key]; duplicate {
					continue
				}

				seen[key] = struct{}{}
				keys = append(keys, key)

				if len(keys) > limits.maxRecords {
					return nil, fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("existing global record count", len(keys), limits.maxRecords))
				}
			}

			cursor = scan.Cursor
			if cursor == 0 {
				break
			}
		}
	}

	return keys, nil
}

func (s *ValkeyDrawStateStore) storeEncodedRecord(ctx context.Context, keys []string, raw string) error {
	if err := s.client.Dedicated(func(client valkey.DedicatedClient) error {
		if bindErr := bindDrawStateTransaction(ctx, client, s.client.Mode(), keys); bindErr != nil {
			return fmt.Errorf("bind dedicated draw state transaction: %w", bindErr)
		}

		return storeDrawStateTransaction(ctx, client, keys, raw, s.ttl)
	}); err != nil {
		return fmt.Errorf("run draw state transaction on dedicated connection: %w", err)
	}

	return nil
}

func bindDrawStateTransaction(
	ctx context.Context,
	client valkey.DedicatedClient,
	mode valkey.ClientMode,
	keys []string,
) error {
	bindingKey := drawStateClusterBindingKey(mode, keys)
	if bindingKey == "" {
		return nil
	}

	if err := client.Do(ctx, client.B().Exists().Key(bindingKey).Build()).Error(); err != nil {
		return fmt.Errorf("bind draw state transaction to key %q: %w", bindingKey, err)
	}

	return nil
}

func drawStateClusterBindingKey(mode valkey.ClientMode, keys []string) string {
	if mode != valkey.ClientModeCluster || len(keys) == 0 {
		return ""
	}

	return keys[0]
}

//nolint:nilnil // bool=false는 미존재를 뜻하고 내부 저장소 타입은 내부 계약으로만 소비된다.
func (s *ValkeyDrawStateStore) Get(ctx context.Context, meta *types.MessageContext) (*ImageState, bool, error) {
	keys, err := drawStateLookupScopes(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve draw state scopes: %w", err)
	}

	if s == nil || s.client == nil {
		return nil, false, errDrawStateBackendUnavailable
	}

	limits := normalizeDrawStateLimits(s.limits)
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

	if err := json.Unmarshal([]byte(raw), &record); err != nil {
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

	record.encodedBytes = len(raw)
	record.userKey = strings.TrimSpace(record.Meta.UserID)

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
