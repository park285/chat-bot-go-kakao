package session

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

var errMemoryV2PatchFullyOmitted = errors.New("memoryv2 patch fully omitted by prompt guard")

type MemoryV2Runtime struct {
	repo           *memoryv2.ValkeyRepository
	renderer       *memoryv2.BriefRenderer
	generator      memoryV2PatchGenerator
	budget         memtypes.BudgetPolicy
	prune          memoryv2.PrunePolicy
	contextWindows memoryv2.ContextWindowResolver
	ttlSeconds     int
	defaultModel   string
	compactTimeout time.Duration
	logger         *slog.Logger
	guard          memoryv2.Guard

	compactMu          sync.Mutex
	compactInFlight    map[string]struct{}
	compactPending     map[string]struct{}
	beforeIdle         func(string)
	compactPoolMu      sync.Mutex
	compactPool        *workerpool.ManagedPool
	compactPoolConfig  workerpool.ManagedConfig
	compactMaxQueueAge time.Duration
	compactPoolClosed  bool
}

type MemoryV2Options struct {
	PatchClient                   memoryv2.ProviderCompletionClient
	PatchModel                    string
	DefaultModel                  string
	PatchTimeout                  time.Duration
	CompactTimeout                time.Duration
	Logger                        *slog.Logger
	Guard                         memoryv2.Guard
	CompactionWorkers             int
	CompactionQueueSize           int
	CompactionMaxQueueAge         time.Duration
	CompactionCleanupTimeout      time.Duration
	CompactionFinalizeConcurrency int
	CompactionFinalizeCapacity    int
	ModelContextWindows           map[string]int
	ModelContextWindowFallback    int
}

type memoryV2PatchGenerator interface {
	GeneratePatch(ctx context.Context, input memoryv2.PatchGenInput) (memtypes.Patch, error)
}

func NewMemoryV2Runtime(client valkey.Client, ttl time.Duration) *MemoryV2Runtime {
	return &MemoryV2Runtime{
		repo:            memoryv2.NewValkeyRepository(client, memoryv2.RoughEstimator{}, memoryv2.DefaultRecentEmergencyCeiling),
		renderer:        &memoryv2.BriefRenderer{},
		budget:          memoryv2.DefaultBudgetPolicy(),
		prune:           memoryv2.DefaultPrunePolicy(),
		ttlSeconds:      int(ttl.Seconds()),
		compactInFlight: map[string]struct{}{},
		compactPending:  map[string]struct{}{},
	}
}

func (s *Store) ConfigureMemoryV2(opts MemoryV2Options) error {
	if s == nil || s.memoryV2 == nil {
		return nil
	}

	if opts.PatchTimeout <= 0 || opts.CompactTimeout <= 0 {
		return errors.New("memoryv2 patch and compaction timeouts must be positive")
	}

	s.memoryV2.logger = opts.Logger
	s.memoryV2.guard = opts.Guard
	s.memoryV2.contextWindows = memoryv2.NewContextWindowResolver(opts.ModelContextWindows, opts.ModelContextWindowFallback)
	s.memoryV2.repo.SetLogger(opts.Logger)

	defaultModel := resolveMemoryV2DefaultModel(opts)

	s.memoryV2.defaultModel = defaultModel

	s.memoryV2.compactTimeout = opts.CompactTimeout
	if err := s.memoryV2.configureCompactionPool(opts); err != nil {
		return fmt.Errorf("configure compaction worker pool: %w", err)
	}

	if opts.PatchClient == nil {
		s.memoryV2.generator = nil
		return nil
	}

	model := strings.TrimSpace(opts.PatchModel)
	if model == "" {
		model = defaultModel
	}

	s.memoryV2.generator = memoryv2.NewStructuredPatchGenerator(
		memoryv2.NewCompletionAdapter(opts.PatchClient),
		memoryv2.EmbeddedPromptRenderer{},
		model,
		opts.PatchTimeout,
		memoryv2.PatchSchemaJSON,
	)

	return nil
}

func (s *Store) loadMemoryV2(ctx context.Context, sid string) (Session, error) {
	snapshot, err := s.memoryV2.repo.Load(ctx, sid)
	if err != nil {
		return Session{}, fmt.Errorf("load memoryv2 snapshot: %w", err)
	}

	return Session{
		Summary: s.memoryV2.renderer.Render(&snapshot.State),
		Turns:   mapRecentTurns(snapshot.Recent),
	}, nil
}

