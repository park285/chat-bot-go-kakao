package simstate

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

const defaultMaxPayloadBytes = 16 * 1024

var (
	errStoreUnavailable = errors.New("simulation store unavailable")
	errInvalidPayload   = errors.New("invalid simulation payload")
	errPayloadTooLarge  = errors.New("simulation payload too large")
)

type Store struct {
	client          valkey.Client
	ttl             time.Duration
	maxPayloadBytes int
}

func NewStore(client valkey.Client, ttl time.Duration, maxPayloadBytes int) *Store {
	if maxPayloadBytes <= 0 {
		maxPayloadBytes = defaultMaxPayloadBytes
	}

	return &Store{
		client:          client,
		ttl:             ttl,
		maxPayloadBytes: maxPayloadBytes,
	}
}

func (s *Store) Load(ctx context.Context, roomID, threadID, userID string) (SimState, bool, error) {
	client, err := s.clientOrError()
	if err != nil {
		return SimState{}, false, fmt.Errorf("load simulation state client: %w", err)
	}

	resp := client.Do(ctx, client.B().Get().Key(stateKey(roomID, threadID, userID)).Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return SimState{}, false, nil
		}

		return SimState{}, false, fmt.Errorf("load simulation state: %w", respErr)
	}

	raw, err := resp.ToString()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return SimState{}, false, nil
		}

		return SimState{}, false, fmt.Errorf("decode simulation state: %w", err)
	}

	var state SimState
	if err := jsonx.Unmarshal([]byte(raw), &state); err != nil {
		return SimState{}, false, fmt.Errorf("decode simulation state json: %w", err)
	}

	return normalizeState(state), true, nil
}

//nolint:gocritic // Copying the DTO keeps the persistence API simple for callers.
func (s *Store) Save(ctx context.Context, roomID, threadID, userID string, state SimState) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("save simulation state client: %w", err)
	}

	state = normalizeState(state)

	raw, err := jsonx.Marshal(state)
	if err != nil {
		return fmt.Errorf("encode simulation state: %w", err)
	}

	builder := client.B()
	results := []valkey.ValkeyResult{
		client.Do(ctx, builder.Set().Key(stateKey(roomID, threadID, userID)).Value(string(raw)).Build()),
	}

	if s.ttl > 0 {
		results = append(results, client.Do(ctx, builder.Expire().Key(stateKey(roomID, threadID, userID)).Seconds(int64(s.ttl.Seconds())).Build()))
	}

	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("save simulation state: %w", err)
		}
	}

	return nil
}

func (s *Store) LoadSnapshot(ctx context.Context, roomID, threadID, userID string) (SimState, bool, error) {
	client, err := s.clientOrError()
	if err != nil {
		return SimState{}, false, fmt.Errorf("load simulation snapshot client: %w", err)
	}

	resp := client.Do(ctx, client.B().Get().Key(snapshotKey(roomID, threadID, userID)).Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return SimState{}, false, nil
		}

		return SimState{}, false, fmt.Errorf("load simulation snapshot: %w", respErr)
	}

	raw, err := resp.ToString()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return SimState{}, false, nil
		}

		return SimState{}, false, fmt.Errorf("decode simulation snapshot: %w", err)
	}

	state, err := s.Import(raw)
	if err != nil {
		return SimState{}, false, fmt.Errorf("decode simulation snapshot payload: %w", err)
	}

	return state, true, nil
}

//nolint:gocritic // Copying the DTO keeps snapshot persistence simple for callers.
func (s *Store) SaveSnapshot(ctx context.Context, roomID, threadID, userID string, state SimState) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("save simulation snapshot client: %w", err)
	}

	raw, err := s.Export(state)
	if err != nil {
		return fmt.Errorf("encode simulation snapshot: %w", err)
	}

	if _, err := s.Import(raw); err != nil {
		return fmt.Errorf("validate simulation snapshot: %w", err)
	}

	builder := client.B()
	results := []valkey.ValkeyResult{
		client.Do(ctx, builder.Set().Key(snapshotKey(roomID, threadID, userID)).Value(raw).Build()),
	}

	if s.ttl > 0 {
		results = append(results, client.Do(ctx, builder.Expire().Key(snapshotKey(roomID, threadID, userID)).Seconds(int64(s.ttl.Seconds())).Build()))
	}

	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("save simulation snapshot: %w", err)
		}
	}

	return nil
}

