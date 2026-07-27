package draw

import (
	"context"
	"errors"
	"fmt"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type inMemoryDrawStateStore struct {
	mu     sync.Mutex
	items  map[string]*drawStateRecord
	now    func() time.Time
	limits drawStateLimits
}

func newInMemoryDrawStateStore() *inMemoryDrawStateStore {
	return &inMemoryDrawStateStore{
		items:  make(map[string]*drawStateRecord),
		now:    time.Now,
		limits: defaultDrawStateLimits(),
	}
}

func NewInMemoryStateStore() StateRepository {
	return newInMemoryDrawStateStore()
}

func (s *inMemoryDrawStateStore) Store(_ context.Context, state *ImageState, meta *types.MessageContext) error {
	limits := normalizeDrawStateLimits(s.limits)

	prepared, err := prepareDrawStateRecord(state, meta, s.now(), limits.maxTTL, limits)
	if err != nil {
		return fmt.Errorf("prepare draw state record: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := prepared.record.StoredAt
	s.deleteExpiredLocked(now)

	usage, err := s.usageLocked(drawStateReplacementSet(prepared.keys), prepared.userKey, limits)
	if err != nil {
		return fmt.Errorf("measure draw state usage: %w", err)
	}

	if err := validateDrawStateCapacity(usage, prepared, limits); err != nil {
		return fmt.Errorf("validate draw state capacity: %w", err)
	}

	s.storeRecordLocked(prepared.keys, &prepared.record)

	return nil
}

func (s *inMemoryDrawStateStore) deleteExpiredLocked(now time.Time) {
	ttl := normalizeDrawStateLimits(s.limits).maxTTL
	for candidate, item := range s.items {
		if !isTaggedDrawStateKey(candidate) {
			continue
		}

		if now.Sub(item.StoredAt) > ttl {
			delete(s.items, candidate)
		}
	}
}

func (s *inMemoryDrawStateStore) usageLocked(
	replacements map[string]struct{},
	userKey string,
	limits drawStateLimits,
) (drawStateUsage, error) {
	var usage drawStateUsage

	for key, record := range s.items {
		if !isTaggedDrawStateKey(key) {
			continue
		}

		if _, replaced := replacements[key]; replaced {
			continue
		}

		if err := validateDrawStateRecord(record, limits); err != nil {
			return drawStateUsage{}, fmt.Errorf("validate existing draw state %q: %w", key, err)
		}

		encodedBytes, err := encodedDrawStateRecordSize(record, limits)
		if err != nil {
			return drawStateUsage{}, fmt.Errorf("measure existing draw state %q: %w", key, err)
		}

		usage.records++

		usage.encodedBytes += encodedBytes

		recordUserKey := record.userKey
		if recordUserKey == "" {
			recordUserKey = record.Meta.UserID
		}

		if recordUserKey == userKey {
			usage.userRecords++

			usage.userBytes += encodedBytes
		}
	}

	return usage, nil
}

func (s *inMemoryDrawStateStore) storeRecordLocked(keys []string, record *drawStateRecord) {
	for _, key := range keys {
		s.items[key] = record
	}
}

//nolint:nilnil // bool=false로 미존재를 표현하는 저장소 계약이다.
func (s *inMemoryDrawStateStore) Get(_ context.Context, meta *types.MessageContext) (*ImageState, bool, error) {
	keys, err := drawStateLookupScopes(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve draw state scopes: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	limits := normalizeDrawStateLimits(s.limits)
	now := s.now()

	var (
		found   *drawStateRecord
		foundAt time.Time
	)

	invalid := make([]error, 0, len(keys))

	for _, key := range keys {
		item, ok := s.items[key]
		if !ok {
			continue
		}

		if item == nil {
			invalid = append(invalid, errors.New("stored draw state is nil"))

			continue
		}

		if item.StoredAt.IsZero() || item.StoredAt.After(now.Add(drawStateMaxFutureSkew)) {
			invalid = append(invalid, errors.New("stored draw state timestamp is invalid"))

			continue
		}

		if now.Sub(item.StoredAt) > limits.maxTTL {
			delete(s.items, key)

			continue
		}

		if err := validateDrawStateRecord(item, limits); err != nil {
			invalid = append(invalid, fmt.Errorf("validate stored draw state: %w", err))

			continue
		}

		if _, err := encodedDrawStateRecordSize(item, limits); err != nil {
			invalid = append(invalid, fmt.Errorf("validate stored draw state size: %w", err))

			continue
		}

		effectiveAt := drawStateEffectiveStoredAt(item.StoredAt, now)
		if found == nil || effectiveAt.After(foundAt) {
			found = item
			foundAt = effectiveAt
		}
	}

	if found == nil {
		if len(invalid) > 0 {
			return nil, false, fmt.Errorf("%w: %w", ErrNoValidDrawStateCandidate, errors.Join(invalid...))
		}

		return nil, false, nil
	}

	return found.toState(), true, nil
}
