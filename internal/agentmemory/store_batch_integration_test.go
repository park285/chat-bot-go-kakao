package agentmemory

import (
	"errors"
	"math"
	"strings"
	"testing"
	"time"
)

func TestStoreUpsertBatchInsertsMultipleRecordsIntegration(t *testing.T) {
	env := newIntegrationStore(t, "batch-insert")
	ctx := t.Context()
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-b1"}
	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)

	records := []Record{
		{ID: env.recordID("one"), ScopeKey: scope.Key(), RoomID: scope.RoomID, UserID: scope.UserID, ThreadID: scope.ThreadID, Title: "first", Summary: "s1", Body: "b1", Tags: []string{"a"}, Importance: 0.3, SourceKind: testSourceKindChatTurn, CreatedAt: now, UpdatedAt: now},
		{ID: env.recordID("two"), ScopeKey: scope.Key(), RoomID: scope.RoomID, UserID: scope.UserID, ThreadID: scope.ThreadID, Title: "second", Summary: "s2", Body: "b2", Tags: []string{"b", "c"}, Importance: 0.6, SourceKind: testSourceKindChatTurn, CreatedAt: now, UpdatedAt: now},
		{ID: env.recordID("three"), ScopeKey: scope.Key(), RoomID: scope.RoomID, UserID: scope.UserID, ThreadID: scope.ThreadID, Title: "third", Summary: "s3", Body: "b3", Importance: 0.9, SourceKind: testSourceKindChatTurn, CreatedAt: now, UpdatedAt: now},
	}

	if err := env.store.UpsertBatch(ctx, records); err != nil {
		t.Fatalf("UpsertBatch(insert) error = %v", err)
	}

	got, err := env.store.List(ctx, scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(got) != 3 {
		t.Fatalf("List() len = %d, want 3", len(got))
	}

	byID := make(map[string]Record, len(got))
	for _, record := range got {
		byID[record.ID] = record
	}

	third, ok := byID[env.recordID("three")]
	if !ok {
		t.Fatalf("List() missing batched record %q", env.recordID("three"))
	}

	if third.Title != "third" || third.Importance != 0.9 || len(third.Tags) != 0 {
		t.Fatalf("batched record three = %#v, want title/importance and empty tags", third)
	}

	second := byID[env.recordID("two")]
	if strings.Join(second.Tags, ",") != "b,c" {
		t.Fatalf("batched record two tags = %#v, want [b c]", second.Tags)
	}
}

func TestStoreUpsertBatchUpdatesExistingRecordIntegration(t *testing.T) {
	env := newIntegrationStore(t, "batch-update")
	ctx := t.Context()
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-b2"}
	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)

	seed := Record{ID: env.recordID("dup"), ScopeKey: scope.Key(), RoomID: scope.RoomID, UserID: scope.UserID, ThreadID: scope.ThreadID, Title: "old title", Summary: "old", Body: "old body", Tags: []string{"old"}, Importance: 0.2, SourceKind: testSourceKindChatTurn, CreatedAt: now}
	if err := env.store.Upsert(ctx, seed); err != nil {
		t.Fatalf("Upsert(seed) error = %v", err)
	}

	updated := seed

	updated.Title = "new title"
	updated.Tags = []string{"new", "tag"}
	updated.Importance = 0.95
	updated.UpdatedAt = now.Add(time.Hour)

	fresh := Record{ID: env.recordID("fresh"), ScopeKey: scope.Key(), RoomID: scope.RoomID, UserID: scope.UserID, ThreadID: scope.ThreadID, Title: "fresh", Summary: "f", Body: "fb", Importance: 0.5, SourceKind: testSourceKindChatTurn, CreatedAt: now, UpdatedAt: now}

	if err := env.store.UpsertBatch(ctx, []Record{updated, fresh}); err != nil {
		t.Fatalf("UpsertBatch(update+insert) error = %v", err)
	}

	got, err := env.store.List(ctx, scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(got) != 2 {
		t.Fatalf("List() len = %d, want 2 (update must not duplicate row)", len(got))
	}

	byID := make(map[string]Record, len(got))
	for _, record := range got {
		byID[record.ID] = record
	}

	dup := byID[env.recordID("dup")]
	if dup.Title != "new title" || dup.Importance != 0.95 || strings.Join(dup.Tags, ",") != "new,tag" {
		t.Fatalf("batched update row = %#v, want updated fields", dup)
	}
}

