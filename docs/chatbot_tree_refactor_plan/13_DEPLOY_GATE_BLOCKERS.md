# 라이브 배포 게이트 블로커 — `golangci-lint run` lint 부채

`scripts/chatbotgo-redeploy.sh`로 라이브 반영을 시도하는 과정에서, 배포 파이프라인이
빌드 게이트 체인을 순차적으로 강제하며 redesign stack이 남긴 **누적 부채**를 차례로
드러냈다. 앞단 게이트는 모두 fix-forward로 해소했고(아래 §3), 현재는 마지막 lint
게이트(`golangci-lint run`)의 **468건**에서 막혀 있다.

> **라이브 영향 없음.** 배포 스크립트는 게이트 통과 전에 `compose build`/`force-recreate`를
> 실행하지 않는다. 모든 실패는 build 단계에서 fail-fast 했고, 운영 중인 bot/memory-service
> 컨테이너는 그대로 가동 중이다(배포는 한 번도 적용되지 않았다).

## 1. 배포 게이트 체인 (`scripts/build-go-binaries.sh` → `chatbotgo-redeploy.sh`)

`set -euo pipefail` 하에 아래 순서로 실행된다. 하나라도 실패하면 즉시 중단된다.

| # | 게이트 | 명령 | 상태 |
|---|---|---|---|
| 1 | Go file size gate | `scripts/check-go-file-size.sh` (≤400줄 등) | ✅ 통과 |
| 2 | go fix drift gate | `GOWORK=off go fix ./...` 비교 | ✅ 해소(§3-1) |
| 3 | go vet | `go vet ./...` | ✅ 통과 |
| 4 | modern Go syntax gate | `scripts/check-modern-go.sh` | ✅ 통과 |
| 5 | formatter gate | `golangci-lint fmt --diff` (gofumpt+gci) | ✅ 해소(§3-2) |
| 6 | race gate (bot) | `go test -race ./internal/bot/...` | ✅ 해소(§3-4) |
| 7 | race gate (session/simstate) | `go test -race ./internal/session/... ./internal/simstate/...` | ✅ 통과 |
| 8 | **lint gate** | **`golangci-lint run`** | ❌ **블로커 (468건)** |
| 9 | binary build | `cmd/bot`, `cmd/memory-migrate`, `cmd/memory-service` | 미도달 |
| 10+ | infra up → `memory-migrate` → `compose up --force-recreate` → `/health`·`/ready` | (redeploy.sh) | 미도달 |

## 2. 현재 블로커 — `golangci-lint run` 468 issues

루트 원인: **redesign stack(전면 재설계 9커밋)이 `build-go-binaries.sh` 전체 게이트를
통과하지 않은 채 커밋됐다.** 현재 라이브 컨테이너(17h+ 가동)는 redesign 이전 코드로
빌드된 것이라 이 부채에 노출되지 않았고, 신규 코드를 배포하려면 부채를 먼저 청산해야 한다.

### linter별 분포

| linter | 건수 | 성격 | `--fix` 자동 |
|---|---:|---|---|
| wsl_v5 | 286 | whitespace/빈 줄 규칙 | 대체로 가능 |
| goconst | 43 | 반복 문자열 → const 추출 | 불가(판단 필요) |
| usetesting | 40 | `context.Background()`→`t.Context()` 등 | 상당수 가능 |
| staticcheck | 23 | 잡다(미사용·단순화 등) | 일부만 |
| unused | 22 | 미사용 심볼 | 불가(삭제 판단) |
| nlreturn | 18 | return 앞 빈 줄 | 가능 |
| nilnil | 8 | `(nil, nil)` 반환 | 불가 |
| gocritic | 7 | 관용구 제안 | 일부 |
| testifylint | 6 | testify 사용 교정 | 일부 |
| maintidx | 5 | 유지보수 복잡도(함수 분해 필요) | 불가 |
| funlen | 2 | 함수 길이 | 불가 |
| 기타 | 7 | embeddedstructfieldcheck/intrange/misspell/nolintlint/predeclared/revive/usestdlibvars/wrapcheck 각 1~ | 일부 |
| **합계** | **468** | | |

