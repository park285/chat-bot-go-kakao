# memoryv2 저장 스크립트와 append 경로

목적: append Lua를 single source로 맞추고, repo append contract와 메타 정합성을 강화한다.

선행 문서: `50-MEMORYV2-STORE-TRIGGER-CONTEXT.md`, `60-MEMORYV2-VALIDATION-MERGE-BRIEF.md`
## 16) `internal/session/memoryv2/scripts.go`

### 변경 목적
- append Lua가 embedded script와 runtime script로 갈라져 있는 문제를 없앤다.

### 유지

```go
package memoryv2

import _ "embed"

//go:embed valkey/append.lua
var LuaAppend string

//go:embed valkey/commit.lua
var LuaCommit string
```

> 이 파일 자체는 이미 맞다. 핵심은 아래 `repo_append.go`에서 이제 이 값을 실제로 사용하게 만드는 것이다.

---

---

## 17) `internal/session/memoryv2/repo_append.go`

### 변경 목적
- append 스크립트의 단일 소스 오브 트루스를 embedded Lua로 통일한다.

### 상단 교체

```go
var repoLuaAppendExec = valkey.NewLuaScript(LuaAppend)
```

### 기존 `const repoLuaAppend = ...` 전체 삭제

삭제한다. 이제 런타임은 embedded `valkey/append.lua`만 사용한다.

### `AppendExchange`에서 KEYS / ARGV 정렬 교체

```go
resp := repoLuaAppendExec.Exec(ctx, client,
    []string{
        RecentKey(params.SID),
        RecentMetaKey(params.SID),
        PinnedKey(params.SID),
        ActiveSessionKey(params.RoomID, params.UserID),
        SessionIndexKey(params.RoomID, params.UserID),
    },
    []string{
        string(userJSON),
        string(assistJSON),
        params.SID,
        strconv.FormatInt(now.Unix(), 10),
        strconv.Itoa(params.TTLSeconds),
        strconv.FormatInt(assistTurn.TurnID, 10),
        strconv.FormatInt(assistTurn.ExchangeID, 10),
        strconv.Itoa(userTurn.ReplayTokensEst),
        strconv.Itoa(assistTurn.ReplayTokensEst),
        strconv.Itoa(params.Usage.InputTokens),
        strconv.Itoa(params.Usage.OutputTokens),
        strconv.Itoa(params.Usage.CachedInput),
        params.Model,
        strconv.Itoa(r.recentEmergencyCeiling),
        strconv.FormatInt(now.UnixMilli(), 10),
    },
)
```

---

---

## 18) `internal/session/memoryv2/valkey/append.lua`

### 변경 목적
- runtime append semantics와 embedded append.lua를 완전히 일치시킨다.

### 전체 치환

```lua
-- KEYS:
-- [1] recent
-- [2] recent_meta
-- [3] pinned
-- [4] active_session
-- [5] session_index
--
-- ARGV:
-- [1] user_json
-- [2] assistant_json
-- [3] sid
-- [4] now_sec
-- [5] ttl_sec
-- [6] next_turn_seq
-- [7] next_exchange_seq
-- [8] user_replay_tokens_est
-- [9] assistant_replay_tokens_est
-- [10] input_tokens_actual
-- [11] output_tokens_actual
-- [12] cached_input_tokens
-- [13] model
-- [14] emergency_ceiling_turns
-- [15] updated_at_ms

redis.call('RPUSH', KEYS[1], ARGV[1], ARGV[2])

local replay_delta = tonumber(ARGV[8]) + tonumber(ARGV[9])
redis.call('HSET', KEYS[2],
  'turn_seq', ARGV[6],
  'exchange_seq', ARGV[7],
  'last_request_input_tokens_actual', ARGV[10],
  'last_request_output_tokens_actual', ARGV[11],
  'last_request_cached_input_tokens', ARGV[12],
  'last_model', ARGV[13],
  'updated_at_ms', ARGV[15]
)
redis.call('HINCRBY', KEYS[2], 'recent_turns_exact', 2)
redis.call('HINCRBY', KEYS[2], 'recent_exchanges_exact', 1)
redis.call('HINCRBY', KEYS[2], 'recent_replay_tokens_est', replay_delta)

local len = redis.call('LLEN', KEYS[1])
if len > tonumber(ARGV[14]) then
  redis.call('HSET', KEYS[2], 'overflow_flag', '1')
end

redis.call('ZADD', KEYS[5], ARGV[4], ARGV[3])
if redis.call('GET', KEYS[4]) == ARGV[3] then
  redis.call('EXPIRE', KEYS[4], tonumber(ARGV[5]))
end

if redis.call('EXISTS', KEYS[3]) == 0 then
  redis.call('EXPIRE', KEYS[1], tonumber(ARGV[5]))
  redis.call('EXPIRE', KEYS[2], tonumber(ARGV[5]))
end

return len
```

---
