package session

import (
	"context"
	"fmt"
	"log/slog"
	"runtime/debug"
	"strings"
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

type MemoryV2Runtime struct {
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

func NewMemoryV2Runtime(client valkey.Client, ttl time.Duration) *MemoryV2Runtime {
	return &MemoryV2Runtime{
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
	s.memoryV2.repo.SetLogger(opts.Logger)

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

func (r *MemoryV2Runtime) markPendingCompaction(sid string) {
	r.compactMu.Lock()

	r.compactPending[sid] = struct{}{}
	r.compactMu.Unlock()
}

func (r *MemoryV2Runtime) finishCompaction(sid string) bool {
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

func (r *MemoryV2Runtime) claimPendingCompaction(sid string) bool {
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

	go func() {
		defer func() {
			if r := recover(); r != nil {
				logger := s.memoryV2.logger
				if logger == nil {
					logger = slog.Default()
				}

				logger.Error("goroutine_panic_recovered",
					slog.String("goroutine", "memoryv2_compaction"),
					slog.String("panic", fmt.Sprint(r)),
					slog.String("stack", string(debug.Stack())),
				)
			}
		}()

		s.runMemoryV2CompactionLoop(parent, sid)
	}()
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

	compacted, err := s.compactMemoryV2SnapshotWithDecision(ctx, sid, snapshot, decision)
	if err != nil {
		return false, fmt.Errorf("compact memoryv2 snapshot with decision: %w", err)
	}

	return compacted, nil
}

func (s *Store) compactMemoryV2SnapshotWithDecision(ctx context.Context, sid string, snapshot *memoryv2.Snapshot, decision memoryv2.TriggerDecision) (bool, error) {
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
