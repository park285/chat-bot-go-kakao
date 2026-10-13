package session

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestRequiredVideoBudgetRejectsUnresolvedProviderModel(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	generator := &stubMemoryV2PatchGenerator{patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}}

	store.memoryV2.generator = generator
	store.memoryV2.contextWindows = memoryv2.NewContextWindowResolver(nil, 0)

	const model = "publishers/google/models/gemini-4-argon"

	compacted, err := store.CompactBeforeGeneration(t.Context(), "video-budget", "", "", model, 999999, true)

	if err == nil || compacted || generator.calls != 0 {
		t.Fatalf("unresolved budget admitted media: compacted=%t err=%v model_calls=%d", compacted, err, generator.calls)
	}

	compacted, err = store.CompactBeforeGeneration(t.Context(), "text-budget", "", "", model, 999999, false)
	if err != nil || compacted {
		t.Fatalf("ordinary text unknown-window contract changed: compacted=%t err=%v", compacted, err)
	}

	store.memoryV2.contextWindows = memoryv2.NewContextWindowResolver(map[string]int{model: 272000}, 0)
	compacted, err = store.CompactBeforeGeneration(t.Context(), "video-budget", "", "", model, 999999, true)

	if err == nil || compacted {
		t.Fatalf("explicit but exceeded media budget admitted input: compacted=%t err=%v", compacted, err)
	}

	compacted, err = store.CompactBeforeGeneration(t.Context(), "video-budget", "", "", model, 200000, true)
	if err != nil || compacted {
		t.Fatalf("valid explicit media budget rejected input: compacted=%t err=%v", compacted, err)
	}
}

func TestRequiredVideoBudgetRejectsUncompactableOverflowHistory(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	generator := &stubMemoryV2PatchGenerator{patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}}

	store.memoryV2.generator = generator
	store.memoryV2.budget.CompactMinReplayTokens = 10000

	const sid = "video-overflow-budget"

	var overflow bool

	for range 1000 {
		meta, err := store.memoryV2.repo.AppendExchange(t.Context(), memoryv2.AppendParams{
			SID: sid, RoomID: "room", UserID: "user",
			UserTurn:   memtypes.Turn{Role: memtypes.RoleUser, Content: "a", ReplayTokensEst: 1},
			AssistTurn: memtypes.Turn{Role: memtypes.RoleAssistant, Content: "b", ReplayTokensEst: 1},
			Model:      "gemini-4-argon", TTLSeconds: store.memoryV2.ttlSeconds,
		})
		if err != nil {
			t.Fatal(err)
		}

		if meta.OverflowFlag {
			overflow = true
			break
		}
	}

	if !overflow {
		t.Fatal("append did not establish overflow state")
	}

	compacted, err := store.CompactBeforeGeneration(t.Context(), sid, "", "", "gemini-4-argon", 300000, true)
	if err == nil || compacted || generator.calls != 0 {
		t.Fatalf("overflow bypassed emergency admission: compacted=%t err=%v model_calls=%d", compacted, err, generator.calls)
	}
}
