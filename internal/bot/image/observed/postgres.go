package observed

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/pgwrite"
)

var errObservedBackendUnavailable = errors.New("observed image backend unavailable")

type PostgresStore struct {
	pool       *pgxpool.Pool
	ttl        time.Duration
	now        func() time.Time
	maxRecords int
}

var _ Repository = (*PostgresStore)(nil)

func NewPostgresStore(pool *pgxpool.Pool, ttl time.Duration) *PostgresStore {
	if ttl <= 0 {
		ttl = TTL
	}

	return &PostgresStore{pool: pool, ttl: ttl, now: time.Now, maxRecords: defaultRecordCapacity}
}

func (s *PostgresStore) SetNow(fn func() time.Time) {
	s.now = fn
}

func (s *PostgresStore) StoreSources(ctx context.Context, meta *types.MessageContext, sources []media.ImageSource) error {
	key, err := StoreKey(meta)
	if err != nil {
		return fmt.Errorf("resolve observed image key: %w", err)
	}

	if s == nil || s.pool == nil {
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

	writeErr := pgwrite.Run(ctx, s.pool, errObservedBackendUnavailable, func(tx pgx.Tx) error {
		if _, err := pgxdb.Exec(ctx, tx, lockObservedStateSQL); err != nil {
			return err
		}

		expires := now.Add(s.ttl)
		if _, err := pgxdb.Exec(ctx, tx, upsertObservedSQL, []byte(key), raw, now.UnixMilli(), now, expires, expires); err != nil {
			return err
		}

		_, err := pgxdb.Exec(ctx, tx, trimObservedSourcesSQL, s.now(), s.maxRecords)

		return err
	})
	if writeErr != nil {
		return fmt.Errorf("store observed image: %w", writeErr)
	}

	return nil
}

func (s *PostgresStore) GetSources(ctx context.Context, meta *types.MessageContext) ([]media.ImageSource, bool, error) {
	key, err := LookupKey(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve observed image lookup key: %w", err)
	}

	if s == nil || s.pool == nil {
		return nil, false, errObservedBackendUnavailable
	}

	var raw []byte

	now := s.now()

	err = pgxdb.QueryRow(ctx, s.pool, getObservedSourcesSQL, []byte(key), now).Scan(&raw)

	if errors.Is(err, pgx.ErrNoRows) {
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

func PruneExpired(ctx context.Context, tx pgx.Tx, limit int) (int64, error) {
	tag, err := pgxdb.Exec(ctx, tx, pruneObservedSQL, limit)
	if err != nil {
		return 0, errors.Join(errObservedBackendUnavailable, ctx.Err())
	}

	return tag.RowsAffected(), nil
}
