package session

import (
	"context"
	"fmt"
	"strings"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/valkey-io/valkey-go"
)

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
	if s == nil || s.client == nil {
		return Session{}, nil
	}

	resp := s.client.Do(ctx, s.client.B().Lrange().Key(sessionKey(roomID, threadID, userID)).Start(0).Stop(int64((s.maxRecent*2)-1)).Build())
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return Session{}, fmt.Errorf("load session: %w", err)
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
	if s == nil || s.client == nil {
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

	builder := s.client.B()
	results := s.client.DoMulti(ctx,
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
	if s == nil || s.client == nil {
		return nil
	}

	if err := s.client.Do(ctx, s.client.B().Del().Key(sessionKey(roomID, threadID, userID)).Build()).Error(); err != nil {
		return fmt.Errorf("reset session: %w", err)
	}
	return nil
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
