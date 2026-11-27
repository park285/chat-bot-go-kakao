package draw

import (
	"context"
	"crypto/sha256"
	"database/sql"
	"encoding/hex"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"slices"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var errDrawStateDatabase = errors.New("draw state database unavailable")

type DrawStateStore struct {
	db     *statedb.DB
	ttl    time.Duration
	logger *slog.Logger
	now    func() time.Time
	limits drawStateLimits
}

var _ StateRepository = (*DrawStateStore)(nil)

func NewDrawStateStore(db *statedb.DB, ttl time.Duration, logger *slog.Logger) *DrawStateStore {
	if ttl <= 0 {
		ttl = drawStateTTL
	}

	return &DrawStateStore{db: db, ttl: ttl, logger: logger, now: time.Now, limits: defaultDrawStateLimits()}
}

func drawDigest(value string) []byte {
	digest := sha256.Sum256([]byte(value))

	return digest[:]
}

func drawScopeIDs(keys []string) (string, error) {
	ids := make([]string, len(keys))
	for i, key := range keys {
		ids[i] = hex.EncodeToString(drawDigest(key))
	}

	encoded, err := jsonv2.Marshal(ids)
	if err != nil {
		return "", fmt.Errorf("encode draw state scopes: %w", err)
	}

	return string(encoded), nil
}

func (s *DrawStateStore) Store(ctx context.Context, state *ImageState, meta *types.MessageContext) error {
	if s == nil || s.now == nil {
		return errDrawStateDatabase
	}

	now := s.now()

	prepared, err := prepareDrawStateRecord(state, meta, now, s.ttl, s.limits)
	if err != nil {
		return fmt.Errorf("prepare draw state: %w", err)
	}

	if s.db == nil {
		return errDrawStateDatabase
	}

	ids, err := drawScopeIDs(prepared.keys)
	if err != nil {
		return err
	}

	owner := drawDigest(prepared.userKey)

	writeErr := statedb.Run(ctx, s.db, errDrawStateDatabase, func(tx *statedb.Tx) error {
		admitted := s.now().UnixMilli()

		var stale bool

		if readErr := tx.QueryRowContext(ctx, recentDrawStateExistsSQL, ids, now.UnixMilli(), admitted).Scan(&stale); readErr != nil {
			return fmt.Errorf("read recent draw state: %w", readErr)
		}

		if stale {
			return nil
		}

		var usage drawStateUsage

		if readErr := tx.QueryRowContext(ctx, drawStateUsageSQL,
			ids, owner, admitted).Scan(&usage.records, &usage.encodedBytes, &usage.userRecords, &usage.userBytes); readErr != nil {
			return fmt.Errorf("read draw state usage: %w", readErr)
		}

		if capacityErr := validateDrawStateCapacity(usage, prepared, s.limits); capacityErr != nil {
			return capacityErr
		}

		expires := now.Add(s.ttl).UnixMilli()
		if _, execErr := tx.ExecContext(ctx, upsertDrawStateSQL, ids, owner, prepared.raw, now.UnixMilli(), expires, expires); execErr != nil {
			return fmt.Errorf("upsert draw state: %w", execErr)
		}

		return nil
	}, ErrDrawStateLimitExceeded)
	if writeErr != nil {
		return fmt.Errorf("store draw state: %w", writeErr)
	}

	return nil
}

func (s *DrawStateStore) Get(ctx context.Context, meta *types.MessageContext) (*ImageState, bool, error) {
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

	if s.db == nil {
		return nil, false, errDrawStateDatabase
	}

	now := s.now()

	ids, err := drawScopeIDs(keys)
	if err != nil {
		return nil, false, err
	}

	rows, readErr := s.db.Reader().QueryContext(ctx, getDrawStateSQL, ids, now.UnixMilli())
	if readErr != nil {
		return nil, false, errors.Join(errDrawStateDatabase, ctx.Err())
	}
	defer rows.Close()

	return s.selectStoredState(ctx, rows, keys, now)
}

//nolint:nilnil // nil, false, nil은 유효한 저장 상태가 없음을 뜻한다.
func (s *DrawStateStore) selectStoredState(ctx context.Context, rows *sql.Rows, keys []string, now time.Time) (*ImageState, bool, error) {
	var (
		found   *drawStateRecord
		foundAt time.Time
		invalid []error
	)

	for rows.Next() {
		var (
			ord int
			raw []byte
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

func PruneExpired(ctx context.Context, tx *statedb.Tx, limit int) (int64, error) {
	result, err := tx.ExecContext(ctx, pruneDrawStateSQL, limit, tx.NowMS())
	if err != nil {
		return 0, errors.Join(errDrawStateDatabase, ctx.Err())
	}

	affected, err := result.RowsAffected()
	if err != nil {
		return 0, errors.Join(errDrawStateDatabase, err)
	}

	return affected, nil
}
