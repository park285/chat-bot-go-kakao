package session

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestRequiredVideoBudgetRejectsUnresolvedProviderModel(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	generator := &stubMemoryV2PatchGenerator{patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}}

	store.memoryV2.generator = generator
	store.memoryV2.contextWindows = ai.NewContextWindowResolver(nil, 0)

	const model = "publishers/google/models/gemini-4-argon"

	compacted, err := store.CompactBeforeGeneration(t.Context(), "video-budget", model, 999999, true)

	if err == nil || compacted || generator.calls != 0 {
		t.Fatalf("unresolved budget admitted media: compacted=%t err=%v model_calls=%d", compacted, err, generator.calls)
	}

	compacted, err = store.CompactBeforeGeneration(t.Context(), "text-budget", model, 999999, false)
	if err != nil || compacted {
		t.Fatalf("ordinary text unknown-window contract changed: compacted=%t err=%v", compacted, err)
	}

	store.memoryV2.contextWindows = ai.NewContextWindowResolver(map[string]int{model: 272000}, 0)
	compacted, err = store.CompactBeforeGeneration(t.Context(), "video-budget", model, 999999, true)

	if err == nil || compacted {
		t.Fatalf("explicit but exceeded media budget admitted input: compacted=%t err=%v", compacted, err)
	}

	compacted, err = store.CompactBeforeGeneration(t.Context(), "video-budget", model, 200000, true)
	if err != nil || compacted {
		t.Fatalf("valid explicit media budget rejected input: compacted=%t err=%v", compacted, err)
	}
}

func TestGemini4InputAdmissionSeparatesCompactionBudget(t *testing.T) {
	t.Parallel()

	for _, m := range []struct {
		model    string
		reserved int
	}{{model: "gemini-4-argon", reserved: 1030480}, {model: "gemini-4-carbon", reserved: 964944}, {model: "gemini-4-neon", reserved: 964944}} {
		model := m.model

		for _, tc := range []struct {
			name          string
			inputTokens   int
			requireBudget bool
			override      int
			wantError     bool
		}{
			{name: "incident video input", inputTokens: 634830, requireBudget: true},
			{name: "large text input", inputTokens: 634830},
			{name: "below reserved limit", inputTokens: m.reserved - 1, requireBudget: true},
			{name: "reserved limit reached", inputTokens: m.reserved, requireBudget: true, wantError: true},
			{name: "provider limit exceeded", inputTokens: 1048577, requireBudget: true, wantError: true},
			{name: "explicit operator budget", inputTokens: 634830, requireBudget: true, override: 272000, wantError: true},
		} {
			t.Run(model+"/"+tc.name, func(t *testing.T) {
				t.Parallel()

				store := newTestStore(t)
				generator := &stubMemoryV2PatchGenerator{patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}}

				store.memoryV2.generator = generator

				if tc.override > 0 {
					store.memoryV2.contextWindows = ai.NewContextWindowResolver(map[string]int{model: tc.override}, 0)
				}

				compacted, err := store.CompactBeforeGeneration(t.Context(), "gemini4-admission", model, tc.inputTokens, tc.requireBudget)
				if (err != nil) != tc.wantError || compacted || generator.calls != 0 {
					t.Fatalf("admission = compacted %t, error %v, patch calls %d; want error %t without history compaction", compacted, err, generator.calls, tc.wantError)
				}
			})
		}
	}
}

func TestRequiredVideoBudgetRejectsUncompactableOverflowHistory(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	generator := &stubMemoryV2PatchGenerator{patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}}

	store.memoryV2.generator = generator
	store.memoryV2.budget.CompactMinReplayTokens = 10000

	const sid = "video-overflow-budget"

	seedStoreOwner(t, store, sid, "room", "user")

	var overflow bool

	for range 1000 {
		if err := store.memoryV2.repo.AppendExchange(t.Context(), memoryv2.AppendParams{
			SID: sid, RoomID: "room", UserID: catalogTestUser,
			UserTurn:   memtypes.Turn{Role: memtypes.RoleUser, Content: "a", ReplayTokensEst: 1},
			AssistTurn: memtypes.Turn{Role: memtypes.RoleAssistant, Content: "b", ReplayTokensEst: 1},
			Model:      "gemini-4-argon", TTLSeconds: store.memoryV2.ttlSeconds,
		}); err != nil {
			t.Fatal(err)
		}

		meta, err := store.memoryV2.repo.LoadRecentMeta(t.Context(), sid)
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

	compacted, err := store.CompactBeforeGeneration(t.Context(), sid, "gemini-4-argon", 1048577, true)
	if err == nil || compacted || generator.calls != 0 {
		t.Fatalf("overflow bypassed emergency admission: compacted=%t err=%v model_calls=%d", compacted, err, generator.calls)
	}
}

func TestInputAdmissionLimitMatchesPreGenerationRejection(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name     string
		override int
	}{
		{name: "known argon"},
		{name: "operator override", override: 272000},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			store := newTestStore(t)

			store.memoryV2.generator = &stubMemoryV2PatchGenerator{patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}}

			if tc.override > 0 {
				store.memoryV2.contextWindows = ai.NewContextWindowResolver(map[string]int{"gemini-4-argon": tc.override}, 0)
			}

			limit := store.InputAdmissionLimit("gemini-4-argon")
			if limit <= 0 {
				t.Fatalf("InputAdmissionLimit() = %d, want a known limit", limit)
			}

			if _, err := store.CompactBeforeGeneration(t.Context(), "admission-below", "gemini-4-argon", limit-1, true); err != nil {
				t.Fatalf("input below limit %d rejected: %v", limit, err)
			}

			if _, err := store.CompactBeforeGeneration(t.Context(), "admission-at", "gemini-4-argon", limit, true); err == nil {
				t.Fatalf("input at limit %d admitted", limit)
			}
		})
	}
}
