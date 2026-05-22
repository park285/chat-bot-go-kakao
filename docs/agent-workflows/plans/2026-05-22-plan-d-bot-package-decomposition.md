# Plan D — `internal/bot` Package Decomposition

**Date:** 2026-05-22
**Status:** Proposed (framework + Phase 1 상세, Phase 2~7 outline)
**Independent of:** Plan A, B, C (no contract dependency)
**Parallel-safe:** yes (worktree)

---

## Goal

`chat-bot-go-kakao/internal/bot` 단일 패키지(188 .go 파일, exported 심볼 ~531개)를 책임별 서브패키지로 분해하여 인지부담을 줄이고 churn 핫스팟(`service.go` 393 LOC, churn 50회 / `app/app.go` 62회)을 분산한다.

## Architecture

7-phase decomposition. 각 phase는 한 책임 cluster를 별도 서브패키지(`internal/bot/<cluster>/`)로 추출. 모든 phase는:

1. **Test-first parity:** 기존 회귀 테스트가 그대로 PASS해야 phase 종료. 동작 변경 0.
2. **단방향 의존:** 신규 서브패키지 → 기존 `internal/bot` import OK, **역방향 금지**. 순환 발견 시 즉시 중단.
3. **export면 축소:** 추출 후 `internal/bot` 자체 export는 줄어들어야. 신규 서브패키지의 export는 cluster scope만.
4. **단일 PR per cluster:** phase 전체가 단일 PR에 포함되어야 review/revert 가능. PR 내부에서 seam / move / adoption 의미 단위 commit 분리는 허용·권장(사용자 결정 2026-05-23). 1개 commit으로 통합도 가능 — diff size에 따라 선택.

## Tech Stack

Go 1.26.3, 기존 test 체계(`./scripts/pre-commit-go-checks.sh`).

## Execution

`subagent-driven-development`. 각 phase는 별도 worktree로 dispatch. **Phase 1~5는 병렬 가능**(서로 다른 cluster), **Phase 6은 Phase 1~5 완료 후**(service.go가 cluster들을 import하므로 마지막에 슬림화), **Phase 7은 별도 owner**(app/app.go는 internal/app 영역).

---

## Phase 시퀀스

```
Phase 1 — draw cluster        (~15 files, ~80 exports) — DETAILED 아래
Phase 2 — image cluster       (~10 files, ~50 exports) — outline
Phase 3 — law cluster         (~6 files,  ~20 exports) — outline
Phase 4 — chat_stats/summary  (~12 files, ~40 exports) — outline
Phase 5 — admin cluster       (~8 files,  ~30 exports) — outline
Phase 6 — service core slim   (service.go 393→<200 LOC) — outline
Phase 7 — app.go churn 분해   (internal/app, 별도 owner) — outline
```

