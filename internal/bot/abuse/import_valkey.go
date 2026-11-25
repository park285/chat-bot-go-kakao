package abuse

import (
	"context"
	"errors"
	"fmt"
	"strconv"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/valkeyimport"
)

func ImportValkey(ctx context.Context, src valkey.Client, tx pgx.Tx) (int64, error) {
	if src == nil || tx == nil {
		return 0, errors.New("abuse import requires source and transaction")
	}

	var occupied bool

	if err := pgxdb.QueryRow(ctx, tx, abuseStateExistsSQL).Scan(&occupied); err != nil || occupied {
		return 0, errors.New("abuse import requires empty destination")
	}

	var copied int64

	err := valkeyimport.Scan(ctx, src, "bot:guard:*", func(key string) error {
		kind, subject, retired, ok := legacyGuardComponent(key)
		if !ok {
			return errors.New("unknown abuse source key layout")
		}

		value, until, err := readAbuseCounter(ctx, src, key, kind)
		if err != nil || until == -2 {
			return err
		}

		if retired {
			activeUntil, activeErr := src.Do(ctx, src.B().Pexpiretime().Key("bot:guard:"+kind+":{"+subject+"}").Build()).AsInt64()
			if activeErr != nil || activeUntil != -2 {
				return errors.New("retired abuse lineage conflicts with active state")
			}

			return nil
		}

		var expiry *time.Time

		if until >= 0 {
			expiry = new(time.UnixMilli(until).UTC())
		}

		var verified bool

		err = pgxdb.QueryRow(ctx, tx, importAbuseStateSQL,
			subject, kind, value, expiry).Scan(&verified)

		if err != nil || !verified {
			return errors.New("copy and verify abuse state")
		}

		copied++

		return nil
	})
	if err != nil {
		return 0, fmt.Errorf("scan abuse source: %w", err)
	}

	var count int64

	if err := pgxdb.QueryRow(ctx, tx, countAbuseStateSQL).Scan(&count); err != nil || count != copied {
		return 0, errors.New("abuse import count mismatch")
	}

	return copied, nil
}

func readAbuseCounter(ctx context.Context, src valkey.Client, key, kind string) (int64, int64, error) {
	results := src.DoMulti(ctx, src.B().Get().Key(key).Build(), src.B().Pexpiretime().Key(key).Build())
	if len(results) != 2 {
		return 0, 0, errors.New("incomplete abuse source read")
	}

	raw, readErr := results[0].ToString()
	until, err := results[1].AsInt64()

	if err != nil || until < -2 || (readErr != nil && !valkey.IsValkeyNil(readErr)) {
		return 0, 0, errors.New("read abuse source state")
	}

	if until == -2 {
		return 0, until, nil
	}

	value, err := strconv.ParseInt(raw, 10, 64)
	if readErr != nil || err != nil || value < 1 || strconv.FormatInt(value, 10) != raw || (kind == "mute" && value != 1) {
		return 0, 0, errors.New("invalid abuse source value")
	}

	return value, until, nil
}

func legacyGuardComponent(key string) (kind, subject string, retired, ok bool) {
	body, prefixed := strings.CutPrefix(key, "bot:guard:")
	kind, subject, found := strings.Cut(body, ":")

	if !prefixed || !found || (kind != "vio" && kind != "mc" && kind != "mute") {
		return "", "", false, false
	}

	tagged, active := strings.CutPrefix(subject, "{")
	if active {
		var closed bool

		subject, closed = strings.CutSuffix(tagged, "}")

		if !closed {
			return "", "", false, false
		}
	} else if strings.ContainsAny(subject, "{}") {
		return "", "", false, false
	}

	room, user, found := strings.Cut(subject, "/")
	if !found || room == "" || user == "" || strings.TrimSpace(room) != room || strings.TrimSpace(user) != user {
		return "", "", false, false
	}

	return kind, subject, !active, true
}
