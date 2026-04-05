# memoryv2 저장소, trigger, context window

목적: usage/model 저장, async compaction 진입, dynamic context window 결정을 한 묶음으로 다룬다.

선행 문서: `10-SESSION-BOUNDARY.md`, `20-CLIPROXY-AND-PATCH-ADAPTER.md`, `30-ANSWER-PIPELINE.md`
## 10) `internal/session/store_memoryv2.go`

### 변경 목적
- usage / actual model을 저장한다.
- compaction을 append request timeout에서 분리한다.
- trigger gating, model fallback observability, in-process compaction dedupe를 넣는다.

### struct 교체

```go
type memoryV2Runtime struct {
    repo          *memoryv2.ValkeyRepository
    renderer      *memoryv2.BriefRenderer
    generator     *memoryv2.CLIProxyPatchGenerator
    budget        memoryv2.BudgetPolicy
    prune         memoryv2.PrunePolicy
    ttlSeconds    int
    logger        *slog.Logger
    defaultModel  string
    compactTimeout time.Duration

    compactMu       sync.Mutex
    compactInFlight map[string]struct{}
}

type MemoryV2Options struct {
    PatchClient   *cliproxy.Client
    PatchModel    string
    DefaultModel  string
    PatchTimeout  time.Duration
    CompactTimeout time.Duration
    Logger        *slog.Logger
}
```

> 이 파일은 `sync` import가 추가되어야 한다.

### `newMemoryV2Runtime` 치환

```go
func newMemoryV2Runtime(client valkey.Client, ttl time.Duration) *memoryV2Runtime {
    return &memoryV2Runtime{
        repo:           memoryv2.NewValkeyRepository(client, memoryv2.RoughEstimator{}, memoryv2.DefaultRecentEmergencyCeiling),
        renderer:       &memoryv2.BriefRenderer{},
        budget:         memoryv2.DefaultBudgetPolicy(),
        prune:          memoryv2.DefaultPrunePolicy(),
        ttlSeconds:     int(ttl.Seconds()),
        compactTimeout: 20 * time.Second,
        compactInFlight: map[string]struct{}{},
    }
}
```

### `ConfigureMemoryV2` 치환

```go
func (s *Store) ConfigureMemoryV2(opts MemoryV2Options) {
    if s == nil || s.memoryV2 == nil {
        return
    }

    s.memoryV2.logger = opts.Logger

    defaultModel := strings.TrimSpace(opts.DefaultModel)
    if defaultModel == "" {
        defaultModel = strings.TrimSpace(opts.PatchModel)
    }
    if defaultModel == "" {
        defaultModel = "gpt-5.4-nano"
    }
    s.memoryV2.defaultModel = defaultModel

    timeout := opts.PatchTimeout
    if timeout <= 0 {
        timeout = 12 * time.Second
    }

    compactTimeout := opts.CompactTimeout
    if compactTimeout <= 0 {
        compactTimeout = timeout + 5*time.Second
    }
    if compactTimeout < 15*time.Second {
        compactTimeout = 15 * time.Second
    }
    s.memoryV2.compactTimeout = compactTimeout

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
```

### compaction dedupe helper 추가

```go
func (r *memoryV2Runtime) tryStartCompaction(sid string) bool {
    r.compactMu.Lock()
    defer r.compactMu.Unlock()

    if _, ok := r.compactInFlight[sid]; ok {
        return false
    }

    r.compactInFlight[sid] = struct{}{}
    return true
}

func (r *memoryV2Runtime) finishCompaction(sid string) {
    r.compactMu.Lock()
    delete(r.compactInFlight, sid)
    r.compactMu.Unlock()
}
```

### `appendMemoryV2` 치환

