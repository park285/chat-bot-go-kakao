# Session Memory / Model Alias Change Log

- Date: 2026-04-05
- Scope: only the changes implemented in this workstream
- Excludes: unrelated dirty worktree changes that pre-existed in the repository

## 1. Goal

This patch set completed four connected changes:

1. `cliproxy` completion responses now return structured text + usage instead of plain text.
2. usage is propagated through the bot/session pipeline into session memory append.
3. session memory compaction trigger now consumes stored usage and model name, using `context window + last input tokens` instead of unconditional compaction attempts.
4. user-facing session model input/output hides the `gemini-` prefix while preserving the internal provider alias.

---

## 2. File Inventory

The following files were changed in this workstream:

- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/cliproxy/client.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/cliproxy/client.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/cliproxy/client_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/cliproxy/client_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/cliproxy_adapter.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/cliproxy_adapter.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/store.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/store.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/context_window.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/context_window.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service_pipeline.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service_pipeline.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/law_handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/law_handler.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/law_handler_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/law_handler_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/image_handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/image_handler.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/sim_handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/sim_handler.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/stream_notify_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/stream_notify_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/sim_service_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/sim_service_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/session_handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/session_handler.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/session_phase3_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/session_phase3_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/simstate/session_store.go](/home/kapu/gemini/chat-bot-go-kakao/internal/simstate/session_store.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/simstate/session_store_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/simstate/session_store_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/app/bot_builder.go](/home/kapu/gemini/chat-bot-go-kakao/internal/app/bot_builder.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/app/app_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/app/app_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/app/live_integration_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/app/live_integration_test.go)

---

## 3. Detailed Changes

### 3.1 `cliproxy` response contract changed from `string` to structured result

Changed file:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/cliproxy/client.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/cliproxy/client.go)

New types:

```go
type TokenUsage struct {
    InputTokens     int
    OutputTokens    int
    TotalTokens     int
    CachedInput     int
    ReasoningOutput int
}

type CompletionResult struct {
    Text  string
    Usage TokenUsage
}
```

Changed signatures:

```go
func (c *Client) Complete(ctx context.Context, req *CompletionRequest) (CompletionResult, error)
func (c *Client) CompleteStream(ctx context.Context, req *CompletionRequest, onFirstToken FirstTokenFunc) (CompletionResult, error)
```

Behavior changes:

- non-streaming path now maps `responses.Response.Usage` into `TokenUsage`
- streaming path now reads usage from `response.completed`
- breaker execution was generalized so both structured non-streaming and structured streaming results can pass through the same breaker path

Key implementation:

```go
func completionResultFromResponse(response *responses.Response) CompletionResult {
    if response == nil {
        return CompletionResult{}
    }

    return CompletionResult{
        Text:  strings.TrimSpace(response.OutputText()),
        Usage: tokenUsageFromResponse(&response.Usage),
    }
}
```

```go
case "response.completed":
    completed := event.AsResponseCompleted()
    usage = tokenUsageFromResponse(&completed.Response.Usage)
```

Tests updated:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/cliproxy/client_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/cliproxy/client_test.go)

New proof added:
- usage mapping is asserted in `TestComplete`
- old plain-string assertions were updated to `got.Text`

---

### 3.2 `cliproxy` usage is now preserved through the memory patch adapter

Changed file:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/cliproxy_adapter.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/cliproxy_adapter.go)

Before:
- adapter discarded usage and only returned text

After:

```go
return CompletionResult{
    Text: res.Text,
    Usage: RequestUsage{
        InputTokens:     res.Usage.InputTokens,
        OutputTokens:    res.Usage.OutputTokens,
        TotalTokens:     res.Usage.TotalTokens,
        CachedInput:     res.Usage.CachedInput,
        ReasoningOutput: res.Usage.ReasoningOutput,
    },
}, nil
```

This keeps the cliproxy boundary and the memory patch generator aligned.

---

### 3.3 bot/session interfaces now accept usage and model when appending turns

Changed files:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/store.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/store.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/simstate/session_store.go](/home/kapu/gemini/chat-bot-go-kakao/internal/simstate/session_store.go)

Changed interface:

```go
AppendTurnPair(ctx, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error
AppendTurnPairManaged(ctx, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error
```

Reason:
- usage must reach session memory append
- model must also reach recent metadata so trigger policy can use the actual request model

Simulation store compatibility:
- simulation session append signature was updated but ignores `usage` and `model`
- simulation behavior is unchanged

---

### 3.4 answer pipeline now works with structured completion results

Changed files:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service_pipeline.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service_pipeline.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service.go)

Changed `generateFunc`:

```go
type generateFunc func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error)
```

Changed generation flow:

```go
answerResult, err := s.generateAnswer(...)
answer := answerResult.Text
answer = s.processAnswerOutput(...)
s.finalizeAnswer(ctx, meta, promptText, answer, answerResult.Usage)
```

Changed finalize path:

```go
model := strings.TrimSpace(meta.sessionModel)

appendErr = s.sessions.AppendTurnPair(..., usage, model)
```

