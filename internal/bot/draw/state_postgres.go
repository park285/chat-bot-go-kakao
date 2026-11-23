package draw

import (
	"context"
	"crypto/sha256"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"slices"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgtype"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/pgwrite"
)

var errDrawStateDatabase = errors.New("draw state database unavailable")

type PostgresDrawStateStore struct {
	pool   *pgxpool.Pool
	ttl    time.Duration
	logger *slog.Logger
	now    func() time.Time
	limits drawStateLimits
}

var _ StateRepository = (*PostgresDrawStateStore)(nil)

func NewPostgresDrawStateStore(pool *pgxpool.Pool, ttl time.Duration, logger *slog.Logger) *PostgresDrawStateStore {
	if ttl <= 0 {
		ttl = drawStateTTL
	}

	return &PostgresDrawStateStore{pool: pool, ttl: ttl, logger: logger, now: time.Now, limits: defaultDrawStateLimits()}
}

func drawDigest(value string) []byte {
	digest := sha256.Sum256([]byte(value))

	return digest[:]
}

func drawScopeIDs(keys []string) [][]byte {
	ids := make([][]byte, len(keys))
	for i, key := range keys {
		ids[i] = drawDigest(key)
	}

	return ids
}

func (s *PostgresDrawStateStore) Store(ctx context.Context, state *ImageState, meta *types.MessageContext) error {
	if s == nil || s.now == nil {
		return errDrawStateDatabase
	}

	now := s.now()

	prepared, err := prepareDrawStateRecord(state, meta, now, s.ttl, s.limits)
	if err != nil {
		return fmt.Errorf("prepare draw state: %w", err)
	}

	if s.pool == nil {
		return errDrawStateDatabase
	}

	ids := drawScopeIDs(prepared.keys)
	owner := drawDigest(prepared.userKey)

	writeErr := pgwrite.Run(ctx, s.pool, errDrawStateDatabase, func(tx pgx.Tx) error {
		if _, lockErr := tx.Exec(ctx, lockDrawStateSQL); lockErr != nil {
			return lockErr
		}

		admitted := s.now()

		var stale bool

		if readErr := tx.QueryRow(ctx, recentDrawStateExistsSQL, ids, now, admitted).Scan(&stale); readErr != nil {
			return readErr
		}

		if stale {
			return nil
		}

		var usage drawStateUsage

		if readErr := tx.QueryRow(ctx, drawStateUsageSQL,
			ids, owner, admitted).Scan(&usage.records, &usage.encodedBytes, &usage.userRecords, &usage.userBytes); readErr != nil {
			return readErr
		}

		if capacityErr := validateDrawStateCapacity(usage, prepared, s.limits); capacityErr != nil {
			return capacityErr
		}

		expires := now.Add(s.ttl)
		_, writeErr := tx.Exec(ctx, writeDrawStateSQL+` ON CONFLICT (scope_id) DO UPDATE SET
owner_id = excluded.owner_id, payload = excluded.payload, stored_at = excluded.stored_at,
expires_at = excluded.expires_at, valid_until = excluded.valid_until`, ids, owner, prepared.raw, now, expires, expires)

		return writeErr
	}, ErrDrawStateLimitExceeded)
	if writeErr != nil {
		return fmt.Errorf("store draw state: %w", writeErr)
	}

	return nil
}

func (s *PostgresDrawStateStore) Get(ctx context.Context, meta *types.MessageContext) (*ImageState, bool, error) {
	keys, readErr := drawStateKeys(meta)
	if readErr != nil {
		return nil, false, fmt.Errorf("resolve draw state scopes: %w", readErr)
	}

	if s == nil || s.now == nil {
		return nil, false, errDrawStateDatabase
	}

	if err := validateDrawStateTTL(s.ttl, s.limits); err != nil {
		return nil, false, fmt.Errorf("validate draw state TTL: %w", err)
	}

	if s.pool == nil {
		return nil, false, errDrawStateDatabase
	}

	now := s.now()

	rows, readErr := s.pool.Query(ctx, getDrawStateSQL, drawScopeIDs(keys), now)
	if readErr != nil {
		return nil, false, errors.Join(errDrawStateDatabase, ctx.Err())
	}
	defer rows.Close()

	return s.selectStoredState(ctx, rows, keys, now)
}

//nolint:nilnil // nil, false, nil은 유효한 저장 상태가 없음을 뜻한다.
func (s *PostgresDrawStateStore) selectStoredState(ctx context.Context, rows pgx.Rows, keys []string, now time.Time) (*ImageState, bool, error) {
	var (
		found   *drawStateRecord
		foundAt time.Time
		invalid []error
	)

	for rows.Next() {
		var (
			ord int
			raw pgtype.DriverBytes
		)

		if err := rows.Scan(&ord, &raw); err != nil {
			return nil, false, errors.Join(errDrawStateDatabase, ctx.Err())
		}

		record, err := decodeDrawState(raw, now, s.limits)
		if err != nil {
			invalid = append(invalid, err)
			continue
		}

		if now.Sub(record.StoredAt) > s.ttl {
			continue
		}

		if err := validateScopedDrawRecord(record, keys[ord-1], s.limits); err != nil {
			invalid = append(invalid, err)
			continue
		}

		at := drawStateEffectiveStoredAt(record.StoredAt, now)
		if found == nil || at.After(foundAt) {
			found, foundAt = record, at
		}
	}

	if rows.Err() != nil {
		return nil, false, errors.Join(errDrawStateDatabase, ctx.Err())
	}

	if found == nil {
		if len(invalid) != 0 {
			return nil, false, fmt.Errorf("%w: %w", ErrNoValidDrawStateCandidate, errors.Join(invalid...))
		}

		return nil, false, nil
	}

	if len(invalid) != 0 && s.logger != nil {
		s.logger.Warn("draw_state_invalid_candidates_ignored", slog.Int("count", len(invalid)))
	}

	return found.toState(), true, nil
}

func decodeDrawState(raw []byte, now time.Time, limits drawStateLimits) (*drawStateRecord, error) {
	if len(raw) > limits.maxEncodedRecordBytes {
		return nil, ErrDrawStateLimitExceeded
	}

	var record drawStateRecord

	if err := jsonv2.Unmarshal(raw, &record); err != nil || record.StoredAt.IsZero() || record.StoredAt.After(now.Add(drawStateMaxFutureSkew)) {
		return nil, errInvalidDrawState
	}

	return &record, nil
}

func validateScopedDrawRecord(record *drawStateRecord, key string, limits drawStateLimits) error {
	if err := validateDrawStateRecord(record, limits); err != nil {
		return err
	}

	scopes, err := drawStateKeys(drawStateMetaToMessageMeta(record.Meta))
	if err != nil || !slices.Contains(scopes, key) {
		return ErrDrawStateCoordinationKey
	}

	return nil
}

func PruneExpired(ctx context.Context, tx pgx.Tx, limit int) (int64, error) {
	tag, err := tx.Exec(ctx, pruneDrawStateSQL, limit)
	if err != nil {
		return 0, errors.Join(errDrawStateDatabase, ctx.Err())
	}

	return tag.RowsAffected(), nil
}
