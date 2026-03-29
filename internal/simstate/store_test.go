package simstate

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

func TestStateKey(t *testing.T) {
	t.Parallel()

	if got := stateKey(" room ", " thread ", " user "); got != "chatbot:sim:state:{room:user}" {
		t.Fatalf("stateKey() = %q, want %q", got, "chatbot:sim:state:{room:user}")
	}

	if got := stateKey(" room ", "", " user "); got != "chatbot:sim:state:{room:user}" {
		t.Fatalf("stateKey() = %q, want %q", got, "chatbot:sim:state:{room:user}")
	}
}

func TestStateStoreNilReceiverBehavior(t *testing.T) {
	t.Parallel()

	var store *Store

	loaded, ok, err := store.Load(t.Context(), "room", "thread", "user")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Load() error = %v, want %v", err, errStoreUnavailable)
	}

	if ok {
		t.Fatal("Load() ok = true, want false")
	}

	if loaded.Version != 0 {
		t.Fatalf("Load() state = %#v, want zero value", loaded)
	}

	if err := store.Save(t.Context(), "room", "thread", "user", testState()); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Save() error = %v, want %v", err, errStoreUnavailable)
	}

	if err := store.Reset(t.Context(), "room", "thread", "user"); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Reset() error = %v, want %v", err, errStoreUnavailable)
	}
}

func TestStateStoreNilClientBehavior(t *testing.T) {
	t.Parallel()

	store := NewStore(nil, time.Minute, 1024)

	loaded, ok, err := store.Load(t.Context(), "room", "thread", "user")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Load() error = %v, want %v", err, errStoreUnavailable)
	}

	if ok {
		t.Fatal("Load() ok = true, want false")
	}

	if loaded.Version != 0 {
		t.Fatalf("Load() state = %#v, want zero value", loaded)
	}

	if err := store.Save(t.Context(), "room", "thread", "user", testState()); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Save() error = %v, want %v", err, errStoreUnavailable)
	}

	if err := store.Reset(t.Context(), "room", "thread", "user"); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Reset() error = %v, want %v", err, errStoreUnavailable)
	}
}

func TestStateStoreSaveLoadReset(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	ctx := t.Context()
	state := testState()

	if err := store.Save(ctx, "room", "thread-a", "user-1", state); err != nil {
		t.Fatalf("Save(thread-a) error = %v", err)
	}

	assertStateStoredForThread(ctx, t, store, "thread-a", &state)
	assertStateStoredForThread(ctx, t, store, "thread-b", &state)

	if saveErr := store.Save(ctx, "room", "thread-b", "user-1", state); saveErr != nil {
		t.Fatalf("Save(thread-b same scope) error = %v", saveErr)
	}

	if resetErr := store.Reset(ctx, "room", " thread-a ", "user-1"); resetErr != nil {
		t.Fatalf("Reset() error = %v", resetErr)
	}

	assertStateClearedForThread(ctx, t, store, "thread-a")
	assertStateClearedForThread(ctx, t, store, "thread-b")
}

func TestSnapshotStoreSaveAndLoad(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	ctx := t.Context()
	state := testState()

	if err := store.SaveSnapshot(ctx, "room", "thread-a", "user-1", state); err != nil {
		t.Fatalf("SaveSnapshot() error = %v", err)
	}

	loaded, ok, err := store.LoadSnapshot(ctx, "room", "thread-a", "user-1")
	if err != nil {
		t.Fatalf("LoadSnapshot() error = %v", err)
	}

	if !ok {
		t.Fatal("LoadSnapshot() ok = false, want true")
	}

	assertStateEqual(t, loaded, state)

	shared, ok, err := store.LoadSnapshot(ctx, "room", "thread-b", "user-1")
	if err != nil {
		t.Fatalf("LoadSnapshot(shared scope) error = %v", err)
	}

	if !ok {
		t.Fatal("LoadSnapshot(shared scope) ok = false, want true")
	}

	assertStateEqual(t, shared, state)
}

func TestSnapshotStoreSaveAndLoadAllowsPayloadsLargerThanImportLimit(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.maxPayloadBytes = 512

	state := testState()
	largeSummary := strings.Repeat("긴 서사 요약 문장. ", 80)

	state.Narrative.Summary = []string{largeSummary, largeSummary}
	state.Narrative.Inventory = []string{strings.Repeat("긴 인벤토리 항목, ", 40)}

	exported, err := store.Export(state)
	if err != nil {
		t.Fatalf("Export() error = %v", err)
	}

	if len(exported) <= store.maxPayloadBytes {
		t.Fatalf("len(exported) = %d, want > %d", len(exported), store.maxPayloadBytes)
	}

	if saveErr := store.SaveSnapshot(t.Context(), "room", "thread-a", "user-1", state); saveErr != nil {
		t.Fatalf("SaveSnapshot() error = %v", saveErr)
	}

	loaded, ok, err := store.LoadSnapshot(t.Context(), "room", "thread-a", "user-1")
	if err != nil {
		t.Fatalf("LoadSnapshot() error = %v", err)
	}

	if !ok {
		t.Fatal("LoadSnapshot() ok = false, want true")
	}

	assertStateEqual(t, loaded, state)
}

