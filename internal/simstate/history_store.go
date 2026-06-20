package simstate

import (
	"context"
	"errors"
	"fmt"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	"github.com/valkey-io/valkey-go"
)

var errHistoryStoreUnavailable = errors.New("simulation history store unavailable")

const simulationHistoryMaxRecords = 200

type HistoryStore struct {
	client valkey.Client
	ttl    time.Duration
}

func NewHistoryStore(client valkey.Client, ttl time.Duration) *HistoryStore {
	return &HistoryStore{client: client, ttl: ttl}
}

func (s *HistoryStore) Append(ctx context.Context, roomID, threadID, userID string, record TurnRecord) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("append simulation history client: %w", err)
	}

	if record.Sequence <= 0 {
		sequence, seqErr := client.Do(ctx, client.B().Incr().Key(historySequenceKey(roomID, threadID, userID)).Build()).AsInt64()
		if seqErr != nil {
			return fmt.Errorf("next simulation history sequence: %w", seqErr)
		}

		record.Sequence = sequence
	}

	if record.SavedAt.IsZero() {
		record.SavedAt = time.Now().UTC()
	}

	record.State = normalizeState(record.State)
	if record.Turn <= 0 {
		record.Turn = record.State.Session.Turn
	}

	raw, err := json.Marshal(record)
	if err != nil {
		return fmt.Errorf("encode simulation history record: %w", err)
	}

	builder := client.B()
	results := []valkey.ValkeyResult{
		client.Do(ctx, builder.Rpush().Key(historyKey(roomID, threadID, userID)).Element(string(raw)).Build()),
		client.Do(ctx, builder.Ltrim().Key(historyKey(roomID, threadID, userID)).Start(int64(-simulationHistoryMaxRecords)).Stop(-1).Build()),
	}

	if s.ttl > 0 {
		results = append(results,
			client.Do(ctx, builder.Expire().Key(historyKey(roomID, threadID, userID)).Seconds(int64(s.ttl.Seconds())).Build()),
			client.Do(ctx, builder.Expire().Key(historySequenceKey(roomID, threadID, userID)).Seconds(int64(s.ttl.Seconds())).Build()),
		)
	}

	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("append simulation history: %w", err)
		}
	}

	return nil
}

func (s *HistoryStore) LoadAll(ctx context.Context, roomID, threadID, userID string) ([]TurnRecord, error) {
	client, err := s.clientOrError()
	if err != nil {
		return nil, fmt.Errorf("load simulation history client: %w", err)
	}

	resp := client.Do(ctx, client.B().Lrange().Key(historyKey(roomID, threadID, userID)).Start(int64(-simulationHistoryMaxRecords)).Stop(-1).Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return []TurnRecord{}, nil
		}

		return nil, fmt.Errorf("load simulation history: %w", respErr)
	}

	values, err := resp.AsStrSlice()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return []TurnRecord{}, nil
		}

		return nil, fmt.Errorf("decode simulation history list: %w", err)
	}

	records := make([]TurnRecord, 0, len(values))
	for _, value := range values {
		var record TurnRecord

		if err := json.Unmarshal([]byte(value), &record); err != nil {
			return nil, fmt.Errorf("decode simulation history record: %w", err)
		}

		record.State = normalizeState(record.State)
		records = append(records, record)
	}

	return records, nil
}

func (s *HistoryStore) Reset(ctx context.Context, roomID, threadID, userID string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("reset simulation history client: %w", err)
	}

	results := client.DoMulti(ctx,
		client.B().Del().Key(historyKey(roomID, threadID, userID)).Build(),
		client.B().Del().Key(historySequenceKey(roomID, threadID, userID)).Build(),
	)
	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("reset simulation history: %w", err)
		}
	}

	return nil
}

func (s *HistoryStore) clientOrError() (valkey.Client, error) {
	if s == nil || s.client == nil {
		return nil, errHistoryStoreUnavailable
	}

	return s.client, nil
}

func historyKey(roomID, threadID, userID string) string {
	return simulationScopeKey("chatbot:sim:history", roomID, threadID, userID)
}

func historySequenceKey(roomID, threadID, userID string) string {
	return simulationScopeKey("chatbot:sim:history:seq", roomID, threadID, userID)
}
