package memoryv2

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestLoadSnapshotResponsesRejectsNilAndShortResults(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)

	for _, results := range [][]valkey.ValkeyResult{nil, make([]valkey.ValkeyResult, 3)} {
		_, _, _, _, err := repo.loadSnapshotResponses(t.Context(), shortDoMultiClient{Client: client, results: results}, "sid-short-results")
		if err == nil {
			t.Fatalf("loadSnapshotResponses(len=%d) error = nil, want count error", len(results))
		}

		if !strings.Contains(err.Error(), "result count") {
			t.Fatalf("loadSnapshotResponses(len=%d) error = %q, want result count context", len(results), err)
		}
	}
}

func TestLoadOrMigrateOldRecentOnlySnapshotFailsClosed(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-old-recent"

	seedOldRecentTurns(t, client, sid,
		oldRecentTurn{Role: "assistant", Content: "a2", CreatedAt: time.Date(2026, time.April, 5, 15, 3, 5, 0, time.UTC)},
		oldRecentTurn{Role: OwnerUser, Content: "u2", CreatedAt: time.Date(2026, time.April, 5, 15, 2, 5, 0, time.UTC)},
		oldRecentTurn{Role: "assistant", Content: "a1", CreatedAt: time.Date(2026, time.April, 5, 15, 1, 5, 0, time.UTC)},
		oldRecentTurn{Role: OwnerUser, Content: "u1", CreatedAt: time.Date(2026, time.April, 5, 15, 0, 5, 0, time.UTC)},
	)

	_, err := repo.LoadOrMigrate(t.Context(), sid)
	if !errors.Is(err, errUnsupportedSessionMemorySnapshot) {
		t.Fatalf("LoadOrMigrate() error = %v, want %v", err, errUnsupportedSessionMemorySnapshot)
	}

	assertKeyMissing(t, client, StateKey(sid))
	assertKeyMissing(t, client, MetaKey(sid))
	assertKeyMissing(t, client, RecentMetaKey(sid))
}

func TestLoadOrMigrateOldRecentOnlySnapshotDoesNotRewriteTTL(t *testing.T) {
	t.Parallel()

	repo, server, client := newTestRepository(t)
	sid := "sid-old-recent-ttl"

	seedOldRecentTurns(t, client, sid,
		oldRecentTurn{Role: "assistant", Content: "a1", CreatedAt: time.Date(2026, time.April, 5, 15, 1, 5, 0, time.UTC)},
		oldRecentTurn{Role: OwnerUser, Content: "u1", CreatedAt: time.Date(2026, time.April, 5, 15, 0, 5, 0, time.UTC)},
	)

	if err := client.Do(t.Context(), client.B().Expire().Key(RecentKey(sid)).Seconds(90).Build()).Error(); err != nil {
		t.Fatalf("Expire(recent) error = %v", err)
	}

	if _, err := repo.LoadOrMigrate(t.Context(), sid); !errors.Is(err, errUnsupportedSessionMemorySnapshot) {
		t.Fatalf("LoadOrMigrate() error = %v, want %v", err, errUnsupportedSessionMemorySnapshot)
	}

	ttl := server.TTL(RecentKey(sid))
	if ttl <= 0 || ttl > 90*time.Second {
		t.Fatalf("TTL(%s) = %v, want original recent TTL preserved", RecentKey(sid), ttl)
	}

	assertKeyMissing(t, client, StateKey(sid))
	assertKeyMissing(t, client, MetaKey(sid))
	assertKeyMissing(t, client, RecentMetaKey(sid))
}

