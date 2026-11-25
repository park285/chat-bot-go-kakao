package session

import (
	"context"
	"errors"
	"math"
	"strconv"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/pgwrite"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/valkeyimport"
)

const (
	indexPrefix  = "chatbot:session-index:"
	activePrefix = "chatbot:active-session:"
	pinPrefix    = "chatbot:session-pinned:"
)

var (
	errCatalogImport        = errors.New("session catalog source or destination lineage mismatch")
	errCatalogSourceExpired = errors.New("session catalog source expired during import")
)

type catalogImportCount struct {
	total   int64
	expires map[int64]int64
}

func (c *catalogImportCount) add(count int, expiry *time.Time) {
	c.total += int64(count)

	if expiry != nil {
		if c.expires == nil {
			c.expires = make(map[int64]int64)
		}

		c.expires[expiry.UnixMilli()] += int64(count)
	}
}

func (c *catalogImportCount) live(now time.Time) int64 {
	count := c.total
	for ms, n := range c.expires {
		if ms <= now.UnixMilli() {
			count -= n
		}
	}

	return count
}

func ImportValkey(ctx context.Context, src valkey.Client, tx pgx.Tx) (int64, error) {
	if src == nil || tx == nil {
		return 0, errors.New("session catalog import requires a source and transaction")
	}

	var verify bool

	if err := pgxdb.QueryRow(ctx, tx, catalogStateExistsSQL).Scan(&verify); err != nil {
		return 0, errCatalogImport
	}

	var counts [3]catalogImportCount

	for i, prefix := range [...]string{indexPrefix, activePrefix, pinPrefix} {
		err := valkeyimport.Scan(ctx, src, prefix+"*", func(key string) error {
			return counts[i].copyKey(ctx, src, tx, prefix, key, verify)
		})
		if err != nil {
			return 0, errors.New("read or import session catalog source failed")
		}
	}

	var (
		now    time.Time
		actual [3]int64
	)

	err := pgxdb.QueryRow(ctx, tx, catalogImportCountsSQL).Scan(&now, &actual[0], &actual[1], &actual[2])
	if err != nil {
		return 0, errors.New("verify session catalog import failed")
	}

	var total int64

	for i := range counts {
		if counts[i].live(now) != actual[i] {
			return 0, errCatalogImport
		}

		total += counts[i].total
	}

	return total, nil
}

func catalogOwner(key, prefix string) (string, string, bool) {
	scope, ok := strings.CutPrefix(key, prefix+"{")
	room, user, split := strings.Cut(scope, "}:")

	return room, user, ok && split && room != "" && user != "" && !strings.Contains(user, "}:") && room == strings.TrimSpace(room) && user == strings.TrimSpace(user)
}

func (c *catalogImportCount) copyKey(ctx context.Context, src valkey.Client, tx pgx.Tx, prefix, key string, verify bool) error {
	ms, copyErr := src.Do(ctx, src.B().Pexpiretime().Key(key).Build()).AsInt64()
	if copyErr != nil || ms < -2 {
		return errCatalogImport
	}

	if ms == -2 {
		return nil
	}

	var expiry *time.Time

	if ms >= 0 {
		expiry = new(time.UnixMilli(ms).UTC())
	}

	var copied int

	copyErr = pgwrite.Savepoint(ctx, tx, func(sub pgx.Tx) error {
		var readErr error

		if prefix == indexPrefix {
			copied, readErr = importSessionIndex(ctx, src, sub, key, expiry, verify)
		} else {
			copied = 1
			readErr = importSessionMarker(ctx, src, sub, prefix, key, expiry, verify)
		}

		final, err := src.Do(ctx, src.B().Pexpiretime().Key(key).Build()).AsInt64()
		if err != nil {
			return errCatalogImport
		}

		if final == -2 && valkeyimport.Expired(ctx, src, ms) {
			return errCatalogSourceExpired
		}

		if final != ms {
			return errCatalogImport
		}

		return readErr
	})

	if errors.Is(copyErr, errCatalogSourceExpired) {
		return nil
	}

	if copyErr != nil {
		return errCatalogImport
	}

	c.add(copied, expiry)

	return nil
}

