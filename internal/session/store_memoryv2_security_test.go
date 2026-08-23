package session

import (
	"bytes"
	"errors"
	"log/slog"
	"reflect"
	"strings"
	"testing"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

type memoryV2TestGuard struct {
	blocked     string
	decision    promptguard.Decision
	unavailable bool
	requests    []promptguard.CheckRequest
}

func (g *memoryV2TestGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	g.requests = append(g.requests, req)
	if g.unavailable {
		return promptguard.Evaluation{}, promptguard.ErrGuardUnavailable
	}

	if g.blocked != "" && strings.Contains(req.Text, g.blocked) {
		decision := g.decision
		if decision == "" {
			decision = promptguard.DecisionBlock
		}

		return promptguard.Evaluation{Decision: decision}, &promptguard.BlockedError{Decision: decision}
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

func TestMaybeCompactMemoryV2PreservesSourceTurnsWhenGuardUnavailable(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000
	store.memoryV2.guard = &memoryV2TestGuard{unavailable: true}

	generator := &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	store.memoryV2.generator = generator

	sid := "sid-guard-unavailable"
	seedMemoryV2Exchange(t, store, sid, 13000)
	seedMemoryV2Exchange(t, store, sid, 13000)

	before, err := store.memoryV2.repo.LoadOrMigrate(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadOrMigrate(before) error = %v", err)
	}

	compacted, err := store.maybeCompactMemoryV2(t.Context(), sid)
	if compacted || !errors.Is(err, promptguard.ErrGuardUnavailable) {
		t.Fatalf("maybeCompactMemoryV2() = (%v, %v), want false/ErrGuardUnavailable", compacted, err)
	}

	if generator.calls != 0 {
		t.Fatalf("generator calls = %d, want 0 before guarded chat log is safe", generator.calls)
	}

	after, err := store.memoryV2.repo.LoadOrMigrate(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadOrMigrate(after) error = %v", err)
	}

	if !reflect.DeepEqual(after.Recent, before.Recent) || !reflect.DeepEqual(after.State, before.State) {
		t.Fatalf("guard outage changed stored session: before=%#v after=%#v", before, after)
	}
}

func TestMaybeCompactMemoryV2SanitizesChatLogBeforeGeneration(t *testing.T) {
	t.Parallel()

	const sentinel = "CHAT_LOG_SECRET_SENTINEL"

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000
	store.memoryV2.guard = &memoryV2TestGuard{blocked: sentinel, decision: promptguard.DecisionReview}

	var logs bytes.Buffer

	store.memoryV2.logger = slog.New(slog.NewTextHandler(&logs, nil))

	generator := &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	store.memoryV2.generator = generator

	sid := "sid-chat-sanitize"
	seedMemoryV2ExchangeWithContent(t, store, sid, sentinel, "safe answer", 13000)
	seedMemoryV2ExchangeWithContent(t, store, sid, "safe question", "safe answer", 13000)

	compacted, err := store.maybeCompactMemoryV2(t.Context(), sid)
	if err != nil || !compacted {
		t.Fatalf("maybeCompactMemoryV2() = (%v, %v), want true/nil", compacted, err)
	}

	foundOmission := false

	for _, turn := range generator.input.Turns {
		if strings.Contains(turn.Content, sentinel) {
			t.Fatalf("raw rejected chat content reached generator: %#v", generator.input.Turns)
		}

		if turn.Content == memoryv2.OmittedChatContent {
			foundOmission = true
		}
	}

	if !foundOmission {
		t.Fatalf("generator turns = %#v, want fixed omission", generator.input.Turns)
	}

	if strings.Contains(logs.String(), sentinel) {
		t.Fatalf("chat content leaked to logs: %s", logs.String())
	}
}

func TestMaybeCompactMemoryV2PersistsOnlySafePatchItems(t *testing.T) {
	t.Parallel()

	const sentinel = "PATCH_SECRET_SENTINEL"

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000
	store.memoryV2.guard = &memoryV2TestGuard{blocked: sentinel, decision: promptguard.DecisionReview}

	var logs bytes.Buffer

	store.memoryV2.logger = slog.New(slog.NewTextHandler(&logs, nil))

	sid := "sid-patch-filter"
	seedMemoryV2Exchange(t, store, sid, 13000)
	seedMemoryV2Exchange(t, store, sid, 13000)

	snapshot, err := store.memoryV2.repo.LoadOrMigrate(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadOrMigrate() error = %v", err)
	}

	evidenceID := snapshot.Recent[0].TurnID

	store.memoryV2.generator = &stubMemoryV2PatchGenerator{patch: memtypes.Patch{
		PatchSchemaVersion: 1,
		MergeVersion:       1,
		SegmentSummary:     "safe summary",
		UpsertFacts: []memtypes.PatchItem{
			{Text: "safe fact", Status: memoryv2.StatusActive, Priority: memoryv2.PriorityNormal, EvidenceTurnIDs: []int64{evidenceID}},
			{Text: sentinel, Status: memoryv2.StatusActive, Priority: memoryv2.PriorityNormal, EvidenceTurnIDs: []int64{evidenceID}},
		},
	}}

	compacted, err := store.maybeCompactMemoryV2(t.Context(), sid)
	if err != nil || !compacted {
		t.Fatalf("maybeCompactMemoryV2() = (%v, %v), want true/nil", compacted, err)
	}

	after, err := store.memoryV2.repo.LoadOrMigrate(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadOrMigrate(after) error = %v", err)
	}

	if len(after.State.Facts) != 1 || after.State.Facts[0].Text != "safe fact" {
		t.Fatalf("persisted facts = %#v, want only safe fact", after.State.Facts)
	}

	if strings.Contains(logs.String(), sentinel) {
		t.Fatalf("patch content leaked to logs: %s", logs.String())
	}
}

func TestMaybeCompactMemoryV2DoesNotExposeInvalidPatchContentInErrors(t *testing.T) {
	t.Parallel()

	const sentinel = "INVALID_PATCH_CONTENT_SENTINEL"

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000

	sid := "sid-invalid-patch-log"
	seedMemoryV2Exchange(t, store, sid, 13000)
	seedMemoryV2Exchange(t, store, sid, 13000)

	snapshot, err := store.memoryV2.repo.LoadOrMigrate(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadOrMigrate() error = %v", err)
	}

	store.memoryV2.generator = &stubMemoryV2PatchGenerator{patch: memtypes.Patch{
		PatchSchemaVersion: 1,
		MergeVersion:       1,
		SegmentSummary:     "summary",
		UpsertFacts: []memtypes.PatchItem{{
			Text: "fact", Status: memoryv2.StatusActive, Priority: sentinel, EvidenceTurnIDs: []int64{snapshot.Recent[0].TurnID},
		}},
	}}

	compacted, err := store.maybeCompactMemoryV2(t.Context(), sid)
	if compacted || err == nil {
		t.Fatalf("maybeCompactMemoryV2() = (%v, %v), want false/error", compacted, err)
	}

	if strings.Contains(err.Error(), sentinel) {
		t.Fatalf("invalid patch content leaked through error: %v", err)
	}
}
