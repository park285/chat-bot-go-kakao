package audit

import (
	"context"
	"errors"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/valkeyimport"
)

func ImportValkey(ctx context.Context, src valkey.Client, tx pgx.Tx) (int64, error) {
	if src == nil || tx == nil {
		return 0, errors.New("audit import requires source and transaction")
	}

	var occupied bool

	if err := pgxdb.QueryRow(ctx, tx, adminAuditExistsSQL).Scan(&occupied); err != nil || occupied {
		return 0, errors.New("audit import requires empty destination")
	}

	until, err := src.Do(ctx, src.B().Pexpiretime().Key(DefaultAuditLogKey).Build()).AsInt64()
	if err != nil || until < -2 {
		return 0, errors.New("read audit source expiry")
	}

	if until == -2 {
		return 0, nil
	}

	var expiry *time.Time

	if until >= 0 {
		expiry = new(time.UnixMilli(until).UTC())
	}

	n, err := src.Do(ctx, src.B().Llen().Key(DefaultAuditLogKey).Build()).AsInt64()
	if err != nil {
		return 0, errors.New("read audit source length")
	}

	if err := copyAuditPages(ctx, src, tx, n, expiry); err != nil {
		return 0, err
	}

	return verifyAuditImport(ctx, src, tx, n, until, expiry)
}

func copyAuditPages(ctx context.Context, src valkey.Client, tx pgx.Tx, n int64, expiry *time.Time) error {
	for start := int64(0); start < n; start += AuditListChunkSize {
		end := min(start+AuditListChunkSize, n)

		values, err := src.Do(ctx, src.B().Lrange().Key(DefaultAuditLogKey).Start(start).Stop(end-1).Build()).AsStrSlice()
		if err != nil {
			return errors.New("read audit source page")
		}

		if len(values) == 0 {
			break
		}

		if int64(len(values)) != end-start {
			return errors.New("audit source length changed")
		}

		for i, raw := range values {
			_, created, ok := decodeAuditValue(raw)
			if !ok {
				return errors.New("invalid legacy audit entry")
			}

			var verified bool

			err := pgxdb.QueryRow(ctx, tx, importAdminAuditSQL,
				-start-int64(i), created.Format(utcInstant), []byte(raw), expiry).Scan(&verified)

			if err != nil || !verified {
				return errors.New("copy and verify legacy audit entry")
			}
		}
	}

	return nil
}

func verifyAuditImport(ctx context.Context, src valkey.Client, tx pgx.Tx, n, until int64, expiry *time.Time) (int64, error) {
	finalExpiry, err := src.Do(ctx, src.B().Pexpiretime().Key(DefaultAuditLogKey).Build()).AsInt64()
	if err != nil {
		return 0, errors.New("verify audit source expiry")
	}

	if finalExpiry == -2 && valkeyimport.Expired(ctx, src, until) {
		if _, discardErr := pgxdb.Exec(ctx, tx, deleteAdminAuditByExpirySQL, expiry); discardErr != nil {
			return 0, errors.New("discard expired audit import")
		}

		return 0, nil
	}

	finalLength, err := src.Do(ctx, src.B().Llen().Key(DefaultAuditLogKey).Build()).AsInt64()

	var copied int64

	if err != nil || finalLength != n || finalExpiry != until || pgxdb.QueryRow(ctx, tx, countAdminAuditSQL).Scan(&copied) != nil || copied != n || n == 0 {
		return 0, errors.New("audit import verification failed")
	}

	return copied, nil
}
