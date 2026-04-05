package memoryv2

import (
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func TestLoadOrMigrateLegacyRecentRewritesOldestToNewest(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-legacy"

	seedLegacyRecentTurns(t, client, sid,
		legacyTurn{Role: "assistant", Content: "a2", CreatedAt: time.Date(2026, time.April, 5, 15, 3, 5, 0, time.UTC)},
		legacyTurn{Role: "user", Content: "u2", CreatedAt: time.Date(2026, time.April, 5, 15, 2, 5, 0, time.UTC)},
		legacyTurn{Role: "assistant", Content: "a1", CreatedAt: time.Date(2026, time.April, 5, 15, 1, 5, 0, time.UTC)},
		legacyTurn{Role: "user", Content: "u1", CreatedAt: time.Date(2026, time.April, 5, 15, 0, 5, 0, time.UTC)},
	)

	snapshot, err := repo.LoadOrMigrate(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadOrMigrate() error = %v", err)
	}

	assertLegacyRecentSnapshot(t, &snapshot)
	assertStoredTurnContents(t, loadStoredTurns(t, client, sid), "u1", "a2")
}

func TestLoadOrMigrateLegacyRecentPreservesTTLOnNormalizedBundle(t *testing.T) {
	t.Parallel()

	repo, server, client := newTestRepository(t)
	sid := "sid-legacy-ttl"

	seedLegacyRecentTurns(t, client, sid,
		legacyTurn{Role: "assistant", Content: "a1", CreatedAt: time.Date(2026, time.April, 5, 15, 1, 5, 0, time.UTC)},
		legacyTurn{Role: "user", Content: "u1", CreatedAt: time.Date(2026, time.April, 5, 15, 0, 5, 0, time.UTC)},
	)

	if err := client.Do(t.Context(), client.B().Expire().Key(RecentKey(sid)).Seconds(90).Build()).Error(); err != nil {
		t.Fatalf("Expire(recent) error = %v", err)
	}

	if _, err := repo.LoadOrMigrate(t.Context(), sid); err != nil {
		t.Fatalf("LoadOrMigrate() error = %v", err)
	}

	for _, key := range []string{RecentKey(sid), StateKey(sid), MetaKey(sid), RecentMetaKey(sid)} {
		ttl := server.TTL(key)
		if ttl <= 0 || ttl > 90*time.Second {
			t.Fatalf("TTL(%s) = %v, want preserved positive TTL up to original 90s", key, ttl)
		}
	}
}

func TestLoadOrMigrateStateOnlySnapshotPreservesSummaryState(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-state-only"

	stateJSON := mustMarshalState(t, &CanonicalState{
		SchemaVersion: 1,
		SessionGoal: &GoalField{
			Text:          "keep summary",
			Priority:      "high",
			UpdatedTurnID: 4,
		},
		Facts: []Item{{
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

func mustMarshalState(t *testing.T, state *CanonicalState) string {
	t.Helper()

	raw, err := jsonx.Marshal(state)
	if err != nil {
		t.Fatalf("Marshal(state) error = %v", err)
	}

	return string(raw)
}

func seedLegacyRecentTurns(t *testing.T, client valkey.Client, sid string, turns ...legacyTurn) {
	t.Helper()

	values := make([]string, 0, len(turns))
	for _, turn := range turns {
		values = append(values, mustMarshalTurn(t, turn))
	}

	if err := client.Do(t.Context(), client.B().Rpush().Key(RecentKey(sid)).Element(values...).Build()).Error(); err != nil {
		t.Fatalf("Rpush() error = %v", err)
	}
}

func assertLegacyRecentSnapshot(t *testing.T, snapshot *Snapshot) {
	t.Helper()

	if len(snapshot.Recent) != 4 {
		t.Fatalf("len(snapshot.Recent) = %d, want 4", len(snapshot.Recent))
	}

	first := snapshot.Recent[0]
	if first.Role != RoleUser || first.Content != "u1" || first.TurnID != 1 || first.ExchangeID != 1 {
		t.Fatalf("snapshot.Recent[0] = %#v", first)
	}

	last := snapshot.Recent[3]
	if last.Role != RoleAssistant || last.Content != "a2" || last.TurnID != 4 || last.ExchangeID != 2 {
		t.Fatalf("snapshot.Recent[3] = %#v", last)
	}

	if snapshot.RecentMeta.TurnSeq != 4 || snapshot.RecentMeta.ExchangeSeq != 2 {
		t.Fatalf("snapshot.RecentMeta = %#v", snapshot.RecentMeta)
	}
}

func assertStoredTurnContents(t *testing.T, turns []Turn, wantFirst, wantLast string) {
	t.Helper()

	if len(turns) == 0 {
		t.Fatal("stored turns = empty, want rewritten oldest->newest turns")
	}

	if turns[0].Content != wantFirst || turns[len(turns)-1].Content != wantLast {
		t.Fatalf("stored turns = %#v, want oldest->newest rewrite", turns)
	}
}
