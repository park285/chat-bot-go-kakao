# 세션 메모리 델타 패치 아키텍처 구현 플랜

- **작성일**: 2026-04-05
- **상태**: 확정 (빌드 준비 완료)
- **교체 대상**: 기존 `session.Compressor` 기반 LLM 통째 요약 경로
- **교체 방식**: 빅뱅 전면 교체. deprecated 경로 없음
- **핵심 변경**: (1) canonical state + segment log + recent raw + deterministic brief 4계층 (2) turn 수가 아닌 CLIProxy 실측 토큰량 기반 트리거 (3) LLM은 전체 요약을 다시 쓰지 않고 델타 patch만 생성

---

## 1. 목표와 비-목표

### 1.1 목표

1. 기존 "LLM이 매 압축마다 요약을 통째로 다시 쓰는" 구조를 버리고, canonical state + LLM delta patch + 애플리케이션 deterministic merge 로 교체한다.
2. 트리거 지표를 "turn 수"에서 **CLIProxy 응답의 실측 `response.Usage.InputTokens`** 로 바꿔 모델 교체와 context window 변화에 자동 적응하도록 만든다.
3. segment log(Valkey stream)로 compaction 감사·재생 경로를 확보한다.
4. 응답 시점 프롬프트에 주입되는 메모리 brief는 LLM이 아닌 애플리케이션이 결정적으로 렌더링하여 drift와 prompt 비결정성을 제거한다.
5. 버전 분기·feature flag 없이 한 번에 교체한다. 기존 키·env·타입을 정리한다.

### 1.2 비-목표

- `internal/bot/sim_handler.go`의 시뮬레이션 상태 압축 경로는 이 변경과 무관하다. 시뮬레이션은 이미 별도 state store를 사용한다.
- 홀로라이브 corpus 등 `internal/memory` 장기 메모리 경로는 변경하지 않는다.
- 법령 follow-up (`internal/bot/law_handler.go`) 경로는 `sess.Turns`만 읽으므로 메모리 압축 구조와 독립적이다.

---

## 2. 결정 사항 요약

| 항목 | 결정 |
|---|---|
| 이관 방식 | 빅뱅 교체. deprecated 유지 없음. `session.Compressor`, `session-summary:*`, `session-rev:*`, `session-compressing:*`, `SESSION_COMPRESS_*` env 전부 삭제 |
| 트리거 지표 | CLIProxy 실측 `response.Usage.InputTokens`. 첫 요청만 휴리스틱 fallback |
| `cliproxy.Client.Complete`/`CompleteStream` | 반환 타입을 `CompletionResult{Text, Usage}`로 변경. 전체 호출자 동시 교체 |
| recent-meta 기록 | `last_input_tokens`(직전 요청 전체 스냅샷) + `recent_tokens_actual`(turn pair 델타 누적) 둘 다 |
| 모델 context window | `internal/cliproxy/model_catalog.go` 정적 맵 + `CLIPROXY_MODEL_CONTEXT_WINDOWS` env override + fallback 32K |
| 임계치 | 비율 기반. `soft_budget = modelContext * SESSION_MEMORY_SOFT_BUDGET_RATIO - safetyMargin` |
| prompt brief 배치 | `session.Session.Summary` 필드에 deterministic brief 문자열 주입. `promptComposer.sessionTurnMessages` 로직 불변 |
| worker pool | 기존 `summaryPool` 재사용. 이름은 compaction 의미에 맞게 `compactionPool`로 변경 |
| Compaction 서버측 원자성 | claim은 EVAL Lua script(miniredis 2.37 호환 필요 → FCALL 미사용), commit은 `DedicatedClient` + `WATCH/MULTI/EXEC` |

---

## 3. 현재 코드 상태 (교체 대상 정리)

### 3.1 파일 수준

| 경로 | 처리 |
|---|---|
| `internal/session/compress.go` | **삭제**. `Compressor`, `CompressionGenerator`, `MaybeCompress`, `buildCompressionPrompt`, `validateSummary`, `compressScope`, `summaryCacheKey`, `compressionLockKey`, `revisionKey`, `recentSessionTurns`, `compressedSourceTurns` 전부 제거 |
| `internal/session/compress_test.go` | **삭제** |
| `internal/session/lua_scripts.go` | **수정**. `luaAppendTurnPair`가 건드리던 `summary_cache_key`, `revision_key` 제거. 대신 `recent_meta_key`에 `turn_seq`, `recent_turns`, `recent_tokens_actual` 갱신 |
| `internal/session/store.go` | **수정**. `Turn`에 `TurnID int64`, `InputTokens int`, `OutputTokens int` 추가. `Session`에 `CanonicalState *memoryv2.CanonicalState` 추가. `Summary` 필드는 의미 재정의(LLM 요약 → deterministic brief). `AppendTurnPair`/`AppendTurnPairManaged` 내부 Lua 키 인자 재구성 |
| `internal/session/catalog.go` | **수정**. `DeleteSession`에서 `summaryCacheKey`, `revisionKey`, `compressionLockKey` DEL을 `stateKey`, `stateMetaKey`, `recentMetaKey`, `segmentsKey`, `promptKey`, `inflightKey` DEL로 교체 |
| `internal/session/memoryv2/` | **신설**. 델타 패치 파이프라인 전체 (타입·Lua·merge·brief 렌더러·patch generator) |
| `internal/bot/service.go` | **수정**. `s.compressor` 필드 제거, `s.compactor *memoryv2.Compactor` 추가. `loadPromptInputs`·`finalizeAnswer`·`submitBackgroundCompression` 경로 교체. `generateFunc` 시그니처를 `CompletionResult` 반환으로 변경 |
| `internal/bot/summary_queue.go` | **수정**. `summaryTaskQueue` 인터페이스명은 유지하되 내부 생성자 함수명 `newSummaryPool`→`newCompactionPool`로 rename |
| `internal/bot/prompt_composer.go` | **수정 최소화**. `sess.Summary` prepend 텍스트만 `[이전 대화 요약]` → `[세션 기억]`로 변경 |
| `internal/bot/law_handler.go`, `internal/bot/sim_handler.go` | **시그니처 변경 대응**만. Complete 반환값 `CompletionResult`에서 `.Text` 추출 |
| `internal/bot/service_test.go`, `session_phase3_test.go`, `sim_service_test.go`, `stream_notify_test.go` | **stub 수정**. stub generator들이 `CompletionResult` 반환하도록 |
| `internal/cliproxy/client.go` | **수정**. `Complete`/`CompleteStream` 반환 타입 변경. `TokenUsage`, `CompletionResult` 추가. 내부에서 `response.Usage` 추출 |
| `internal/cliproxy/client_test.go` | **수정**. 반환값 사용부 전부 |
| `internal/cliproxy/model_catalog.go` | **신설**. 모델별 context window 정적 맵 + env override 파서 + `ContextWindowFor(model string) int` |
| `internal/config/config.go`, `load_sections.go`, `validate.go`, `config_test.go` | **수정**. `SESSION_COMPRESS_*` 3개 env 삭제. `SESSION_MEMORY_*` 계열 신설. `CLIPROXY_MODEL_CONTEXT_WINDOWS`, `CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK` 추가 |
| `internal/app/bot_builder.go` | **수정**. `buildCompressor` 삭제, `buildCompactor` 신설. `Options.Compressor`·`SummaryWorkers`·`SummaryQueueSize` → `Options.Compactor`·`CompactionWorkers`·`CompactionQueueSize`로 rename |
| `internal/app/app.go` | **수정**. `session.NewStore` 호출 인자 재조정 (기존 `maxRecent` 파라미터를 `recentHardCap`로 rename). 기타 wiring |
| `configs/prompts.ko.yml` | **수정**. `session.memory_v2.patch.system` / `session.memory_v2.patch.user` 추가. 기존 `memory.extract`와 동등한 외부화 패턴 |
| `.env.example`, `.env.chatbotgo`, `.env.chatbotgo.memory` | **수정**. 신규 env 노출 |

### 3.2 Valkey 키 정리

| 키 (기존) | 처리 |
|---|---|
| `chatbot:session:{sid}` (LIST) | **유지**. recent raw window로 의미 재정의 (newest가 head) |
| `chatbot:session-summary:{sid}` (STRING) | **삭제**. deterministic brief는 state에서 재렌더링 |
| `chatbot:session-rev:{sid}` (STRING) | **삭제**. `state_meta.summary_version`이 역할 대체 |
| `chatbot:session-compressing:{sid}` (STRING) | **삭제**. `state-inflight`가 역할 대체 |
| `chatbot:session-index:{room}:{user}` (ZSET) | **유지** |
| `chatbot:active-session:{room}:{user}` (STRING) | **유지** |
| `chatbot:session-pinned:{sid}` (STRING) | **유지** |

