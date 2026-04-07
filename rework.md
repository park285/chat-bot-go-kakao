 남은 작업 정리 — sim_handler.go 및 나머지 nolint 제거

  현재 상태

  완료된 부분

  - golangci-lint run ./... — 0 issues
  - go build ./... — 통과
  - go test ./... — 통과 (마지막으로 돌린 시점에)
  - internal/bot/sim_handler.go 의 nolint: 24개 → 0개 직전 (마지막 Edit 후 확인 필요)

  진행 중이었던 마지막 상태

  - handleSimResumeCommand를 3개 helper로 분리 완료 (loadSimResumeCheckpoint, applySimResumeCheckpoint)
  - 빌드/린트/테스트 검증이 아직 안 된 상태 — 먼저 검증 필요

  ---
  즉시 해야 할 일 (우선순위 순)

  1. sim_handler.go 최종 검증

  grep -c "//nolint" internal/bot/sim_handler.go   # 0이어야 함
  go build ./...
  golangci-lint run ./internal/bot/... 2>&1 | tail -30
  go test ./internal/bot/... 2>&1 | tail -20

  2. 전체 검증

  golangci-lint run ./... 2>&1 | tail -20
  go test ./... 2>&1 | tail -30
  ./scripts/build-go-binaries.sh
  ./scripts/pre-commit-go-checks.sh

  ---
  남은 nolint 목록 (sim_handler.go 외)

  grep -l "//nolint.*wsl_v5" --include="*.go" -r . 기준:

  A. 테스트 파일 (우선순위 낮음 — file-level nolint 많음)

  - internal/bot/service_test.go:1 — //nolint:gocritic,wsl_v5
  - internal/bot/sim_service_test.go:1,131 — stub 패턴
  - internal/bot/prompt_composer_test.go:1
  - internal/bot/image_handler_test.go:1
  - internal/bot/pending_image_key_test.go:1
  - internal/bot/quota_repo_postgres_test.go:1
  - internal/bot/user_lock_valkey_test.go:1

  B. plaintext 패키지 — 건드리지 말 것

  - internal/plaintext/latex.go:1
  - internal/plaintext/markdown.go:1
  - internal/plaintext/loose_latex.go:1
  - 이유: upstream helper parity 유지용. 사용자에게 "이 파일들은 제거 불가, 유지 필요" 라고 보고할 것.

  C. lawbot 패키지

  - internal/lawbot/bot.go:182, 277 — gocognit,gocyclo,funlen,maintidx,nestif,wsl_v5 (복잡한 retrieval plan 정규화)

  D. 기타 파일 (210개 nolint 분산, 84개 파일)

  - 대부분이 작은 gocritic/wrapcheck/errcheck 로컬 nolint
  - grep -n "//nolint" <file> 로 개별 확인 필요

  ---
  핵심 규칙 (절대 준수)

  절대 금지

  1. 주석 금지 — `//
  ⎿  Interrupted · What should Claude do instead?

❯ 어디서 시작했고 어디어디끝냈는지 자세히

● 이번 세션 진행 이력 상세 정리

  시작 시점 (컨텍스트 압축 직후)

  시작 지점

  컨텍스트 압축 후 재개. /backend-guide 스킬로 "주석 금지" 규칙 엄격 준수하며 nolint 제거 작업 재개.

  시작 시 남아있던 lint 위반 (28개)

  gocritic: 12  (hugeParam, rangeValCopy)
  nolintlint: 1
  nonamedreturns: 1
  revive: 1
  wrapcheck: 2
  wsl_v5: 11

  파일별:
  - internal/session/memoryv2/merge.go — 3 wsl_v5 + 1 rangeValCopy
  - internal/session/memoryv2/validate.go — 1 wsl_v5 + 2 hugeParam
  - internal/session/memoryv2/prune.go — 1 wsl_v5 + 1 nonamedreturns
  - internal/session/metadata_repo.go — 1 wsl_v5 + 2 wrapcheck
  - internal/session/store_memoryv2.go — 2 wsl_v5 + 5 hugeParam
  - internal/session/catalog_test.go — 1 revive + 1 wsl_v5
  - internal/cliproxy/client.go — 3 hugeParam + 2 wsl_v5
  - internal/bot/sim_prompt_composer.go — 1 nolintlint + 1 hugeParam

  ---
  완료한 작업 (순서대로)

  1단계: internal/session/memoryv2/merge.go ✅

  - unionInt64, uniqueSortedInt64, maxEvidence에 wsl_v5 blank line 추가
  - upsertArtifacts rangeValCopy → index-based for i := range patches

  2단계: internal/session/memoryv2/validate.go ✅

  - ValidatePatch(patch Patch, state CanonicalState, ...) → (patch *Patch, state *CanonicalState, ...)
  - validateSchema(patch Patch) → *Patch
  - validateTargets wsl_v5 blank line
  - validate_test.go caller 3곳 수정 (&Patch{}, &CanonicalState{})
  - store_memoryv2.go:153 caller 수정

  3단계: internal/session/memoryv2/prune.go ✅

  - splitByStatus named return (active, inactive) → statusSplit[T] struct 반환
  - pruneByStatus wsl_v5 blank line 추가

  4단계: internal/session/metadata_repo.go ✅

  - collectMetadataRows wrapcheck → fmt.Errorf("collect session metadata rows: %w", ...)
  - scanSingleMetadata wrapcheck → fmt.Errorf("scan session metadata: %w", ...)
  - truncatePreview wsl_v5 blank line
  - 이후 dupl 위반 발생 → metadataScanner interface + scanMetadataInto helper 도입
  - scanMetadataInto wrapcheck 추가 처리

  5단계: internal/session/store_memoryv2.go ✅

  - countExchangeGroups wsl_v5 blank lines
  - buildMemoryV2CommitParams(snapshot, patch, nextState) → 모두 pointer 파라미터
  - marshalMemoryTurn(turn) → *Turn
  - marshalMemoryPatch(patch) → *Patch
  - caller 업데이트 (&snapshot, &patch, &nextState, &prefix[0])

  6단계: internal/session/catalog_test.go ✅

  - newTestCatalog wsl_v5 blank line
  - seedSessionIndex(t, ctx, ...) → (ctx, t, ...) revive context-as-argument
  - 전체 caller 5곳 수정

  7단계: internal/cliproxy/client.go — 대규모 signature 변경 ✅

  - Complete(ctx, req CompletionRequest) → *CompletionRequest
  - CompleteStream(ctx, req CompletionRequest, ...) → *CompletionRequest
  - buildResponseParams(req CompletionRequest) → *CompletionRequest + wsl_v5 blank line
  - 영향받은 파일 연쇄 수정:
    - internal/bot/service.go — generator/streamGenerator interface 변경
    - internal/bot/law_handler.go — 3곳 caller
    - internal/bot/sim_handler.go — 3곳 caller
    - internal/session/memoryv2/cliproxy_adapter.go — 1곳 caller
    - internal/cliproxy/client_test.go — 8곳 caller
    - internal/bot/service_test.go — stubGenerator.Complete, ctxAwareGenerator.Complete, blockingGenerator.Complete stub
    - internal/bot/sim_service_test.go — delayedGenerator.Complete
    - internal/bot/stream_notify_test.go — stubStreamGenerator.Complete, CompleteStream

  8단계: internal/bot/sim_prompt_composer.go ✅

  - Compose(state simstate.SimState, ...) → *SimState + nolint 제거
  - renderStateBlock(state) → *SimState
  - sim_handler.go caller composer.Compose(turnState.state, ...) → &turnState.state
  - sim_prompt_composer_test.go 수정

  9단계: internal/session/metadata_repo.go dupl 위반 후처리 ✅

  - 2개 Scan 블록을 scanMetadataInto helper로 통합
  - metadataScanner interface 도입

  10단계: internal/bot/stream_notify_test.go ✅

  - File-level nolint 제거
  - wsl_v5 blank lines 4곳 추가 (svc.streamNotifyFirstDelay = ... 위)

  11단계: internal/bot/sim_prompt_composer_test.go ✅

  - funlen 61→60 위반 해결: 6줄 배열을 한 줄로 축소

  ✅ 이 시점에 golangci-lint run ./... 0 issues, go test ./... 전체 통과, ./scripts/build-go-binaries.sh 성공

  ---
  12단계: internal/bot/service.go file-level nolint 제거 ✅

  - File-level //nolint:wsl_v5 제거
  - 노출된 wsl_v5 위반 fix (13개):
    - var sg streamGenerator + blank line
    - opts.CaptureRateBurst = ... + blank line
    - defer release() 재배치
    - releaseSession() blank line
    - doneCh := make(chan struct{}) blank line
    - close(doneCh) blank line
    - remaining := ... blank line
    - logNotifyEvent blank line
    - wg.Go() 내부 blank line (2곳)
    - var appendErr error blank line
    - sendMarkdownReply 재구조화
    - s.metrics.ObserveBotAskAccepted() 재구조화

  13단계: internal/bot/prompt_composer.go file-level nolint 제거 ✅

  - File-level //nolint:wsl_v5 제거
  - currentTimeInKSTNow → defer mu.RUnlock() + return currentTimeInKST()로 리팩터

  14단계: internal/bot/law_handler.go — parseLawRoute 리팩터 ✅

  - parseLawRoute 의 //nolint:gocognit,gocyclo,wsl_v5 제거
  - 내부 switch를 applyLawPlanLine(plan, legacySearches, trimmed) 함수로 추출
  - 내부 SEARCH 처리를 appendLawSearchTerm(plan, legacySearches, value) 함수로 추출
  - handleLawSearchWithFallback hugeParam → plan *lawbot.RetrievalPlan
  - buildLawContext hugeParam → plan *lawbot.RetrievalPlan
  - caller 업데이트:
    - law_handler.go:99 &route.plan
    - law_handler_test.go:633, 644 수정

  ✅ 이 시점에 golangci-lint run ./... 0 issues

  ---
  15단계: internal/bot/sim_handler.go — 대규모 nolint 제거 작업 🔄 진행 중

  15a. 첫 번째 agent 호출 → 실패

  implementation-worker agent에게 sim_handler.go 전체 cleanup 위임.
  - 초기 24개 nolint
  - agent가 git checkout으로 파일을 revert함 (중요한 실수!)
  - 내가 이전에 해둔 sim_handler.go 수정분이 모두 날아감
  - 컴파일 에러 발생 (composer.Compose, s.generator.Complete 인터페이스는 pointer인데 sim_handler.go는 value로 호출)

  15b. 복구 작업 ✅

  - sim_handler.go:453 composer.Compose(turnState.state, ...) → &turnState.state
  - sim_handler.go:462, 513, 828 cliproxy.CompletionRequest{...} → &cliproxy.CompletionRequest{...}
  - sim_handler.go:749 composer.renderStateBlock(state) → &state
  - 빌드 통과 확인

  15c. summarizeSimState 변환 ✅

  - summarizeSimState(state simstate.SimState) → *simstate.SimState + nolint 제거
  - caller 178 &checkpoint.State

  15d. compactSimulation 대규모 변환 ✅

  - compactSimulation(..., state SimState, reason) (SimState, Checkpoint, error) → (..., state *SimState, ...) (*Checkpoint, error) (반환값 단순화)
  - caller 235: compacted, checkpoint, err → checkpoint, err, *checkpoint 사용
  - caller 683 (maybeAutoCheckpointBeforeTurn 내부)
  - renderSimCompactionPrompt(state SimState) → *SimState + wsl_v5 blank line
  - parseCompactedSimulationState(output, previous SimState) (SimState, error) → (output, previous *SimState) (*SimState, error)

  15e. hydrateCheckpointState ✅

  - hydrateCheckpointState(prev, next SimState) → (prev, next *SimState) + internal hydrated := *next 복사 패턴
  - caller 585, 599에서 &next, &imported 사용

  15f. 두 번째 agent 호출 → 부분 성공 + 미완성

  implementation-worker가 merge 함수들(mergeProtagonistState, mergeWorldState, mergeNarrativeState)을 pointer 파라미터로 바꾸다가 caller 업데이트 하기 전에 중단됨.

  15g. merge 함수 caller 수정 ✅ (내가 수동 완료)

  - hydrateSimulationState:1090 → &prev.Protagonist, &next.Protagonist 등 3줄
  - hydrateCheckpointState:1155 → &prev.Protagonist, &hydrated.Protagonist 등 3줄

  15h. hydrateSimulationState 변환 ✅

  - hydrateSimulationState(prev, next SimState) → (prev, next *SimState) + hydrated := *next 복사
  - caller 853 &next 사용

  15i. generateSimulationStateUpdate 리팩터 ✅

  - prev SimState → *SimState
  - gocognit 해결: buildSimStateUpdatePrompt 함수로 추출
  - caller 483 &turnState.state

  15j. 작은 predicate helpers ✅

  - rollbackLoadedSimState(previousState SimState) → *SimState
  - shouldRecommendSimSave(state) → *SimState
  - shouldAutoCheckpointBeforeNextTurn(state) → *SimState
  - callers 330, 400, 629, 674 모두 수정

  15k. guardSimState / validateSimState ✅

  - 두 함수 모두 state SimState → *SimState
  - callers 149, 359 수정 (&checkpoint.State, &state)
  - persistSimulationState 내부 호출 s.validateSimState(state) (이미 포인터)

  15l. applyCheckpointState / appendSimulationHistory ✅

  - applyCheckpointState(previousState SimState, ..., checkpoint Checkpoint, ...) → (*SimState, ..., *Checkpoint, ...)
  - appendSimulationHistory(record TurnRecord) → *TurnRecord
  - caller 163 &previousState, ..., &checkpoint
  - caller 245 &state, ..., checkpoint (이미 포인터)
  - caller 422 record := &simstate.TurnRecord{...}
  - caller 694 &state, ..., checkpoint

  15m. maybeAutoCheckpointBeforeTurn ✅

  - unnamedResult 해결: 반환값을 autoCheckpointResult 구조체로 변경
  - state SimState → *SimState
  - caller 368: compactedState, compacted, err → autoResult, err + autoResult.state, autoResult.compacted

  15n. Tuple return helpers (unnamedResult) ✅

  - normalizeSimulationStateUpdateJSON(output) ([]byte, bool, error) → (simStateUpdateNormalization, error) 구조체
  - caller 874: normalized, changed, normalizeErr → normalization, normalizeErr + .changed, .data
  - parseNarrativeFlagEntry(raw) (string, string, bool) → narrativeFlagEntry 구조체
  - splitNarrativeFlagString(raw) (string, string, bool) → narrativeFlagEntry 구조체
  - caller 949: entry := parseNarrativeFlagEntry(item) + entry.ok, entry.key, entry.value

  15o. wsl_v5 잔여 fix ✅

  - maybeAutoCheckpointBeforeTurn 내부: defer cancel() 재배치

  15p. handleSimSaveCommand nlreturn/wsl_v5 ✅ (line 199 nolint 제거)

  - 모든 return 앞에 blank line 추가 (nlreturn)

  15q. runSimulationPipeline funlen/nlreturn/wsl_v5 ✅ (line 428 nolint 제거)

  - 함수를 4개 helper로 분리:
    - loadSimulationSessionForPipeline
    - generateSimulationNarrative
    - updateSimulationStateForTurn
    - (원본 runSimulationPipeline은 orchestrator로 축소)
  - updateSimulationStateForTurn 내부 wsl_v5 후처리: defer stateCancel() 재배치

  15r. handleSimResumeCommand funlen/gocognit/gocyclo/nlreturn/wsl_v5 ✅ (line 116 nolint 제거) — 마지막으로 완료한 작업

  - 2개 helper로 분리:
    - loadSimResumeCheckpoint(ctx, meta) (*simstate.Checkpoint, bool)
    - applySimResumeCheckpoint(ctx, meta, checkpoint) bool
  - 원본 함수는 3단계 호출 + 메시지 전송으로 축소

  ---
  ⚠️  중단 시점의 미확인 사항

  마지막 Edit 직후 빌드/린트/테스트 검증을 아직 하지 않음. 다음으로 실행해야 할 것:

  grep -c "//nolint" internal/bot/sim_handler.go   # 0이어야 함 (기대값)
  go build ./...
  golangci-lint run ./... 2>&1 | tail -20         # 0 issues 여야 함
  go test ./... 2>&1 | tail -20                    # 전체 통과해야 함

  ⚠️  Linter 다이어그노스틱 주의사항

  진행 중 다음 경고가 반복적으로 떴지만 무시해도 됨 (★ = 정보성, lint run은 0 issues):
  - errors.As can be simplified using AsType[...] at lines 709, 787 → errorsastype linter는 .golangci.yml 기본 활성화되지 않음

  ---
  이후 남은 작업 (우선순위)

  P1: 검증

  - sim_handler.go 검증 3종 (위 명령)

  P2: 사용자 보고

  - 현재까지 removed nolint 개수
  - plaintext는 upstream parity로 유지
  - lawbot/bot.go 복잡 함수는 큰 리팩터가 필요해 미완료

  P3: 선택적 추가 작업

  - internal/bot/*_test.go file-level nolint 7개 (낮음)
  - internal/lawbot/bot.go 2개 복잡 nolint (큼)
  - 기타 84파일 210개 분산 nolint (개별 판단 필요)

  ---
  핵심 규칙 리마인더 (다음 세션에서 필수 준수)

  1. 주석 절대 금지 — // funcName does X 같은 설명 주석 금지. 이미 있는 틀린 주석은 삭제 가능.
  2. destructive git 금지 — git checkout, git reset --hard, git stash 등 금지. 이전 agent가 이 규칙을 어겨 작업이 revert됨.
  3. struct return 패턴 — gocritic unnamedResult + nonamedreturns 충돌 시 구조체 반환. 레퍼런스: CompactPrefix in compactor.go.
  4. pointer param 패턴 — hugeParam은 포인터로 변경 + 모든 caller 업데이트.
  5. wsl_v5 — 서로 다른 종류의 statement 사이에 blank line.
  6. nlreturn — return 앞에 blank line.
  7. funlen/gocognit/gocyclo — 작은 helper로 분리. 레퍼런스: law_handler.go 의 parseLawRoute → applyLawPlanLine → appendLawSearchTerm.

✻ Brewed for 1m 42s

  12 tasks (7 done, 2 in progress, 3 open)
  ◼ Clean nolint in internal/bot production files
  ◼ Clean nolint in internal/session and memoryv2
  ◻ Clean nolint in internal/bot test files
  ◻ Clean nolint in plaintext and misc
  ◻ Final verification: lint + tests + build
  ✔ Fix gci import ordering in app.go
  ✔ Refactor pruneGhostEntries to fix wsl_v5/maintidx/gocyclo
  ✔ Refactor App.Close to reduce cyclomatic complexity
  ✔ Refactor New to raise maintidx above threshold
  ✔ Remove file-level nolint and verify lint + tests
   … +2 completed
