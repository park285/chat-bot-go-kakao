package memoryv2

import (
	"strings"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestVerifyCommitPrefixRejectsNilAndShortResults(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)

	for _, results := range [][]valkey.ValkeyResult{nil, make([]valkey.ValkeyResult, 1)} {
		err := repo.verifyCommitPrefix(t.Context(), shortDoMultiClient{Client: client, results: results}, CommitParams{SID: "sid-short-prefix", BatchTurns: 1})
		if err == nil {
			t.Fatalf("verifyCommitPrefix(len=%d) error = nil, want count error", len(results))
		}

		if !strings.Contains(err.Error(), "result count") {
			t.Fatalf("verifyCommitPrefix(len=%d) error = %q, want result count context", len(results), err)
		}
	}
}

func TestCommitCompactionRejectsPrefixMismatchAndTrimsOnlyOnCommit(t *testing.T) {
	t.Parallel()

	repo, server, client := newTestRepository(t)
	sid := "sid-commit"

	appendExchangePairs(t, repo, sid, [][2]string{{"u1", "a1"}, {"u2", "a2"}})

	if err := client.Do(t.Context(), client.B().Sadd().Key(AppliedExchangesKey(sid)).Member("message:commit").Build()).Error(); err != nil {
		t.Fatalf("Sadd(applied exchanges) error = %v", err)
	}

	before := mustLoadSnapshot(t, repo, sid, "before")
	assertRecentLen(t, &before, 4)

	stateJSON := mustMarshalState(t, &memtypes.CanonicalState{SchemaVersion: 1})
	mismatch := commitParamsForRecentPrefix(t, sid, stateJSON, "hash-1", &before, 1)

	mismatch.ExpectedFirstRawJSON = "mismatch"

	if commitErr := repo.CommitCompaction(t.Context(), mismatch); commitErr == nil {
		t.Fatal("CommitCompaction(mismatch) error = nil, want mismatch error")
	}

	stillBefore := mustLoadSnapshot(t, repo, sid, "stillBefore")
	assertRecentLen(t, &stillBefore, 4)

	params := commitParamsForRecentPrefix(t, sid, stateJSON, "hash-1", &before, 1)
	after := mustCommitCompaction(t, repo, &params, "success")
	assertRecentContents(t, &after, "u2", "a2")
	assertRecentWindowMeta(t, &after, 2, 1)

	if ttl := server.TTL(AppliedExchangesKey(sid)); ttl <= 0 || ttl > 120*time.Second {
		t.Fatalf("TTL(applied exchanges) = %v, want compaction-refreshed lifecycle ttl", ttl)
	}
}

func appendExchangePairs(t *testing.T, repo *ValkeyRepository, sid string, pairs [][2]string) {
	t.Helper()

	for _, pair := range pairs {
		if err := repo.AppendExchange(t.Context(), AppendParams{
			SID:        sid,
			RoomID:     appendTestRoomID,
			UserID:     appendTestUserID,
			UserTurn:   memtypes.Turn{Content: pair[0], Role: memtypes.RoleUser},
			AssistTurn: memtypes.Turn{Content: pair[1], Role: memtypes.RoleAssistant},
			TTLSeconds: 120,
			Model:      testModelGPT54,
		}); err != nil {
			t.Fatalf("AppendExchange() error = %v", err)
		}
	}
}

func mustLoadSnapshot(t *testing.T, repo *ValkeyRepository, sid, label string) memtypes.Snapshot {
	t.Helper()

	snapshot, err := repo.Load(t.Context(), sid)
	if err != nil {
		t.Fatalf("Load(%s) error = %v", label, err)
	}

	return snapshot
}

func mustCommitCompaction(t *testing.T, repo *ValkeyRepository, params *CommitParams, label string) memtypes.Snapshot {
	t.Helper()

	if err := repo.CommitCompaction(t.Context(), *params); err != nil {
		t.Fatalf("CommitCompaction(%s) error = %v", label, err)
	}

	return mustLoadSnapshot(t, repo, params.SID, label)
}