### 3.3 신규 Valkey 키

모든 키는 동일한 hash tag `{sid}`를 공유해 cluster 호환을 유지한다.

| 키 | 타입 | 역할 |
|---|---|---|
| `chatbot:session:{sid}` (기존) | LIST | recent raw turn JSON. head=최신 |
| `chatbot:session-state:{sid}` | STRING | canonical state JSON |
| `chatbot:session-state-meta:{sid}` | HASH | `schema_version`, `summary_version`, `segment_seq`, `last_compacted_turn_id`, `state_hash` |
| `chatbot:session-recent-meta:{sid}` | HASH | `turn_seq`, `recent_turns`, `recent_tokens_actual`, `last_input_tokens`, `last_output_tokens`, `last_cached_input_tokens` |
| `chatbot:session-segments:{sid}` | STREAM | 불변 compaction 감사 로그. XADD MAXLEN ~`SESSION_MEMORY_SEGMENTS_MAXLEN` |
| `chatbot:session-prompt:{sid}` | STRING | deterministic brief 캐시 (선택, TTL 정렬) |
| `chatbot:session-inflight:{sid}` | STRING | compaction lease token `workerId:nowMs:baseVer` |

---

## 4. 데이터 모델

### 4.1 `internal/session/memoryv2/types.go`

```go
package memoryv2

type CanonicalState struct {
    SchemaVersion int              `json:"schema_version"`
    SessionGoal   *GoalField       `json:"session_goal,omitempty"`
    Facts         []Item           `json:"facts"`
    Constraints   []Item           `json:"constraints"`
    Decisions     []DecisionItem   `json:"decisions"`
    OpenItems     []OpenItem       `json:"open_items"`
    Artifacts     []ArtifactItem   `json:"artifacts"`
}

type GoalField struct {
    Text            string  `json:"text"`
    Priority        string  `json:"priority"` // "high" | "normal"
    UpdatedTurnID   int64   `json:"updated_turn_id"`
    EvidenceTurnIDs []int64 `json:"evidence_turn_ids"`
}

type Item struct {
    ID                string  `json:"id"`
    Text              string  `json:"text"`
    Status            string  `json:"status"` // "active" | "superseded" | "resolved"
    Priority          string  `json:"priority"`
    LastTouchedTurnID int64   `json:"last_touched_turn_id"`
    EvidenceTurnIDs   []int64 `json:"evidence_turn_ids"`
}

type DecisionItem struct {
    Item
    Topic    string `json:"topic"`
    Decision string `json:"decision"`
}

type OpenItem struct {
    Item
    Owner string `json:"owner"` // "user" | "assistant" | "shared" | "unknown"
}

type ArtifactItem struct {
    Item
    Name  string `json:"name"`
    Kind  string `json:"kind"` // "config" | "api" | "class" | "file" | "key" | "metric" | "other"
    Value string `json:"value"`
}
```

### 4.2 `internal/session/memoryv2/patch.go`

```go
package memoryv2

type Patch struct {
    SetSessionGoal    *GoalPatch        `json:"set_session_goal,omitempty"`
    UpsertFacts       []PatchItem       `json:"upsert_facts,omitempty"`
    UpsertConstraints []PatchItem       `json:"upsert_constraints,omitempty"`
    UpsertDecisions   []PatchDecision   `json:"upsert_decisions,omitempty"`
    UpsertOpenItems   []PatchOpenItem   `json:"upsert_open_items,omitempty"`
    UpsertArtifacts   []PatchArtifact   `json:"upsert_artifacts,omitempty"`
    SegmentSummary    string            `json:"segment_summary"`
}

type GoalPatch struct {
    Text            *string `json:"text"`
    Priority        string  `json:"priority"`
    EvidenceTurnIDs []int64 `json:"evidence_turn_ids"`
}

type PatchItem struct {
    TargetID        *string `json:"target_id"`
    Text            string  `json:"text"`
    Status          string  `json:"status"`
    Priority        string  `json:"priority"`
    EvidenceTurnIDs []int64 `json:"evidence_turn_ids"`
}

type PatchDecision struct {
    PatchItem
    Topic    string `json:"topic"`
    Decision string `json:"decision"`
}

type PatchOpenItem struct {
    PatchItem
    Owner string `json:"owner"`
}

type PatchArtifact struct {
    PatchItem
    Name  string `json:"name"`
    Kind  string `json:"kind"`
    Value string `json:"value"`
}
```

### 4.3 `session.Session`, `session.Turn` 확장

```go
// internal/session/store.go 수정본
type Turn struct {
    TurnID       int64     `json:"turn_id,omitempty"`       // 신규
    Role         string    `json:"role"`
    Content      string    `json:"content"`
    CreatedAt    time.Time `json:"createdAt"`
    InputTokens  int       `json:"input_tokens,omitempty"`  // user turn에만 채움(기여분 추정치)
    OutputTokens int       `json:"output_tokens,omitempty"` // assistant turn에만 채움(실측)
}

type Session struct {
    Summary        string                     `json:"summary,omitempty"` // deterministic brief 렌더 결과
    Turns          []Turn                     `json:"turns"`             // recent raw window
    CanonicalState *memoryv2.CanonicalState   `json:"canonical_state,omitempty"`
    SummaryVersion int64                      `json:"summary_version,omitempty"`
}
```

`Summary` 필드의 의미만 달라지며 이름과 타입은 불변이다. `promptComposer.sessionTurnMessages`는 prepend 텍스트만 `[세션 기억]`으로 바꾼다. `law_handler`, `admin/chat_render`, `sim_handler`는 `sess.Turns`만 읽으므로 영향 없다.

---

## 5. CLIProxy 토큰 실측 수집

### 5.1 시그니처 변경

**`internal/cliproxy/client.go`**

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

func (c *Client) Complete(ctx context.Context, req CompletionRequest) (CompletionResult, error)
func (c *Client) CompleteStream(ctx context.Context, req CompletionRequest, onFirstToken FirstTokenFunc) (CompletionResult, error)
```

- `Complete` 내부에서 `response.Usage`를 읽어 `TokenUsage`로 매핑
- `CompleteStream`은 stream event 루프에서 `stream.Current()` 이벤트가 `ResponseCompletedEvent`일 때 그 안의 `event.Response.Usage`를 캡처
- breaker 경로도 `CompletionResult`를 전달하도록 `responseBreaker.Execute`의 타입 파라미터를 변경 (또는 별도 helper 분리)

### 5.2 영향 범위 (grep 확인 기반)

| 파일 | 변경 |
|---|---|
| `internal/bot/service.go` | `generateFunc` 시그니처를 `func(ctx, msgs) (CompletionResult, error)`로 변경. `handleAsk`의 람다가 `CompleteStream`/`Complete` 결과를 그대로 반환. `runAnswerPipeline`·`executeGenerate`·`generateAnswer`가 `CompletionResult`를 받아 내부에서 `.Text`와 `.Usage`를 분리 사용 |
| `internal/bot/service.go` interface `generator`, `streamGen` | 반환 타입 업데이트 |
| `internal/bot/law_handler.go` (3곳: :163, :418, :448) | `s.generator.Complete(...)` 호출부에서 `.Text` 추출 |
| `internal/bot/sim_handler.go` (3곳: :462, :513, :828) | 동일 |
| `internal/bot/service_test.go` `stubGenerator` | `Complete` 반환 타입 수정 |
| `internal/bot/sim_service_test.go` `delayedGenerator` | 동일 |
| `internal/bot/stream_notify_test.go` `stubStreamGenerator` | `Complete`, `CompleteStream` 둘 다 |
| `internal/bot/session_phase3_test.go` | 관련 stub 수정 |
| `internal/cliproxy/client_test.go` | 8개 테스트 케이스에서 반환 타입 변경 |

### 5.3 `internal/cliproxy/model_catalog.go` (신설)

```go
package cliproxy

import (
    "os"
    "strconv"
    "strings"
    "sync"
)

// 근거: OpenAI 문서, CLIProxy가 프록시하는 주요 모델 기준.
// 필요 시 env override로 재정의 가능.
var staticModelContextWindow = map[string]int{
    "gpt-5.3":      400_000,
    "gpt-5.3-mini": 400_000,
    "gpt-5-high":   400_000,
    "gpt-4.1":      1_000_000,
    "gpt-4o":       128_000,
    "gpt-4o-mini":  128_000,
}

var (
    modelWindowOverrideOnce sync.Once
    modelWindowOverride     map[string]int
    modelWindowFallback     = 32_768
)