func mapRecentTurns(turns []memtypes.Turn) []Turn {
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

func (s *Store) appendMemoryV2(ctx context.Context, sid string, managed bool, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error {
	if err := s.appendMemoryV2WithKey(ctx, sid, managed, roomID, userID, prompt, answer, usage, model, ""); err != nil {
		return fmt.Errorf("append memoryv2: %w", err)
	}

	return nil
}

func (s *Store) appendMemoryV2WithKey(ctx context.Context, sid string, managed bool, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error {
	model = firstNonEmptyString(strings.TrimSpace(model), s.memoryV2.defaultModel)

	_, err := s.memoryV2.repo.AppendExchange(ctx, memoryv2.AppendParams{
		SID:            sid,
		RoomID:         roomID,
		UserID:         userID,
		ManagedSession: managed,
		IdempotencyKey: idempotencyKey,
		UserTurn:       memtypes.Turn{Role: memtypes.RoleUser, Content: prompt},
		AssistTurn:     memtypes.Turn{Role: memtypes.RoleAssistant, Content: answer},
		Usage: memtypes.RequestUsage{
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

func (s *Store) maybeCompactMemoryV2(ctx context.Context, sid string) (bool, error) {
	maxRuns := s.memoryV2.budget.MaxSequentialCompactions
	if maxRuns <= 0 {
		maxRuns = 1
	}

	compactedAny := false

	for range maxRuns {
		snapshot, err := s.memoryV2.repo.Load(ctx, sid)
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

func (s *Store) compactMemoryV2Snapshot(ctx context.Context, sid string, snapshot *memtypes.Snapshot) (bool, error) {
	decision := memoryv2.ShouldCompact(&s.memoryV2.budget, &snapshot.RecentMeta, s.memoryV2.defaultModel, s.memoryV2.contextWindows)

	compacted, err := s.compactMemoryV2SnapshotWithDecision(ctx, sid, snapshot, decision)
	if err != nil {
		return false, fmt.Errorf("compact memoryv2 snapshot with decision: %w", err)
	}

	return compacted, nil
}

func (s *Store) compactMemoryV2SnapshotWithDecision(ctx context.Context, sid string, snapshot *memtypes.Snapshot, decision memoryv2.TriggerDecision) (bool, error) {
	if decision.UsedFallbackWindow && s.memoryV2.logger != nil {
		s.memoryV2.logger.Warn("session_memoryv2_context_window_fallback",
			slog.String("sid_ref", privacylog.Ref(sid)),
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

	filteredTurns, err := filterMemoryV2CompactionTurns(s.memoryV2.guard, s.memoryV2.logger, compact.Turns)
	if err != nil {
		return false, fmt.Errorf("filter memoryv2 compaction turns: %w", err)
	}

	patch, err := s.memoryV2.generator.GeneratePatch(ctx, memoryv2.PatchGenInput{
		ExistingState: snapshot.State,
		ExistingIndex: memoryv2.BuildExistingIndex(snapshot.State),
		Turns:         filteredTurns.Turns,
	})
	if err != nil {
		return false, fmt.Errorf("generate memoryv2 patch: %w", err)
	}

	validateErr := memoryv2.ValidatePatch(&patch, &snapshot.State, compact.Turns)
	if validateErr != nil {
		return false, fmt.Errorf("validate memoryv2 patch: %w", memoryV2PatchValidationReason(validateErr))
	}

	persistable, err := memoryV2PersistablePatch(s.memoryV2.guard, s.memoryV2.logger, &patch)
	if err != nil {
		return false, fmt.Errorf("resolve persistable memoryv2 patch: %w", err)
	}

	patch = persistable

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

func memoryV2PersistablePatch(guard memoryv2.Guard, logger *slog.Logger, patch *memtypes.Patch) (memtypes.Patch, error) {
	filtered, err := filterMemoryV2PatchForPersistence(guard, logger, patch)
	if err != nil {
		return memtypes.Patch{}, fmt.Errorf("filter memoryv2 patch for persistence: %w", err)
	}

	if memoryV2PatchCarriesContent(patch) && !memoryV2PatchCarriesContent(&filtered) {
		return memtypes.Patch{}, errMemoryV2PatchFullyOmitted
	}

	return filtered, nil
}

func memoryV2PatchCarriesContent(patch *memtypes.Patch) bool {
	if patch.SetSessionGoal != nil {
		return true
	}

	if len(patch.UpsertFacts)+len(patch.UpsertConstraints)+len(patch.UpsertDecisions)+
		len(patch.UpsertOpenItems)+len(patch.UpsertArtifacts) > 0 {
		return true
	}

	summary := strings.TrimSpace(patch.SegmentSummary)

	return summary != "" && summary != memoryv2.OmittedSegmentSummary
}