```go
func (s *Store) appendMemoryV2(ctx context.Context, sid, roomID, userID, prompt, answer string, usage Usage, model string) error {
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

func (s *Store) scheduleMemoryV2Compaction(parent context.Context, sid string) {
    if s == nil || s.memoryV2 == nil || s.memoryV2.generator == nil {
        return
    }

    if !s.memoryV2.tryStartCompaction(sid) {
        return
    }

    go func() {
        defer s.memoryV2.finishCompaction(sid)

        compactCtx, cancel := context.WithTimeout(context.WithoutCancel(parent), s.memoryV2.compactTimeout)
        defer cancel()

        compacted, err := s.maybeCompactMemoryV2(compactCtx, sid)
        if err != nil {
            if s.memoryV2.logger != nil {
                s.memoryV2.logger.Warn("session_memoryv2_compact_failed", slog.Any("error", err), slog.String("sid", sid))
            }
            return
        }

        if compacted && s.memoryV2.logger != nil {
            s.memoryV2.logger.Debug("session_memoryv2_compacted", slog.String("sid", sid))
        }
    }()
}
```

### `maybeCompactMemoryV2` 치환

```go
func (s *Store) maybeCompactMemoryV2(ctx context.Context, sid string) (bool, error) {
    snapshot, err := s.memoryV2.repo.LoadOrMigrate(ctx, sid)
    if err != nil {
        return false, fmt.Errorf("reload snapshot for compaction: %w", err)
    }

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

    if err := memoryv2.ValidatePatch(&patch, &snapshot.State, compact.Turns); err != nil {
        return false, fmt.Errorf("validate memoryv2 patch: %w", err)
    }

    nextState := memoryv2.MergePatch(&snapshot.State, &patch)
    memoryv2.PruneState(&nextState, s.memoryV2.prune)

    commitParams, err := buildMemoryV2CommitParams(sid, &snapshot, compact.Turns, compact.Replay, &patch, &nextState, s.memoryV2.ttlSeconds)
    if err != nil {
        return false, fmt.Errorf("build memoryv2 commit params: %w", err)
    }

    if _, err := s.memoryV2.repo.CommitCompaction(ctx, commitParams); err != nil {
        return false, fmt.Errorf("commit memoryv2 compaction: %w", err)
    }

    return true, nil
}
```

### helper 추가

```go
func firstNonEmptyString(values ...string) string {
    for _, value := range values {
        if trimmed := strings.TrimSpace(value); trimmed != "" {
            return trimmed
        }
    }

    return ""
}
```

---

---

## 11) 새 파일: `internal/session/memoryv2/trigger.go`

### 변경 목적
- `last input`만 보지 말고 `projected next input` 기준으로 compaction을 결정한다.
- 모델별 context window와 reasoning budget을 함께 고려한다.

### 파일 전체

```go
package memoryv2

import "strings"

type TriggerDecision struct {
    ShouldCompact      bool
    Reason             string
    Model              string
    ContextWindow      int
    SoftBudget         int
    Emergency          int
    LastInput          int
    ProjectedNextInput int
    UsedFallbackWindow bool
}

func ShouldCompact(policy *BudgetPolicy, meta *RecentMeta, defaultModel string) TriggerDecision {
    decision := TriggerDecision{}

    if policy == nil || meta == nil {
        return decision
    }

    model := strings.TrimSpace(meta.LastModel)
    if model == "" {
        model = strings.TrimSpace(defaultModel)
    }
    decision.Model = model

    window, source := LookupContextWindow(model)
    decision.ContextWindow = window
    decision.UsedFallbackWindow = source == ContextWindowSourceFallback

    if window <= 0 {
        return decision
    }

    _, soft, emergency := policy.Thresholds(window, modelUsesReasoningBudget(model))
    decision.SoftBudget = soft
    decision.Emergency = emergency
    decision.LastInput = meta.LastRequestInputTokens
    decision.ProjectedNextInput = ProjectedNextInput(
        meta.LastRequestInputTokens,
        meta.LastRequestOutputTokens,
        meta.RecentReplayTokensEst,
    )

    if meta.OverflowFlag {
        decision.ShouldCompact = true
        decision.Reason = "overflow"
        return decision
    }

    if meta.RecentReplayTokensEst < policy.CompactMinReplayTokens {
        return decision
    }

    if decision.ProjectedNextInput >= emergency {
        decision.ShouldCompact = true
        decision.Reason = "emergency_budget"
        return decision
    }

    if decision.ProjectedNextInput > soft {
        decision.ShouldCompact = true
        decision.Reason = "soft_budget"
    }

    return decision
}

func modelUsesReasoningBudget(model string) bool {
    normalized := strings.ToLower(strings.TrimSpace(model))
    if normalized == "" {
        return false
    }

    reasoningHints := []string{
        "thinking",
        "reasoning",
        "codex",
    }

    for _, hint := range reasoningHints {
        if strings.Contains(normalized, hint) {
            return true
        }
    }

    return false
}
```