// ContextWindowFor는 모델명으로 max context 토큰 수를 반환한다.
// 우선순위: env override → 정적 맵 → fallback.
func ContextWindowFor(model string) int {
    loadOverrides()
    key := strings.TrimSpace(strings.ToLower(model))
    if v, ok := modelWindowOverride[key]; ok {
        return v
    }
    if v, ok := staticModelContextWindow[key]; ok {
        return v
    }
    return modelWindowFallback
}

func loadOverrides() {
    modelWindowOverrideOnce.Do(func() {
        modelWindowOverride = parseWindowEnv(os.Getenv("CLIPROXY_MODEL_CONTEXT_WINDOWS"))
        if raw := strings.TrimSpace(os.Getenv("CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK")); raw != "" {
            if v, err := strconv.Atoi(raw); err == nil && v > 0 {
                modelWindowFallback = v
            }
        }
    })
}

func parseWindowEnv(raw string) map[string]int {
    out := make(map[string]int)
    for _, pair := range strings.Split(raw, ",") {
        kv := strings.SplitN(strings.TrimSpace(pair), "=", 2)
        if len(kv) != 2 {
            continue
        }
        v, err := strconv.Atoi(strings.TrimSpace(kv[1]))
        if err != nil || v <= 0 {
            continue
        }
        out[strings.ToLower(strings.TrimSpace(kv[0]))] = v
    }
    return out
}
```

---

## 6. Valkey key schema와 Lua 스크립트

### 6.1 키 접근자 (`internal/session/memoryv2/keys.go`)

```go
package memoryv2

func RecentKey(sid string) string       { return "chatbot:session:{" + sid + "}" }
func StateKey(sid string) string        { return "chatbot:session-state:{" + sid + "}" }
func StateMetaKey(sid string) string    { return "chatbot:session-state-meta:{" + sid + "}" }
func RecentMetaKey(sid string) string   { return "chatbot:session-recent-meta:{" + sid + "}" }
func SegmentsKey(sid string) string     { return "chatbot:session-segments:{" + sid + "}" }
func PromptKey(sid string) string       { return "chatbot:session-prompt:{" + sid + "}" }
func InflightKey(sid string) string     { return "chatbot:session-inflight:{" + sid + "}" }
```

모든 키가 동일한 `{sid}` hash tag를 공유한다.

### 6.2 append Lua (`internal/session/memoryv2/lua_append.go`)

```lua
-- KEYS:
--   [1] recent list         = chatbot:session:{sid}
--   [2] recent-meta hash    = chatbot:session-recent-meta:{sid}
--   [3] pinned marker       = chatbot:session-pinned:{sid}
--   [4] active pointer      = chatbot:active-session:{room}:{user}
--   [5] session index ZSET  = chatbot:session-index:{room}:{user}
--
-- ARGV:
--   [1] user turn JSON  (이미 turn_id/input_tokens 채워진 상태)
--   [2] assistant turn JSON (turn_id/output_tokens 채워진 상태)
--   [3] session_id
--   [4] now unix sec
--   [5] max_recent_elements
--   [6] ttl_seconds
--   [7] user_turn_tokens
--   [8] assistant_turn_tokens
--   [9] last_input_tokens (CLIProxy Usage.InputTokens 실측)
--   [10] last_output_tokens (CLIProxy Usage.OutputTokens 실측)
--   [11] last_cached_input_tokens

redis.call('LPUSH', KEYS[1], ARGV[1], ARGV[2])
redis.call('LTRIM', KEYS[1], 0, tonumber(ARGV[5]))

local pinned = redis.call('EXISTS', KEYS[3])
if pinned == 0 then
    redis.call('EXPIRE', KEYS[1], tonumber(ARGV[6]))
end

redis.call('ZADD', KEYS[5], ARGV[4], ARGV[3])

if redis.call('GET', KEYS[4]) == ARGV[3] then
    redis.call('EXPIRE', KEYS[4], tonumber(ARGV[6]))
end

local delta = tonumber(ARGV[7]) + tonumber(ARGV[8])
redis.call('HINCRBY', KEYS[2], 'recent_turns', 2)
redis.call('HINCRBY', KEYS[2], 'recent_tokens_actual', delta)
redis.call('HSET', KEYS[2],
    'last_input_tokens', ARGV[9],
    'last_output_tokens', ARGV[10],
    'last_cached_input_tokens', ARGV[11])
if pinned == 0 then
    redis.call('EXPIRE', KEYS[2], tonumber(ARGV[6]))
end

return tonumber(ARGV[9]) -- 호출자에게 last_input_tokens 즉시 반환해 트리거 판단에 사용
```

**turn_id 할당 정책**: append 직전에 Go에서 `HINCRBY recent-meta turn_seq 2`로 두 개의 순번을 한 번에 예약하고 그 값을 JSON 에 박아 넣는다. Lua 내부에서 JSON을 조립하는 대신 Go 측에서 완성된 JSON을 건네는 편이 훨씬 안전하고 디버깅이 쉽다.

### 6.3 claim Lua (`internal/session/memoryv2/lua_claim.go`)

```lua
-- KEYS:
--   [1] state-meta  = chatbot:session-state-meta:{sid}
--   [2] recent-meta = chatbot:session-recent-meta:{sid}
--   [3] inflight    = chatbot:session-inflight:{sid}
--
-- ARGV:
--   [1] worker_id
--   [2] now_ms
--   [3] lease_ms
--   [4] soft_token_budget   (이미 모델 context * ratio - safety로 계산된 절대 토큰)
--   [5] compact_min_tokens
--
-- 반환:
--   {'busy'}                                 - 이미 compaction 진행 중이거나 SET NX 실패
--   {'skip', recent_tokens, last_in, ver}    - 임계치 미만
--   {'claimed', job_id, ver, recent_tokens, last_in}

if redis.call('EXISTS', KEYS[3]) == 1 then
    return {'busy'}
end

local recent_tokens = tonumber(redis.call('HGET', KEYS[2], 'recent_tokens_actual') or '0')
local last_input    = tonumber(redis.call('HGET', KEYS[2], 'last_input_tokens') or '0')
local summary_ver   = tonumber(redis.call('HGET', KEYS[1], 'summary_version') or '0')

local soft_budget   = tonumber(ARGV[4])
local compact_min   = tonumber(ARGV[5])

-- 트리거 조건: 실측 last_input_tokens가 soft_budget을 넘었을 때.
-- recent_tokens_actual은 보조 지표(첫 요청 등 실측이 없을 때 fallback).
local should_compact = (last_input > 0 and last_input > soft_budget)
                    or (last_input == 0 and recent_tokens > soft_budget)

if not should_compact then
    return {'skip', tostring(recent_tokens), tostring(last_input), tostring(summary_ver)}
end

-- compact_min_tokens 이하면 스킵(너무 작은 batch는 비효율)
if recent_tokens < compact_min then
    return {'skip', tostring(recent_tokens), tostring(last_input), tostring(summary_ver)}
end

local job_id = ARGV[1] .. ':' .. ARGV[2] .. ':' .. tostring(summary_ver)
local ok = redis.call('SET', KEYS[3], job_id, 'NX', 'PX', tonumber(ARGV[3]))
if not ok then
    return {'busy'}
end

return {'claimed', job_id, tostring(summary_ver),
        tostring(recent_tokens), tostring(last_input)}