Effect:
- text rendering is unchanged
- usage and model are now preserved for session append

New proof:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service_test.go)
- added `TestServiceFinalizeAnswerPassesUsageToSessionStore`

---

### 3.5 law/image/sim call sites were adapted to the new completion contract

Changed files:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/law_handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/law_handler.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/image_handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/image_handler.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/sim_handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/sim_handler.go)

Law path:
- `generateLawAnswer` and `generateLawFollowUpAnswer` now return `cliproxy.CompletionResult`
- rendered user answer still uses `.Text`
- law session append now receives `usage`

Key change:

```go
text := s.processAnswerOutput(meta, query, CommandLaw, answer.Text)
return text, answer.Usage, true
```

Image path:
- image generator still returns `string`
- handler now wraps it into `CompletionResult{Text: answer}`

Key change:

```go
answer, err := s.imageGen.CompleteWithImage(...)
if err != nil {
    return cliproxy.CompletionResult{}, fmt.Errorf("complete image answer: %w", err)
}
return cliproxy.CompletionResult{Text: answer}, nil
```

Simulation path:
- narrative/save/state-update callers now consume `.Text`
- simulation append still ignores usage/model because simulation store does not use them

Tests updated:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/law_handler_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/law_handler_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/stream_notify_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/stream_notify_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/sim_service_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/sim_service_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/service_test.go)

---

### 3.6 session memory append now stores request model and token usage

Changed file:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2.go)

`appendMemoryV2` was changed to accept usage + model and write both into repository append params.

Key change:

```go
func (s *Store) appendMemoryV2(..., usage cliproxy.TokenUsage, model string) error
```

```go
Usage: memoryv2.RequestUsage{
    InputTokens:     usage.InputTokens,
    OutputTokens:    usage.OutputTokens,
    TotalTokens:     usage.TotalTokens,
    CachedInput:     usage.CachedInput,
    ReasoningOutput: usage.ReasoningOutput,
},
Model: model,
```

`ConfigureMemoryV2` was also extended:

```go
type MemoryV2Options struct {
    PatchClient  *cliproxy.Client
    PatchModel   string
    DefaultModel string
    PatchTimeout time.Duration
    Logger       *slog.Logger
}
```

Builder wiring:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/app/bot_builder.go](/home/kapu/gemini/chat-bot-go-kakao/internal/app/bot_builder.go)

```go
in.SessionStore.ConfigureMemoryV2(session.MemoryV2Options{
    PatchClient:  deps.Boundary.CLIProxyClient,
    PatchModel:   in.Cfg.CLIProxyModel,
    DefaultModel: in.Cfg.CLIProxyModel,
    PatchTimeout: in.Cfg.CLIProxyTimeout,
    Logger:       in.Logger,
})
```

New proof:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2_test.go)
- `TestAppendMemoryV2StoresCompletionModel`

---

### 3.7 compaction trigger now consumes stored usage and model

Changed files:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger_test.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2_test.go)

Before:
- append path attempted compaction whenever generator was configured
- compaction decision was effectively “try every time”

After:
- append still calls `maybeCompactMemoryV2`
- but compaction entry now first evaluates `ShouldCompact(...)`
- if not triggered, it exits without calling patch generation

New policy object:

```go
type TriggerDecision struct {
    ShouldCompact bool
    Reason        string
    Model         string
    ContextWindow int
    SoftBudget    int
    Emergency     int
    LastInput     int
}
```

Decision logic:

```go
if meta.OverflowFlag {
    decision.ShouldCompact = true
    decision.Reason = "overflow"
    return decision
}

if meta.RecentReplayTokensEst < policy.CompactMinReplayTokens {
    return decision
}

if meta.LastRequestInputTokens >= emergency {
    decision.ShouldCompact = true
    decision.Reason = "emergency_budget"
    return decision
}

if meta.LastRequestInputTokens > soft {
    decision.ShouldCompact = true
    decision.Reason = "soft_budget"
}
```

Store-side consumption:

```go
decision := memoryv2.ShouldCompact(&s.memoryV2.budget, &snapshot.RecentMeta, s.memoryV2.defaultModel)
if !decision.ShouldCompact {
    return false, nil
}
```

New proof:
- `TestMaybeCompactMemoryV2SkipsBelowBudgetTrigger`
- `TestMaybeCompactMemoryV2RunsWhenLastInputExceedsBudget`

---

### 3.8 context window lookup is now dynamic enough for current runtime aliases

Changed files:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/context_window.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/context_window.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger_test.go)

Runtime discovery done during implementation:
- `GET /v1/models` showed actual CLI proxy aliases
- Management API config showed Antigravity alias mapping
- SSE request verified `gemini-claude-opus-4-6-thinking` works

Current mapping behavior:

- `gpt-5.3-codex-spark` -> `128000`
- `gpt-5.3`, `gpt-5.3-codex` -> `400000`
- `gemini-claude-opus-*` -> `200000`
- `gemini-claude-sonnet-*` -> `200000`
- `claude-opus-*` -> `200000`
- `claude-sonnet-*` -> `200000`
- `CLIPROXY_MODEL_CONTEXT_WINDOWS` override wins
- `CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK` applies for unknown models

