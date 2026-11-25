package observed

import (
	"context"
	"crypto/sha256"
	jsonv2 "encoding/json/v2"
	"errors"
	"math"
	"strconv"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/valkeyimport"
)

const observedIndexKey = KeyPrefix + "index"

var errObservedImport = errors.New("observed image import failed: unreadable, unrecognized or inconsistent state")

func refused(phase valkeyimport.Phase, cause error) error {
	return errors.Join(errObservedImport, valkeyimport.Refused(phase, cause))
}

func ImportValkey(ctx context.Context, src valkey.Client, tx pgx.Tx) (int64, error) {
	if src == nil || tx == nil {
		return 0, refused(valkeyimport.SourceLayout, nil)
	}

	if _, err := pgxdb.Exec(ctx, tx, lockObservedStateSQL); err != nil {
		return 0, refused(valkeyimport.DestinationWrite, err)
	}

	index, err := readObservedIndex(ctx, src)
	if err != nil {
		return 0, err
	}

	var ids [][]byte

	err = valkeyimport.Scan(ctx, src, "bot:observed:image:*", func(key string) error {
		if key == observedIndexKey {
			return nil
		}

		ok, copyErr := importObservedKey(ctx, src, tx, key, index)
		if ok {
			id := sha256.Sum256([]byte(key))

			ids = append(ids, id[:])
		}

		return copyErr
	})
	if err != nil {
		return 0, errors.Join(errObservedImport, err)
	}

	staleBefore := time.Now().Add(-TTL).UnixMilli()

	for _, score := range index {
		if score > staleBefore {
			return 0, refused(valkeyimport.SourceIndex, nil)
		}
	}

	var invalid bool

	err = pgxdb.QueryRow(ctx, tx, verifyObservedImportSQL, ids, defaultRecordCapacity).Scan(&invalid)

	if err != nil || invalid {
		return 0, refused(valkeyimport.DestinationVerify, err)
	}

	return int64(len(ids)), nil
}

func readObservedIndex(ctx context.Context, src valkey.Client) (map[string]int64, error) {
	entries, err := src.Do(ctx, src.B().Zrange().Key(observedIndexKey).Min("0").Max(strconv.Itoa(defaultRecordCapacity)).Withscores().Build()).AsZScores()
	if err != nil || len(entries) > defaultRecordCapacity {
		return nil, refused(valkeyimport.SourceIndex, err)
	}

	index := make(map[string]int64, len(entries))
	for _, entry := range entries {
		if entry.Score < 0 || entry.Score >= 1<<53 || entry.Score != math.Trunc(entry.Score) {
			return nil, refused(valkeyimport.SourceIndex, nil)
		}

		index[entry.Member] = int64(entry.Score)
	}

	return index, nil
}

func importObservedKey(ctx context.Context, src valkey.Client, tx pgx.Tx, key string, index map[string]int64) (bool, error) {
	expiryMS, err := src.Do(ctx, src.B().Pexpiretime().Key(key).Build()).AsInt64()
	if err != nil || expiryMS < -2 {
		return false, refused(valkeyimport.SourceExpiry, err)
	}

	if expiryMS == -2 {
		return false, nil
	}

	raw, err := src.Do(ctx, src.B().Get().Key(key).Build()).AsBytes()
	if valkey.IsValkeyNil(err) && valkeyimport.Expired(ctx, src, expiryMS) {
		delete(index, key)

		return false, nil
	}

	score, indexed := index[key]

	if err != nil {
		return false, refused(valkeyimport.SourceRead, err)
	}

	if !indexed {
		return false, refused(valkeyimport.SourceIndex, nil)
	}

	delete(index, key)

	if err := copyObservedRecord(ctx, tx, key, raw, score, expiryMS); err != nil {
		return false, err
	}

	return true, nil
}

func copyObservedRecord(ctx context.Context, tx pgx.Tx, key string, raw []byte, score, expiryMS int64) error {
	var record Record

	now := time.Now()

	if err := jsonv2.Unmarshal(raw, &record); err != nil {
		return refused(valkeyimport.SourceValue, err)
	}

	if err := record.validateScope(key, now); err != nil {
		return refused(valkeyimport.SourceLayout, err)
	}

	if score < record.StoredAt.UnixMilli()-maxImageClockSkew.Milliseconds() || score > now.Add(maxImageClockSkew).UnixMilli() {
		return refused(valkeyimport.SourceExpiry, nil)
	}

	var expiry *time.Time

	if expiryMS >= 0 {
		expiry = new(time.UnixMilli(expiryMS))
	}

	keyBytes := []byte(key)
	valid := record.StoredAt.Add(TTL)

	if _, insertErr := pgxdb.Exec(ctx, tx, importObservedSQL, keyBytes, raw, score, record.StoredAt, expiry, valid); insertErr != nil {
		return refused(valkeyimport.DestinationWrite, insertErr)
	}

	var matches bool

	err := pgxdb.QueryRow(ctx, tx, observedRecordExistsSQL,
		keyBytes, raw, score, record.StoredAt, expiry, valid).Scan(&matches)

	if err != nil || !matches {
		return refused(valkeyimport.DestinationVerify, err)
	}

	return nil
}