```

### 6.4 commit 경로 (`internal/session/memoryv2/commit.go`)

Valkey Functions는 miniredis 2.37에서 지원되지 않으므로 commit은 `valkey.Client.Dedicated`로 얻은 단일 connection에서 `WATCH` → 검증 → `MULTI` → `EXEC`로 처리한다.

```go
func (c *Committer) Commit(ctx context.Context, p CommitParams) error {
    return c.client.Dedicated(func(dc valkey.DedicatedClient) error {
        // 1. WATCH state-meta, inflight
        if err := dc.Do(ctx,
            dc.B().Watch().Key(StateMetaKey(p.SID), InflightKey(p.SID)).Build(),
        ).Error(); err != nil {
            return err
        }

        // 2. lease 소유권 검증
        owner, err := dc.Do(ctx, dc.B().Get().Key(InflightKey(p.SID)).Build()).ToString()
        if err != nil || owner != p.JobID {
            _ = dc.Do(ctx, dc.B().Unwatch().Build())
            return ErrLeaseLost
        }

        // 3. base summary_version 검증
        curVer, err := dc.Do(ctx,
            dc.B().Hget().Key(StateMetaKey(p.SID)).Field("summary_version").Build(),
        ).AsInt64()
        if err != nil || curVer != p.BaseVersion {
            _ = dc.Do(ctx, dc.B().Unwatch().Build())
            return ErrVersionMismatch
        }

        // 4. prefix 방어 검증: tail에서 batch 범위의 turn_id가 여전히 예상 값인지
        //    recent list는 head가 최신이므로, 가장 오래된 batchTurns개는 list 끝쪽에 있음.
        //    LINDEX(list, -1)가 가장 오래된 turn.
        oldest, err := dc.Do(ctx, dc.B().Lindex().Key(RecentKey(p.SID)).Index(-1).Build()).ToString()
        if err != nil || parseTurnID(oldest) != p.FirstTurnID {
            _ = dc.Do(ctx, dc.B().Unwatch().Build())
            return ErrWindowChanged
        }

        // 5. MULTI/EXEC
        results := dc.DoMulti(ctx,
            dc.B().Multi().Build(),
            dc.B().Set().Key(StateKey(p.SID)).Value(p.NewStateJSON).Build(),
            dc.B().Set().Key(PromptKey(p.SID)).Value(p.PromptBrief).Build(),
            dc.B().Xadd().Key(SegmentsKey(p.SID)).
                MaxlenApprox().Threshold(strconv.Itoa(p.SegmentsMaxLen)).
                Id("*").
                FieldValue().
                FieldValue("job_id", p.JobID).
                FieldValue("from_turn_id", strconv.FormatInt(p.FirstTurnID, 10)).
                FieldValue("to_turn_id", strconv.FormatInt(p.LastTurnID, 10)).
                FieldValue("base_summary_version", strconv.FormatInt(p.BaseVersion, 10)).
                FieldValue("next_summary_version", strconv.FormatInt(p.BaseVersion+1, 10)).
                FieldValue("segment_summary", p.SegmentSummary).
                FieldValue("patch_json", p.PatchJSON).
                FieldValue("state_hash", p.StateHash).
                Build(),
            dc.B().Hincrby().Key(StateMetaKey(p.SID)).Field("summary_version").Increment(1).Build(),
            dc.B().Hincrby().Key(StateMetaKey(p.SID)).Field("segment_seq").Increment(1).Build(),
            dc.B().Hset().Key(StateMetaKey(p.SID)).
                FieldValue().
                FieldValue("last_compacted_turn_id", strconv.FormatInt(p.LastTurnID, 10)).
                FieldValue("state_hash", p.StateHash).
                Build(),
            // recent list에서 가장 오래된 batchTurns개 제거:
            // head=최신이므로 LTRIM 0 -(batchTurns+1)
            dc.B().Ltrim().Key(RecentKey(p.SID)).
                Start(0).Stop(int64(-p.BatchTurns - 1)).
                Build(),
            dc.B().Hincrby().Key(RecentMetaKey(p.SID)).
                Field("recent_turns").Increment(int64(-p.BatchTurns)).Build(),
            dc.B().Hincrby().Key(RecentMetaKey(p.SID)).
                Field("recent_tokens_actual").Increment(int64(-p.CompactedTokens)).Build(),
            dc.B().Del().Keys(InflightKey(p.SID)).Build(),
            dc.B().Exec().Build(),
        )

        execResult := results[len(results)-1]
        if err := execResult.Error(); err != nil {
            return fmt.Errorf("commit exec: %w", err)
        }
        // EXEC 결과가 nil이면 WATCH에 의해 abort됨
        if execResult.IsNil() {
            return ErrCommitAborted
        }
        return nil
    })
}
```

**중요**: `recent list`는 기존 `luaAppendTurnPair`와 동일하게 `LPUSH head = 최신`, `tail = 오래된` 방향을 유지한다. 따라서 compaction은 "tail 쪽 `batchTurns`개 제거"이며 `LTRIM 0 -batchTurns-1`로 표현된다. 단위 테스트에서 이 방향성을 교차 검증한다.

### 6.5 WATCH 대상 선정 원리

- `append path`: `recent list`, `recent-meta` (turn_seq, recent_turns, recent_tokens_actual, last_input_tokens)를 **수정한다**.
- `commit path`: `state-meta`, `inflight`를 **WATCH**한다. `recent-meta`는 **WATCH 대상에서 제외**한다.

이 분리가 없다면 compaction이 진행되는 동안 정상적인 append traffic이 WATCH된 `recent-meta`를 바꿔 commit이 반복 실패한다. 제안서 원안과 동일한 분리 원칙이다.

### 6.6 lease heartbeat

- `SESSION_MEMORY_LEASE_MS = 30000`, `SESSION_MEMORY_LEASE_HEARTBEAT_MS = 10000`
- heartbeat는 `EVAL` 기반 compare-and-extend Lua로 처리한다. 기존 `luaCompareAndDelete` 패턴을 확장해 `luaCompareAndExtend`로 재사용한다.
- miniredis 2.37은 `SET ... IFEQ`와 `DELIFEQ`를 지원하지 않으므로 Lua compare 패턴이 유일한 호환 선택지다.

---

## 7. Patch generator

### 7.1 인터페이스 (`internal/session/memoryv2/patch_generator.go`)

```go
type PatchGenerator interface {
    GeneratePatch(ctx context.Context, in PatchGenInput) (Patch, error)
}

type PatchGenInput struct {
    ExistingState  CanonicalState
    TurnsToCompact []session.Turn
}
```

### 7.2 구현 (`internal/session/memoryv2/patch_generator_cliproxy.go`)

`cliproxy.Client`를 주입받고, `configs/prompts.ko.yml`의 `session.memory_v2.patch.system` / `session.memory_v2.patch.user` 템플릿을 렌더링해 `Complete`를 호출한 뒤 JSON을 디코드한다.

```go
type CLIProxyPatchGenerator struct {
    client    *cliproxy.Client
    prompts   *prompt.Store
    timeout   time.Duration
}

func (g *CLIProxyPatchGenerator) GeneratePatch(ctx context.Context, in PatchGenInput) (Patch, error) {
    systemTpl, _ := g.prompts.Static("session.memory_v2.patch.system")
    userTpl, err := g.prompts.Render("session.memory_v2.patch.user", map[string]string{
        "existing_memory_state_json": marshalState(in.ExistingState),
        "turns_to_compact_json":      marshalTurns(in.TurnsToCompact),
    })
    if err != nil {
        return Patch{}, fmt.Errorf("render patch prompt: %w", err)
    }

    req := cliproxy.CompletionRequest{
        Messages: []cliproxy.Message{
            {Role: "system", Content: systemTpl},
            {Role: "user",   Content: userTpl},
        },
    }

    cctx, cancel := context.WithTimeout(ctx, g.timeout)
    defer cancel()

    result, err := g.client.Complete(cctx, req)
    if err != nil {
        return Patch{}, fmt.Errorf("generate patch: %w", err)
    }

    var patch Patch
    if err := jsonx.Unmarshal([]byte(extractJSON(result.Text)), &patch); err != nil {
        return Patch{}, fmt.Errorf("decode patch json: %w", err)
    }
    return patch, nil
}
```

### 7.3 프롬프트 템플릿 (`configs/prompts.ko.yml`)

```yaml
session:
  memory_v2:
    patch:
      system: |
        당신은 장기 대화 메모리의 델타 압축기다.

        당신의 역할은 기존 memory_state와 새 turns_to_compact를 함께 읽고,
        미래 응답 품질에 직접 기여하는 핵심 정보만 patch 형태로 반영하는 것이다.

        작업 목표:
        - 현재도 유효한 세션 목표를 반영한다.
        - 현재도 유효한 사실, 제약, 결정, 열린 항목, 기술 식별자를 반영한다.
        - 기존 항목이 새 정보로 대체되면 status를 적절히 갱신한다.
        - 기존 항목과 연결되는 경우 target_id를 활용해 update한다.
        - 새 항목이 필요하면 upsert 배열에 추가한다.
        - 각 항목에 evidence_turn_ids를 채운다.
        - 이번 구간의 변화 요점을 segment_summary로 정리한다.

        작업 절차:
        1. existing_memory_state에서 현재 active 상태와 과거 변경 이력을 파악한다.
        2. turns_to_compact에서 새로 등장한 정보, 바뀐 정보, 해결된 정보, 기술적으로 중요한 식별자를 찾는다.
        3. 기존 state와 연결되는 항목은 target_id를 사용해 갱신한다.
        4. 새 항목은 upsert 배열에 추가한다.
        5. 최신의 명시 정보가 현재 상태를 대표하도록 status를 반영한다.
        6. 수치, 날짜, 버전, 경로, 파일명, 클래스명, 함수명, API명, 키 이름은 원문 표현을 유지한다.
        7. segment_summary는 이번 구간의 변화 중심으로 5문장 이하로 작성한다.
        8. 출력은 지정된 JSON 스키마 하나로 구성한다.

        품질 기준:
        - 근거가 충분한 내용만 반영한다.
        - 중복 항목은 하나의 항목으로 통합한다.
        - priority는 high 또는 normal로 작성한다.
        - status는 active, superseded, resolved 중 하나로 작성한다.
        - evidence_turn_ids에는 실제 입력에 포함된 turn_id만 사용한다.
        - patch는 기존 state를 안정적으로 갱신할 수 있도록 구체적으로 작성한다.

      user: |
        existing_memory_state:
        {existing_memory_state_json}

        turns_to_compact:
        {turns_to_compact_json}

        turn 형식:
        {{"turn_id": 123, "role": "user|assistant|tool", "content": "원문 텍스트"}}

        반환 JSON 스키마:
        {{
          "set_session_goal": {{"text": "string|null", "priority": "high|normal", "evidence_turn_ids": [123]}},
          "upsert_facts":       [...],
          "upsert_constraints": [...],
          "upsert_decisions":   [...],
          "upsert_open_items":  [...],
          "upsert_artifacts":   [...],
          "segment_summary": "string"
        }}

        작성 기준:
        - existing_memory_state에 이미 있는 항목은 target_id를 우선 활용한다.
        - 새 항목이 필요할 때는 target_id를 null로 두고 upsert 배열에 넣는다.
        - active는 현재 유효한 상태를 반영한다.
        - superseded는 최신 정보로 대체된 상태를 반영한다.
        - resolved는 완료된 열린 항목을 반영한다.
        - segment_summary는 이번 구간의 변화와 의미를 5문장 이하로 정리한다.
        - JSON 키 순서는 set_session_goal, upsert_facts, upsert_constraints, upsert_decisions, upsert_open_items, upsert_artifacts, segment_summary 순으로 맞춘다.