Key implementation:

```go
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
```

Override support:

```go
CLIPROXY_MODEL_CONTEXT_WINDOWS=gpt-5.3-codex-spark=222222,custom-model=654321
CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK=54321
```

---

### 3.9 user-facing session model names now hide `gemini-` prefix

Changed files:
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/session_handler.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/session_handler.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/session_phase3_test.go](/home/kapu/gemini/chat-bot-go-kakao/internal/bot/session_phase3_test.go)

Goal:
- users should not see or type `gemini-...`
- internal storage must still keep full provider alias like `gemini-claude-opus-4-6-thinking`

New helpers:

```go
func userFacingModelName(model string) string
func userFacingModelNames(models []string) []string
func normalizeUserFacingModelName(model string) string
```

Core rule:

```go
if strings.HasPrefix(strings.ToLower(trimmed), "gemini-") {
    return trimmed[len("gemini-"):]
}
```

Allowlist canonicalization now accepts either:
- full alias
- prefix-stripped user-facing form

Key change:

```go
if strings.EqualFold(allowed, input) || strings.EqualFold(normalizeUserFacingModelName(allowed), normalizedInput) {
    return allowed, true
}
```

Display path changes:

```go
model = userFacingModelName(model)
strings.Join(userFacingModelNames(s.sessionAllowedModels), ", ")
```

Set path changes:

```go
s.messages.Get("bot.session.model_set", messageprovider.P("Model", userFacingModelName(canonical)))
```

New proof added:
- current model display hides `gemini-`
- available list hides `gemini-`
- user can set `claude-opus-4-6-thinking` and internal value becomes `gemini-claude-opus-4-6-thinking`
- user can set `claude-sonnet-4-6` and internal value becomes `gemini-claude-sonnet-4-6`

---

## 4. Runtime Checks Performed

The following checks were executed during implementation:

```bash
go test ./internal/bot/cliproxy -run 'TestComplete|TestCompletePerRequest|TestCompleteAttaches|TestCompleteEmptyChoices|TestCompleteCircuitBreaker'
go test ./internal/session/memoryv2 ./internal/session -run 'TestContextWindowForModel|TestShouldCompact|TestAppendMemoryV2StoresCompletionModel|TestMaybeCompactMemoryV2'
go test ./internal/bot -run 'TestHandleSessionModel(Command_ShowCurrent|SetCommand_Success|SetCommand_CaseInsensitive|SetCommand_NotAllowed|SetCommand_StripsGeminiPrefixFromReplyAndAcceptsRawAlias)'
go test ./...
./scripts/pre-commit-go-checks.sh
```

All checks passed at the end of the workstream.

---

## 5. Live API / Proxy Findings Collected During Implementation

These were not code changes, but they informed the implementation.

CLI proxy `GET /v1/models` returned:

- `gpt-5.3-codex-spark`
- `gpt-5.3-codex`
- `gpt-5.4`
- `gpt-5.4-mini`
- `gemini-claude-opus-4-6-thinking`
- `gemini-claude-sonnet-4-6`
- other Gemini aliases

Management API `GET /v0/management/config` returned Antigravity alias mappings:

```json
{
  "oauth-model-alias": {
    "antigravity": [
      { "name": "claude-sonnet-4-6", "alias": "gemini-claude-sonnet-4-6" },
      { "name": "claude-opus-4-6-thinking", "alias": "gemini-claude-opus-4-6-thinking" }
    ]
  }
}
```

SSE request to `gemini-claude-opus-4-6-thinking` succeeded and emitted:

- `response.created`
- `response.in_progress`
- `response.output_text.delta`
- `response.completed`

`response.completed` contained:

```json
{
  "model": "gemini-claude-opus-4-6-thinking",
  "usage": {
    "input_tokens": 14,
    "output_tokens": 6,
    "output_tokens_details": {
      "reasoning_tokens": 0
    },
    "total_tokens": 20
  }
}
```

Important limitation:
- neither `/v1/models` nor `/responses` exposed context-window size directly
- context window still requires local policy / env override

---

## 6. Reviewer Notes

For external review, the most important code seams are:

1. `cliproxy` response contract change
2. usage + model propagation into session append
3. trigger gating in `ShouldCompact(...)`
4. context window family mapping
5. user-facing model alias normalization in session model commands

If the reviewer wants to inspect only the highest-risk behavior changes first, start here:

- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/cliproxy/client.go](/home/kapu/chat-bot-go-kakao/internal/bot/cliproxy/client.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/store_memoryv2.go](/home/kapu/chat-bot-go-kakao/internal/session/store_memoryv2.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/trigger.go](/home/kapu/chat-bot-go-kakao/internal/session/memoryv2/trigger.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/session/memoryv2/context_window.go](/home/kapu/chat-bot-go-kakao/internal/session/memoryv2/context_window.go)
- [/home/kapu/gemini/chat-bot-go-kakao/internal/bot/session_handler.go](/home/kapu/chat-bot-go-kakao/internal/bot/session_handler.go)