//nolint:dupl // State and session stores intentionally share the same delete pattern.
func (s *Store) Reset(ctx context.Context, roomID, threadID, userID string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("reset simulation state client: %w", err)
	}

	if err := client.Do(ctx, client.B().Del().Key(stateKey(roomID, threadID, userID)).Build()).Error(); err != nil {
		return fmt.Errorf("reset simulation state: %w", err)
	}

	return nil
}

//nolint:gocritic // Copying the DTO keeps export call sites straightforward.
func (s *Store) Export(state SimState) (string, error) {
	payload := SavePayload{
		Type:    SaveType,
		Version: SaveVersion,
		SavedAt: time.Now().UTC(),
		State:   normalizeState(state),
	}

	raw, err := jsonx.Marshal(payload)
	if err != nil {
		return "", fmt.Errorf("marshal simulation save payload: %w", err)
	}

	return string(raw), nil
}

func (s *Store) Import(raw string) (SimState, error) {
	payloadText, err := s.extractPayload(raw)
	if err != nil {
		return SimState{}, fmt.Errorf("extract simulation payload: %w", err)
	}

	var payload SavePayload
	if err := jsonx.Unmarshal([]byte(payloadText), &payload); err != nil {
		return SimState{}, fmt.Errorf("%w: %w", errInvalidPayload, err)
	}

	if err := validateImportedPayload(&payload); err != nil {
		return SimState{}, errInvalidPayload
	}

	state := normalizeState(payload.State)

	return state, nil
}

//nolint:wsl_v5 // The parsing branches stay grouped by validation stage.
func (s *Store) extractPayload(raw string) (string, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return "", errInvalidPayload
	}

	limit := defaultMaxPayloadBytes
	if s != nil && s.maxPayloadBytes > 0 {
		limit = s.maxPayloadBytes
	}
	if len(trimmed) > limit {
		return "", errPayloadTooLarge
	}

	if !strings.HasPrefix(trimmed, "```") {
		return trimmed, nil
	}

	_, rest, ok := strings.Cut(trimmed, "\n")
	if !ok {
		return "", errInvalidPayload
	}

	content := strings.TrimSpace(strings.TrimSuffix(rest, "```"))
	if content == "" || !strings.HasSuffix(trimmed, "```") {
		return "", errInvalidPayload
	}

	return content, nil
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

//nolint:gocritic // Copying the DTO keeps normalization side-effect free.
func normalizeState(state SimState) SimState {
	if state.Version <= 0 {
		state.Version = SaveVersion
	}

	if state.Narrative.Flags == nil {
		state.Narrative.Flags = map[string]string{}
	}

	return state
}

func validateImportedPayload(payload *SavePayload) error {
	if payload == nil {
		return errInvalidPayload
	}

	if strings.TrimSpace(payload.Type) != SaveType {
		return errInvalidPayload
	}

	if payload.Version != SaveVersion {
		return errInvalidPayload
	}

	if payload.State.Version != SaveVersion {
		return errInvalidPayload
	}

	if payload.State.Session.StartedAt.IsZero() || payload.State.Session.UpdatedAt.IsZero() {
		return errInvalidPayload
	}

	if strings.TrimSpace(payload.State.Protagonist.Name) == "" {
		return errInvalidPayload
	}

	if strings.TrimSpace(payload.State.World.LocationName) == "" {
		return errInvalidPayload
	}

	if len(payload.State.Narrative.Summary) == 0 {
		return errInvalidPayload
	}

	return nil
}

func stateKey(roomID, threadID, userID string) string {
	return namespacedKey("chatbot:sim:state", roomID, threadID, userID)
}

func snapshotKey(roomID, threadID, userID string) string {
	return namespacedKey("chatbot:sim:save", roomID, threadID, userID)
}

func namespacedKey(prefix, roomID, threadID, userID string) string {
	parts := []string{strings.TrimSpace(roomID)}
	if trimmed := strings.TrimSpace(threadID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	if trimmed := strings.TrimSpace(userID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	return prefix + ":{" + strings.Join(parts, ":") + "}"
}