```

`prompt.Store`는 YAML 템플릿을 `{key}` 치환 방식으로 렌더링한다. 중괄호 리터럴은 `{{`, `}}`로 이스케이프한다 (기존 `bot.time_context`와 동일 패턴).

---

## 8. Deterministic merge, pruner, brief renderer

### 8.1 merge (`internal/session/memoryv2/merge.go`)

- `target_id`가 있으면 그 항목만 갱신
- 없으면 `normalizeKey(text)` 비교로 기존 active 항목과 매칭, 매칭되면 병합
- 둘 다 아니면 `{bucket}_{n+1}` 형식으로 새 id 발급 후 추가
- `evidence_turn_ids`는 union, 중복 제거, ascending sort
- `last_touched_turn_id`는 max
- Goal은 `SetSessionGoal`이 nil이 아닐 때만 덮어쓰고, `updated_turn_id`는 patch의 가장 큰 evidence turn id로 설정

### 8.2 pruner (`internal/session/memoryv2/pruner.go`)

- bucket별 active 상한 `SESSION_MEMORY_ACTIVE_CAP_PER_BUCKET=24`, inactive 상한 `SESSION_MEMORY_INACTIVE_CAP_PER_BUCKET=8`
- active 초과 시 `last_touched_turn_id` 오름차순으로 가장 오래된 것부터 `status=superseded`로 강등
- superseded/resolved 초과 시 가장 오래된 것부터 완전 제거 (segments stream에는 이미 기록돼 있으므로 원상 복구 가능)

### 8.3 brief renderer (`internal/session/memoryv2/brief_renderer.go`)

항상 같은 state에 대해 같은 문자열을 생성해야 한다 (golden test 대상).

```
[세션 목표]
- {goal.text}

[활성 제약]
- {constraint_1.text}
- {constraint_2.text}
...

[확정 결정]
- {decision.topic}: {decision.decision}
...

[열린 항목]
- ({owner}) {openItem.text}
...

[중요 기술 식별자]
- {artifact.name} ({artifact.kind}): {artifact.value}
...
```

- 항목 순서는 `priority=high` 먼저, 같은 priority 안에서는 `last_touched_turn_id` 내림차순
- `status=active`만 포함
- 각 bucket은 상한 10개까지만 노출해 프롬프트 길이 폭주 방지
- 비어있는 bucket은 섹션 자체 생략

### 8.4 validator (`internal/session/memoryv2/validator.go`)

- `schema validator`: JSON parse, enum (`status`, `priority`, `owner`, `kind`) 허용값 검사, 문자열 길이 상한, 필수 필드 존재
- `evidence validator`: `evidence_turn_ids`가 `TurnsToCompact`의 turn_id 집합에 포함되는지
- `target_id validator`: target_id가 있으면 `ExistingState`에 실제로 존재하는 id인지

세 검증을 모두 통과해야 merge 단계로 진입한다. 하나라도 실패하면 이번 compaction은 버리고 raw 그대로 남긴다.

---

## 9. Compactor 오케스트레이션

### 9.1 `internal/session/memoryv2/compactor.go`

```go
type Compactor struct {
    client    valkey.Client
    generator PatchGenerator
    cfg       Config
    logger    *slog.Logger
    renderer  *BriefRenderer
    committer *Committer
    estimator TokenEstimator // fallback only
}

type Config struct {
    SoftBudgetRatio     float64
    SafetyMargin        int
    TargetTailRatio     float64
    CompactMinTokens    int
    CompactMaxTokens    int
    LeaseMs             int
    LeaseHeartbeatMs    int
    SegmentsMaxLen      int
    ActiveCapPerBucket  int
    InactiveCapPerBucket int
    PatchLLMTimeout     time.Duration
}

// TryCompact은 현재 세션에 compaction이 필요하면 전체 파이프라인을 실행한다.
// append path 직후 background pool에서 호출된다.
func (c *Compactor) TryCompact(ctx context.Context, sid, model, workerID string) error
```

흐름:

1. `ContextWindowFor(model)`로 모델 window 계산 → `softBudget = max(1, int(float64(window)*cfg.SoftBudgetRatio) - cfg.SafetyMargin)`
2. `claim` Lua 실행
3. 결과가 `claimed`가 아니면 return nil (busy/skip)
4. 성공 시 `LRANGE recent 0 -1`로 raw turns를 한 번에 읽음 (head=최신이므로 reverse해서 oldest→newest 순서로 정규화)
5. 현재 state `GET state`
6. `ChooseBatchByTokens(turns, targetTailTokens, compactMin, compactMax)`로 batch 크기 결정
7. `PatchGenerator.GeneratePatch(ctx, ...)` 호출 (`cfg.PatchLLMTimeout` 내)
8. `validator` 3종 통과 확인
9. `Merge(existingState, patch)` → 새 state
10. `Prune(newState, caps)`
11. `renderer.Render(newState)` → brief 문자열
12. `hash = sha256(marshal(newState))`
13. `committer.Commit(ctx, CommitParams{...})` 호출
14. 성공 시 return nil. `ErrVersionMismatch` / `ErrLeaseLost` / `ErrWindowChanged`는 로깅만 하고 return nil (다음 주기 자동 재시도)

### 9.2 batch 선택 로직 (토큰 기반)

```go
func ChooseBatchByTokens(
    oldestToNewest []session.Turn,
    targetTailTokens int,
    compactMinTokens int,
    compactMaxTokens int,
) (batchCount int, batchTokens int) {
    n := len(oldestToNewest)
    if n == 0 {
        return 0, 0
    }

    tail := 0
    tailTokens := 0
    for i := n - 1; i >= 0; i-- {
        tt := turnTokens(oldestToNewest[i])
        if tailTokens+tt > targetTailTokens {
            break
        }
        tailTokens += tt
        tail++
    }

    batchCount = n - tail
    batchTokens = 0
    for i := 0; i < batchCount; i++ {
        batchTokens += turnTokens(oldestToNewest[i])
    }

    // 너무 작으면 이번 주기는 skip
    if batchTokens < compactMinTokens {
        return 0, 0
    }

    // 상한 초과 시 앞에서부터 잘라 감소
    for batchCount > 0 && batchTokens > compactMaxTokens {
        batchTokens -= turnTokens(oldestToNewest[batchCount-1])
        batchCount--
    }

    // 엣지 케이스: 단일 turn이 상한보다 크면 그 한 턴만이라도 compact
    if batchCount == 0 && n > 0 && turnTokens(oldestToNewest[0]) > compactMaxTokens {
        return 1, turnTokens(oldestToNewest[0])
    }

    return batchCount, batchTokens
}