### 디렉터리별 분포

| 디렉터리 | 건수 | 비고 |
|---|---:|---|
| internal/bot/law | 147 | redesign stack |
| internal/bot/draw | 105 | redesign stack |
| internal/bot (루트) | 63 | redesign stack |
| internal/bot/answer | 59 | redesign stack |
| internal/bot/image | 54 | redesign stack |
| internal/bot/adminchat | 29 | redesign stack |
| internal/plaintext | 7 | 일부 이번 세션(bench test) |
| internal/bot/memberidentity | 2 | redesign stack |
| internal/memory | 1 | 이번 세션 |
| internal/config | 1 | — |

→ **약 94%(≈459/468)가 redesign stack 영역**(law/draw/bot/answer/image/adminchat/memberidentity)이며,
이번 세션 변경분(plaintext/memory/config)이 만든 신규 부채는 한 자릿수다.

## 3. 이번 세션 fix-forward 기록 (게이트 #2·#5·#1·#6 해소, 전부 push 완료)

각 커밋은 `park285/chat-bot-go-kakao` main에 push되고 meta-repo SHA가 bump됐다.

| 게이트 | 커밋 | 내용 |
|---|---|---|
| #2 go fix drift | `553174be5` | `sync.WaitGroup.Go`(draw/image 테스트), integer range(bench) modernize |
| #5 formatter | `c33b7dd72` | `golangci-lint fmt`(gofumpt+gci) 22개 test 파일 적용 |
| #1 file size | `eea00f1c0` | #5의 gofumpt 확장으로 408줄이 된 `config_part2_test.go` → helper 3개를 part4로 이동 |
| #6 race | `0f0a208da` | law 테스트 하니스 `releaseCalls` data race → `atomic.Int64` (병렬 실행 동반 실패 전부 해소) |

> 직전 체크포인트 `2f7f4b802`(완결 gate + 구조정리 + 성능 + Memory Search 병합)도 push 완료.

## 4. 권장 해소 경로 (택1, 사용자 결정 필요)

1. **부채 청산 후 배포 (정공법).**
   - `golangci-lint run --fix`로 자동 교정 가능분(wsl_v5/nlreturn/intrange/usestdlibvars/일부 usetesting,
     추정 ~340건)을 일괄 적용 → 잔여 수동분(goconst/unused/staticcheck/nilnil/maintidx 등 ~120건)을
     디렉터리 단위(law→draw→answer→image→adminchat 순)로 triage.
   - 분량이 크므로 별도 작업 세션 권장. move-only/동작 보존 원칙 유지, 각 단계 후 `-race`+게이트 green 확인.
2. **게이트 완화 (한시적).**
   - `.golangci.yml`에서 wsl_v5 등 스타일 linter를 한시적으로 내리거나, redesign 디렉터리에
     `//nolint` 경로 예외를 두어 배포 경로를 연다. 단 이는 committed 설정 변경이며 품질 게이트를
     낮추는 것이라 **사용자 승인 필수**. 부채는 그대로 남는다.
3. **배포 스크립트에서 lint 게이트 분리.**
   - `build-go-binaries.sh`의 `golangci-lint run`(#8)을 배포 경로에서 제거하고 CI 전용으로 옮긴다.
     배포 차단은 풀리지만 lint 회귀 방지력이 약해진다. **설정/정책 변경이라 승인 필요.**

## 5. 검증 메모

- 현재 push된 트리(`0f0a208da`)는 게이트 #1~#7 전부 green:
  `check-responsibility-gate.sh` PASS, `verify_bot_tree_refactor.sh` passed,
  `go build/vet ./...` 0, `go test ./internal/... ./cmd/...` 47 ok/0 FAIL,
  `go test -race ./internal/bot/...` 및 `./internal/session/... ./internal/simstate/...` 0 race.
- 유일한 미통과는 게이트 #8(`golangci-lint run`, 468건)이며, 이는 라이브 배포의 단일 잔여 블로커다.
- 라이브 bot/memory-service는 미변경 상태로 정상 가동 중.