func TestSnapshotStoreSaveRejectsStateThatCannotBeImported(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	invalid := SimState{Version: SaveVersion}

	if err := store.SaveSnapshot(t.Context(), "room", "thread-a", "user-1", invalid); !errors.Is(err, errInvalidPayload) {
		t.Fatalf("SaveSnapshot() error = %v, want %v", err, errInvalidPayload)
	}
}

func TestSnapshotStoreLoadMissing(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	loaded, ok, err := store.LoadSnapshot(t.Context(), "room", "thread", "user")
	if err != nil {
		t.Fatalf("LoadSnapshot() error = %v", err)
	}

	if ok || loaded.Version != 0 {
		t.Fatalf("LoadSnapshot() = (%#v, %v), want zero state and false", loaded, ok)
	}
}

func TestCheckpointStoreSaveLoadLatest(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	checkpoint := Checkpoint{
		Version:    SaveVersion,
		SavedAt:    time.Now().UTC(),
		SourceTurn: 20,
		Reason:     "manual_save",
		State:      testState(),
	}

	if err := store.SaveCheckpoint(t.Context(), "room", "thread-a", "user-1", checkpoint); err != nil {
		t.Fatalf("SaveCheckpoint() error = %v", err)
	}

	loaded, ok, err := store.LoadCheckpoint(t.Context(), "room", "thread-a", "user-1")
	if err != nil {
		t.Fatalf("LoadCheckpoint() error = %v", err)
	}

	if !ok {
		t.Fatal("LoadCheckpoint() ok = false, want true")
	}

	if loaded.SourceTurn != checkpoint.SourceTurn || loaded.Reason != checkpoint.Reason {
		t.Fatalf("LoadCheckpoint() = %#v, want sourceTurn=%d reason=%q", loaded, checkpoint.SourceTurn, checkpoint.Reason)
	}

	assertStateEqual(t, loaded.State, checkpoint.State)
}

func TestExportImportRoundTrip(t *testing.T) {
	t.Parallel()

	store := NewStore(nil, time.Minute, 1024)
	state := testState()

	exported, err := store.Export(state)
	if err != nil {
		t.Fatalf("Export() error = %v", err)
	}

	if !strings.Contains(exported, `"type":"chatbotgo.sim.save"`) {
		t.Fatalf("Export() = %q, want save type marker", exported)
	}

	imported, err := store.Import(exported)
	if err != nil {
		t.Fatalf("Import(exported) error = %v", err)
	}

	assertStateEqual(t, imported, state)
}

func TestImportAcceptsFencedJSON(t *testing.T) {
	t.Parallel()

	store := NewStore(nil, time.Minute, 1024)
	state := testState()

	raw, err := store.Export(state)
	if err != nil {
		t.Fatalf("Export() error = %v", err)
	}

	imported, err := store.Import("```json\n" + raw + "\n```")
	if err != nil {
		t.Fatalf("Import(fenced) error = %v", err)
	}

	assertStateEqual(t, imported, state)
}

func TestImportRejectsInvalidPayload(t *testing.T) {
	t.Parallel()

	store := NewStore(nil, time.Minute, 512)

	if _, err := store.Import(""); !errors.Is(err, errInvalidPayload) {
		t.Fatalf("Import(empty) error = %v, want %v", err, errInvalidPayload)
	}

	if _, err := store.Import(strings.Repeat("a", 513)); !errors.Is(err, errPayloadTooLarge) {
		t.Fatalf("Import(too large) error = %v, want %v", err, errPayloadTooLarge)
	}

	if _, err := store.Import(`{"type":"wrong","version":1,"state":{"version":1}}`); !errors.Is(err, errInvalidPayload) {
		t.Fatalf("Import(wrong type) error = %v, want %v", err, errInvalidPayload)
	}

	if _, err := store.Import(`{"type":"chatbotgo.sim.save","version":2,"state":{"version":2}}`); !errors.Is(err, errInvalidPayload) {
		t.Fatalf("Import(future version) error = %v, want %v", err, errInvalidPayload)
	}

	if _, err := store.Import(`{"type":"chatbotgo.sim.save","version":1,"state":{"version":1}}`); !errors.Is(err, errInvalidPayload) {
		t.Fatalf("Import(missing required fields) error = %v, want %v", err, errInvalidPayload)
	}

	if _, err := store.Import(`{"type":"chatbotgo.sim.save","version":1,"state":{"version":1,"session":{"turn":1,"startedAt":"2026-03-27T09:00:00Z","updatedAt":"2026-03-27T10:00:00Z","saveHintAt":20},"protagonist":{"name":"카푸"}}}`); !errors.Is(err, errInvalidPayload) {
		t.Fatalf("Import(missing top-level sections) error = %v, want %v", err, errInvalidPayload)
	}
}

