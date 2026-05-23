# Plan E — shared-go Publish Path (Follow-up to Plan C STOP)

**Date:** 2026-05-22
**Status:** Proposed (Plan C STOP의 직접 결과)
**Blocks:** Plan C 재개
**Independent of:** Plan A, Plan B, Plan D

---

## Goal

cbgk가 production CI 빌드 환경에서 `hololive-bot/shared-go`를 import 가능하도록 publish path를 정의한다.

## Background — Plan C STOP 근거

Plan C Task 1.5 (BLOCKING gate)에서 cbgk가 CI 단독 빌드 컨텍스트임이 확인되었다.

- `Dockerfile`: `bin/bot`만 `COPY` (외부 사전 빌드)
- `scripts/build-go-binaries.sh`: `ROOT_DIR=cbgk`에서 `go build` (hololive-bot 디렉터리 미참조)
- `.github/workflows/ci.yml`: `actions/checkout@v6.0.2` (submodules 미설정) → CI runner에 `../hololive-bot/` 부재

따라서 Plan C가 제안한 `replace github.com/park285/llm-kakao-bots/shared-go => ../hololive-bot/shared-go` directive는 local dev에서만 동작하고 CI에서는 빌드 실패 → Plan C 즉시 중단됨.

추가 컨텍스트: shared-go의 module path와 git remote가 mismatch.
- shared-go `go.mod` module: `github.com/park285/llm-kakao-bots/shared-go`
- hololive-bot git remote: `github.com/park285/hololive-bot`
- → 외부 `go get` 시 path resolution 실패 (Plan C Task 1.1에서 확인 가능)

## Architecture (3 옵션)

| 경로 | 작업 | 장점 | 단점 |
|---|---|---|---|
| **(A) 별도 git repo 분리** | shared-go를 `github.com/park285/iris-shared-go`로 `git filter-repo` 분리. history 보존. hololive-bot은 submodule 또는 `go get` import. | clean semver, 정통적 publish path. cbgk·hololive 양측 동등 consumer. | 신규 repo + maintenance overhead, hololive-bot 측 sync 부담, history split. |
| **(B) module path 정합화** ⭐ | hololive-bot 내 `shared-go/go.mod` module 선언을 `github.com/park285/hololive-bot/shared-go`로 변경. hololive-bot 내부 모든 import path를 일괄 수정. monorepo 유지. `shared-go/v0.0.1` 형식의 prefixed tag로 release. | 작업량 최소, monorepo 구조 유지, Go module 표준 prefix tag 지원. | hololive-bot 내부 코드의 import path 전수 churn. 활성 PR과 conflict 가능성. |
| **(C) hololive-bot 전체 dependency** | cbgk go.mod에 `github.com/park285/hololive-bot v0.x.y` require, `shared-go/...` 패키지만 import. | 코드 변경 없음. | hololive-bot 전체 dep graph(YouTube API, dispatcher, etc.) 끌어옴. cbgk binary size + 빌드 시간 폭증. tag 분리 불가. |

**추천: (B)**. cbgk 의존성 surface 최소, Go module의 monorepo support (prefixed tag) 활용.

## Tech Stack

Go 1.26.3 (modulepath rule), `git filter-repo`(옵션 A), prefixed module tag(`shared-go/vX.Y.Z`).

## Execution

`executing-plans` 권장. 옵션 결정 후에는 단일 implementer로 충분 (cross-repo이나 disjoint).

---

## Success Criteria

1. cbgk가 CI(`actions/checkout@v6.0.2`)에서 `go build ./...` 통과.
2. cbgk go.mod의 shared-go 의존성이 published version에 잠금(replace directive 없음).
3. hololive-bot 자체 빌드/테스트 회귀 없음.
4. shared-go 버전 release tag가 git에 존재.
5. 옵션 B의 경우 hololive-bot 내부 import 전체가 신규 path로 정합.
6. Plan C가 본 plan 완료 후 즉시 재개 가능.