func turnTokens(t session.Turn) int {
    if t.InputTokens > 0 {
        return t.InputTokens
    }
    if t.OutputTokens > 0 {
        return t.OutputTokens
    }
    return EstimateTokens(t.Content) // fallback
}
```

---

## 10. Bot service 통합

### 10.1 `internal/bot/service.go`

```go
type Service struct {
    // ...
    compactor        *memoryv2.Compactor    // 신규 (session.Compressor 대체)
    compactionPool   compactionTaskQueue    // 신규 (summaryPool 대체, 이름만 변경)
    // session.Compressor 필드는 제거
    // ...
}

type Options struct {
    // ...
    Compactor            *memoryv2.Compactor
    CompactionWorkers    int
    CompactionQueueSize  int
    // Compressor, SummaryWorkers, SummaryQueueSize 제거
    // ...
}
```

### 10.2 `loadPromptInputs` (기존 line 1121~)

```go
func (s *Service) loadPromptInputs(ctx context.Context, meta *messageContext, promptText string) (session.Session, MemoryContext) {
    loadCtx, cancel := s.newDependencyContext(ctx)
    defer cancel()

    var wg sync.WaitGroup
    var sessionState session.Session
    var contextBlock MemoryContext
    var loadErr, memoryErr error

    wg.Go(func() {
        sid := meta.activeSessionID
        if sid == "" {
            // 레거시 키 migration. 기존 MigrateLegacySession 재사용
            ref, err := s.catalog.MigrateLegacySession(loadCtx, meta.roomID, meta.threadID, meta.userID)
            if err != nil {
                loadErr = err
                return
            }
            meta.activeSessionID = ref.SessionID
            sid = ref.SessionID
        }

        // v2 load: state + recent list + recent-meta 원샷 조회
        sessionState, loadErr = s.compactor.Load(loadCtx, sid)
    })

    if meta.memoryEnabled {
        wg.Go(func() {
            captureThread := meta.captureThreadID()
            contextBlock, memoryErr = s.memory.LoadContext(loadCtx, meta.roomID, captureThread, meta.userID, promptText)
        })
    }

    wg.Wait()
    // ... 로깅
    return sessionState, contextBlock
}
```

`s.compactor.Load`는 `session.Session{Summary: brief, Turns: recentRaw, CanonicalState: state}`를 반환한다. 기존 `s.compressor.NeedsCompression` / `MaybeCompress` 사전알림 로직은 삭제한다 (사용자 알림 "대화 맥락을 정리하고 있습니다"는 더 이상 동기 compaction이 없어 불필요).

### 10.3 `finalizeAnswer` (기존 line 1380~)

```go
func (s *Service) finalizeAnswer(ctx context.Context, meta *messageContext, promptText, answer string, usage cliproxy.TokenUsage) {
    appendCtx, cancel := s.newSessionAppendContext(ctx)
    defer cancel()

    // turn_id 두 개를 한 번에 예약
    turnIDs, err := s.sessions.ReserveTurnIDs(appendCtx, meta.activeSessionID, 2)
    if err != nil {
        if s.logger != nil { s.logger.Warn("session_reserve_turn_ids_failed", slog.Any("error", err)) }
        return
    }

    userTurn := session.Turn{
        TurnID:      turnIDs[0],
        Role:        "user",
        Content:     promptText,
        CreatedAt:   time.Now().UTC(),
        InputTokens: estimateUserTurnContribution(usage, meta), // 아래 10.4 참고
    }
    assistantTurn := session.Turn{
        TurnID:       turnIDs[1],
        Role:         "assistant",
        Content:      answer,
        CreatedAt:    time.Now().UTC(),
        OutputTokens: usage.OutputTokens,
    }

    appendErr := s.sessions.AppendTurnPairV2(appendCtx,
        meta.activeSessionID, meta.roomID, meta.userID,
        userTurn, assistantTurn, usage)

    // ... 기존 metadata turn_count 갱신 등
    // background compaction 제출
    if appendErr == nil {
        s.submitBackgroundCompaction(meta)
    }

    if s.memoryCapture != nil && meta.memoryEnabled {
        s.memoryCapture.Enqueue(ctx, meta.roomID, meta.userID, meta.captureThreadID(), promptText, answer)
    }
}
```

### 10.4 user turn 토큰 기여분 추정

`Usage.InputTokens`는 "system + brief + recent + 현재 user turn" 전체 합이다. user turn 단독 기여분을 정확히 뽑을 수는 없지만, **직전 호출의 `last_input_tokens`와 이번 호출의 차이**로 근사할 수 있다:

```go
func estimateUserTurnContribution(usage cliproxy.TokenUsage, meta *messageContext) int {
    if meta.lastInputTokens == 0 {
        // 첫 요청: 휴리스틱 fallback
        return memoryv2.EstimateTokens(promptText)
    }
    // 현재 요청이 직전보다 얼마나 늘어났는지.
    // 직전 assistant turn도 input에 포함되므로 그만큼 빼야 함.
    delta := usage.InputTokens - meta.lastInputTokens - meta.lastOutputTokens
    if delta < 0 {
        // brief가 축소되거나 compaction이 일어난 경우. 휴리스틱 fallback.
        return memoryv2.EstimateTokens(promptText)
    }
    return delta
}
```

`meta.lastInputTokens`, `meta.lastOutputTokens`는 Load 시점에 `recent-meta`의 `last_input_tokens`, `last_output_tokens`를 읽어 채운다. 완전한 정확성은 없지만 임계치 판단용으로는 충분하다.

### 10.5 `submitBackgroundCompaction`

기존 `submitBackgroundCompression`의 본문을 `s.compactor.TryCompact(bgCtx, sid, model, workerID)` 호출 하나로 교체한다. worker pool(`compactionPool`)은 그대로 재사용한다.

### 10.6 generateFunc 시그니처

```go
type generateFunc func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error)
```

`runAnswerPipeline`·`executeGenerate`·`generateAnswer`는 `CompletionResult`를 받아 `.Text`는 iris 회신에, `.Usage`는 `finalizeAnswer`로 전달한다.

---

## 11. 설정 (env)

### 11.1 삭제

- `SESSION_COMPRESS_THRESHOLD`
- `SESSION_COMPRESS_RECENT_TURNS`
- `SESSION_COMPRESS_TIMEOUT`

`internal/config/config.go:Session` 구조체 필드, `load_sections.go`의 `envInt`/`envDuration` 호출, `validate.go`의 `SESSION_COMPRESS_*` 검사 라인, `config_test.go`의 해당 setenv와 assertion 모두 제거한다.

### 11.2 신설

```go
// internal/config/config.go 에 추가
type MemoryV2Config struct {
    SoftBudgetRatio       float64       // SESSION_MEMORY_SOFT_BUDGET_RATIO (기본 0.45)
    SafetyMargin          int           // SESSION_MEMORY_SAFETY_MARGIN (기본 8192)
    TargetTailRatio       float64       // SESSION_MEMORY_TARGET_TAIL_RATIO (기본 0.20)
    CompactMinTokens      int           // SESSION_MEMORY_COMPACT_MIN_TOKENS (기본 800)
    CompactMaxTokens      int           // SESSION_MEMORY_COMPACT_MAX_TOKENS (기본 3500)
    LeaseMS               int           // SESSION_MEMORY_LEASE_MS (기본 30000)
    LeaseHeartbeatMS      int           // SESSION_MEMORY_LEASE_HEARTBEAT_MS (기본 10000)
    SegmentsMaxLen        int           // SESSION_MEMORY_SEGMENTS_MAXLEN (기본 200)
    ActiveCapPerBucket    int           // SESSION_MEMORY_ACTIVE_CAP_PER_BUCKET (기본 24)
    InactiveCapPerBucket  int           // SESSION_MEMORY_INACTIVE_CAP_PER_BUCKET (기본 8)
    PatchLLMTimeout       time.Duration // SESSION_MEMORY_PATCH_LLM_TIMEOUT (기본 25s)
    RecentHardCap         int           // SESSION_MEMORY_RECENT_HARD_CAP (기본 200, LTRIM 방어)
    CompactionWorkers     int           // SESSION_MEMORY_COMPACTION_WORKERS (기본 2)
    CompactionQueueSize   int           // SESSION_MEMORY_COMPACTION_QUEUE_SIZE (기본 64)
}

