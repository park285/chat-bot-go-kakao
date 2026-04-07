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

const (
	defaultMaxPayloadBytes = 16 * 1024
	defaultProtagonistName = "주인공"
)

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

type rawValueResult struct {
	raw string
	ok  bool
	err error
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
	var state SimState

	ok, err := loadJSONValue(ctx, s, stateKey(roomID, threadID, userID), "simulation state", &state)
	if err != nil {
		return SimState{}, false, fmt.Errorf("load simulation state raw value: %w", err)
	}

	if !ok {
		return SimState{}, false, nil
	}

	return normalizeState(state), true, nil
}

//nolint:gocritic // Copying the DTO keeps the persistence API simple for callers.
func (s *Store) Save(ctx context.Context, roomID, threadID, userID string, state SimState) error {
	state = normalizeState(state)

	if err := s.marshalAndSaveValue(ctx, stateKey(roomID, threadID, userID), state, "simulation state"); err != nil {
		return fmt.Errorf("marshal and save simulation state: %w", err)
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

	payload, err := s.decodePayload(raw, false)
	if err != nil {
		return SimState{}, false, fmt.Errorf("decode simulation snapshot payload: %w", err)
	}

	state := normalizeState(payload.State)

	return state, true, nil
}

//nolint:gocritic // Copying the DTO keeps snapshot persistence simple for callers.
func (s *Store) SaveSnapshot(ctx context.Context, roomID, threadID, userID string, state SimState) error {
	raw, err := s.Export(state)
	if err != nil {
		return fmt.Errorf("encode simulation snapshot: %w", err)
	}

	if _, err := s.decodePayload(raw, false); err != nil {
		return fmt.Errorf("validate simulation snapshot: %w", err)
	}

	if err := s.saveRawValue(ctx, snapshotKey(roomID, threadID, userID), raw, "simulation snapshot"); err != nil {
		return fmt.Errorf("save simulation snapshot raw value: %w", err)
	}

	return nil
}

func (s *Store) Reset(ctx context.Context, roomID, threadID, userID string) error {
	if err := s.deleteKey(ctx, stateKey(roomID, threadID, userID), "simulation state"); err != nil {
		return fmt.Errorf("reset simulation state raw value: %w", err)
	}

	return nil
}

//nolint:gocritic // Copying the DTO keeps checkpoint persistence simple for callers.
func (s *Store) SaveCheckpoint(ctx context.Context, roomID, threadID, userID string, checkpoint Checkpoint) error {
	normalizeCheckpoint(&checkpoint)

	if err := s.marshalAndSaveValue(ctx, checkpointKey(roomID, threadID, userID), checkpoint, "simulation checkpoint"); err != nil {
		return fmt.Errorf("marshal and save simulation checkpoint: %w", err)
	}

	return nil
}

func (s *Store) LoadCheckpoint(ctx context.Context, roomID, threadID, userID string) (Checkpoint, bool, error) {
	var checkpoint Checkpoint

	ok, err := loadJSONValue(ctx, s, checkpointKey(roomID, threadID, userID), "simulation checkpoint", &checkpoint)
	if err != nil {
		return Checkpoint{}, false, fmt.Errorf("load simulation checkpoint raw value: %w", err)
	}

	if !ok {
		return Checkpoint{}, false, nil
	}

	normalizeCheckpoint(&checkpoint)

	return checkpoint, true, nil
}

func (s *Store) ResetCheckpoint(ctx context.Context, roomID, threadID, userID string) error {
	if err := s.deleteKey(ctx, checkpointKey(roomID, threadID, userID), "simulation checkpoint"); err != nil {
		return fmt.Errorf("reset simulation checkpoint raw value: %w", err)
	}

	return nil
}

func loadRawValue(ctx context.Context, s *Store, key, kind string) rawValueResult {
	client, err := s.clientOrError()
	if err != nil {
		return rawValueResult{err: fmt.Errorf("load %s client: %w", kind, err)}
	}

	resp := client.Do(ctx, client.B().Get().Key(key).Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return rawValueResult{}
		}

		return rawValueResult{err: fmt.Errorf("load %s: %w", kind, respErr)}
	}

	raw, err := resp.ToString()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return rawValueResult{}
		}

		return rawValueResult{err: fmt.Errorf("decode %s: %w", kind, err)}
	}

	return rawValueResult{raw: raw, ok: true}
}

