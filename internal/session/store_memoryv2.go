package session

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

type memoryV2Runtime struct {
	repo           *memoryv2.ValkeyRepository
	renderer       *memoryv2.BriefRenderer
	generator      memoryV2PatchGenerator
	budget         memoryv2.BudgetPolicy
	prune          memoryv2.PrunePolicy
	ttlSeconds     int
	defaultModel   string
	compactTimeout time.Duration
	logger         *slog.Logger

	compactMu       sync.Mutex
	compactInFlight map[string]struct{}
	compactPending  map[string]struct{}
	beforeIdle      func(string)
}

type MemoryV2Options struct {
	PatchClient    *cliproxy.Client
	PatchModel     string
	DefaultModel   string
	PatchTimeout   time.Duration
	CompactTimeout time.Duration
	Logger         *slog.Logger
}

type memoryV2PatchGenerator interface {
	GeneratePatch(ctx context.Context, input memoryv2.PatchGenInput) (memoryv2.Patch, error)
}

func newMemoryV2Runtime(client valkey.Client, ttl time.Duration) *memoryV2Runtime {
	return &memoryV2Runtime{
		repo:            memoryv2.NewValkeyRepository(client, memoryv2.RoughEstimator{}, memoryv2.DefaultRecentEmergencyCeiling),
		renderer:        &memoryv2.BriefRenderer{},
		budget:          memoryv2.DefaultBudgetPolicy(),
		prune:           memoryv2.DefaultPrunePolicy(),
		ttlSeconds:      int(ttl.Seconds()),
		compactTimeout:  20 * time.Second,
		compactInFlight: map[string]struct{}{},
		compactPending:  map[string]struct{}{},
	}
}

func (s *Store) ConfigureMemoryV2(opts MemoryV2Options) {
	if s == nil || s.memoryV2 == nil {
		return
	}

	s.memoryV2.logger = opts.Logger

	defaultModel := resolveMemoryV2DefaultModel(opts)

	s.memoryV2.defaultModel = defaultModel

	timeout := resolveMemoryV2PatchTimeout(opts)

	s.memoryV2.compactTimeout = resolveMemoryV2CompactTimeout(opts, timeout)

	if opts.PatchClient == nil {
		s.memoryV2.generator = nil
		return
	}

	model := strings.TrimSpace(opts.PatchModel)
	if model == "" {
		model = defaultModel
	}

	s.memoryV2.generator = memoryv2.NewCLIProxyPatchGenerator(
		memoryv2.NewCliproxyCompletionClient(opts.PatchClient),
		memoryv2.EmbeddedPromptRenderer{},
		model,
		timeout,
		memoryv2.PatchSchemaJSON,
	)
}

func resolveMemoryV2DefaultModel(opts MemoryV2Options) string {
	defaultModel := strings.TrimSpace(opts.DefaultModel)
	if defaultModel == "" {
		defaultModel = strings.TrimSpace(opts.PatchModel)
	}

	if defaultModel == "" {
		defaultModel = "gpt-5.4-nano"
	}

	return defaultModel
}

func resolveMemoryV2PatchTimeout(opts MemoryV2Options) time.Duration {
	timeout := opts.PatchTimeout
	if timeout <= 0 {
		timeout = 12 * time.Second
	}

	return timeout
}

func resolveMemoryV2CompactTimeout(opts MemoryV2Options, patchTimeout time.Duration) time.Duration {
	compactTimeout := opts.CompactTimeout
	if compactTimeout <= 0 {
		compactTimeout = patchTimeout + 5*time.Second
	}

	if compactTimeout < 15*time.Second {
		compactTimeout = 15 * time.Second
	}

	return compactTimeout
}

func (s *Store) loadMemoryV2(ctx context.Context, sid string) (Session, error) {
	snapshot, err := s.memoryV2.repo.LoadOrMigrate(ctx, sid)
	if err != nil {
		return Session{}, fmt.Errorf("load memoryv2 snapshot: %w", err)
	}

	return Session{
		Summary: s.memoryV2.renderer.Render(&snapshot.State),
		Turns:   mapRecentTurns(snapshot.Recent),
	}, nil
}

func mapRecentTurns(turns []memoryv2.Turn) []Turn {
	mapped := make([]Turn, 0, len(turns))
	for i := range turns {
		mapped = append(mapped, Turn{
			Role:      string(turns[i].Role),
			Content:   turns[i].Content,
			CreatedAt: turns[i].CreatedAt,
		})
	}

	return mapped
}

