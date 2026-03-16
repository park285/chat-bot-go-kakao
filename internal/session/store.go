package session

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

var errStoreUnavailable = errors.New("session store unavailable")

type Turn struct {
	Role      string    `json:"role"`
	Content   string    `json:"content"`
	CreatedAt time.Time `json:"createdAt"`
}

type Session struct {
	Turns []Turn `json:"turns"`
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

	results := client.DoMulti(ctx,
		builder.Lpush().Key(key).Element(payloads...).Build(),
		builder.Ltrim().Key(key).Start(0).Stop(int64((s.maxRecent*2)-1)).Build(),
		builder.Expire().Key(key).Seconds(int64(s.ttl.Seconds())).Build(),
	)
	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("append turn pair: %w", err)
		}
	}

	return nil
}

func (s *Store) Reset(ctx context.Context, roomID, threadID, userID string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("reset session client: %w", err)
	}

	if client == nil {
		return nil
	}

	if err := client.Do(ctx, client.B().Del().Key(sessionKey(roomID, threadID, userID)).Build()).Error(); err != nil {
		return fmt.Errorf("reset session: %w", err)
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
