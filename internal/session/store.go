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

type Preferences struct {
	CustomPrompt string    `json:"customPrompt"`
	UpdatedAt    time.Time `json:"updatedAt"`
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

func (s *Store) LoadPreferences(ctx context.Context, roomID, userID string) (Preferences, error) {
	if s == nil || s.client == nil {
		return Preferences{}, nil
	}

	prefs, found, err := s.loadPreferencesByKey(ctx, preferencesKey(roomID, userID))
	if err != nil {
		return Preferences{}, err
	}
	if found || strings.TrimSpace(userID) == "" {
		return prefs, nil
	}
	return s.loadPreferencesFallback(ctx, roomID, userID)
}

func (s *Store) loadPreferencesFallback(ctx context.Context, roomID, userID string) (Preferences, error) {
	prefs, _, err := s.loadPreferencesByKey(ctx, legacyPreferencesKey(roomID, userID))
	return prefs, err
}

func (s *Store) loadPreferencesByKey(ctx context.Context, key string) (Preferences, bool, error) {
	resp := s.client.Do(ctx, s.client.B().Get().Key(key).Build())
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return Preferences{}, false, fmt.Errorf("load preferences: %w", err)
	}
	raw, err := resp.ToString()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return Preferences{}, false, nil
		}
		return Preferences{}, false, fmt.Errorf("decode preferences: %w", err)
	}
	if strings.TrimSpace(raw) == "" {
		return Preferences{}, false, nil
	}

	var prefs Preferences
	if err := jsonx.Unmarshal([]byte(raw), &prefs); err != nil {
		return Preferences{}, false, fmt.Errorf("decode preferences json: %w", err)
	}
	return prefs, true, nil
}

func (s *Store) SaveCustomPrompt(ctx context.Context, roomID, userID, customPrompt string) (Preferences, error) {
	if s == nil || s.client == nil {
		return Preferences{}, nil
	}

	prefs := Preferences{
		CustomPrompt: strings.TrimSpace(customPrompt),
		UpdatedAt:    time.Now().UTC(),
	}
	raw, err := jsonx.Marshal(prefs)
	if err != nil {
		return Preferences{}, fmt.Errorf("encode preferences: %w", err)
	}

	if err := s.client.Do(ctx, s.client.B().Set().Key(preferencesKey(roomID, userID)).Value(string(raw)).Build()).Error(); err != nil {
		return Preferences{}, fmt.Errorf("save preferences: %w", err)
	}
	if legacyKey := legacyPreferencesKey(roomID, userID); strings.TrimSpace(userID) != "" && legacyKey != preferencesKey(roomID, userID) {
		if err := s.client.Do(ctx, s.client.B().Del().Key(legacyKey).Build()).Error(); err != nil {
			return Preferences{}, fmt.Errorf("clear legacy preferences: %w", err)
		}
	}
	return prefs, nil
}

func (s *Store) ClearCustomPrompt(ctx context.Context, roomID, userID string) error {
	if s == nil || s.client == nil {
		return nil
	}

	if err := s.client.Do(ctx, s.client.B().Del().Key(preferencesKey(roomID, userID)).Build()).Error(); err != nil {
		return fmt.Errorf("clear preferences: %w", err)
	}
	if legacyKey := legacyPreferencesKey(roomID, userID); strings.TrimSpace(userID) != "" && legacyKey != preferencesKey(roomID, userID) {
		if err := s.client.Do(ctx, s.client.B().Del().Key(legacyKey).Build()).Error(); err != nil {
			return fmt.Errorf("clear legacy preferences: %w", err)
		}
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

func preferencesKey(roomID, userID string) string {
	if trimmed := strings.TrimSpace(userID); trimmed != "" {
		return "chatbot:preferences:{user:" + trimmed + "}"
	}
	return "chatbot:preferences:{room:" + strings.TrimSpace(roomID) + "}"
}

func legacyPreferencesKey(roomID, userID string) string {
	parts := []string{strings.TrimSpace(roomID)}
	if trimmed := strings.TrimSpace(userID); trimmed != "" {
		parts = append(parts, trimmed)
	}
	return "chatbot:preferences:{" + strings.Join(parts, ":") + "}"
}
