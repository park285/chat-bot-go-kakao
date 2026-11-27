package observed

import (
	"context"
	"crypto/sha256"
	"database/sql"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var errObservedBackendUnavailable = errors.New("observed image backend unavailable")

type StateStore struct {
	db         *statedb.DB
	ttl        time.Duration
	now        func() time.Time
	maxRecords int
}

var _ Repository = (*StateStore)(nil)

func NewStateStore(db *statedb.DB, ttl time.Duration) *StateStore {
	if ttl <= 0 {
		ttl = TTL
	}

	return &StateStore{db: db, ttl: ttl, now: time.Now, maxRecords: defaultRecordCapacity}
}

func (s *StateStore) SetNow(fn func() time.Time) {
	s.now = fn
}

func scopeID(key string) []byte {
	digest := sha256.Sum256([]byte(key))

	return digest[:]
}

func (s *StateStore) StoreSources(ctx context.Context, meta *types.MessageContext, sources []media.ImageSource) error {
	key, err := StoreKey(meta)
	if err != nil {
		return fmt.Errorf("resolve observed image key: %w", err)
	}

	if s == nil || s.db == nil {
		return errObservedBackendUnavailable
	}

	now := s.now()

	record, err := NewSourceRecord(sources, meta, now)
	if err != nil {
		return fmt.Errorf("create observed image record: %w", err)
	}

	raw, err := jsonv2.Marshal(record)
	if err != nil {
		return errors.New("encode observed image record")
	}

	writeErr := statedb.Run(ctx, s.db, errObservedBackendUnavailable, func(tx *statedb.Tx) error {
		expires := now.Add(s.ttl).UnixMilli()
		if _, err := tx.ExecContext(ctx, upsertObservedSQL, []byte(key), scopeID(key), raw, now.UnixMilli(), now.UnixMilli(), expires, expires); err != nil {
			return fmt.Errorf("upsert observed image: %w", err)
		}

		if _, err := tx.ExecContext(ctx, trimObservedSourcesSQL, s.now().UnixMilli(), s.maxRecords); err != nil {
			return fmt.Errorf("trim observed images: %w", err)
		}

		return nil
	})
	if writeErr != nil {
		return fmt.Errorf("store observed image: %w", writeErr)
	}

	return nil
}

func (s *StateStore) GetSources(ctx context.Context, meta *types.MessageContext) ([]media.ImageSource, bool, error) {
	key, err := LookupKey(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve observed image lookup key: %w", err)
	}

	if s == nil || s.db == nil {
		return nil, false, errObservedBackendUnavailable
	}

	var raw []byte

	now := s.now()

	err = s.db.Reader().QueryRowContext(ctx, getObservedSourcesSQL, scopeID(key), now.UnixMilli()).Scan(&raw)

	if errors.Is(err, sql.ErrNoRows) {
		return nil, false, nil
	}

	if err != nil {
		return nil, false, errors.Join(errObservedBackendUnavailable, ctx.Err())
	}

	var record Record

	if err := jsonv2.Unmarshal(raw, &record); err != nil {
		return nil, false, media.ErrInvalidImageSource
	}

	if err := record.validateScope(key, now); err != nil {
		return nil, false, fmt.Errorf("decode observed image sources: %w", err)
	}

	if now.Sub(record.StoredAt) > s.ttl {
		return nil, false, nil
	}

	return record.Sources, true, nil
}

func PruneExpired(ctx context.Context, tx *statedb.Tx, limit int) (int64, error) {
	result, err := tx.ExecContext(ctx, pruneObservedSQL, limit, tx.NowMS())
	if err != nil {
		return 0, errors.Join(errObservedBackendUnavailable, ctx.Err())
	}

	affected, err := result.RowsAffected()
	if err != nil {
		return 0, errors.Join(errObservedBackendUnavailable, err)
	}

	return affected, nil
}