func (s *Store) appendMemoryV2(ctx context.Context, sid, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error {
	model = firstNonEmptyString(strings.TrimSpace(model), s.memoryV2.defaultModel)

	_, err := s.memoryV2.repo.AppendExchange(ctx, memoryv2.AppendParams{
		SID:        sid,
		RoomID:     roomID,
		UserID:     userID,
		UserTurn:   memoryv2.Turn{Role: memoryv2.RoleUser, Content: prompt},
		AssistTurn: memoryv2.Turn{Role: memoryv2.RoleAssistant, Content: answer},
		Usage: memoryv2.RequestUsage{
			InputTokens:     usage.InputTokens,
			OutputTokens:    usage.OutputTokens,
			TotalTokens:     usage.TotalTokens,
			CachedInput:     usage.CachedInput,
			ReasoningOutput: usage.ReasoningOutput,
		},
		Model:      model,
		TTLSeconds: s.memoryV2.ttlSeconds,
	})
	if err != nil {
		return fmt.Errorf("append memoryv2 exchange: %w", err)
	}

	if s.memoryV2.generator == nil {
		return nil
	}

	s.scheduleMemoryV2Compaction(ctx, sid)

	return nil
}

func (r *memoryV2Runtime) tryStartCompaction(sid string) bool {
	r.compactMu.Lock()
	defer r.compactMu.Unlock()

	if _, ok := r.compactInFlight[sid]; ok {
		return false
	}

	r.compactInFlight[sid] = struct{}{}

	return true
}

func (r *memoryV2Runtime) markPendingCompaction(sid string) {
	r.compactMu.Lock()
	r.compactPending[sid] = struct{}{}
	r.compactMu.Unlock()
}

func (r *memoryV2Runtime) finishCompaction(sid string) bool {
	if r.beforeIdle != nil {
		r.beforeIdle(sid)
	}

	r.compactMu.Lock()
	defer r.compactMu.Unlock()

	if _, ok := r.compactPending[sid]; ok {
		return true
	}

	delete(r.compactInFlight, sid)

	return false
}

func (r *memoryV2Runtime) claimPendingCompaction(sid string) bool {
	r.compactMu.Lock()
	defer r.compactMu.Unlock()

	if _, ok := r.compactPending[sid]; !ok {
		return false
	}

	delete(r.compactPending, sid)

	return true
}

func (s *Store) scheduleMemoryV2Compaction(parent context.Context, sid string) {
	if !s.canScheduleMemoryV2Compaction() {
		return
	}

	s.memoryV2.markPendingCompaction(sid)

	if !s.memoryV2.tryStartCompaction(sid) {
		return
	}

	go s.runMemoryV2CompactionLoop(parent, sid)
}

func (s *Store) canScheduleMemoryV2Compaction() bool {
	return s != nil && s.memoryV2 != nil && s.memoryV2.generator != nil
}

func (s *Store) runMemoryV2CompactionLoop(parent context.Context, sid string) {
	for {
		if !s.memoryV2.claimPendingCompaction(sid) {
			if !s.memoryV2.finishCompaction(sid) {
				return
			}

			continue
		}

		if s.runMemoryV2CompactionOnce(parent, sid) {
			continue
		}

		if !s.memoryV2.finishCompaction(sid) {
			return
		}
	}
}

func (s *Store) runMemoryV2CompactionOnce(parent context.Context, sid string) bool {
	compactCtx, cancel := context.WithTimeout(context.WithoutCancel(parent), s.memoryV2.compactTimeout)
	compacted, err := s.maybeCompactMemoryV2(compactCtx, sid)

	cancel()

	if err != nil {
		if s.memoryV2.logger != nil {
			s.memoryV2.logger.Warn("session_memoryv2_compact_failed", slog.Any("error", err), slog.String("sid", sid))
		}

		return false
	}

	if compacted && s.memoryV2.logger != nil {
		s.memoryV2.logger.Debug("session_memoryv2_compacted", slog.String("sid", sid))
	}

	return true
}

func (s *Store) maybeCompactMemoryV2(ctx context.Context, sid string) (bool, error) {
	maxRuns := s.memoryV2.budget.MaxSequentialCompactions
	if maxRuns <= 0 {
		maxRuns = 1
	}

	compactedAny := false

	for range maxRuns {
		snapshot, err := s.memoryV2.repo.LoadOrMigrate(ctx, sid)
		if err != nil {
			return false, fmt.Errorf("reload snapshot for compaction: %w", err)
		}

		compacted, err := s.compactMemoryV2Snapshot(ctx, sid, &snapshot)
		if err != nil {
			return false, fmt.Errorf("compact memoryv2 snapshot: %w", err)
		}

		if !compacted {
			return compactedAny, nil
		}

		compactedAny = true
	}

	return compactedAny, nil
}

func (s *Store) compactMemoryV2Snapshot(ctx context.Context, sid string, snapshot *memoryv2.Snapshot) (bool, error) {
	decision := memoryv2.ShouldCompact(&s.memoryV2.budget, &snapshot.RecentMeta, s.memoryV2.defaultModel)
	if decision.UsedFallbackWindow && s.memoryV2.logger != nil {
		s.memoryV2.logger.Warn("session_memoryv2_context_window_fallback",
			slog.String("sid", sid),
			slog.String("model", decision.Model),
			slog.Int("context_window", decision.ContextWindow),
			slog.Int("projected_next_input", decision.ProjectedNextInput),
		)
	}

	if !decision.ShouldCompact {
		return false, nil
	}

	compact := memoryv2.ChoosePrefixToCompact(
		snapshot.Recent,
		s.memoryV2.budget.TargetTailExchanges,
		s.memoryV2.budget.TargetTailTokens,
		s.memoryV2.budget.CompactMinReplayTokens,
		s.memoryV2.budget.CompactMaxReplayTokens,
	)
	if len(compact.Turns) == 0 || compact.Replay == 0 {
		return false, nil
	}

	patch, err := s.memoryV2.generator.GeneratePatch(ctx, memoryv2.PatchGenInput{
		ExistingState: snapshot.State,
		ExistingIndex: memoryv2.BuildExistingIndex(snapshot.State),
		Turns:         compact.Turns,
	})
	if err != nil {
		return false, fmt.Errorf("generate memoryv2 patch: %w", err)
	}

	validateErr := memoryv2.ValidatePatch(&patch, &snapshot.State, compact.Turns)
	if validateErr != nil {
		return false, fmt.Errorf("validate memoryv2 patch: %w", validateErr)
	}

	nextState := memoryv2.MergePatch(&snapshot.State, &patch)
	memoryv2.PruneState(&nextState, s.memoryV2.prune)

	commitParams, err := buildMemoryV2CommitParams(sid, snapshot, compact.Turns, compact.Replay, &patch, &nextState, s.memoryV2.ttlSeconds)
	if err != nil {
		return false, fmt.Errorf("build memoryv2 commit params: %w", err)
	}

	if _, err := s.memoryV2.repo.CommitCompaction(ctx, commitParams); err != nil {
		return false, fmt.Errorf("commit memoryv2 compaction: %w", err)
	}

	return true, nil
}

func firstNonEmptyString(values ...string) string {
	for _, value := range values {
		if trimmed := strings.TrimSpace(value); trimmed != "" {
			return trimmed
		}
	}

	return ""
}

func countExchangeGroups(turns []memoryv2.Turn) int {
	if len(turns) == 0 {
		return 0
	}

	count := 1
	current := turns[0].ExchangeID

	for i := 1; i < len(turns); i++ {
		if turns[i].ExchangeID == current {
			continue
		}

		count++

		current = turns[i].ExchangeID
	}

	return count
}

func hashStateJSON(raw []byte) string {
	sum := sha256.Sum256(raw)
	return hex.EncodeToString(sum[:])
}

func sessionScopeID(roomID, threadID, userID string) string {
	parts := []string{strings.TrimSpace(roomID)}
	if trimmed := strings.TrimSpace(threadID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	if trimmed := strings.TrimSpace(userID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	return strings.Join(parts, ":")
}

func buildMemoryV2CommitParams(
	sid string,
	snapshot *memoryv2.Snapshot,
	prefix []memoryv2.Turn,
	replay int,
	patch *memoryv2.Patch,
	nextState *memoryv2.CanonicalState,
	ttlSeconds int,
) (memoryv2.CommitParams, error) {
	stateJSON, err := jsonx.Marshal(nextState)
	if err != nil {
		return memoryv2.CommitParams{}, fmt.Errorf("marshal compacted state: %w", err)
	}

	firstRaw, err := marshalMemoryTurn(&prefix[0])
	if err != nil {
		return memoryv2.CommitParams{}, fmt.Errorf("marshal first compacted turn: %w", err)
	}

	lastRaw, err := marshalMemoryTurn(&prefix[len(prefix)-1])
	if err != nil {
		return memoryv2.CommitParams{}, fmt.Errorf("marshal last compacted turn: %w", err)
	}

	patchJSON, err := marshalMemoryPatch(patch)
	if err != nil {
		return memoryv2.CommitParams{}, fmt.Errorf("marshal compacted patch: %w", err)
	}

	return memoryv2.CommitParams{
		SID:                   sid,
		NewStateJSON:          string(stateJSON),
		StateHash:             hashStateJSON(stateJSON),
		NextSummaryVersion:    snapshot.StateMeta.SummaryVersion + 1,
		NextSegmentSeq:        snapshot.StateMeta.SegmentSeq + 1,
		BatchTurns:            len(prefix),
		BatchExchanges:        countExchangeGroups(prefix),
		CompactedReplayTokens: replay,
		ExpectedFirstRawJSON:  firstRaw,
		ExpectedLastRawJSON:   lastRaw,
		FromTurnID:            prefix[0].TurnID,
		ToTurnID:              prefix[len(prefix)-1].TurnID,
		FromExchangeID:        prefix[0].ExchangeID,
		ToExchangeID:          prefix[len(prefix)-1].ExchangeID,
		PatchJSON:             patchJSON,
		SegmentSummary:        patch.SegmentSummary,
		TTLSeconds:            ttlSeconds,
		SegmentsMaxLen:        256,
	}, nil
}

func marshalMemoryTurn(turn *memoryv2.Turn) (string, error) {
	raw, err := jsonx.Marshal(turn)
	if err != nil {
		return "", fmt.Errorf("marshal memory turn: %w", err)
	}

	return string(raw), nil
}

func marshalMemoryPatch(patch *memoryv2.Patch) (string, error) {
	raw, err := jsonx.Marshal(patch)
	if err != nil {
		return "", fmt.Errorf("marshal memory patch: %w", err)
	}

	return string(raw), nil
}
