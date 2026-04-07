package session

import (
	"context"
	"errors"
	"fmt"
	"strconv"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

var (
	errCatalogUnavailable        = errors.New("session catalog unavailable")
	luaMigrateLegacySessionExec  = valkey.NewLuaScript(luaMigrateLegacySession)
	luaDeleteActiveSessionIfSame = valkey.NewLuaScript(`
if redis.call('GET', KEYS[1]) == ARGV[1] then
    return redis.call('DEL', KEYS[1])
end
return 0
`)
)

// ValkeySessionCatalog는 Valkey 기반 세션 인덱스와 활성 포인터를 관리한다.
type ValkeySessionCatalog struct {
	client     valkey.Client
	sessionTTL time.Duration
}

// NewValkeySessionCatalog는 Valkey 세션 카탈로그를 생성한다.
func NewValkeySessionCatalog(client valkey.Client, sessionTTL time.Duration) *ValkeySessionCatalog {
	return &ValkeySessionCatalog{client: client, sessionTTL: sessionTTL}
}

func sessionIndexKey(roomID, userID string) string {
	return "chatbot:session-index:{" + strings.TrimSpace(roomID) + "}:" + strings.TrimSpace(userID)
}

func activeSessionKey(roomID, userID string) string {
	return "chatbot:active-session:{" + strings.TrimSpace(roomID) + "}:" + strings.TrimSpace(userID)
}

func pinnedSessionKey(sessionID string) string {
	return "chatbot:session-pinned:{" + strings.TrimSpace(sessionID) + "}"
}

func (c *ValkeySessionCatalog) CreateSession(ctx context.Context, roomID, userID, threadID string) (SessionRef, error) {
	client, err := c.clientOrError()
	if err != nil {
		return SessionRef{}, fmt.Errorf("create session client: %w", err)
	}

	sessionID, err := NewSessionID()
	if err != nil {
		return SessionRef{}, fmt.Errorf("create session id: %w", err)
	}

	ref := SessionRef{SessionID: sessionID, LastActivity: time.Now().UTC().Truncate(time.Second)}
	if err := c.upsertSessionIndex(ctx, client, roomID, userID, sessionID, ref.LastActivity); err != nil {
		return SessionRef{}, fmt.Errorf("create session index: %w", err)
	}

	if err := c.SetActiveSession(ctx, roomID, userID, sessionID); err != nil {
		return SessionRef{}, fmt.Errorf("create session active: %w", err)
	}

	_ = threadID

	return ref, nil
}

func (c *ValkeySessionCatalog) DeleteSession(ctx context.Context, roomID, userID, sessionID string) error {
	client, err := c.clientOrError()
	if err != nil {
		return fmt.Errorf("delete session client: %w", err)
	}

	deleteKeys := append(sessionStorageKeys(sessionID), pinnedSessionKey(sessionID))

	results := client.DoMulti(ctx,
		client.B().Zrem().Key(sessionIndexKey(roomID, userID)).Member(sessionID).Build(),
		client.B().Del().Key(deleteKeys...).Build(),
	)
	for _, result := range results {
		if resultErr := result.Error(); resultErr != nil {
			return fmt.Errorf("delete session keys: %w", resultErr)
		}
	}

	resp := luaDeleteActiveSessionIfSame.Exec(ctx, client, []string{activeSessionKey(roomID, userID)}, []string{sessionID})
	if respErr := resp.Error(); respErr != nil && !valkey.IsValkeyNil(respErr) {
		return fmt.Errorf("delete active session pointer: %w", respErr)
	}

	return nil
}

func (c *ValkeySessionCatalog) ListSessions(ctx context.Context, roomID, userID string, limit int) ([]SessionRef, error) {
	client, err := c.clientOrError()
	if err != nil {
		return nil, fmt.Errorf("list sessions client: %w", err)
	}

	if limit <= 0 {
		return []SessionRef{}, nil
	}

	resp := client.Do(ctx, client.B().Zrange().Key(sessionIndexKey(roomID, userID)).Min("0").Max(strconv.Itoa(limit-1)).Rev().Withscores().Build())
	if respErr := resp.Error(); respErr != nil && !valkey.IsValkeyNil(respErr) {
		return nil, fmt.Errorf("list sessions: %w", respErr)
	}

	scores, err := resp.AsZScores()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return []SessionRef{}, nil
		}

		return nil, fmt.Errorf("decode session index: %w", err)
	}

	refs := make([]SessionRef, 0, len(scores))
	for _, score := range scores {
		refs = append(refs, SessionRef{
			SessionID:    score.Member,
			LastActivity: time.Unix(int64(score.Score), 0).UTC(),
		})
	}

	return refs, nil
}

