package session

import (
	"context"
	"errors"
	"fmt"
	"strconv"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

var (
	errStoreUnavailable   = errors.New("session store unavailable")
	luaAppendTurnPairExec = valkey.NewLuaScript(luaAppendTurnPair) // 관리형 세션 append용 캐시된 Lua script
)

type Turn struct {
	Role      string    `json:"role"`
	Content   string    `json:"content"`
	CreatedAt time.Time `json:"createdAt"`
}

type Session struct {
	Summary string `json:"summary,omitempty"` // 압축 요약 (빈 문자열이면 요약 없음)
	Turns   []Turn `json:"turns"`
}

type Store struct {
	client    valkey.Client
	ttl       time.Duration
	maxRecent int
}

func NewStore(client valkey.Client, ttl time.Duration, maxRecent int) *Store {
	return &Store{client: client, ttl: ttl, maxRecent: maxRecent}
}

func (s *Store) Load(ctx context.Context, roomID, threadID, userID string) (Session, error) {
	client, err := s.clientOrError()
	if err != nil {
		return Session{}, fmt.Errorf("load session client: %w", err)
	}

	if client == nil {
		return Session{}, nil
	}

	resp := client.Do(ctx, client.B().Lrange().Key(sessionKey(roomID, threadID, userID)).Start(0).Stop(int64((s.maxRecent*2)-1)).Build())
	if respErr := resp.Error(); respErr != nil && !valkey.IsValkeyNil(respErr) {
		return Session{}, fmt.Errorf("load session: %w", respErr)
	}

	values, err := resp.AsStrSlice()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return Session{}, nil
		}

		return Session{}, fmt.Errorf("decode session list: %w", err)
	}

	turns := make([]Turn, 0, len(values))
	for i := len(values) - 1; i >= 0; i-- {
		var turn Turn
		if err := jsonx.Unmarshal([]byte(values[i]), &turn); err != nil {
			return Session{}, fmt.Errorf("decode turn: %w", err)
		}

		turns = append(turns, turn)
	}

	return Session{Turns: turns}, nil
}

func (s *Store) AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("append turn pair client: %w", err)
	}

	if client == nil {
		return nil
	}

	key := sessionKey(roomID, threadID, userID)
	now := time.Now().UTC()
	payloads := make([]string, 0, 2)

	for _, turn := range []Turn{
		{Role: "user", Content: prompt, CreatedAt: now},
		{Role: "assistant", Content: answer, CreatedAt: now},
	} {
		raw, err := jsonx.Marshal(turn)
		if err != nil {
			return fmt.Errorf("encode turn: %w", err)
		}

		payloads = append(payloads, string(raw))
	}

	builder := client.B()

	scope := compressScope(roomID, threadID, userID)
	ttlSec := int64(s.ttl.Seconds())

	results := client.DoMulti(ctx,
		builder.Lpush().Key(key).Element(payloads...).Build(),
		builder.Ltrim().Key(key).Start(0).Stop(int64((s.maxRecent*2)-1)).Build(),
		builder.Expire().Key(key).Seconds(ttlSec).Build(),
		builder.Incr().Key(revisionKey(scope)).Build(),                   // 압축 CAS용 revision 증가
		builder.Expire().Key(revisionKey(scope)).Seconds(ttlSec).Build(), // revision TTL 정렬
		builder.Del().Key(summaryCacheKey(scope)).Build(),                // stale summary 무효화
	)
	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("append turn pair: %w", err)
		}
	}

	return nil
}

// AppendTurnPairManaged는 관리형 세션에 턴을 추가한다.
// Lua script로 인덱스 갱신 + pinned 조건부 EXPIRE + active pointer TTL 갱신을 원자적으로 처리한다.
func (s *Store) AppendTurnPairManaged(ctx context.Context, sessionID, roomID, userID, prompt, answer string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("append managed turn pair client: %w", err)
	}

	if client == nil {
		return nil
	}

	now := time.Now().UTC()
	payloads := make([]string, 0, 2)

	for _, turn := range []Turn{
		{Role: "user", Content: prompt, CreatedAt: now},
		{Role: "assistant", Content: answer, CreatedAt: now},
	} {
		raw, err := jsonx.Marshal(turn)
		if err != nil {
			return fmt.Errorf("encode turn: %w", err)
		}

		payloads = append(payloads, string(raw))
	}

	scope := compressScope(sessionID, "", "")
	// ARGV[1]=user, ARGV[2]=assistant 순서로 전달한다.
	// Lua LPUSH는 왼쪽부터 push하므로 user가 먼저, assistant가 head에 온다.
	// 레거시 AppendTurnPair의 LPUSH(user, assistant) 동작과 동일하다.
	resp := luaAppendTurnPairExec.Exec(ctx, client,
		[]string{
			sessionKey(sessionID, "", ""),
			sessionIndexKey(roomID, userID),
			pinnedSessionKey(sessionID),
			activeSessionKey(roomID, userID),
			summaryCacheKey(scope),
			revisionKey(scope),
		},
		[]string{
			payloads[0],
			payloads[1],
			sessionID,
			strconv.FormatInt(now.Unix(), 10),
			strconv.Itoa((s.maxRecent * 2) - 1),
			strconv.FormatInt(int64(s.ttl.Seconds()), 10),
		},
	)
	if err := resp.Error(); err != nil {
		return fmt.Errorf("append managed turn pair: %w", err)
	}

	return nil
}

// Reset은 세션 데이터를 삭제하고, 압축 관련 캐시(summary cache + revision)도 함께 무효화한다.
// 리셋 후 background compression이 stale summary를 복원하는 race를 방지한다.
func (s *Store) Reset(ctx context.Context, roomID, threadID, userID string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("reset session client: %w", err)
	}

	if client == nil {
		return nil
	}

	scope := compressScope(roomID, threadID, userID)
	builder := client.B()

	results := client.DoMulti(ctx,
		builder.Del().Key(sessionKey(roomID, threadID, userID)).Build(),
		builder.Del().Key(summaryCacheKey(scope)).Build(),
		builder.Del().Key(revisionKey(scope)).Build(),
	)
	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("reset session: %w", err)
		}
	}

	return nil
}

func (s *Store) clientOrError() (valkey.Client, error) {
	if s == nil {
		return nil, errStoreUnavailable
	}

	if s.client == nil {
		return nil, errStoreUnavailable
	}

	return s.client, nil
}

func sessionKey(roomID, threadID, userID string) string {
	parts := []string{strings.TrimSpace(roomID)}
	if trimmed := strings.TrimSpace(threadID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	if trimmed := strings.TrimSpace(userID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	return "chatbot:session:{" + strings.Join(parts, ":") + "}"
}