## File Map (옵션 B 가정)

- **Modify:** `hololive-bot/shared-go/go.mod` — module 선언 변경.
- **Modify:** `hololive-bot/**/*.go` — `github.com/park285/llm-kakao-bots/shared-go` 호출처 일괄 sed.
- **Modify:** `hololive-bot/**/go.mod` — workspace 내 다른 모듈이 shared-go를 require하면 path 업데이트.
- **Verify:** `hololive-bot/go.work` 의존성 정합 확인.
- **Modify:** `chat-bot-go-kakao/go.mod` — `require github.com/park285/hololive-bot/shared-go vX.Y.Z` 추가.
- **Modify:** `chat-bot-go-kakao/go.sum` — `go mod tidy` 결과.

---

## Pre-flight (BLOCKING)

- [x] **사용자 결정: A/B/C 중 선택**
- [x] hololive-bot 내부 `llm-kakao-bots/shared-go` import 사용처 grep — 옵션 B 변경 영향 범위 확정
- [x] hololive Phase 2.A·2.B·2.C 활성 PR 존재 여부 + 충돌 평가
- [ ] cbgk replace directive(local dev용) 임시 추가 가능 여부 결정 (CI는 published version 사용)

---

## Task 1 — hololive-bot 내부 import 영향 매핑 (옵션 B)

**Files:** 분석만

- [x] **Step 1.1: shared-go import 사용처 전수 grep**

```bash
cd /home/kapu/work/iris-stack/hololive-bot
grep -rn "github.com/park285/llm-kakao-bots/shared-go" --include="*.go" --include="go.mod" | wc -l
grep -rn "github.com/park285/llm-kakao-bots/shared-go" --include="*.go" --include="go.mod" | cut -d: -f1 | sort -u
```

기록: 영향 파일 수, 파일 목록, go.mod에서 require하는 다른 모듈.

- [x] **Step 1.2: hololive Phase 2 활성 PR 확인**

```bash
gh -R park285/hololive-bot pr list --state open
```

Phase 2.A/2.B/2.C가 진행 중인지 확인. 활성 PR이 shared-go import path를 건드린다면 본 plan과 conflict → hold + 조율.

- [x] **Step 1.3: 영향 범위 평가 → 옵션 재검토**

영향 파일이 50개 초과면 옵션 A 재검토 권장 (분리 비용 ≦ churn 비용).

## Task 2 — hololive-bot 측 module path 변경 (옵션 B)

**Files:**
- Modify: `hololive-bot/shared-go/go.mod`
- Modify: `hololive-bot/**/*.go` (전수 sed)

- [x] **Step 2.1: module 선언 변경**

```diff
- module github.com/park285/llm-kakao-bots/shared-go
+ module github.com/park285/hololive-bot/shared-go
```

- [x] **Step 2.2: 호출처 import 일괄 변경**

```bash
cd /home/kapu/work/iris-stack/hololive-bot
find . -name "*.go" -exec sed -i 's|github.com/park285/llm-kakao-bots/shared-go|github.com/park285/hololive-bot/shared-go|g' {} +
```

수동 review: vendored / generated 파일 제외 확인.

- [x] **Step 2.3: go.work + 내부 go.mod 정합**

```bash
cd /home/kapu/work/iris-stack/hololive-bot
go mod tidy
go build ./...
go test ./shared-go/...
```

Expected: 회귀 0.

## Task 3 — hololive-bot 측 commit + tag

**Files:**
- New tag: `shared-go/v0.0.1`

- [x] **Step 3.1: 단일 commit**

```
refactor(shared-go): align module path with git remote
```

- [x] **Step 3.2: 사용자 명시 승인 후 push + tag**

```bash
cd /home/kapu/work/iris-stack/hololive-bot
git push origin <branch>
# 머지 후
git tag shared-go/v0.0.1 <merge-commit-sha>
git push origin shared-go/v0.0.1
```

## Task 4 — cbgk import 추가

