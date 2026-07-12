package agentmemory

import (
	"errors"
	"math"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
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

func TestNormalizeRecordEnforcesMemoryDocumentLimits(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.July, 12, 12, 0, 0, 0, time.UTC)
	valid := Record{ID: "m1", RoomID: "r1", UserID: "u1", Title: "title", Summary: "summary", Body: "body"}
	tests := []struct {
		name   string
		mutate func(*Record)
	}{
		{name: "title", mutate: func(record *Record) { record.Title = strings.Repeat("가", memcapture.MaxTitleRunes+1) }},
		{name: "summary", mutate: func(record *Record) { record.Summary = strings.Repeat("나", memcapture.MaxSummaryRunes+1) }},
		{name: "body", mutate: func(record *Record) { record.Body = strings.Repeat("다", memcapture.MaxBodyRunes+1) }},
		{name: "tag count", mutate: func(record *Record) { record.Tags = make([]string, memcapture.MaxTags+1) }},
		{name: "tag length", mutate: func(record *Record) { record.Tags = []string{strings.Repeat("라", memcapture.MaxTagRunes+1)} }},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			record := valid
			test.mutate(&record)

			_, _, err := normalizeRecord(record, now)
			if !errors.Is(err, memcapture.ErrInvalidMemoryDocument) {
				t.Fatalf("normalizeRecord() error = %v, want ErrInvalidMemoryDocument", err)
			}
		})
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

func TestUpsertRejectsBlankRoomIntegration(t *testing.T) {
	env := newIntegrationStore(t, "blank-room")

	err := env.store.Upsert(t.Context(), Record{
		ID:         env.recordID("blank-room"),
		RoomID:     " \t ",
		UserID:     env.userID,
		Title:      "invalid room",
		Importance: 0.5,
	})
	if err == nil {
		t.Fatal("Upsert(blank room) error = nil, want rejection")
	}
}

func TestUpsertRejectsMismatchedScopeIntegration(t *testing.T) {
	env := newIntegrationStore(t, "mismatched-scope")

	err := env.store.Upsert(t.Context(), Record{
		ID:         env.recordID("mismatched-scope"),
		ScopeKey:   "user::different-user",
		RoomID:     env.roomID,
		UserID:     env.userID,
		Title:      "invalid scope",
		Importance: 0.5,
	})
	if err == nil {
		t.Fatal("Upsert(mismatched scope) error = nil, want rejection")
	}
}

func TestUpsertRejectsInvalidImportanceIntegration(t *testing.T) {
	env := newIntegrationStore(t, "invalid-importance")

	tests := []struct {
		name       string
		importance float64
	}{
		{name: "nan", importance: math.NaN()},
		{name: "positive infinity", importance: math.Inf(1)},
		{name: "negative infinity", importance: math.Inf(-1)},
		{name: "below range", importance: -0.01},
		{name: "above range", importance: 1.01},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			err := env.store.Upsert(t.Context(), Record{
				ID:         env.recordID(tt.name),
				RoomID:     env.roomID,
				UserID:     env.userID,
				Title:      tt.name,
				Importance: tt.importance,
			})
			if err == nil {
				t.Fatalf("Upsert(importance=%v) error = nil, want rejection", tt.importance)
			}
		})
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

func TestUpsertTrimsMemoryIdentifiersIntegration(t *testing.T) {
	env := newIntegrationStore(t, "trim-identifiers")
	scope := Scope{RoomID: env.roomID, UserID: env.userID}
	recordID := env.recordID("trimmed")

	err := env.store.Upsert(t.Context(), Record{
		ID:         " " + recordID + " ",
		ScopeKey:   " " + scope.Key() + " ",
		RoomID:     " " + scope.RoomID + " ",
		UserID:     " " + scope.UserID + " ",
		ThreadID:   " thread-1 ",
		Title:      "trimmed identifiers",
		Importance: 0.5,
	})
	if err != nil {
		t.Fatalf("Upsert() error = %v", err)
	}

	got, err := env.store.List(t.Context(), scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(got) != 1 {
		t.Fatalf("List() len = %d, want 1", len(got))
	}

	if got[0].ID != recordID || got[0].ScopeKey != scope.Key() ||
		got[0].RoomID != scope.RoomID || got[0].UserID != scope.UserID || got[0].ThreadID != "thread-1" {
		t.Fatalf("stored identifiers = %#v, want trimmed values", got[0])
	}
}

func TestStoreRejectsMemoryOwnershipCollisionIntegration(t *testing.T) {
	env := newIntegrationStore(t, "ownership-collision")
	ctx := t.Context()
	original := Record{
		ID:         env.recordID("shared"),
		RoomID:     env.roomID,
		UserID:     env.userID,
		ThreadID:   "thread-original",
		Title:      "original owner",
		Importance: 0.5,
	}

	if err := env.store.Upsert(ctx, original); err != nil {
		t.Fatalf("Upsert(original) error = %v", err)
	}

	tests := []struct {
		name   string
		mutate func(*Record)
	}{
		{name: "room", mutate: func(record *Record) { record.RoomID += "-other" }},
		{name: "user and scope", mutate: func(record *Record) { record.UserID += "-other" }},
		{name: "thread", mutate: func(record *Record) { record.ThreadID += "-other" }},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			collision := original
			tt.mutate(&collision)

			collision.Title = "different owner"
			if err := env.store.Upsert(t.Context(), collision); !errors.Is(err, ErrMemoryOwnershipConflict) {
				t.Fatalf("Upsert(collision) error = %v, want ErrMemoryOwnershipConflict", err)
			}
		})
	}

	got, err := env.store.List(ctx, Scope{RoomID: original.RoomID, UserID: original.UserID}, 10)
	if err != nil {
		t.Fatalf("List(original owner) error = %v", err)
	}

	if len(got) != 1 || got[0].Title != original.Title || got[0].ThreadID != original.ThreadID {
		t.Fatalf("original row after collision = %#v, want unchanged original", got)
	}
}