func commitParamsForRecentPrefix(t *testing.T, sid, stateJSON, stateHash string, snapshot *memtypes.Snapshot, toIndex int) CommitParams {
	t.Helper()

	if toIndex < 0 || toIndex >= len(snapshot.Recent) {
		t.Fatalf("toIndex = %d, want 0 <= toIndex < %d", toIndex, len(snapshot.Recent))
	}

	first := snapshot.Recent[0]
	last := snapshot.Recent[toIndex]
	compactedReplayTokens := 0

	for _, turn := range snapshot.Recent[:toIndex+1] {
		compactedReplayTokens += turn.ReplayTokensEst
	}

	return CommitParams{
		SID:                   sid,
		NewStateJSON:          stateJSON,
		StateHash:             stateHash,
		NextSummaryVersion:    1,
		NextSegmentSeq:        1,
		BatchTurns:            toIndex + 1,
		BatchExchanges:        int(last.ExchangeID - first.ExchangeID + 1),
		CompactedReplayTokens: compactedReplayTokens,
		ExpectedFirstRawJSON:  mustMarshalTurn(t, first),
		ExpectedLastRawJSON:   mustMarshalTurn(t, last),
		FromTurnID:            first.TurnID,
		ToTurnID:              last.TurnID,
		FromExchangeID:        first.ExchangeID,
		ToExchangeID:          last.ExchangeID,
		PatchJSON:             `{"patch_schema_version":1}`,
		SegmentSummary:        "segment",
		TTLSeconds:            120,
		SegmentsMaxLen:        16,
	}
}

func assertRecentLen(t *testing.T, snapshot *memtypes.Snapshot, want int) {
	t.Helper()

	if len(snapshot.Recent) != want {
		t.Fatalf("len(snapshot.Recent) = %d, want %d", len(snapshot.Recent), want)
	}
}

func assertRecentContents(t *testing.T, snapshot *memtypes.Snapshot, want ...string) {
	t.Helper()

	if len(snapshot.Recent) != len(want) {
		t.Fatalf("len(snapshot.Recent) = %d, want %d", len(snapshot.Recent), len(want))
	}

	for i, content := range want {
		if snapshot.Recent[i].Content != content {
			t.Fatalf("snapshot.Recent[%d].Content = %q, want %q", i, snapshot.Recent[i].Content, content)
		}
	}
}

func assertRecentWindowMeta(t *testing.T, snapshot *memtypes.Snapshot, wantTurns, wantExchanges int) {
	t.Helper()

	if snapshot.RecentMeta.RecentTurnsExact != wantTurns || snapshot.RecentMeta.RecentExchangesExact != wantExchanges {
		t.Fatalf("snapshot.RecentMeta = %#v", snapshot.RecentMeta)
	}
}

func TestCommitCompactionFullPrefixReloadPreservesState(t *testing.T) {
	t.Parallel()

	repo, _, _ := newTestRepository(t)
	sid := "sid-commit-full-prefix"

	appendExchangePairs(t, repo, sid, [][2]string{{"u1", "a1"}})

	before := mustLoadSnapshot(t, repo, sid, "before")

	stateJSON := mustMarshalState(t, &memtypes.CanonicalState{
		SchemaVersion: 1,
		SessionGoal: &memtypes.GoalField{
			Text:          "preserve after trim",
			Priority:      "high",
			UpdatedTurnID: before.Recent[len(before.Recent)-1].TurnID,
		},
	})
	params := commitParamsForRecentPrefix(t, sid, stateJSON, "hash-full-prefix", &before, len(before.Recent)-1)
	after := mustCommitCompaction(t, repo, &params, "full-prefix")

	if after.State.SessionGoal == nil || after.State.SessionGoal.Text != "preserve after trim" {
		t.Fatalf("after.State.SessionGoal = %#v, want preserved compacted state", after.State.SessionGoal)
	}

	if after.StateMeta.SummaryVersion != 1 || after.StateMeta.LastCompactedTurnID != before.Recent[len(before.Recent)-1].TurnID {
		t.Fatalf("after.StateMeta = %#v, want state meta preserved after full trim", after.StateMeta)
	}

	if len(after.Recent) != 0 || after.RecentMeta.RecentTurnsExact != 0 || after.RecentMeta.RecentExchangesExact != 0 {
		t.Fatalf("after = %#v, want empty recent tail with preserved state-only reload", after)
	}
}