func importSessionMarker(ctx context.Context, src valkey.Client, tx pgx.Tx, prefix, key string, expiry *time.Time, verify bool) error {
	value, err := src.Do(ctx, src.B().Get().Key(key).Build()).ToString()
	if err != nil {
		return errCatalogImport
	}

	if prefix == pinPrefix {
		return importSessionPin(ctx, tx, key, value, expiry, verify)
	}

	return importActiveMarker(ctx, tx, key, value, expiry, verify)
}

func importSessionPin(ctx context.Context, tx pgx.Tx, key, value string, expiry *time.Time, verify bool) error {
	sid, ok := strings.CutPrefix(key, pinPrefix+"{")
	sid, end := strings.CutSuffix(sid, "}")

	if !ok || !end || !ValidateSessionID(sid) || value != "1" {
		return errCatalogImport
	}

	var (
		stored *time.Time
		row    pgx.Row
	)

	if verify {
		row = pgxdb.QueryRow(ctx, tx, selectPinExpirySQL, sid)
	} else {
		row = pgxdb.QueryRow(ctx, tx, importPinExpirySQL, sid, expiry)
	}

	err := row.Scan(&stored)
	if err != nil || (stored == nil) != (expiry == nil) || (stored != nil && !stored.Equal(*expiry)) {
		return errCatalogImport
	}

	return nil
}

func importActiveMarker(ctx context.Context, tx pgx.Tx, key, value string, expiry *time.Time, verify bool) error {
	room, user, ok := catalogOwner(key, activePrefix)
	if !ok || !ValidateSessionID(value) {
		return errCatalogImport
	}

	if !verify {
		if _, err := pgxdb.Exec(ctx, tx, importActiveMarkerSQL, room, user, value, expiry); err != nil {
			return errCatalogImport
		}
	}

	var matched bool

	if err := pgxdb.QueryRow(ctx, tx, activeMarkerExistsSQL, room, user, value, expiry).Scan(&matched); err != nil || !matched {
		return errCatalogImport
	}

	return nil
}

func importSessionIndex(ctx context.Context, src valkey.Client, tx pgx.Tx, key string, expiry *time.Time, verify bool) (int, error) {
	room, user, ok := catalogOwner(key, indexPrefix)
	if !ok {
		return 0, errCatalogImport
	}

	const page = 256

	for offset := 0; ; offset += page {
		scores, err := src.Do(ctx, src.B().Zrange().Key(key).Min(strconv.Itoa(offset)).Max(strconv.Itoa(offset+page-1)).Withscores().Build()).AsZScores()
		if err != nil {
			return 0, errCatalogImport
		}

		if len(scores) > 0 {
			if err := importScores(ctx, tx, room, user, expiry, scores, verify); err != nil {
				return 0, err
			}
		}

		if len(scores) < page {
			return offset + len(scores), nil
		}
	}
}

func importScores(ctx context.Context, tx pgx.Tx, room, user string, expiry *time.Time, scores []valkey.ZScore, verify bool) error {
	ids := make([]string, len(scores))
	values := make([]float64, len(scores))

	for i, score := range scores {
		if !ValidateSessionID(score.Member) || math.IsNaN(score.Score) || math.IsInf(score.Score, 0) {
			return errCatalogImport
		}

		ids[i], values[i] = score.Member, score.Score
	}

	if !verify {
		if _, err := pgxdb.Exec(ctx, tx, importCatalogScoresSQL, room, user, expiry, ids, values); err != nil {
			return errCatalogImport
		}
	}

	var matches int

	err := pgxdb.QueryRow(ctx, tx, countImportedScoresSQL, room, user, expiry, ids, values).Scan(&matches)

	if err != nil || matches != len(scores) {
		return errCatalogImport
	}

	return nil
}
