package simstate

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

var errSessionStoreUnavailable = errors.New("simulation session store unavailable")

type SessionStore struct {
	client    valkey.Client
	ttl       time.Duration
	maxRecent int
}

func NewSessionStore(client valkey.Client, ttl time.Duration, maxRecent int) *SessionStore {
	return &SessionStore{client: client, ttl: ttl, maxRecent: maxRecent}
}

func (s *SessionStore) Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error) {
	client, err := s.clientOrError()
	if err != nil {
		return session.Session{}, fmt.Errorf("load simulation session client: %w", err)
	}

	resp := client.Do(ctx, client.B().Lrange().Key(sessionKey(roomID, threadID, userID)).Start(0).Stop(int64((s.maxRecent*2)-1)).Build())
	if respErr := resp.Error(); respErr != nil && !valkey.IsValkeyNil(respErr) {
		return session.Session{}, fmt.Errorf("load simulation session: %w", respErr)
	}

	values, err := resp.AsStrSlice()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return session.Session{}, nil
		}

		return session.Session{}, fmt.Errorf("decode simulation session list: %w", err)
	}

	turns := make([]session.Turn, 0, len(values))
	for i := len(values) - 1; i >= 0; i-- {
		var turn session.Turn
		if err := jsonx.Unmarshal([]byte(values[i]), &turn); err != nil {
			return session.Session{}, fmt.Errorf("decode simulation session turn: %w", err)
		}

		turns = append(turns, turn)
	}

	return session.Session{Turns: turns}, nil
}

//nolint:wsl_v5 // The append pipeline mirrors the normal session store step by step.
func (s *SessionStore) AppendTurnPair(ctx context.Context, roomID, threadID, userID, promptText, answer string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("append simulation session client: %w", err)
	}

	key := sessionKey(roomID, threadID, userID)
	now := time.Now().UTC()
	payloads := make([]string, 0, 2)

	for _, turn := range []session.Turn{
		{Role: "user", Content: promptText, CreatedAt: now},
		{Role: "assistant", Content: answer, CreatedAt: now},
	} {
		raw, err := jsonx.Marshal(turn)
		if err != nil {
			return fmt.Errorf("encode simulation session turn: %w", err)
		}

		payloads = append(payloads, string(raw))
	}

	builder := client.B()
	results := client.DoMulti(ctx,
		builder.Lpush().Key(key).Element(payloads...).Build(),
		builder.Ltrim().Key(key).Start(0).Stop(int64((s.maxRecent*2)-1)).Build(),
		builder.Expire().Key(key).Seconds(int64(s.ttl.Seconds())).Build(),
	)
	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("append simulation session: %w", err)
		}
	}

	return nil
}

//nolint:dupl // State and session stores intentionally share the same delete pattern.
func (s *SessionStore) Reset(ctx context.Context, roomID, threadID, userID string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("reset simulation session client: %w", err)
	}

	if err := client.Do(ctx, client.B().Del().Key(sessionKey(roomID, threadID, userID)).Build()).Error(); err != nil {
		return fmt.Errorf("reset simulation session: %w", err)
	}

	return nil
}

func (s *SessionStore) clientOrError() (valkey.Client, error) {
	if s == nil {
		return nil, errSessionStoreUnavailable
	}

	if s.client == nil {
		return nil, errSessionStoreUnavailable
	}

	return s.client, nil
}

func sessionKey(roomID, threadID, userID string) string {
	return namespacedKey("chatbot:sim:session", roomID, threadID, userID)
}
