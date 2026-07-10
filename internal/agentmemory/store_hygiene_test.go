package agentmemory

import (
	"testing"
	"time"
)

func TestNormalizeRecordRejectsEmptyID(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.July, 10, 12, 0, 0, 0, time.UTC)

	for _, id := range []string{"", "   ", "\t\n"} {
		if _, _, err := normalizeRecord(Record{ID: id, RoomID: "r1", UserID: "u1"}, now); err == nil {
			t.Fatalf("normalizeRecord(ID=%q) error = nil, want empty-id rejection", id)
		}
	}
}

func TestNormalizeRecordTrimsRoomAndUserID(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.July, 10, 12, 0, 0, 0, time.UTC)

	got, _, err := normalizeRecord(Record{ID: "m1", RoomID: " r1 ", UserID: "\tu1 "}, now)
	if err != nil {
		t.Fatalf("normalizeRecord() error = %v", err)
	}

	if got.RoomID != "r1" || got.UserID != "u1" {
		t.Fatalf("normalizeRecord() RoomID=%q UserID=%q, want trimmed r1/u1", got.RoomID, got.UserID)
	}

	if got.ScopeKey != "user::u1" {
		t.Fatalf("normalizeRecord() ScopeKey=%q, want user::u1", got.ScopeKey)
	}
}

func TestUpsertRejectsEmptyIDIntegration(t *testing.T) {
	env := newIntegrationStore(t, "emptyid")

	err := env.store.Upsert(t.Context(), Record{
		ID:      "  ",
		RoomID:  env.roomID,
		UserID:  env.userID,
		Title:   "t",
		Summary: "s",
		Body:    "b",
	})
	if err == nil {
		t.Fatal("Upsert(empty id) error = nil, want rejection")
	}
}

func TestUpsertPaddedRoomIDVisibleToTrimmedReadsIntegration(t *testing.T) {
	env := newIntegrationStore(t, "padroom")
	scope := Scope{RoomID: env.roomID, UserID: env.userID}

	record := Record{
		ID:      env.recordID("padded"),
		RoomID:  " " + env.roomID + " ",
		UserID:  " " + env.userID + " ",
		Title:   "padded title",
		Summary: "padded summary",
		Body:    "padded body",
	}

	if err := env.store.Upsert(t.Context(), record); err != nil {
		t.Fatalf("Upsert() error = %v", err)
	}

	got, err := env.store.List(t.Context(), scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(got) != 1 {
		t.Fatalf("List() len = %d, want 1 (padded write must not create ghost row invisible to trimmed reads)", len(got))
	}

	if got[0].RoomID != env.roomID || got[0].UserID != env.userID {
		t.Fatalf("stored RoomID=%q UserID=%q, want trimmed values", got[0].RoomID, got[0].UserID)
	}
}
