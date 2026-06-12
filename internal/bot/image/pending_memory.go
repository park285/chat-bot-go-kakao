package image

import (
	"context"
	"fmt"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type InMemoryPendingStore struct {
	mu             sync.Mutex
	items          map[string]*PendingRecord
	timers         map[*PendingRecord]expiryTimer
	now            func() time.Time
	scheduleExpiry func(time.Duration, func()) expiryTimer
}

type expiryTimer interface {
	Stop() bool
}

func NewInMemoryPendingStore() *InMemoryPendingStore {
	return &InMemoryPendingStore{
		items:  make(map[string]*PendingRecord),
		timers: make(map[*PendingRecord]expiryTimer),
		now:    time.Now,
		scheduleExpiry: func(delay time.Duration, fn func()) expiryTimer {
			return time.AfterFunc(delay, fn)
		},
	}
}

func (s *InMemoryPendingStore) Store(ctx context.Context, prompt string, meta *MessageMeta) error {
	return s.StoreWithKind(ctx, prompt, parse.CommandAskImage, meta) //nolint:wrapcheck // 같은 저장소의 kind 지정 variant로 위임한다.
}

func (s *InMemoryPendingStore) StoreWithKind(_ context.Context, prompt string, kind parse.CommandKind, meta *MessageMeta) error {
	keys, err := PendingStoreKeys(meta)
	if err != nil {
		return fmt.Errorf("resolve pending image keys: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := s.now()
	s.pruneExpiredLocked(now)

	record := NewPendingRecord(prompt, kind, meta, now)
	recordPtr := &record

	for _, key := range keys {
		if previous := s.items[key]; previous != nil && previous != recordPtr {
			s.removeRecordLocked(previous)
		}

		s.items[key] = recordPtr
	}

	s.scheduleRecordExpiryLocked(recordPtr)

	return nil
}

//nolint:nilnil // bool=false로 미존재를 표현하는 저장소 계약이다.
func (s *InMemoryPendingStore) Take(_ context.Context, meta *MessageMeta) (*PendingQuestion, bool, error) {
	keys, err := PendingTakeScopes(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve pending image scopes: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	s.pruneExpiredLocked(s.now())

	var found *PendingRecord

	for _, key := range keys {
		item, ok := s.items[key]
		if ok && found == nil {
			found = item
		}
	}

	if found == nil {
		return nil, false, nil
	}

	s.removeRecordLocked(found)

	return found.ToQuestion(), true, nil
}

func (s *InMemoryPendingStore) HasKey(key string) bool {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.pruneExpiredLocked(s.now())

	_, ok := s.items[key]

	return ok
}

func (s *InMemoryPendingStore) SetNow(fn func() time.Time) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.now = fn
}

func (s *InMemoryPendingStore) SetExpirySchedulerForTest(schedule func(time.Duration, func()) expiryTimer) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.scheduleExpiry = schedule
}

func (s *InMemoryPendingStore) Close() error {
	if s == nil {
		return nil
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	for record := range s.timers {
		s.stopRecordTimerLocked(record)
	}

	clear(s.items)

	return nil
}

func (s *InMemoryPendingStore) pruneExpiredLocked(now time.Time) {
	expired := make([]*PendingRecord, 0)
	seen := make(map[*PendingRecord]struct{})

	for _, item := range s.items {
		if now.Sub(item.StoredAt) > PendingTTL {
			if _, ok := seen[item]; ok {
				continue
			}

			seen[item] = struct{}{}
			expired = append(expired, item)
		}
	}

	for _, item := range expired {
		s.removeRecordLocked(item)
	}
}

func (s *InMemoryPendingStore) scheduleRecordExpiryLocked(record *PendingRecord) {
	if s.scheduleExpiry == nil {
		return
	}

	timer := s.scheduleExpiry(PendingTTL, func() {
		s.expireRecord(record)
	})
	if timer != nil {
		s.timers[record] = timer
	}
}

func (s *InMemoryPendingStore) expireRecord(record *PendingRecord) {
	if s == nil || record == nil {
		return
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	s.removeRecordLocked(record)
}

func (s *InMemoryPendingStore) removeRecordLocked(record *PendingRecord) {
	for candidate, item := range s.items {
		if item == record {
			delete(s.items, candidate)
		}
	}

	s.stopRecordTimerLocked(record)
}

func (s *InMemoryPendingStore) stopRecordTimerLocked(record *PendingRecord) {
	if timer := s.timers[record]; timer != nil {
		timer.Stop()
	}

	delete(s.timers, record)
}