---

---

## 12) 새 파일: `internal/session/memoryv2/context_window.go`

### 변경 목적
- prefix 기반 local policy는 유지하되, override / fallback / observability 구분을 가능하게 만든다.

### 파일 전체

```go
package memoryv2

import (
    "os"
    "strconv"
    "strings"
    "sync"
)

type ContextWindowSource string

const (
    ContextWindowSourceKnown    ContextWindowSource = "known"
    ContextWindowSourceOverride ContextWindowSource = "override"
    ContextWindowSourceFallback ContextWindowSource = "fallback"
)

const defaultFallbackContextWindow = 128000

var knownContextWindowPrefixes = []struct {
    prefix string
    window int
}{
    {prefix: "gpt-5.3-codex-spark", window: 128000},
    {prefix: "gpt-5.3", window: 400000},
    {prefix: "gemini-claude-opus-", window: 200000},
    {prefix: "gemini-claude-sonnet-", window: 200000},
    {prefix: "claude-opus-", window: 200000},
    {prefix: "claude-sonnet-", window: 200000},
}

var (
    contextWindowOverridesOnce sync.Once
    contextWindowOverrides     map[string]int
    contextWindowFallbackOnce  sync.Once
    contextWindowFallbackValue int
)

func LookupContextWindow(model string) (int, ContextWindowSource) {
    normalized := strings.ToLower(strings.TrimSpace(model))
    if normalized == "" {
        return loadContextWindowFallback(), ContextWindowSourceFallback
    }

    if window, ok := loadContextWindowOverrides()[normalized]; ok {
        return window, ContextWindowSourceOverride
    }

    for _, candidate := range knownContextWindowPrefixes {
        if strings.HasPrefix(normalized, candidate.prefix) {
            return candidate.window, ContextWindowSourceKnown
        }
    }

    return loadContextWindowFallback(), ContextWindowSourceFallback
}

func loadContextWindowOverrides() map[string]int {
    contextWindowOverridesOnce.Do(func() {
        contextWindowOverrides = map[string]int{}

        raw := strings.TrimSpace(os.Getenv("CLIPROXY_MODEL_CONTEXT_WINDOWS"))
        if raw == "" {
            return
        }

        entries := strings.Split(raw, ",")
        for _, entry := range entries {
            key, value, ok := strings.Cut(strings.TrimSpace(entry), "=")
            if !ok {
                continue
            }

            key = strings.ToLower(strings.TrimSpace(key))
            n, err := strconv.Atoi(strings.TrimSpace(value))
            if key == "" || err != nil || n <= 0 {
                continue
            }

            contextWindowOverrides[key] = n
        }
    })

    return contextWindowOverrides
}

func loadContextWindowFallback() int {
    contextWindowFallbackOnce.Do(func() {
        contextWindowFallbackValue = defaultFallbackContextWindow

        raw := strings.TrimSpace(os.Getenv("CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK"))
        if raw == "" {
            return
        }

        n, err := strconv.Atoi(raw)
        if err == nil && n > 0 {
            contextWindowFallbackValue = n
        }
    })

    return contextWindowFallbackValue
}
```

---
