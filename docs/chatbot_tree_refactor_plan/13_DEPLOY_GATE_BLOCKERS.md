# 라이브 배포 게이트 블로커 — `golangci-lint run` lint 부채 (해소 완료)

`scripts/chatbotgo-redeploy.sh`로 라이브 반영을 시도하는 과정에서, 배포 파이프라인이
빌드 게이트 체인을 순차적으로 강제하며 redesign stack이 남긴 **누적 부채**를 차례로
드러냈다. 앞단 게이트는 fix-forward로 해소했고, 마지막 lint 게이트(`golangci-lint run`)의
**468건**이 단일 잔여 블로커였다.

> **상태: 해소 완료.** §6 작업으로 468건을 **0건**으로 청산했다. `scripts/build-go-binaries.sh`
> 전체 게이트(#1~#9)가 green이며, 세 바이너리(`bot`/`memory-migrate`/`memory-service`)가
> 정상 빌드된다. 라이브 반영(gate #10+, `chatbotgo-redeploy.sh`의 `compose up --force-recreate`)은
> **이 문서 범위 밖**이며 별도 승인이 필요하다 — 운영 컨테이너는 그대로 가동 중이다.

## 1. 배포 게이트 체인 (`scripts/build-go-binaries.sh` → `chatbotgo-redeploy.sh`)

`set -euo pipefail` 하에 아래 순서로 실행된다. 하나라도 실패하면 즉시 중단된다.

| # | 게이트 | 명령 | 상태 |
|---|---|---|---|
| 1 | Go file size gate | `scripts/check-go-file-size.sh` (≤400줄 등) | ✅ 통과 |
| 2 | go fix drift gate | `GOWORK=off go fix ./...` 비교 | ✅ 통과 |
| 3 | go vet | `go vet ./...` | ✅ 통과 |
| 4 | modern Go syntax gate | `scripts/check-modern-go.sh` | ✅ 통과 |
| 5 | formatter gate | `golangci-lint fmt --diff` (gofumpt+gci) | ✅ 통과 |
| 6 | race gate (bot) | `go test -race ./internal/bot/...` | ✅ 통과 |
| 7 | race gate (session/simstate) | `go test -race ./internal/session/... ./internal/simstate/...` | ✅ 통과 |
| 8 | **lint gate** | **`golangci-lint run`** | ✅ **해소 (468 → 0, §6)** |
| 9 | binary build | `cmd/bot`, `cmd/memory-migrate`, `cmd/memory-service` | ✅ 통과 |
| 10+ | infra up → `memory-migrate` → `compose up --force-recreate` → `/health`·`/ready` | (redeploy.sh) | ⏸ 미실행(승인 필요) |

## 2. 블로커였던 부채 — `golangci-lint run` 468 issues

루트 원인: **redesign stack(전면 재설계 9커밋)이 `build-go-binaries.sh` 전체 게이트를
통과하지 않은 채 커밋됐다.** 라이브 컨테이너는 redesign 이전 코드로 빌드된 것이라 이 부채에
노출되지 않았고, 신규 코드를 배포하려면 부채를 먼저 청산해야 했다.

### linter별 분포 (해소 전)

| linter | 건수 | 성격 | 해소 방식 |
|---|---:|---|---|
| wsl_v5 | 286 | whitespace/빈 줄 규칙 | `--fix` 자동 |
| goconst | 43 | 반복 문자열 → const 추출 | 수동(const 추출) |
| usetesting | 40 | `context.Background()`→`t.Context()` 등 | `--fix` 자동 |
| staticcheck | 23 | 잡다(미사용·단순화 등) | `--fix` 자동 |
| unused | 22 | 미사용 심볼 | 수동(삭제) |
| nlreturn | 18 | return 앞 빈 줄 | `--fix` 자동 |
| nilnil | 8 | `(nil, nil)` 반환 | 수동(file-level nolint) |
| gocritic | 7 | importShadow·unlambda | 수동(rename/직접 대입) |
| testifylint | 6 | testify 사용 교정 | 수동 + `--fix` |
| maintidx | 5 | 유지보수 복잡도 | 수동(테이블 분리/nolint) |
| funlen | 2 | 함수 길이 | 수동(테이블 분리/helper) |
| 기타 | 8 | embeddedstructfieldcheck/intrange/misspell/nolintlint/predeclared/revive/usestdlibvars/wrapcheck | 수동 + `--fix` |
| **합계** | **468** | | **→ 0** |

### 디렉터리별 분포 (해소 전)

| 디렉터리 | 건수 | 비고 |
|---|---:|---|
| internal/bot/law | 147 | redesign stack |
| internal/bot/draw | 105 | redesign stack |
| internal/bot (루트) | 63 | redesign stack |
| internal/bot/answer | 59 | redesign stack |
| internal/bot/image | 54 | redesign stack |
| internal/bot/adminchat | 29 | redesign stack |
| internal/plaintext | 7 | 일부 bench test |
| internal/bot/memberidentity | 2 | redesign stack |
| internal/memory | 1 | — |
| internal/config | 1 | — |

→ 약 94%가 redesign stack 영역(law/draw/bot/answer/image/adminchat/memberidentity)이었다.

## 3. 선행 fix-forward 기록 (게이트 #2·#5·#1·#6 해소, 전부 push 완료)

각 커밋은 `park285/chat-bot-go-kakao` main에 push되고 meta-repo SHA가 bump됐다.

| 게이트 | 커밋 | 내용 |
|---|---|---|
| #2 go fix drift | `553174be5` | `sync.WaitGroup.Go`(draw/image 테스트), integer range(bench) modernize |
| #5 formatter | `c33b7dd72` | `golangci-lint fmt`(gofumpt+gci) 22개 test 파일 적용 |
| #1 file size | `eea00f1c0` | #5의 gofumpt 확장으로 408줄이 된 `config_part2_test.go` → helper 3개를 part4로 이동 |
| #6 race | `0f0a208da` | law 테스트 하니스 `releaseCalls` data race → `atomic.Int64` |

> 직전 체크포인트 `2f7f4b802`(완결 gate + 구조정리 + 성능 + Memory Search 병합)도 push 완료.

## 4. 선택된 해소 경로 — Option 1(부채 청산, 정공법)

후보였던 세 경로 중 **Option 1(부채 청산 후 배포)**을 택해 실행했다. 게이트 완화(Option 2)나
배포 경로에서 lint 게이트 분리(Option 3)는 committed 설정/정책 변경이자 품질 게이트를 낮추는
것이라 채택하지 않았다 — 부채를 그대로 남기지 않고 청산하는 정공법을 따랐다.

원칙: **동작 보존(behavior-preserving)**. const 추출은 모두 `const 값 == 치환 리터럴`이라
런타임 동작이 동일하고, 각 디렉터리 단위로 `go vet`+`go test`로 검증하며 진행했다.

## 5. 부수 효과 — file-size 게이트 재충돌과 복구

`golangci-lint run --fix`(wsl_v5 빈 줄 삽입)가 일부 test 파일을 400줄 한계 위로 밀어
게이트 #1이 재충돌했다. redesign 기존 패턴(§3 `eea00f1c0`의 part 분리)대로 sibling 파일로 분리해 복구했다.

| 파일 | 전 | 후 | 분리 |
|---|---:|---:|---|
| `internal/bot/law/controller_migration_support_test.go` | 403 | 374 | const 블록 → `law/testconsts_test.go`(신규) |
| `internal/bot/image/controller_support_test.go` | 403 | 371 | assert 헬퍼 3개 → `image/controller_assertions_test.go` |
| `internal/bot/adminchat/service_test.go` | 401 | 383 | `…SessionReset_MissingRoomID` → `service_part2_test.go` |

## 6. 청산 실행 기록 (468 → 0)

### 6-1. 자동 교정 (468 → 93)

`golangci-lint run --fix`로 wsl_v5(286)·usetesting(40)·staticcheck(23)·nlreturn(18)·
misspell·nolintlint·intrange·usestdlibvars·testifylint 일부를 일괄 교정. `go build`/`go vet` green 확인.

### 6-2. 수동 triage (93 → 0)

**goconst (43)** — `const 값 == 리터럴`로 동작 보존.
- production const: law `defaultLawCompletionModel="gpt-5.5"`·`messageRoleAssistant`(generation.go),
  draw `messageRoleAssistant`(context.go), adminchat option key `optionKeyRoomID`/`optionKeySince`(service.go).
- test const 파일 신설: `adminchat/testconsts_test.go`, `answer/testconsts_test.go`, `image/testconsts_test.go`,
  `law/testconsts_test.go`(기존 test const는 그대로 재사용: `testRoleUser`/`testRoleAssistant`/`testRoomID` 등).

**unused (22)** — 죽은 코드 삭제.
- production: `draw_adapter.go`의 미사용 alias/const(`drawImageState`/`drawGenerationRequest`/`drawImageTimeout`/
  `drawImageRefreshAfterEdits`), `chatstats_adapter.go`의 `chatSummaryScope` alias,
  `image_adapter.go`의 `shouldSkipContextualImageText`, `memberidentity/controller.go`의
  `nicknameHistoryTimeZone`+`formatNicknameHistoryTimestamp`(+`time` import).
- test: `internal/bot/test_quota_helpers_test.go` 파일 전체(전부 dead), `service_part3_test.go`의
  `failingStructuredRenderer`/`staticStructuredRenderer`(+`errors` import), draw 테스트 헬퍼 3개.

**gocritic (7)** — importShadow: `mentions`/`answer` 패키지를 가리던 파라미터 rename
(`chatstats_adapter.go`, `iris_handler.go`, `service_runtime_adapters.go`). unlambda: image 테스트의
`func(ctx){ return context.WithCancel(ctx) }` → `context.WithCancel` 직접 대입.

**testifylint (6)** — require-error(`assert.ErrorIs`→`require.ErrorIs`, answer ×2),
expected-actual(`require.Same` 인자 순서 교정, law_adapter ×2), 나머지는 `--fix`.

**nilnil (8)** — `draw_handler_quota_test.go`의 quota test double이 production 계약(QuotaExceeded
상세 + error 동반 반환)을 그대로 재현하는 것이라 file-level `//nolint:nilnil`(설명 포함). law 선례 동일 패턴.

**maintidx (5)** — 테이블 기반 테스트 3개(adminchat `ErrorPropagation`, answer
`EnsureGenerationRequestBudget`/`ResolveMemoryPreference`)는 테이블을 package-level var/setup helper로
추출해 함수 volume을 낮춤. 의존성 wiring 하니스 2개(image `controller()`, law `newLawControllerHarness`)는
분해 시 배선 응집이 깨져 `//nolint:maintidx`(설명 포함).

**funlen (2)** — law `TestParseLawRoute`(테이블 → package var), adminchat
`TestExecuteAdminCommand_AllActions_Dispatch`(setup helper 추출 + 테이블 → package var).

**기타 (잔여)** — predeclared(`max` 필드 → `maxVal`, adminchat),
revive(unused param `err` → `_`, answer stub), embeddedstructfieldcheck(config `Config` 구조체에서
embedded 필드를 regular 필드 앞으로 재정렬 — keyed literal만 쓰여 안전), wrapcheck(law test double의
주입 error verbatim 반환에 inline `//nolint:wrapcheck`).

## 7. 검증 메모 (최종)

- `scripts/build-go-binaries.sh` 전체 게이트 #1~#9 green:
  file-size PASS, go fix drift PASS, `go vet ./...` 0, modern-go PASS, `golangci-lint fmt --diff` 0,
  `go test -race ./internal/bot/...` 및 `./internal/session/... ./internal/simstate/...` 0 race,
  **`golangci-lint run` 0 issues**, 바이너리 3개 빌드 성공("build completed successfully").
- `go test ./internal/... ./cmd/...` 47 ok / 0 FAIL.
- 동작 보존: const 추출은 값 동일, unused 삭제는 linter가 무참조 확인, nolint 4건은 test double/하니스
  계약에 한정(설명 + 특정 linter 명시로 nolintlint 통과).
- 라이브 bot/memory-service는 미변경 상태로 정상 가동 중. 실제 배포(gate #10+)는 별도 승인 시 진행.
