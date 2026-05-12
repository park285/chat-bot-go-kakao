package session

import (
	"context"
	"fmt"
	"strconv"
	"time"

	"github.com/valkey-io/valkey-go"
)

func (c *ValkeySessionCatalog) execMigrateLegacySession(ctx context.Context, client valkey.Client, legacyKey, newKey, indexKey, sessionID string, now time.Time) (int64, error) {
	var (
		result int64
		retErr error
	)

	func() {
		defer func() {
			if recovered := recover(); recovered != nil {
				result, retErr = c.execMigrateLegacySessionArbitrary(ctx, client, legacyKey, newKey, indexKey, sessionID, now)
			}
		}()

		resp := luaMigrateLegacySessionExec.Exec(ctx, client, []string{legacyKey, newKey, indexKey}, []string{sessionID, strconv.FormatInt(now.Unix(), 10)})
		if respErr := resp.Error(); respErr != nil && !valkey.IsValkeyNil(respErr) {
			retErr = fmt.Errorf("migrate legacy session: %w", respErr)

			return
		}

		result, retErr = resp.AsInt64()
		if retErr != nil {
			retErr = fmt.Errorf("decode legacy migration result: %w", retErr)
		}
	}()

	return result, retErr
}

func (c *ValkeySessionCatalog) execMigrateLegacySessionArbitrary(ctx context.Context, client valkey.Client, legacyKey, newKey, indexKey, sessionID string, now time.Time) (int64, error) {
	resp := client.Do(ctx, client.B().Arbitrary(
		"EVAL",
		luaMigrateLegacySession,
		"3",
		legacyKey,
		newKey,
		indexKey,
		sessionID,
		strconv.FormatInt(now.Unix(), 10),
	).Build())
	if respErr := resp.Error(); respErr != nil && !valkey.IsValkeyNil(respErr) {
		return 0, fmt.Errorf("migrate legacy session: %w", respErr)
	}

	migrated, err := resp.AsInt64()
	if err != nil {
		return 0, fmt.Errorf("decode legacy migration result: %w", err)
	}

	return migrated, nil
}
