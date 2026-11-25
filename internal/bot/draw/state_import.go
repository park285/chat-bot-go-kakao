package draw

import (
	"context"
	"errors"
	"math"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/valkeyimport"
)

var errDrawImport = errors.New("draw image import failed: unreadable, unrecognized or inconsistent state")

func ImportValkey(ctx context.Context, src valkey.Client, tx pgx.Tx) (int64, error) {
	if src == nil || tx == nil {
		return 0, errDrawImport
	}

	if _, err := pgxdb.Exec(ctx, tx, lockDrawStateSQL); err != nil {
		return 0, errors.Join(errDrawImport, ctx.Err())
	}

	index, copyErr := readDrawImportIndex(ctx, src)
	if copyErr != nil {
		return 0, errors.Join(errDrawImport, ctx.Err())
	}

	var ids [][]byte

	copyErr = valkeyimport.Scan(ctx, src, drawStateKeyPrefix+"*", func(key string) error {
		switch key {
		case drawStateKeyPrefix + "index:expiry", drawStateKeyPrefix + "index:bytes", drawStateKeyPrefix + "index:ready":
			return nil
		}

		id, err := importDrawKey(ctx, src, tx, key, index)
		if err == nil && id != nil {
			ids = append(ids, id)
		}

		return err
	})
	if copyErr != nil {
		return 0, errors.Join(errDrawImport, ctx.Err())
	}

	nowMS := float64(time.Now().UnixMilli())

	for _, entry := range index {
		if entry.until > nowMS {
			return 0, errDrawImport
		}
	}

	var invalid bool

	copyErr = pgxdb.QueryRow(ctx, tx, verifyDrawImportSQL, ids, drawStateMaxUserRecords,
		drawStateMaxUserEncodedBytes, drawStateMaxRecords, drawStateMaxTotalEncodedBytes).Scan(&invalid)

	if copyErr != nil || invalid {
		return 0, errors.Join(errDrawImport, ctx.Err())
	}

	return int64(len(ids)), nil
}

type drawImportIndexEntry struct {
	size  int64
	until float64
}

//nolint:nilnil // 모든 인덱스 키가 없는 이전 설치는 nil map으로 구분한다.
func readDrawImportIndex(ctx context.Context, src valkey.Client) (map[string]drawImportIndexEntry, error) {
	b := src.B()
	marker, indexErr := src.Do(ctx, b.Get().Key(drawStateKeyPrefix+"index:ready").Build()).ToString()

	if valkey.IsValkeyNil(indexErr) {
		n, err := src.Do(ctx, b.Exists().Key(drawStateKeyPrefix+"index:bytes", drawStateKeyPrefix+"index:expiry").Build()).AsInt64()
		if err != nil || n != 0 {
			return nil, errDrawImport
		}

		return nil, nil
	}

	if indexErr != nil || marker != "1" {
		return nil, errDrawImport
	}

	sizes, indexErr := src.Do(ctx, b.Hgetall().Key(drawStateKeyPrefix+"index:bytes").Build()).AsIntMap()
	if indexErr != nil {
		return nil, errDrawImport
	}

	expiries, indexErr := src.Do(ctx, b.Zrange().Key(drawStateKeyPrefix+"index:expiry").Min("0").Max("-1").Withscores().Build()).AsZScores()
	if indexErr != nil || len(expiries) != len(sizes) {
		return nil, errDrawImport
	}

	index := make(map[string]drawImportIndexEntry, len(sizes))

	for _, item := range expiries {
		size, ok := sizes[item.Member]
		if !ok || !isTaggedDrawStateKey(item.Member) || !validDrawIndexEntry(size, item.Score) {
			return nil, errDrawImport
		}

		index[item.Member] = drawImportIndexEntry{size: size, until: item.Score}
	}

	return index, nil
}

func validDrawIndexEntry(size int64, expiry float64) bool {
	return size > 0 && size <= drawStateMaxEncodedRecordBytes && expiry >= 0 && expiry == math.Trunc(expiry) && (expiry < 1<<53 || math.IsInf(expiry, 1))
}

func importDrawKey(ctx context.Context, src valkey.Client, tx pgx.Tx, key string, index map[string]drawImportIndexEntry) ([]byte, error) {
	expiryMS, err := src.Do(ctx, src.B().Pexpiretime().Key(key).Build()).AsInt64()
	if err != nil || expiryMS < -2 {
		return nil, errDrawImport
	}

	if expiryMS == -2 {
		return nil, nil
	}

	if !isTaggedDrawStateKey(key) {
		return nil, errDrawImport
	}

	size, err := src.Do(ctx, src.B().Strlen().Key(key).Build()).AsInt64()
	if err != nil || size > drawStateMaxEncodedRecordBytes {
		return nil, errDrawImport
	}

	raw, err := src.Do(ctx, src.B().Get().Key(key).Build()).AsBytes()
	if valkey.IsValkeyNil(err) && valkeyimport.Expired(ctx, src, expiryMS) {
		delete(index, key)

		return nil, nil
	}

	if err != nil || int64(len(raw)) != size {
		return nil, errDrawImport
	}

	if index != nil {
		entry, ok := index[key]
		if !ok || entry.size != size || (expiryMS == -1) != math.IsInf(entry.until, 1) ||
			(expiryMS >= 0 && math.Abs(entry.until-float64(expiryMS)) > float64(drawStateMaxFutureSkew.Milliseconds())) {
			return nil, errDrawImport
		}

		delete(index, key)
	}

	return copyDrawAlias(ctx, tx, key, raw, expiryMS)
}

func copyDrawAlias(ctx context.Context, tx pgx.Tx, key string, raw []byte, expiryMS int64) ([]byte, error) {
	record, err := decodeDrawState(raw, time.Now(), defaultDrawStateLimits())
	if err != nil || validateScopedDrawRecord(record, key, defaultDrawStateLimits()) != nil {
		return nil, errDrawImport
	}

	var expiry *time.Time

	if expiryMS >= 0 {
		expiry = new(time.UnixMilli(expiryMS))
	}

	id := drawDigest(key)
	owner := drawDigest(strings.TrimSpace(record.Meta.UserID))
	valid := record.StoredAt.Add(drawStateTTL)

	if _, insertErr := pgxdb.Exec(ctx, tx, importDrawStateSQL, [][]byte{id}, owner, raw, record.StoredAt, expiry, valid); insertErr != nil {
		return nil, errDrawImport
	}

	var matches bool

	err = pgxdb.QueryRow(ctx, tx, drawAliasExistsSQL, id, owner, raw, record.StoredAt, expiry, valid).Scan(&matches)

	if err != nil || !matches {
		return nil, errDrawImport
	}

	return id, nil
}