func (c *ValkeySessionCatalog) GetActiveSession(ctx context.Context, roomID, userID string) (string, error) {
	client, err := c.clientOrError()
	if err != nil {
		return "", fmt.Errorf("get active session client: %w", err)
	}

	resp := client.Do(ctx, client.B().Get().Key(activeSessionKey(roomID, userID)).Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return "", nil
		}

		return "", fmt.Errorf("get active session: %w", respErr)
	}

	value, err := resp.ToString()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return "", nil
		}

		return "", fmt.Errorf("decode active session: %w", err)
	}

	return value, nil
}

func (c *ValkeySessionCatalog) SetActiveSession(ctx context.Context, roomID, userID, sessionID string) error {
	client, err := c.clientOrError()
	if err != nil {
		return fmt.Errorf("set active session client: %w", err)
	}

	builder := client.B().Set().Key(activeSessionKey(roomID, userID)).Value(sessionID)

	resp := client.Do(ctx, builder.Px(c.sessionTTL).Build())
	if respErr := resp.Error(); respErr != nil {
		return fmt.Errorf("set active session: %w", respErr)
	}

	return nil
}

func (c *ValkeySessionCatalog) ClearActiveSession(ctx context.Context, roomID, userID string) error {
	client, err := c.clientOrError()
	if err != nil {
		return fmt.Errorf("clear active session client: %w", err)
	}

	if respErr := client.Do(ctx, client.B().Del().Key(activeSessionKey(roomID, userID)).Build()).Error(); respErr != nil {
		return fmt.Errorf("clear active session: %w", respErr)
	}

	return nil
}

// PinSession은 세션을 고정하여 자동 만료를 방지한다.
func (c *ValkeySessionCatalog) PinSession(ctx context.Context, sessionID string) error {
	client, err := c.clientOrError()
	if err != nil {
		return fmt.Errorf("pin session client: %w", err)
	}

	builder := client.B()

	commands := []valkey.Completed{
		builder.Set().Key(pinnedSessionKey(sessionID)).Value("1").Build(),
	}
	for _, key := range sessionStorageKeys(sessionID) {
		commands = append(commands, builder.Persist().Key(key).Build())
	}

	results := client.DoMulti(ctx, commands...)

	for _, result := range results {
		if respErr := result.Error(); respErr != nil {
			return fmt.Errorf("pin session: %w", respErr)
		}
	}

	return nil
}

// UnpinSession은 세션 고정을 해제하고 TTL을 재설정한다.
func (c *ValkeySessionCatalog) UnpinSession(ctx context.Context, sessionID string) error {
	client, err := c.clientOrError()
	if err != nil {
		return fmt.Errorf("unpin session client: %w", err)
	}

	ttlSec := int64(c.sessionTTL.Seconds())
	builder := client.B()

	commands := []valkey.Completed{
		builder.Del().Key(pinnedSessionKey(sessionID)).Build(),
	}
	for _, key := range sessionStorageKeys(sessionID) {
		commands = append(commands, builder.Expire().Key(key).Seconds(ttlSec).Build())
	}

	results := client.DoMulti(ctx, commands...)

	for _, result := range results {
		if respErr := result.Error(); respErr != nil {
			return fmt.Errorf("unpin session: %w", respErr)
		}
	}

	return nil
}