각 phase 종료 시 success criteria:
- `go test ./... -count=1 -race` 통과
- `golangci-lint run` 깨끗
- `internal/bot` 패키지의 `go doc -all` 출력 길이가 phase 시작 시점 대비 감소
- 신규 서브패키지에 순환 의존 없음(`go list -deps`)
- 변경된 import path가 호출처(test 포함) 전부에서 컴파일 통과
- **(risk-gate #10) 해당 phase에서 도입된 facade alias가 모두 제거되었거나, 제거 task가 다음 phase success criteria에 등록되어 있음.** `internal/bot/<cluster>_facade.go` 류 파일 0건 (또는 잔여 alias 목록이 follow-up issue로 ticket화).
- **(risk-gate #9) Phase 시작 전 sub-risk-gate 실시 권장.** 해당 phase의 diff 크기, 영향 cluster의 churn, 활성 PR 충돌 가능성을 별도 risk-gates pass로 평가. (`risk-gates` 스킬 invoke)

---

## Phase 1 — `internal/bot/draw` 서브패키지 추출 (DETAILED)

**Goal:** draw 관련 파일 15개를 `internal/bot/draw/`로 이동, public 면적 축소, 회귀 0.

**Files to move:**
```
draw_commands.go
draw_handler_*.go (4 files + 6 test files)
draw_pending_image.go
draw_reply.go
draw_request.go
draw_request_refresh.go
draw_state.go
draw_state_flow.go
draw_state_memory.go
draw_state_valkey.go
chained_image_creator.go (+ 3 test files)
```

총 25 파일(테스트 포함).

**Target package:** `internal/bot/draw` — 이름 `draw`.

**Architecture:**
- 추출된 타입/함수는 `draw` 패키지 안에서 자체 export 유지.
- `internal/bot` 패키지는 `import ".../internal/bot/draw"`로 호출.
- 기존 호출처(주로 `command_router.go`, `command_jobs.go`)는 `draw.HandleDrawImage(...)` 형태로 변경.
- public re-export가 필요한 심볼은 `internal/bot/draw_facade.go`에 alias로 잠시 유지(Phase 1 종료 시 제거 또는 deprecated 표기).

### Task 1.1 — 의존성 매핑

**Files:**
- 분석: `draw_*.go` 25개 파일

- [ ] **Step 1.1.1: import graph 분석**

Run:
```bash
cd /home/kapu/work/iris-stack/chat-bot-go-kakao
for f in internal/bot/draw_*.go internal/bot/chained_image_creator*.go; do
  echo "=== $f ==="
  grep -h "^import\|^\t\"" "$f" | head -20
done
```

기록할 것:
- 어떤 파일이 `internal/bot/` 내 다른 비-draw 파일의 타입을 참조하는가
- 어떤 외부 internal 패키지(`internal/session`, `internal/prompt`, `internal/observability` 등)에 의존하는가
- 어떤 file이 다른 internal/bot 비-draw 심볼을 export 시키는가(우리가 깰 가능성)

- [ ] **Step 1.1.2: 외부 캡션 — 다른 cluster가 draw 심볼을 import하는지**

Run:
```bash
grep -rn "DrawController\|HandleDrawImage\|DrawState\|DrawRequest\|PendingImage\|ChainedImageCreator" \
  internal/bot/*.go internal/app/ cmd/ \
  | grep -v "internal/bot/draw_\|internal/bot/chained_image_creator"
```

이 호출처들은 추출 후에도 동작해야. 알리아스 또는 import 변경 필요.

- [ ] **Step 1.1.3: 추출 가능 여부 판정**

만약 draw 코드가 internal/bot의 다른 비-draw 타입에 강하게 묶여있으면(예: service 내부 mutable state 직접 접근), 추출 전에 **interface seam 도입 task를 선행**해야. 결과를 명시.

### Task 1.2 — interface seam 도입(필요 시)

**Files:**
- Create: `internal/bot/draw/dependencies.go` (interface 정의)
- Modify: 기존 draw 파일이 service 내부 필드 직접 접근 시 → interface로 추상화

- [ ] **Step 1.2.1: 의존 타입을 interface로 캡쳐**

예:
```go
package draw

type ReplySender interface {
	SendImageReply(ctx context.Context, cmd ImageReplyCommand) error
}

type MemoryRecorder interface {
	RecordDrawEvent(ctx context.Context, ev DrawEvent) error
}
```

- [ ] **Step 1.2.2: 기존 service에서 이 interface를 구현하도록 잠금**

failing test(컴파일 단계 → GREEN) → assertion that `*Service` satisfies interface:

```go
var _ draw.ReplySender = (*irisReplySender)(nil)
```

### Task 1.3 — 파일 물리 이동

- [ ] **Step 1.3.1: 디렉터리 생성 + git mv**

```bash
mkdir -p internal/bot/draw
git mv internal/bot/draw_commands.go internal/bot/draw/commands.go
git mv internal/bot/draw_handler_test.go internal/bot/draw/handler_test.go
# ...반복
```

파일 이름에서 `draw_` 접두어 제거(패키지 이름이 이미 draw이므로 중복).

- [ ] **Step 1.3.2: package 선언 변경**

```bash
sed -i 's/^package bot$/package draw/' internal/bot/draw/*.go
```

- [ ] **Step 1.3.3: 컴파일 시도 → 실패 목록 확보**

```bash
go build ./internal/bot/draw/ 2>&1 | head -40
```

Expected: unresolved identifier 다수. 이걸 task 1.4에서 해결.

### Task 1.4 — 의존성 import 정리

- [ ] **Step 1.4.1: draw 패키지 안에서 필요한 외부 import 추가**

`internal/bot/draw/*.go` 각 파일 상단 import 블록에 다음 추가(실제 의존성에 따라):
```go
import (
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)
```

- [ ] **Step 1.4.2: `internal/bot` 호출처에서 `draw.` prefix 적용**

기존:
```go
ctrl := newDrawController(...)
ctrl.HandleDrawImage(ctx, ...)
```
신규:
```go
ctrl := draw.NewController(...)
ctrl.HandleDrawImage(ctx, ...)
```

호출처 일괄 `sed` + manual review.

- [ ] **Step 1.4.3: facade re-export(필요 시)**

`internal/app`이나 `cmd/`가 draw 심볼을 직접 참조하면, `internal/bot/draw_facade.go`에 type alias:
```go
package bot

import "github.com/kapu/chat-bot-go-kakao/internal/bot/draw"

// Deprecated: use draw.DrawState directly.
type DrawState = draw.DrawState
```

Phase 1 종료 후 호출처 마이그레이션 → facade 제거.

### Task 1.5 — 컴파일 + 회귀 테스트

- [ ] **Step 1.5.1: 전체 빌드**

```bash
cd /home/kapu/work/iris-stack/chat-bot-go-kakao
go build ./...
```
Expected: clean.

- [ ] **Step 1.5.2: 전체 테스트**

```bash
go test ./... -count=1 -race
```
Expected: 모든 기존 테스트 PASS. 회귀 0.

- [ ] **Step 1.5.3: 순환 의존 확인**

```bash
go list -deps ./internal/bot/draw | grep "internal/bot$" && echo "CYCLE DETECTED" || echo "no cycle"
```
Expected: "no cycle".

- [ ] **Step 1.5.4: golangci-lint**

```bash
golangci-lint run ./internal/bot/draw ./internal/bot
```
Expected: clean.

### Task 1.6 — exported 면적 측정

- [ ] **Step 1.6.1: phase 시작/종료 export 수 비교**

Run (시작 시점 기록 후 종료 시 재실행):
```bash
go doc -all github.com/kapu/chat-bot-go-kakao/internal/bot 2>&1 | grep -c "^func\|^type\|^var\|^const"
go doc -all github.com/kapu/chat-bot-go-kakao/internal/bot/draw 2>&1 | grep -c "^func\|^type\|^var\|^const"
```

Expected: 합계는 비슷하되 `internal/bot` 단독 면적이 줄어듦.

### Task 1.7 — commit

- [ ] **Step 1.7.1: 단일 commit**

3개 의미 단위 commit 분리 권장:
1. `refactor(bot): introduce draw subpackage seam (interfaces)`
2. `refactor(bot): move draw_* files into internal/bot/draw`
3. `refactor(bot): adopt draw subpackage in call sites`

또는 1개 commit으로 통합(diff size에 따라). 사용자 승인 후 진행.

### Task 1.8 — facade alias 제거 follow-up 등록 (risk-gate #10)

- [ ] **Step 1.8.1:** Phase 1에서 추가된 `internal/bot/draw_facade.go`(있다면)의 모든 alias에 대해, 호출처 마이그레이션 task를 Phase 2 시작 전 success criteria에 추가.
- [ ] **Step 1.8.2:** 만약 Phase 1 종료 시점에 모든 호출처가 직접 `draw.` import로 전환됐다면 facade 파일 즉시 삭제. 그렇지 않으면 잔여 alias 목록을 INDEX의 follow-up section에 명시.

---

## Phase 2 — `internal/bot/image` 서브패키지 추출 (OUTLINE)

**Files to move:**
```
image_handler.go (+ 5 test files)
image_question_async.go
confirmed_iris_image_sender.go
attachment.go (+ test)
ima2 관련 (별도 internal/ima2 검토)
```

**Sequence:** Phase 1과 동일 7-step 패턴 적용.

**Stop rule:** image cluster가 draw cluster를 import하면 Phase 1과 동일 worktree에서 처리. 별 cluster면 의존성 그래프 재검토.

---

## Phase 3 — `internal/bot/law` 서브패키지 추출 (OUTLINE)

**Files to move:**
```
law_handler.go (+ test)
서브 helper(있다면)
```

Phase 1 7-step 패턴.

---

## Phase 4 — `internal/bot/chatstats` 서브패키지 추출 (OUTLINE)

**Files to move:**
```
chat_stats*.go (+ tests)
chat_summary_cursor*.go (+ tests)
chat_stats_handler_test.go
```

`stats`와 `summary`를 한 패키지로 묶을지(`chatstats`) 분리할지(`chatstats` + `chatsummary`)는 의존성 그래프로 결정.

---

## Phase 5 — `internal/bot/admin` 서브패키지 추출 (OUTLINE)

**Files to move:**
```
admin_chat.go
admin_service.go
관련 test
```

기존 `internal/admin` 패키지와 역할 분리 명확화 필요(internal/admin은 UI/render layer).

---

## Phase 6 — service core slim (OUTLINE)

**Files:**
- `service.go` 393 LOC → <200 LOC
- `service_*.go` 통합 정리

**Approach:**
- Phase 1~5 완료 후 `service.go`가 cluster들의 thin orchestrator로 남도록 책임 분리.
- 도메인별 service method를 cluster 자체로 이동 가능한지 검토.
- 회귀 테스트 전수 PASS 필수.

---

## Phase 7 — `internal/app/app.go` churn 분해 (OUTLINE, 별도 owner)

**Background:** `internal/app/app.go`는 churn 62회로 가장 활발. internal/bot이 아닌 internal/app 영역. Plan D 범위에서 분리할지 별도 plan으로 분리할지 사용자 결정.

**Approach (별도 plan 권장):**
- bootstrap, routing, health, signal 등 cluster별로 `internal/app/<topic>.go`로 분리.
- 신규 file당 단일 책임.

**Stop rule:** Plan D Phase 6 완료 후 사용자 확인. 분리 plan으로 옮기는 게 적절.

---

## Validation (전 phase 공통)

```bash
cd /home/kapu/work/iris-stack/chat-bot-go-kakao
go build ./...
go test ./... -count=1 -race
golangci-lint run
./scripts/pre-commit-go-checks.sh

# 순환 의존 가드
for pkg in draw image law chatstats admin; do
  go list -deps ./internal/bot/$pkg 2>/dev/null | grep "internal/bot$" && echo "CYCLE in $pkg" || echo "$pkg ok"
done
```

## Stop Rules

- **순환 의존 발견:** 해당 phase 즉시 롤백. interface seam 재설계 후 재시도.
- **회귀 테스트 실패:** revert. 의존성 매핑 누락 확인.
- **export 면적이 늘어남:** decomposition이 아닌 단순 파일 split. 재설계.
- **diff size > 3000 LOC:** task를 더 잘게. review burden 과다.
- **service.go 직접 mutable state 의존이 깊음:** Phase 6에서 service core 재설계 후 cluster 추출 순서 재검토.

## Risk Gates

| Gate | Trigger | Mitigation |
|---|---|---|
| **Cyclic import** | 추출된 서브패키지가 원본을 import | interface seam(Task 1.2). 발견 시 즉시 중단. |
| **Test 회귀** | 패키지 이동 후 test 통과 X | 동작 변경 0 원칙 위반. revert. |
| **Public alias 누적** | facade re-export가 영구화 | phase 종료 후 호출처 마이그레이션 + facade 제거 task 필수. |
| **Concurrent edits with in-flight work** | webhook-worker-decoupling 잔여 + 다른 bug fix | wave 시작 전 `git pull` + main branch sync. worktree 격리 활용. |
| **`internal/app` 영향** | Phase 6/7 부분이 internal/app 트리를 건드림 | Phase 7은 별도 plan으로 분리 권장. owner 명확화. |