func loadJSONValue(ctx context.Context, s *Store, key, kind string, target any) (bool, error) {
	result := loadRawValue(ctx, s, key, kind)
	if result.err != nil {
		return false, fmt.Errorf("load %s raw value: %w", kind, result.err)
	}

	if !result.ok {
		return false, nil
	}

	if err := jsonx.Unmarshal([]byte(result.raw), target); err != nil {
		return false, fmt.Errorf("decode %s json: %w", kind, err)
	}

	return true, nil
}

func (s *Store) saveRawValue(ctx context.Context, key, value, kind string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("save %s client: %w", kind, err)
	}

	builder := client.B()
	results := []valkey.ValkeyResult{
		client.Do(ctx, builder.Set().Key(key).Value(value).Build()),
	}

	if s.ttl > 0 {
		results = append(results, client.Do(ctx, builder.Expire().Key(key).Seconds(int64(s.ttl.Seconds())).Build()))
	}

	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("save %s: %w", kind, err)
		}
	}

	return nil
}

func (s *Store) marshalAndSaveValue(ctx context.Context, key string, value any, kind string) error {
	raw, err := jsonx.Marshal(value)
	if err != nil {
		return fmt.Errorf("encode %s: %w", kind, err)
	}

	if err := s.saveRawValue(ctx, key, string(raw), kind); err != nil {
		return fmt.Errorf("save %s raw value: %w", kind, err)
	}

	return nil
}

func (s *Store) deleteKey(ctx context.Context, key, kind string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("reset %s client: %w", kind, err)
	}

	if err := client.Do(ctx, client.B().Del().Key(key).Build()).Error(); err != nil {
		return fmt.Errorf("reset %s: %w", kind, err)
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
	payload, err := s.decodePayload(raw, true)
	if err != nil {
		return SimState{}, fmt.Errorf("decode simulation payload: %w", err)
	}

	state := normalizeState(payload.State)

	return state, nil
}

func (s *Store) extractPayload(raw string, enforceLimit bool) (string, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return "", errInvalidPayload
	}

	if enforceLimit {
		limit := defaultMaxPayloadBytes

		if s != nil && s.maxPayloadBytes > 0 {
			limit = s.maxPayloadBytes
		}

		if len(trimmed) > limit {
			return "", errPayloadTooLarge
		}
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

func (s *Store) decodePayload(raw string, enforceLimit bool) (SavePayload, error) {
	payloadText, err := s.extractPayload(raw, enforceLimit)
	if err != nil {
		return SavePayload{}, fmt.Errorf("extract simulation payload: %w", err)
	}

	var payload SavePayload
	if err := jsonx.Unmarshal([]byte(payloadText), &payload); err != nil {
		return SavePayload{}, fmt.Errorf("%w: %w", errInvalidPayload, err)
	}

	if err := validateImportedPayload(&payload); err != nil {
		return SavePayload{}, errInvalidPayload
	}

	return payload, nil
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

	if strings.TrimSpace(state.Protagonist.Name) == "" {
		state.Protagonist.Name = defaultProtagonistName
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

func normalizeCheckpoint(checkpoint *Checkpoint) {
	if checkpoint == nil {
		return
	}

	if checkpoint.Version <= 0 {
		checkpoint.Version = SaveVersion
	}

	if checkpoint.SavedAt.IsZero() {
		checkpoint.SavedAt = time.Now().UTC()
	}

	checkpoint.State = normalizeState(checkpoint.State)
	if checkpoint.SourceTurn <= 0 {
		checkpoint.SourceTurn = checkpoint.State.Session.Turn
	}
}

func stateKey(roomID, _, userID string) string {
	return simulationScopeKey("chatbot:sim:state", roomID, userID)
}

func snapshotKey(roomID, _, userID string) string {
	return simulationScopeKey("chatbot:sim:save", roomID, userID)
}

func checkpointKey(roomID, _, userID string) string {
	return simulationScopeKey("chatbot:sim:checkpoint", roomID, userID)
}

func simulationScopeKey(prefix, roomID, userID string) string {
	parts := []string{strings.TrimSpace(roomID)}

	if trimmed := strings.TrimSpace(userID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	return prefix + ":{" + strings.Join(parts, ":") + "}"
}
