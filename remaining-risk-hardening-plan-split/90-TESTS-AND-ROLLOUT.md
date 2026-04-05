# 권장 테스트와 적용 순서

목적: 추가 테스트 목록과 안전한 적용 순서를 정리한다.

선행 문서: `10-SESSION-BOUNDARY.md`, `20-CLIPROXY-AND-PATCH-ADAPTER.md`, `30-ANSWER-PIPELINE.md`, `40-LAW-PATH.md`, `50-MEMORYV2-STORE-TRIGGER-CONTEXT.md`, `60-MEMORYV2-VALIDATION-MERGE-BRIEF.md`, `70-MEMORYV2-STORAGE-SCRIPTS.md`, `80-SESSION-MODEL-ALIAS.md`
## 20) 권장 테스트 추가

실제 머지 전에는 아래 테스트를 반드시 같이 넣는 것이 맞다.

### `internal/session/memoryv2/cliproxy_adapter_test.go`

```go
func TestCliproxyCompletionClientComplete_PassesStructuredOutput(t *testing.T) {
    // fake cliproxy client로 ResponseFormat.Name / Strict / Schema 전달 여부 검증
}
```

### `internal/bot/service_test.go`

```go
func TestRunAnswerPipeline_AppendsStorageTextNotRenderedReply(t *testing.T) {
    // structured output raw JSON -> renderer decorated markdown
    // session append에는 parsed.AnswerBody만 들어가는지 검증
}

func TestRunAnswerPipeline_AppendsActualModelFromCompletionResult(t *testing.T) {
    // meta.sessionModel과 answerResult.Model이 다를 때 actual model이 저장되는지 검증
}
```

### `internal/bot/law_handler_test.go`

```go
func TestHandleLaw_UsesManagedSessionKeysWhenActiveSessionExists(t *testing.T) {
    // activeSessionID 존재 시 Load/Append가 같은 managed lane으로 가는지 검증
}
```

### `internal/session/memoryv2/validate_test.go`

```go
func TestValidatePatch_RejectsCrossSectionTargetID(t *testing.T) {
    // fact upsert가 decision target_id를 참조하면 실패해야 함
}

func TestValidatePatch_RejectsInvalidOwner(t *testing.T) {
    // open_item owner enum 검증
}
```

### `internal/session/memoryv2/merge_test.go`

```go
func TestMergePatch_AssignsNextIDAfterMaxExistingSequence(t *testing.T) {
    // fact_001, fact_003만 남아 있을 때 새 item은 fact_004가 되어야 함
}
```

### `internal/session/memoryv2/scripts_test.go`

```go
func TestLuaAppendMatchesRuntimeContract(t *testing.T) {
    // updated_at_ms / active_session / session_index 사용 여부 검증
}
```

### `internal/session/memoryv2/trigger_test.go`

```go
func TestShouldCompact_UsesProjectedNextInput(t *testing.T) {
    // last_input은 soft 미만이어도 projected_next_input이 soft 초과면 compact=true
}

func TestShouldCompact_UsesFallbackWindowForUnknownModel(t *testing.T) {
    // unknown model에서 fallback source가 잡히는지 검증
}
```

---

---

## 적용 순서

실무적으로는 다음 순서가 가장 안전하다.

1. `session.Usage` 도입 + `cliproxy.CompletionResult.Model` 추가
2. ask/law 파이프라인의 `StorageText` 분리
3. memory patch adapter의 structured output 전달
4. memoryv2 trigger / async compaction / actual model 저장
5. validator / merge ID / Lua single-source 정리
6. session model alias collision validation 추가

이 순서로 가면 타입 계약, 저장 의미, compaction 정책, 데이터 무결성 순으로 위험을 낮출 수 있다.