type Config struct {
    // ...
    MemoryV2 MemoryV2Config
    CLIProxyModelContextWindows      map[string]int // CLIPROXY_MODEL_CONTEXT_WINDOWS
    CLIProxyModelContextWindowFallback int          // CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK (기본 32768)
}
```

### 11.3 validate.go 검증

- `SoftBudgetRatio` ∈ (0, 1]
- `TargetTailRatio` ∈ (0, SoftBudgetRatio) — tail이 budget보다 크면 compaction이 무의미
- `CompactMinTokens` > 0
- `CompactMaxTokens` > `CompactMinTokens`
- `LeaseHeartbeatMS` ∈ (0, LeaseMS/2] — heartbeat는 lease의 절반 이하
- `ActiveCapPerBucket` > `InactiveCapPerBucket`
- `RecentHardCap` ≥ 10

### 11.4 `.env.example` 업데이트

```env
# ---- Session memory (델타 패치 아키텍처) ----
SESSION_MEMORY_SOFT_BUDGET_RATIO=0.45
SESSION_MEMORY_SAFETY_MARGIN=8192
SESSION_MEMORY_TARGET_TAIL_RATIO=0.20
SESSION_MEMORY_COMPACT_MIN_TOKENS=800
SESSION_MEMORY_COMPACT_MAX_TOKENS=3500
SESSION_MEMORY_LEASE_MS=30000
SESSION_MEMORY_LEASE_HEARTBEAT_MS=10000
SESSION_MEMORY_SEGMENTS_MAXLEN=200
SESSION_MEMORY_ACTIVE_CAP_PER_BUCKET=24
SESSION_MEMORY_INACTIVE_CAP_PER_BUCKET=8
SESSION_MEMORY_PATCH_LLM_TIMEOUT=25s
SESSION_MEMORY_RECENT_HARD_CAP=200
SESSION_MEMORY_COMPACTION_WORKERS=2
SESSION_MEMORY_COMPACTION_QUEUE_SIZE=64

# ---- CLIProxy 모델 context window ----
CLIPROXY_MODEL_CONTEXT_WINDOWS=gpt-5.3=400000,gpt-4o=128000
CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK=32768
```

---

## 12. 기존 데이터 처리

빅뱅이지만 운영 중인 Valkey에는 기존 `chatbot:session:{sid}` List가 남아 있을 수 있다. 다음 세 경로로 안전하게 수용한다.

### 12.1 Cold load 동작

`compactor.Load(ctx, sid)` 진입 시:

1. `GET chatbot:session-state:{sid}` → nil이면 최초 로드
2. `LRANGE chatbot:session:{sid} 0 -1`로 기존 raw turns 확보
3. 각 turn에 `TurnID`가 비어 있으면 `HINCRBY recent-meta turn_seq N`으로 순번을 한꺼번에 예약해 메모리상에서만 부여 (Valkey list 내용은 재기록하지 않음 — 다음 compaction에서 자연스럽게 정리됨)
4. 초기 `CanonicalState{SchemaVersion: 1}` 생성 및 `SET chatbot:session-state:{sid}`
5. `HSET chatbot:session-state-meta:{sid} summary_version 0 segment_seq 0 schema_version 1 ...`
6. `HSET chatbot:session-recent-meta:{sid} recent_turns <실제 N> recent_tokens_actual <휴리스틱 합>`

이렇게 cold-load 한 뒤부터는 모든 후속 append가 v2 경로를 탄다. 첫 append에서 CLIProxy Usage 실측이 들어오면서 `last_input_tokens`가 덮어쓰기되어 자동으로 정확도가 올라간다.

### 12.2 삭제된 키의 잔존 처리

배포 직후 `chatbot:session-summary:*`, `chatbot:session-rev:*`, `chatbot:session-compressing:*`은 참조 코드가 사라지므로 읽히지 않는다. TTL이 세션 키와 동일하므로 24h 이내 자연 만료된다. pinned 세션의 경우에만 잔류하므로, 배포 후 운영 점검에서 `SCAN MATCH chatbot:session-summary:*`로 남은 키를 수동 DEL하면 된다 (별도 마이그레이션 스크립트 작성하지 않음).

### 12.3 세션 삭제 경로 (`catalog.DeleteSession`)

`DeleteSession`의 기존 DEL 6종을 신규 키 6종으로 교체한다:

```go
// Before
builder.Del().Key(summaryCacheKey(sessionID)).Build(),
builder.Del().Key(revisionKey(sessionID)).Build(),
builder.Del().Key(compressionLockKey(sessionID)).Build(),

