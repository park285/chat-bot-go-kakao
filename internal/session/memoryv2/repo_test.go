package memoryv2

import (
	"context"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	json "github.com/park285/shared-go/pkg/json"
	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

type shortDoMultiClient struct {
	valkey.Client

	results []valkey.ValkeyResult
}

func (c shortDoMultiClient) DoMulti(_ context.Context, _ ...valkey.Completed) []valkey.ValkeyResult {
	return c.results
}

func newTestRepository(t *testing.T) (*ValkeyRepository, *miniredis.Miniredis, valkey.Client) {
	t.Helper()

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(client.Close)

	repo := NewValkeyRepository(client, RoughEstimator{}, DefaultRecentEmergencyCeiling)

	repo.now = func() time.Time {
		return time.Date(2026, time.April, 5, 15, 4, 5, 0, time.UTC)
	}

	return repo, server, client
}

func mustMarshalTurn(t *testing.T, turn any) string {
	t.Helper()

	raw, err := json.Marshal(turn)
	if err != nil {
		t.Fatalf("Marshal() error = %v", err)
	}

	return string(raw)
}

func loadStoredTurns(t *testing.T, client valkey.Client, sid string) []memtypes.Turn {
	t.Helper()

	values, err := client.Do(t.Context(), client.B().Lrange().Key(RecentKey(sid)).Start(0).Stop(-1).Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Lrange() error = %v", err)
	}

	turns := make([]memtypes.Turn, 0, len(values))
	for _, value := range values {
		var turn memtypes.Turn

		if err := json.Unmarshal([]byte(value), &turn); err != nil {
			t.Fatalf("Unmarshal() error = %v", err)
		}

		turns = append(turns, turn)
	}

	return turns
}
