package simstate

import (
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

func TestHistoryStoreAppendKeepsAllTurnRecords(t *testing.T) {
	t.Parallel()

	store := newTestHistoryStore(t)

	if err := store.Append(t.Context(), "room", "thread-a", "user-1", TurnRecord{
		Sequence: 1,
		Turn:     1,
		SavedAt:  testState().Session.UpdatedAt,
		Reason:   "normal_turn",
		State:    testState(),
	}); err != nil {
		t.Fatalf("Append(first) error = %v", err)
	}

	next := testState()

	next.Session.Turn = 2

	if err := store.Append(t.Context(), "room", "thread-a", "user-1", TurnRecord{
		Sequence: 2,
		Turn:     2,
		SavedAt:  next.Session.UpdatedAt,
		Reason:   "normal_turn",
		State:    next,
	}); err != nil {
		t.Fatalf("Append(second) error = %v", err)
	}

	records, err := store.LoadAll(t.Context(), "room", "thread-a", "user-1")
	if err != nil {
		t.Fatalf("LoadAll() error = %v", err)
	}

	if len(records) != 2 {
		t.Fatalf("len(records) = %d, want 2", len(records))
	}

	if records[0].Sequence != 1 || records[1].Sequence != 2 {
		t.Fatalf("records = %#v, want sequences 1 and 2", records)
	}
}

func newTestHistoryStore(t *testing.T) *HistoryStore {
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

	return NewHistoryStore(client, time.Minute)
}