// After
builder.Del().Key(memoryv2.StateKey(sessionID)).Build(),
builder.Del().Key(memoryv2.StateMetaKey(sessionID)).Build(),
builder.Del().Key(memoryv2.RecentMetaKey(sessionID)).Build(),
builder.Del().Key(memoryv2.SegmentsKey(sessionID)).Build(),
builder.Del().Key(memoryv2.PromptKey(sessionID)).Build(),
builder.Del().Key(memoryv2.InflightKey(sessionID)).Build(),
```

---

## 13. 실패 모드와 복구

| 상황 | 처리 |
|---|---|
| patch generator LLM 실패 | inflight lease 만료 대기 후 다음 append에서 자동 재시도. raw는 건드리지 않음 |
| patch schema validation 실패 | commit 안 함. `ops.audit` 로그만 기록 (신규 `session_memory_patch_invalid` 이벤트) |
| WATCH conflict (version mismatch) | 현재 patch를 버리고 종료. 다음 주기에 최신 state로 재시도 |
| lease 만료 중 worker crash | heartbeat 중단 → `SET NX PX` 만료 → 다른 worker가 claim 가능 |
| commit 중 valkey 장애 | Dedicated connection이 끊기며 `ErrClosing` 반환. 상위에서 warn 로그 후 다음 주기 재시도 |
| state JSON parse 실패 | 이전 state가 손상된 경우. `segments` stream을 replay하여 재구성 가능 (복구 명령은 후속 PR) |
| 실측 usage 없음 (첫 요청) | 휴리스틱 `EstimateTokens`로 대체. 두 번째 요청부터 자동 보정 |

---

## 14. 테스트 전략

### 14.1 단위 테스트

| 대상 | 파일 |
|---|---|
| `EstimateTokens` 경계 | `internal/session/memoryv2/token_estimator_test.go` |
| `ChooseBatchByTokens` (빈 리스트, 단일 거대 turn, tail > budget) | `internal/session/memoryv2/compactor_test.go` |
| merge: target_id 매치/신규/충돌 | `internal/session/memoryv2/merge_test.go` |
| pruner: active/inactive cap | `internal/session/memoryv2/pruner_test.go` |
| brief renderer: 같은 state → 같은 출력 (golden) | `internal/session/memoryv2/brief_renderer_golden_test.go` |
| validator: schema/evidence/target_id 3종 | `internal/session/memoryv2/validator_test.go` |
| `cliproxy.Complete` usage 추출 | `internal/cliproxy/client_test.go` (기존 수정) |
| `ContextWindowFor` env override | `internal/cliproxy/model_catalog_test.go` |

### 14.2 통합 테스트 (miniredis)

| 대상 | 파일 |
|---|---|
| append Lua: turn_id 예약, 조건부 EXPIRE, recent-meta 증가 | `internal/session/memoryv2/lua_append_test.go` |
| claim Lua: busy/skip/claimed 3분기, 경계 토큰 | `internal/session/memoryv2/lua_claim_test.go` |
| commit: 성공, version mismatch, window changed, lease lost | `internal/session/memoryv2/commit_test.go` |
| cold load: 기존 raw만 있는 세션을 v2로 승격 | `internal/session/memoryv2/load_cold_test.go` |
| append + claim + commit 엔드투엔드 | `internal/session/memoryv2/compactor_e2e_test.go` |

### 14.3 bot service 통합

| 대상 | 파일 |
|---|---|
| `loadPromptInputs`가 v2 state를 Session.Summary로 주입 | `internal/bot/service_test.go` |
| `finalizeAnswer`가 Usage를 recent-meta에 반영 | `internal/bot/service_test.go` |
| `submitBackgroundCompaction` 경로 | `internal/bot/service_test.go` |
| promptComposer가 `[세션 기억]` prepend로 렌더 | `internal/bot/prompt_composer_test.go` |

### 14.4 삭제 예정 테스트

- `internal/session/compress_test.go` 전체
- `service_test.go`·`session_phase3_test.go`에서 `Compressor`를 직접 mock하는 테스트 케이스 (stub은 `Compactor` interface로 이전)

### 14.5 E2E / smoke

- `internal/app/live_integration_test.go`는 opt-in이므로 최소한의 수정만: `sessionStore`, `Complete` 반환 타입에 맞춘 타입 정정

---

## 15. 작업 순서 (구현 단계)

### Phase A: CLIProxy usage 시그니처 변경

1. `cliproxy.CompletionResult`, `cliproxy.TokenUsage` 타입 추가
2. `cliproxy.Client.Complete`, `CompleteStream` 반환 타입 변경, 내부에서 `response.Usage` 추출
3. `cliproxy/client_test.go` 수정
4. `internal/cliproxy/model_catalog.go` 신설, env 로더 포함
5. `bot.service.go`의 `generator`·`streamGen` 인터페이스 수정
6. `bot.service.go` `handleAsk` 람다 `Complete` 반환값 처리
7. `bot.law_handler.go`, `bot.sim_handler.go`의 `Complete` 호출 6곳 수정
8. `bot/service_test.go`·`sim_service_test.go`·`stream_notify_test.go`·`session_phase3_test.go`의 stub generator 수정
9. `go vet ./...` + `go test ./internal/cliproxy/... ./internal/bot/...` 통과

### Phase B: memoryv2 패키지 신설

10. `internal/session/memoryv2/types.go`
11. `internal/session/memoryv2/patch.go`
12. `internal/session/memoryv2/keys.go`
13. `internal/session/memoryv2/token_estimator.go`
14. `internal/session/memoryv2/merge.go`
15. `internal/session/memoryv2/pruner.go`
16. `internal/session/memoryv2/brief_renderer.go` + golden test
17. `internal/session/memoryv2/validator.go` + 단위 테스트
18. `internal/session/memoryv2/lua_append.go` + 단위 테스트 (miniredis)
19. `internal/session/memoryv2/lua_claim.go` + 단위 테스트 (miniredis)
20. `internal/session/memoryv2/lua_heartbeat.go` (compare-and-extend)
21. `internal/session/memoryv2/commit.go` (`Dedicated` + WATCH/MULTI/EXEC) + 단위 테스트
22. `internal/session/memoryv2/patch_generator.go` 인터페이스
23. `internal/session/memoryv2/patch_generator_cliproxy.go` 구현
24. `internal/session/memoryv2/compactor.go` (Load + TryCompact + ChooseBatchByTokens)
25. `internal/session/memoryv2/compactor_e2e_test.go`

### Phase C: session 패키지 수정

26. `internal/session/store.go`의 `Turn`, `Session` 필드 확장
27. `internal/session/store.go`의 `AppendTurnPair`/`AppendTurnPairManaged` 재작성 (신규 Lua 사용)
28. `internal/session/store.go`의 `Load` — recent list만 로드, state는 compactor가 담당
29. `internal/session/store.go`의 `ReserveTurnIDs` 신설 (`HINCRBY recent-meta turn_seq N`)
30. `internal/session/lua_scripts.go`의 `luaAppendTurnPair` 교체
31. `internal/session/catalog.go`의 `DeleteSession` 키 DEL 목록 교체
32. `internal/session/compress.go` **삭제**
33. `internal/session/compress_test.go` **삭제**

### Phase D: config 정리

34. `internal/config/config.go` Session.Compress* 필드 제거, MemoryV2 필드 추가
35. `internal/config/load_sections.go` env 로더 교체
36. `internal/config/validate.go` 검증 규칙 교체
37. `internal/config/config_test.go` 수정
38. `configs/prompts.ko.yml`에 `session.memory_v2.patch.system` / `.user` 추가
39. `.env.example`, `.env.chatbotgo`, `.env.chatbotgo.memory` 업데이트

### Phase E: bot 통합

40. `internal/bot/summary_queue.go` → 이름 리팩터링 (타입명/함수명만)
41. `internal/bot/service.go` `compressor`/`summaryPool` → `compactor`/`compactionPool`
42. `internal/bot/service.go` `loadPromptInputs` v2 경로 이식
43. `internal/bot/service.go` `finalizeAnswer`에 `usage` 인자 전달 및 `AppendTurnPairV2` 호출
44. `internal/bot/service.go` `submitBackgroundCompaction` 단순화
45. `internal/bot/prompt_composer.go` prepend 텍스트 `[세션 기억]`로 변경
46. `internal/app/bot_builder.go` `buildCompressor` → `buildCompactor`
47. `internal/app/bot_builder.go` `Compactor`, `CompactionWorkers`, `CompactionQueueSize` 전달
48. `internal/app/app.go` wiring 점검

### Phase F: 검증

49. `./scripts/build-go-binaries.sh`
50. `./scripts/pre-commit-go-checks.sh`
51. `go test ./...`
52. `golangci-lint run`
53. 수동 smoke: `go run ./cmd/bot`, `go run ./cmd/memory-service`, Valkey/PostgreSQL 기동, 실제 질문 1건 흘려 state/recent-meta/segments 생성 여부 점검

---

## 16. 관측 지표 (후속 확장 여지)

이 PR 범위에는 포함하지 않지만 다음 메트릭을 메트릭 레지스트리에 추가할 자리를 만들어 둔다 (`internal/observability`):

- `session_memory_compaction_trigger_total{reason="token_budget"}`
- `session_memory_compaction_success_total`
- `session_memory_compaction_failure_total{stage="claim|patch|validate|merge|commit"}`
- `session_memory_patch_llm_duration_seconds`
- `session_memory_state_size_bytes`
- `session_memory_last_input_tokens`
- `session_memory_cached_input_ratio`

모든 지표는 라벨에 sid를 넣지 않고 aggregate만 노출한다 (cardinality 보호).

---

## 17. 위험과 완화

| 위험 | 영향 | 완화 |
|---|---|---|
| `CompletionResult` 전환 중 컴파일 실패 범위가 큼 | 부분 머지 시 bot이 기동 못함 | Phase A를 하나의 커밋으로 묶어 원자적 적용. 커밋 내에 모든 호출자 수정 포함 |
| `InputTokens` 근사 오차 | 트리거가 너무 일찍/늦게 발동 | `last_input_tokens`가 ground truth이므로 두 번째 요청부터 자동 교정. 첫 요청은 휴리스틱 | 
| LPUSH 방향 혼동으로 commit이 잘못된 turns를 삭제 | 데이터 유실 | "head=최신" 규칙을 테스트로 고정. `oldest_turn_id` 방어 검증을 commit path에서 강제 |
| LLM patch JSON 비정상 출력 | compaction 실패 무한 루프 | schema validator에서 reject 후 raw 유지. 같은 prefix로는 재시도하지 않고, 다음 append에서 새 prefix로 재시도 |
| miniredis가 일부 Lua/Stream 동작을 실제 Valkey와 다르게 구현 | 단위 테스트 통과 후 운영에서 버그 | Phase F 수동 smoke에서 실제 Valkey 컨테이너로 한 번 돌림 |
| 패치 프롬프트가 YAML 템플릿 문법과 충돌 (중괄호) | prompt.Render 오류 | `{{`, `}}` 이스케이프 규약 준수. YAML 등록 후 단위 테스트로 렌더 확인 |
| 모델 교체 시 context window가 예상보다 작음 | soft_budget이 과다 설정되어 API 413 가능 | `ContextWindowFor` fallback 32K + `SafetyMargin` 8K로 방어. 알려진 모델은 정적 맵 유지 |

---

## 18. 참고 (사전 확인한 근거)

- `internal/session/compress.go:37-134` — 기존 Compressor 전체 흐름
- `internal/session/lua_scripts.go:22-51` — 기존 `luaAppendTurnPair`
- `internal/session/store.go:79-180` — 기존 AppendTurnPair / Managed
- `internal/bot/service.go:1120-1460` — `loadPromptInputs`, `finalizeAnswer`, `submitBackgroundCompression`
- `internal/bot/prompt_composer.go:155-169` — `sessionTurnMessages` / Summary prepend
- `internal/cliproxy/client.go:192-316` — `Complete`, `CompleteStream` 내부 구조
- `openai-go/v3@v3.28.0/responses/response.go:17940-18004` — `ResponseUsage` 필드 (`InputTokens`, `OutputTokens`, `TotalTokens`, `InputTokensDetails.CachedTokens`, `OutputTokensDetails.ReasoningTokens`)
- `openai-go/v3@v3.28.0/responses/response.go:4475-4496` — `ResponseCompletedEvent.Response` (streaming에서 최종 usage 획득 경로)
- `valkey-go v1.0.73` — `Client.Dedicated(fn)` / `Client.Dedicate()` API (`valkey.go:384-388`)
- `miniredis v2.37.0` — WATCH/MULTI/EXEC, XADD, EVAL/EVALSHA 지원 확인. FCALL, SET IFEQ, DELIFEQ **미지원** → 본 계획은 해당 명령을 사용하지 않음
- `internal/memoryqueue/stream.go` — 기존 XADD/XREADGROUP 사용 패턴 (segments stream 구현 시 동일 방식 재사용)