func TestStoreUpsertBatchOwnershipCollisionRollsBackIntegration(t *testing.T) {
	env := newIntegrationStore(t, "batch-ownership-collision")
	ctx := t.Context()
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-original"}
	original := Record{
		ID:         env.recordID("original"),
		RoomID:     scope.RoomID,
		UserID:     scope.UserID,
		ThreadID:   scope.ThreadID,
		Title:      "original",
		Importance: 0.5,
	}

	if err := env.store.Upsert(ctx, original); err != nil {
		t.Fatalf("Upsert(original) error = %v", err)
	}

	fresh := Record{
		ID:         env.recordID("fresh"),
		RoomID:     scope.RoomID,
		UserID:     scope.UserID,
		ThreadID:   scope.ThreadID,
		Title:      "must roll back",
		Importance: 0.5,
	}
	collision := original

	collision.ThreadID = "thread-other"
	collision.Title = "must not overwrite"

	err := env.store.UpsertBatch(ctx, []Record{fresh, collision})
	if !errors.Is(err, ErrMemoryOwnershipConflict) {
		t.Fatalf("UpsertBatch(collision) error = %v, want ErrMemoryOwnershipConflict", err)
	}

	got, err := env.store.List(ctx, scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(got) != 1 || got[0].ID != original.ID || got[0].Title != original.Title || got[0].ThreadID != original.ThreadID {
		t.Fatalf("rows after failed batch = %#v, want unchanged original only", got)
	}
}

func TestStoreUpsertBatchRejectsInvalidRecordsBeforeWritingIntegration(t *testing.T) {
	env := newIntegrationStore(t, "batch-invalid")
	ctx := t.Context()
	valid := Record{
		ID:         env.recordID("valid"),
		RoomID:     env.roomID,
		UserID:     env.userID,
		Title:      "must not be written",
		Importance: 0.5,
	}

	invalid := []Record{
		{ID: " \t ", RoomID: env.roomID, UserID: env.userID, Importance: 0.5},
		{ID: env.recordID("blank-room"), RoomID: " \t ", UserID: env.userID, Importance: 0.5},
		{ID: env.recordID("mismatched-scope"), ScopeKey: "user::other", RoomID: env.roomID, UserID: env.userID, Importance: 0.5},
		{ID: env.recordID("invalid-importance"), RoomID: env.roomID, UserID: env.userID, Importance: math.NaN()},
	}

	for i := range invalid {
		if err := env.store.UpsertBatch(ctx, []Record{valid, invalid[i]}); err == nil {
			t.Fatalf("UpsertBatch(invalid record %d) error = nil, want rejection", i)
		}
	}

	got, err := env.store.List(ctx, Scope{RoomID: env.roomID, UserID: env.userID}, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(got) != 0 {
		t.Fatalf("List() after rejected batches = %#v, want no writes", got)
	}
}

func TestStoreUpsertBatchTrimsMemoryIdentifiersIntegration(t *testing.T) {
	env := newIntegrationStore(t, "batch-trim-identifiers")
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-batch"}
	recordID := env.recordID("trimmed")

	err := env.store.UpsertBatch(t.Context(), []Record{{
		ID:         " " + recordID + " ",
		ScopeKey:   " " + scope.Key() + " ",
		RoomID:     " " + scope.RoomID + " ",
		UserID:     " " + scope.UserID + " ",
		ThreadID:   " " + scope.ThreadID + " ",
		Importance: 0.5,
	}})
	if err != nil {
		t.Fatalf("UpsertBatch() error = %v", err)
	}

	got, err := env.store.List(t.Context(), scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(got) != 1 || got[0].ID != recordID || got[0].RoomID != scope.RoomID ||
		got[0].UserID != scope.UserID || got[0].ThreadID != scope.ThreadID || got[0].ScopeKey != scope.Key() {
		t.Fatalf("stored batch identifiers = %#v, want trimmed values", got)
	}
}

//nolint:gocyclo // 단건/배치 결과의 모든 필드를 한 흐름에서 비교하는 통합 회귀 테스트다.
func TestStoreUpsertAndUpsertBatchHaveSameNormalizationIntegration(t *testing.T) {
	env := newIntegrationStore(t, "batch-parity")
	ctx := t.Context()
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-b3"}

	base := Record{RoomID: scope.RoomID, UserID: scope.UserID, ThreadID: scope.ThreadID, Title: "parity", Summary: "ps", Body: "pb", Importance: 0.42, SourceKind: testSourceKindChatTurn}

	single := base

	single.ID = env.recordID("single")

	batched := base

	batched.ID = env.recordID("batched")

	if err := env.store.Upsert(ctx, single); err != nil {
		t.Fatalf("Upsert() error = %v", err)
	}

	if err := env.store.UpsertBatch(ctx, []Record{batched}); err != nil {
		t.Fatalf("UpsertBatch() error = %v", err)
	}

	got, err := env.store.List(ctx, scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	byID := make(map[string]Record, len(got))
	for _, record := range got {
		byID[record.ID] = record
	}

	a, ok := byID[env.recordID("single")]
	if !ok {
		t.Fatal("List() missing Upsert row")
	}

	b, ok := byID[env.recordID("batched")]
	if !ok {
		t.Fatal("List() missing UpsertBatch row")
	}

	if a.ScopeKey != b.ScopeKey || a.ScopeKey != scope.Key() {
		t.Fatalf("scope_key mismatch: Upsert=%q UpsertBatch=%q want=%q", a.ScopeKey, b.ScopeKey, scope.Key())
	}

	// 미설정 tags는 두 경로 모두 빈 슬라이스로 저장돼 읽을 때 길이 0이어야 한다.
	if len(a.Tags) != 0 || len(b.Tags) != 0 {
		t.Fatalf("tags normalization differs: Upsert=%#v UpsertBatch=%#v", a.Tags, b.Tags)
	}

	if a.Importance != b.Importance || a.Title != b.Title || a.Summary != b.Summary || a.Body != b.Body || a.SourceKind != b.SourceKind {
		t.Fatalf("content normalization differs: Upsert=%#v UpsertBatch=%#v", a, b)
	}

	// 정규화 규칙: CreatedAt 미설정→now, UpdatedAt 미설정→CreatedAt. round-trip 후에도 동일해야 한다.
	if !a.CreatedAt.Equal(a.UpdatedAt) || !b.CreatedAt.Equal(b.UpdatedAt) {
		t.Fatalf("created/updated default differs: Upsert(%v/%v) UpsertBatch(%v/%v)", a.CreatedAt, a.UpdatedAt, b.CreatedAt, b.UpdatedAt)
	}
}