func TestLoadOrMigrateStateOnlySnapshotPreservesSummaryState(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-state-only"

	stateJSON := mustMarshalState(t, &memtypes.CanonicalState{
		SchemaVersion: 1,
		SessionGoal: &memtypes.GoalField{
			Text:          "keep summary",
			Priority:      "high",
			UpdatedTurnID: 4,
		},
		Facts: []memtypes.Item{{
			ID:                "fact-1",
			Text:              "compacted fact",
			LastTouchedTurnID: 4,
		}},
	})

	if err := client.Do(t.Context(), client.B().Set().Key(StateKey(sid)).Value(stateJSON).Build()).Error(); err != nil {
		t.Fatalf("Set(state) error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Hset().Key(MetaKey(sid)).FieldValue().
		FieldValue("schema_version", "1").
		FieldValue("summary_version", "2").
		FieldValue("segment_seq", "3").
		FieldValue("last_compacted_turn_id", "4").
		FieldValue("last_compacted_exchange_id", "2").
		FieldValue("state_hash", "hash-1").
		FieldValue("merge_version", "1").
		FieldValue("renderer_version", "1").
		FieldValue("migration_state", "compacted").
		Build()).Error(); err != nil {
		t.Fatalf("Hset(meta) error = %v", err)
	}

	snapshot, err := repo.LoadOrMigrate(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadOrMigrate() error = %v", err)
	}

	if snapshot.State.SessionGoal == nil || snapshot.State.SessionGoal.Text != "keep summary" {
		t.Fatalf("snapshot.State.SessionGoal = %#v, want preserved summarized state", snapshot.State.SessionGoal)
	}

	if len(snapshot.State.Facts) != 1 || snapshot.State.Facts[0].Text != "compacted fact" {
		t.Fatalf("snapshot.State.Facts = %#v, want preserved state facts", snapshot.State.Facts)
	}

	if snapshot.StateMeta.SummaryVersion != 2 || snapshot.StateMeta.SegmentSeq != 3 {
		t.Fatalf("snapshot.StateMeta = %#v, want decoded state meta without recent turns", snapshot.StateMeta)
	}

	if len(snapshot.Recent) != 0 || snapshot.RecentMeta.RecentTurnsExact != 0 {
		t.Fatalf("snapshot = %#v, want state-only snapshot with empty recent window", snapshot)
	}
}

func TestLoadOrMigrateRejectsMalformedPresentStateMetadata(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-malformed-state-meta"
	stateJSON := mustMarshalState(t, &memtypes.CanonicalState{SchemaVersion: 1})

	if err := client.Do(t.Context(), client.B().Set().Key(StateKey(sid)).Value(stateJSON).Build()).Error(); err != nil {
		t.Fatalf("Set(state) error = %v", err)
	}

	const malformed = "private-invalid-value"

	if err := client.Do(t.Context(), client.B().Hset().Key(MetaKey(sid)).FieldValue().
		FieldValue("summary_version", malformed).
		Build()).Error(); err != nil {
		t.Fatalf("Hset(meta) error = %v", err)
	}

	_, err := repo.LoadOrMigrate(t.Context(), sid)
	if err == nil || !strings.Contains(err.Error(), "summary_version") {
		t.Fatalf("LoadOrMigrate() error = %v, want malformed summary_version failure", err)
	}

	if strings.Contains(err.Error(), malformed) {
		t.Fatalf("LoadOrMigrate() error exposes persisted value: %v", err)
	}
}

func TestDecodeRecentMetaMapRejectsMalformedPresentNumericAndTimeFields(t *testing.T) {
	t.Parallel()

	const malformed = "private-invalid-value"

	for _, field := range []string{"turn_seq", "recent_turns_exact", "updated_at_ms"} {
		t.Run(field, func(t *testing.T) {
			t.Parallel()

			_, err := decodeRecentMetaMap(map[string]string{field: malformed})
			if err == nil || !strings.Contains(err.Error(), field) {
				t.Fatalf("decodeRecentMetaMap() error = %v, want malformed %s failure", err, field)
			}

			if strings.Contains(err.Error(), malformed) {
				t.Fatalf("decodeRecentMetaMap() error exposes persisted value: %v", err)
			}
		})
	}
}

func TestDecodeRecentMetaMapKeepsAbsentOptionalFieldsAtZeroValues(t *testing.T) {
	t.Parallel()

	meta, err := decodeRecentMetaMap(nil)
	if err != nil {
		t.Fatalf("decodeRecentMetaMap(nil) error = %v", err)
	}

	if meta.TurnSeq != 0 || meta.RecentTurnsExact != 0 || !meta.UpdatedAt.IsZero() {
		t.Fatalf("decodeRecentMetaMap(nil) = %#v, want documented zero values", meta)
	}
}

func mustMarshalState(t *testing.T, state *memtypes.CanonicalState) string {
	t.Helper()

	raw, err := jsonv2.Marshal(state)
	if err != nil {
		t.Fatalf("Marshal(state) error = %v", err)
	}

	return string(raw)
}

type oldRecentTurn struct {
	Role      string    `json:"role"`
	Content   string    `json:"content"`
	CreatedAt time.Time `json:"createdAt"`
}

func seedOldRecentTurns(t *testing.T, client valkey.Client, sid string, turns ...oldRecentTurn) {
	t.Helper()

	values := make([]string, 0, len(turns))
	for _, turn := range turns {
		values = append(values, mustMarshalTurn(t, turn))
	}

	if err := client.Do(t.Context(), client.B().Rpush().Key(RecentKey(sid)).Element(values...).Build()).Error(); err != nil {
		t.Fatalf("Rpush() error = %v", err)
	}
}

func assertKeyMissing(t *testing.T, client valkey.Client, key string) {
	t.Helper()

	exists, err := client.Do(t.Context(), client.B().Exists().Key(key).Build()).AsInt64()
	if err != nil {
		t.Fatalf("Exists(%s) error = %v", key, err)
	}

	if exists != 0 {
		t.Fatalf("Exists(%s) = %d, want missing", key, exists)
	}
}
