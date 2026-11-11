package session

import (
	"context"
	"errors"
	"fmt"
	"strconv"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

const sessionIndexMaxEntries = 200

// 하나의 Valkey 명령에서 선택한 세션을 제외한 오래된 인덱스 항목을 지우고
// 활성 포인터를 공개한다. 뒤쪽 rank를 먼저 지워 앞쪽 rank가 밀리지 않게 한다.
const publishSessionScript = `
local added = redis.call('ZADD', KEYS[1], 'NX', ARGV[1], ARGV[2])
local overflow = redis.call('ZCARD', KEYS[1]) - tonumber(ARGV[3])
if overflow > 0 then
  local rank = redis.call('ZRANK', KEYS[1], ARGV[2])
  if rank < overflow then
    redis.call('ZREMRANGEBYRANK', KEYS[1], rank + 1, overflow)
    if rank > 0 then
      redis.call('ZREMRANGEBYRANK', KEYS[1], 0, rank - 1)
    end
  else
    redis.call('ZREMRANGEBYRANK', KEYS[1], 0, overflow - 1)
  end
end
redis.call('SET', KEYS[2], ARGV[2], 'PX', ARGV[4])
return added
`

// publishSessionLua는 EVALSHA를 먼저 보내고 NOSCRIPT일 때만 valkey-go가 본문 EVAL로 다시 보낸다.
var publishSessionLua = valkey.NewLuaScript(publishSessionScript)

var (
	errCatalogUnavailable = errors.New("session catalog unavailable")
	// 정상 경로는 NewSessionID() ULID만 들어오므로 운영 입력에서는 no-op 가드다.
	errInvalidSessionID = errors.New("invalid session id: not a ULID")
)

// ValkeySessionCatalog는 Valkey 기반 세션 인덱스와 활성 포인터를 관리한다.
type ValkeySessionCatalog struct {
	client       valkey.Client
	sessionTTL   time.Duration
	sessionLocks *memoryv2.SessionLocker
}

// NewValkeySessionCatalog는 Valkey 세션 카탈로그를 생성한다.
func NewValkeySessionCatalog(client valkey.Client, sessionTTL time.Duration) *ValkeySessionCatalog {
	return &ValkeySessionCatalog{client: client, sessionTTL: sessionTTL, sessionLocks: memoryv2.DefaultSessionLocker()}
}

// CreateSession은 이미 영속화된 metadata의 동일 ID를 인덱스와 active pointer에 공개한다.
func (c *ValkeySessionCatalog) CreateSession(ctx context.Context, roomID, userID, threadID, sessionID string) (SessionRef, error) {
	ref := SessionRef{SessionID: sessionID, LastActivity: time.Now().UTC().Truncate(time.Second)}
	if err := c.setActiveSessionAt(ctx, roomID, userID, sessionID, ref.LastActivity); err != nil {
		return SessionRef{}, fmt.Errorf("create session publication: %w", err)
	}

	_ = threadID

	return ref, nil
}

func (c *ValkeySessionCatalog) DeleteSession(ctx context.Context, roomID, userID, sessionID string) error {
	if !ValidateSessionID(sessionID) {
		return fmt.Errorf("delete session: %w", errInvalidSessionID)
	}

	client, err := c.clientOrError()
	if err != nil {
		return fmt.Errorf("delete session client: %w", err)
	}

	locker := c.sessionLocker()
	locker.Lock(sessionID)
	defer locker.Unlock(sessionID)

	deleteKeys := append(memoryv2.SessionBundleKeys(sessionID), memoryv2.PinnedKey(sessionID))

	results := client.DoMulti(ctx,
		client.B().Zrem().Key(memoryv2.SessionIndexKey(roomID, userID)).Member(sessionID).Build(),
		client.B().Del().Key(deleteKeys...).Build(),
	)
	for _, result := range results {
		if resultErr := result.Error(); resultErr != nil {
			return fmt.Errorf("delete session keys: %w", resultErr)
		}
	}

	if err := c.deleteActiveSessionIfSame(ctx, client, roomID, userID, sessionID); err != nil {
		return fmt.Errorf("delete active session pointer: %w", err)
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

	resp := client.Do(ctx, client.B().Zrange().Key(memoryv2.SessionIndexKey(roomID, userID)).Min("0").Max(strconv.Itoa(limit-1)).Rev().Withscores().Build())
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

	resp := client.Do(ctx, client.B().Get().Key(memoryv2.ActiveSessionKey(roomID, userID)).Build())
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
	return c.setActiveSessionAt(ctx, roomID, userID, sessionID, time.Now().UTC().Truncate(time.Second))
}

func (c *ValkeySessionCatalog) setActiveSessionAt(ctx context.Context, roomID, userID, sessionID string, at time.Time) error {
	if !ValidateSessionID(sessionID) {
		return fmt.Errorf("set active session: %w", errInvalidSessionID)
	}

	client, err := c.clientOrError()
	if err != nil {
		return fmt.Errorf("set active session client: %w", err)
	}

	ttlMillis := c.sessionTTL.Milliseconds()
	if ttlMillis <= 0 {
		return errors.New("set active session: TTL must be at least one millisecond")
	}

	activeKey := memoryv2.ActiveSessionKey(roomID, userID)

	// 호출자는 PostgreSQL metadata로 owner와 ID를 확인한다. NX는 기존 score를 보존한다.
	resp := publishSessionLua.Exec(ctx, client,
		[]string{memoryv2.SessionIndexKey(roomID, userID), activeKey},
		[]string{strconv.FormatInt(at.Unix(), 10), sessionID, strconv.Itoa(sessionIndexMaxEntries), strconv.FormatInt(ttlMillis, 10)})

	added, err := resp.AsInt64()
	if err != nil {
		return fmt.Errorf("publish active session: %w", err)
	}

	if added != 0 && added != 1 {
		return fmt.Errorf("publish active session: unexpected add count %d", added)
	}

	return nil
}

func (c *ValkeySessionCatalog) ClearActiveSession(ctx context.Context, roomID, userID string) error {
	client, err := c.clientOrError()
	if err != nil {
		return fmt.Errorf("clear active session client: %w", err)
	}

	key := memoryv2.ActiveSessionKey(roomID, userID)
	if respErr := client.Do(ctx, client.B().Del().Key(key).Build()).Error(); respErr != nil {
		return fmt.Errorf("clear active session: %w", respErr)
	}

	return nil
}

func (c *ValkeySessionCatalog) PinSession(ctx context.Context, sessionID string) error {
	if !ValidateSessionID(sessionID) {
		return fmt.Errorf("pin session: %w", errInvalidSessionID)
	}

	client, err := c.clientOrError()
	if err != nil {
		return fmt.Errorf("pin session client: %w", err)
	}

	locker := c.sessionLocker()
	locker.Lock(sessionID)
	defer locker.Unlock(sessionID)

	builder := client.B()

	commands := []valkey.Completed{
		builder.Set().Key(memoryv2.PinnedKey(sessionID)).Value("1").Build(),
	}
	for _, key := range memoryv2.SessionBundleKeys(sessionID) {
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

func (c *ValkeySessionCatalog) UnpinSession(ctx context.Context, sessionID string) error {
	if !ValidateSessionID(sessionID) {
		return fmt.Errorf("unpin session: %w", errInvalidSessionID)
	}

	client, err := c.clientOrError()
	if err != nil {
		return fmt.Errorf("unpin session client: %w", err)
	}

	locker := c.sessionLocker()
	locker.Lock(sessionID)
	defer locker.Unlock(sessionID)

	ttlSec := int64(c.sessionTTL.Seconds())
	builder := client.B()

	commands := []valkey.Completed{
		builder.Del().Key(memoryv2.PinnedKey(sessionID)).Build(),
	}
	for _, key := range memoryv2.SessionBundleKeys(sessionID) {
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

// ScanSessionIndexKeys는 cursor부터 세션 인덱스 키 한 쪽을 읽는다. 돌려준 cursor가 0이면 순회가 끝난 것이다.
// 돌려준 키는 SessionIndexMembers와 GhostPrune에만 넘기는 불투명 값이다.
func (c *ValkeySessionCatalog) ScanSessionIndexKeys(ctx context.Context, cursor uint64, count int64) ([]string, uint64, error) {
	client, err := c.clientOrError()
	if err != nil {
		return nil, 0, fmt.Errorf("scan session indexes client: %w", err)
	}

	scan, err := client.Do(ctx, client.B().Scan().Cursor(cursor).Match(memoryv2.SessionIndexScanPattern).Count(count).Build()).AsScanEntry()
	if err != nil {
		return nil, 0, fmt.Errorf("scan session index keys: %w", err)
	}

	return scan.Elements, scan.Cursor, nil
}

// SessionIndexMembers는 인덱스 키 하나의 세션 ID를 모두 읽는다. 응답이 nil이면 exists가 false다.
func (c *ValkeySessionCatalog) SessionIndexMembers(ctx context.Context, indexKey string) (sessionIDs []string, exists bool, err error) {
	client, err := c.clientOrError()
	if err != nil {
		return nil, false, fmt.Errorf("session index members client: %w", err)
	}

	resp := client.Do(ctx, client.B().Zrange().Key(indexKey).Min("0").Max("-1").Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return nil, false, nil
		}

		return nil, false, fmt.Errorf("read session index members: %w", respErr)
	}

	sessionIDs, err = resp.AsStrSlice()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return nil, false, nil
		}

		return nil, false, fmt.Errorf("decode session index members: %w", err)
	}

	return sessionIDs, true, nil
}

// GhostPrune는 메타데이터 조회 전에 읽은 후보 중 유효하지 않은 인덱스 엔트리만 제거한다.
// 조회 도중 새로 추가된 세션을 유효 목록에 없다는 이유로 삭제하지 않는다.
func (c *ValkeySessionCatalog) GhostPrune(ctx context.Context, indexKey string, candidateSessionIDs []string, validSessionIDs map[string]struct{}) (int, error) {
	client, err := c.clientOrError()
	if err != nil {
		return 0, fmt.Errorf("ghost prune client: %w", err)
	}

	invalid := make([]string, 0, len(candidateSessionIDs))
	for _, sessionID := range candidateSessionIDs {
		if _, ok := validSessionIDs[sessionID]; ok {
			continue
		}

		invalid = append(invalid, sessionID)
	}

	if len(invalid) == 0 {
		return 0, nil
	}

	removeResp := client.Do(ctx, client.B().Zrem().Key(indexKey).Member(invalid...).Build())
	if removeErr := removeResp.Error(); removeErr != nil {
		return 0, fmt.Errorf("ghost prune remove sessions: %w", removeErr)
	}

	removed, err := removeResp.AsInt64()
	if err != nil {
		return 0, fmt.Errorf("decode ghost prune removal: %w", err)
	}

	return int(removed), nil
}

func (c *ValkeySessionCatalog) clientOrError() (valkey.Client, error) {
	if c == nil || c.client == nil {
		return nil, errCatalogUnavailable
	}

	return c.client, nil
}