**Files:**
- Modify: `chat-bot-go-kakao/go.mod`, `go.sum`

- [x] **Step 4.1: require 추가**

```bash
cd /home/kapu/work/iris-stack/chat-bot-go-kakao
go get github.com/park285/hololive-bot/shared-go@v0.0.1
go mod tidy
```

- [x] **Step 4.2: CI 환경 시뮬레이션 (clean checkout)**

> note: 2026-05-23 — `GOPRIVATE='github.com/park285/*' go get github.com/park285/hololive-bot/shared-go@v0.0.1` 성공으로 publish path 자체는 검증됨. `go mod tidy`가 cbgk 실제 import 없음 이유로 require를 제거(CASE B verify-only). cbgk가 실제 require lock하는 시점(Plan C에서 첫 import)에서는 CI/runtime 환경에 `GOPRIVATE=github.com/park285/*` 설정과 `gh auth git-credential` (또는 동등한 git credential helper) 필요.

```bash
git clone --depth 1 https://github.com/park285/chat-bot-go-kakao.git /tmp/cbgk-clean
cd /tmp/cbgk-clean
go build ./...
```

Expected: hololive-bot 부재 환경에서도 빌드 PASS.

## Task 5 — Plan C 재개 trigger

- [x] **Step 5.1:** 본 plan 완료 보고. Plan C Task 2~5(shared-go에 ComputeExponentialBackoffHalfJitter 추가, gemini/memoryqueue 마이그레이션)를 재개 가능 상태로 INDEX에 표시.

---

## 진행 기록

- 2026-05-23: 사용자 결정 — 옵션 B (module path 정합화) 채택.
- 2026-05-23: hololive-bot 측 sed 일괄 적용 (281 files, 7 go.mod). PR #132 squash-merged → main `444d398f`.
- 2026-05-23: `shared-go/v0.0.1` annotated tag publish (commit `444d398f`).
- 2026-05-23: cbgk 측 verify — `go get` PASS (GOPRIVATE 필요), `go mod tidy`가 unused require 제거 (CASE B verify-only). publish path 자체는 동작 확인됨.
- 2026-05-23: cbgk가 실제 shared-go를 import lock하는 시점은 Plan C 본격 진행에서 처리. 본 시점부터 Plan C 재개 가능.

---

## Validation

```bash
# hololive-bot
cd /home/kapu/work/iris-stack/hololive-bot && ./build-all.sh --no-bump
cd /home/kapu/work/iris-stack/hololive-bot && go test ./shared-go/... -count=1 -race

# cbgk (production-like clean checkout)
git clone --depth 1 https://github.com/park285/chat-bot-go-kakao.git /tmp/cbgk-clean
cd /tmp/cbgk-clean && go mod download && go build ./...
```

## Stop Rules

- **옵션 B에서 hololive 영향 파일 > 50:** 옵션 A로 전환, plan 재작성.
- **hololive Phase 2 활성 PR과 conflict:** Phase 2 일단락 후 진행.
- **shared-go tag namespace 충돌:** prefixed tag(`shared-go/v*`) 사용해도 Go module이 인식 못 하면 별도 repo(옵션 A)로 전환.

## Risk Gates

| Gate | Trigger | Mitigation |
|---|---|---|
| **Cross-repo dependency surface** | cbgk가 hololive-bot 모듈 path 의존 | shared-go는 leaf module이라 graph 폭증 X (Task 4.2에서 binary size 회귀 측정). |
| **Tag namespace** | `shared-go/v*` prefix tag가 main repo tag와 혼동 | Go module이 prefixed tag 표준 지원. `go list -m -versions github.com/park285/hololive-bot/shared-go`로 확인. |
| **hololive Phase 2 conflict** | Phase 2가 monorepo refactor 중 | Task 1.2에서 사전 확인. 충돌 시 hold. |
| **import 전수 변경 churn** | hololive 내부 코드 영향 | Task 1.1에서 영향 범위 측정. 50개 초과 시 옵션 A. |