func sessionStorageKeys(sessionID string) []string {
	keys := []string{sessionKey(sessionID, "", "")}

	return append(keys, memoryv2.SessionBundleKeys(sessionID)...)
}

func (c *ValkeySessionCatalog) MigrateLegacySession(ctx context.Context, roomID, threadID, userID string) (SessionRef, error) {
	client, err := c.clientOrError()
	if err != nil {
		return SessionRef{}, fmt.Errorf("migrate legacy session client: %w", err)
	}

	sessionID, err := NewSessionID()
	if err != nil {
		return SessionRef{}, fmt.Errorf("migrate legacy session id: %w", err)
	}

	now := time.Now().UTC().Truncate(time.Second)
	legacyKey := sessionKey(roomID, threadID, userID)
	newKey := memoryv2.RecentKey(sessionID)
	indexKey := sessionIndexKey(roomID, userID)

	migrated, err := c.execMigrateLegacySession(ctx, client, legacyKey, newKey, indexKey, sessionID, now)
	if err != nil {
		return SessionRef{}, fmt.Errorf("migrate legacy session exec: %w", err)
	}

	if migrated == 0 {
		ref, createErr := c.CreateSession(ctx, roomID, userID, threadID)
		if createErr != nil {
			return SessionRef{}, fmt.Errorf("migrate legacy session create: %w", createErr)
		}

		return ref, nil
	}

	if err := c.upsertSessionIndex(ctx, client, roomID, userID, sessionID, now); err != nil {
		return SessionRef{}, fmt.Errorf("migrate legacy session index: %w", err)
	}

	if err := c.SetActiveSession(ctx, roomID, userID, sessionID); err != nil {
		return SessionRef{}, fmt.Errorf("migrate legacy session active: %w", err)
	}

	return SessionRef{SessionID: sessionID, LastActivity: now}, nil
}

// GhostPrune는 실제로 유효하지 않은 세션 인덱스 엔트리를 제거한다.
func (c *ValkeySessionCatalog) GhostPrune(ctx context.Context, roomID, userID string, validSessionIDs map[string]struct{}) (int, error) {
	client, err := c.clientOrError()
	if err != nil {
		return 0, fmt.Errorf("ghost prune client: %w", err)
	}

	resp := client.Do(ctx, client.B().Zrange().Key(sessionIndexKey(roomID, userID)).Min("0").Max("-1").Build())
	if respErr := resp.Error(); respErr != nil && !valkey.IsValkeyNil(respErr) {
		return 0, fmt.Errorf("ghost prune list sessions: %w", respErr)
	}

	sessionIDs, err := resp.AsStrSlice()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return 0, nil
		}

		return 0, fmt.Errorf("decode ghost prune sessions: %w", err)
	}

	pruned := 0

	for _, sessionID := range sessionIDs {
		if _, ok := validSessionIDs[sessionID]; ok {
			continue
		}

		removeResp := client.Do(ctx, client.B().Zrem().Key(sessionIndexKey(roomID, userID)).Member(sessionID).Build())
		if removeErr := removeResp.Error(); removeErr != nil {
			return pruned, fmt.Errorf("ghost prune remove session: %w", removeErr)
		}

		removed, err := removeResp.AsInt64()
		if err != nil {
			return pruned, fmt.Errorf("decode ghost prune removal: %w", err)
		}

		pruned += int(removed)
	}

	return pruned, nil
}

func (c *ValkeySessionCatalog) clientOrError() (valkey.Client, error) {
	if c == nil || c.client == nil {
		return nil, errCatalogUnavailable
	}

	return c.client, nil
}

func (c *ValkeySessionCatalog) upsertSessionIndex(ctx context.Context, client valkey.Client, roomID, userID, sessionID string, at time.Time) error {
	if err := client.Do(ctx, client.B().Zadd().Key(sessionIndexKey(roomID, userID)).ScoreMember().ScoreMember(float64(at.Unix()), sessionID).Build()).Error(); err != nil {
		return fmt.Errorf("update session index: %w", err)
	}

	return nil
}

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