//nolint:dupl // Session/state tests intentionally use the same miniredis bootstrap pattern.
func newTestStore(t *testing.T) *Store {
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

	return NewStore(client, time.Minute, 1024)
}

func assertStateStoredForThread(ctx context.Context, t *testing.T, store *Store, threadID string, want *SimState) {
	t.Helper()

	loaded, ok, err := store.Load(ctx, "room", threadID, "user-1")
	if err != nil {
		t.Fatalf("Load(%s) error = %v", threadID, err)
	}

	if !ok {
		t.Fatalf("Load(%s) ok = false, want true", threadID)
	}

	assertStateEqual(t, loaded, *want)
}

func assertStateClearedForThread(ctx context.Context, t *testing.T, store *Store, threadID string) {
	t.Helper()

	loaded, ok, err := store.Load(ctx, "room", threadID, "user-1")
	if err != nil {
		t.Fatalf("Load(%s after reset) error = %v", threadID, err)
	}

	if ok || loaded.Version != 0 {
		t.Fatalf("Load(%s after reset) = (%#v, %v), want zero state and false", threadID, loaded, ok)
	}
}

func testState() SimState {
	now := time.Date(2026, time.March, 27, 10, 0, 0, 0, time.UTC)

	return SimState{
		Version: 1,
		Session: SessionMeta{
			Turn:       3,
			StartedAt:  now.Add(-time.Hour),
			UpdatedAt:  now,
			Terminal:   false,
			SaveHintAt: 20,
		},
		Protagonist: ProtagonistState{
			Name:           "카푸",
			Age:            "20",
			NativeLanguage: "Korean",
			Class:          "탐험가",
			Livelihood:     "상인",
			Skills:         "관찰, 협상",
			Limits:         "체력 부족",
		},
		World: WorldState{
			LocationName: "북쪽 항구",
			Latitude:     37.5,
			Longitude:    126.9,
			TimeText:     "새벽",
			Weather:      "안개",
			MoonPhase:    "초승달",
			Temperature:  "11C",
			EventName:    "입항",
			Progress:     "1장",
		},
		Narrative: NarrativeState{
			Summary:          []string{"항구에 도착했다."},
			Inventory:        []string{"지도", "나침반"},
			OpenThreads:      []string{"등대의 불빛"},
			Flags:            map[string]string{"harbor_open": "true"},
			Hope:             "등대를 찾는다",
			CriticalState:    "안정",
			LanguageMode:     "ko",
			AbsoluteLawShown: true,
		},
	}
}

//nolint:gocyclo,gocritic // The assertions intentionally spell out the state contract field by field.
func assertStateEqual(t *testing.T, got, want SimState) {
	t.Helper()

	if got.Version != want.Version {
		t.Fatalf("Version = %d, want %d", got.Version, want.Version)
	}

	if got.Session != want.Session {
		t.Fatalf("Session = %#v, want %#v", got.Session, want.Session)
	}

	if got.Protagonist != want.Protagonist {
		t.Fatalf("Protagonist = %#v, want %#v", got.Protagonist, want.Protagonist)
	}

	if got.World != want.World {
		t.Fatalf("World = %#v, want %#v", got.World, want.World)
	}

	if strings.Join(got.Narrative.Summary, "|") != strings.Join(want.Narrative.Summary, "|") {
		t.Fatalf("Narrative.Summary = %#v, want %#v", got.Narrative.Summary, want.Narrative.Summary)
	}

	if strings.Join(got.Narrative.Inventory, "|") != strings.Join(want.Narrative.Inventory, "|") {
		t.Fatalf("Narrative.Inventory = %#v, want %#v", got.Narrative.Inventory, want.Narrative.Inventory)
	}

	if strings.Join(got.Narrative.OpenThreads, "|") != strings.Join(want.Narrative.OpenThreads, "|") {
		t.Fatalf("Narrative.OpenThreads = %#v, want %#v", got.Narrative.OpenThreads, want.Narrative.OpenThreads)
	}

	if got.Narrative.Hope != want.Narrative.Hope ||
		got.Narrative.CriticalState != want.Narrative.CriticalState ||
		got.Narrative.LanguageMode != want.Narrative.LanguageMode ||
		got.Narrative.AbsoluteLawShown != want.Narrative.AbsoluteLawShown {
		t.Fatalf("Narrative = %#v, want %#v", got.Narrative, want.Narrative)
	}

	if len(got.Narrative.Flags) != len(want.Narrative.Flags) || got.Narrative.Flags["harbor_open"] != want.Narrative.Flags["harbor_open"] {
		t.Fatalf("Narrative.Flags = %#v, want %#v", got.Narrative.Flags, want.Narrative.Flags)
	}
}
