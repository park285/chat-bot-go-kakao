# 다음 단계 (핸드오프) — "완결"까지 남은 작업

이전 세션 산출물:
- 코드 체크포인트 커밋 **`c130a03d4`** (루트 glue/adapter 통합, move-only).
- 실행 기록: `11_EXECUTION_RECORD.md`.
- `patch_templates/*.go` → `*.go.txt` 무력화 완료 → **`go build ./...` 정상화**.

현재 트리는 (docs 제외) 커밋되어 **clean** 하다. 따라서 다음 세션은 이전 세션과 달리 **git worktree 격리·`git checkout` 롤백을 안전하게 사용**할 수 있다.

## "완결"의 정의 (plan 성공 기준)

`01_ARCHITECTURE_DECISION.md` / `09_VERIFICATION_AND_ROLLBACK.md` 기준, 아래가 모두 참이어야 완결:

```bash
go build ./...                       # 현재 OK (patch_templates 무력화 후)
go vet ./...                         # 현재 OK
go test ./...                        # 현재 OK (단 docker 필요 패키지는 환경 의존)
scripts/check-responsibility-gate.sh # ❌ 현재 실패: bot.Service 48 메서드 > 40
```

**유일한 미완 항목은 responsibility gate 실패(`bot.Service` 메서드 48 > 40)** 이다. 이것이 해소되어야 "완결".

## 남은 작업 (순서대로)

### 0. (선행) 게이트 스캔 오염 정리
- `.claude/worktrees/agent-*` 잠긴 worktree 11개가 `scripts/check-responsibility-gate.sh`에 중복 집계된다(`.claude` 미제외). 깨끗한 gate 판독을 위해 정리:
  ```bash
  cd /home/kapu/work/iris-stack/chat-bot-go-kakao
  git worktree list                 # 확인
  # 잠금 해제 후 제거 (사용자 승인 후):
  for w in $(git worktree list --porcelain | rg '^worktree .*/\.claude/worktrees/' | awk '{print $2}'); do
    git worktree unlock "$w" 2>/dev/null; git worktree remove --force "$w";
  done
  git worktree prune
  ```
- 또는 gate 스크립트의 `SKIP_PARTS`에 `.claude` 추가(영구 수정). 단 이건 committed 스크립트 변경이므로 사용자 승인 필요.

### 1. (핵심) `bot.Service` 메서드 48 → 40 이하

메서드 분포(파일별, production):

| 파일 | Service 메서드 수 | 성격 |
|---|---|---|
| service_runtime.go | 9 | runtime entrypoint/ask flow |
| service_reply.go | 9 | reply 전송(sendReplyWithPolicy 등) |
| service_pipeline.go | 6 | answer pipeline |
| service_adapters.go | 5 | `*DepsVal()` 생성자 |
| service_structured_outputs.go | 4 | structured output |
| service_userlock.go | 3 | lock acquire/reject/release |
| service_context.go | 3 | context helper |
| service_session_adapters.go | 2 | sessionCmdDeps 등 |
| service_runtime_adapters.go | 2 | answerDepsVal/simDepsVal |
| command_dispatch.go | 2 | askLockTimeout/imageLockTimeout |
| service_utils.go | 1 | sendLoggedFailureReply |
| image_answer_bridge.go | 1 | |
| chatstats_adapter.go | 1 | chatstatsDepsVal |

**최소 경로(권장 우선):** 약 10개의 `*DepsVal()` / `*Deps()` **생성자 메서드를 free function으로 전환** (`s.adminchatDepsVal()` → `adminchatDeps(s)`). 순수 생성자라 동작 보존이 쉽고, 이것만으로 48 → ~38 로 게이트를 통과시킬 수 있다. 호출부(주로 `command_dispatch.go`, adapter 파일)만 기계적으로 수정.

**본격 경로(사용자 선택 "본격 subpackage 재구조화"):** 응집 메서드 그룹을 Runtime-interface 패턴으로 하위 패키지 추출:
- `service_reply.go`(9) → `reply` 하위 패키지 후보(가장 큰 응집 그룹).
- `service_pipeline.go`(6) → answer pipeline 추출 후보.
- 각 추출은 (a) 도메인 로직을 subpackage로, (b) 루트엔 thin adapter(`serviceXxxRuntime`)만 남기는 기존 redesign 패턴을 따른다.
- 제약: 루트 adapter/glue는 `Service` 비공개 메서드 의존이라 그대로 못 옮긴다. 반드시 Runtime interface 역전이 필요.

### 2. 게이트 통과 확인
```bash
scripts/check-responsibility-gate.sh   # PASS 되어야 완결
go build ./... && go vet ./... && go test ./internal/... ./cmd/...
```

### 3. 검증 스크립트 갱신
- `scripts/verify_bot_tree_refactor.sh`의 required_files에 `service_session_adapters.go` 추가(2→3파일 분할 반영). semantic grep도 profile/session 위치 변경 반영.

## 작업 방식 (이전 세션과 동일 규율)
- TDD: 시작 시 green baseline 확인, 각 단계 후 `go build/vet/test (./internal/... ./cmd/...)` green 유지.
- opus 4.8 서브에이전트(드리븐): Agent 호출 시 `model` **생략**(부모 세션 opus 4.8 상속; `model:"opus"`는 4.7로 풀림).
- move-only/동작 보존 우선. 메서드→free function 전환은 호출부까지 기계적으로.
- 트리가 커밋되어 있으므로 worktree 격리/`git checkout` 롤백 사용 가능.

---

## 다음 세션에 붙여넣을 프롬프트

```
/home/kapu/work/iris-stack/chat-bot-go-kakao 에서 chatbot_tree_refactor_plan을 "완결"까지 끝내라.
완결 정의 = scripts/check-responsibility-gate.sh PASS + go build/vet/test ./... green.

현재 상태: 루트 glue/adapter 통합은 커밋 c130a03d4로 완료(트리 clean, docs만 미커밋 가능).
유일한 미완은 responsibility gate 실패: bot.Service 메서드 48개 > 40.
배경/지시는 docs/chatbot_tree_refactor_plan/11_EXECUTION_RECORD.md 와 12_NEXT_STEPS.md 를 먼저 읽어라.

해야 할 일(순서):
1) .claude/worktrees/agent-* 잠긴 worktree 11개 정리(gate 스캔 오염 제거) — 파괴적이므로 먼저 승인 받기.
2) bot.Service 48→40 이하: 최소 경로로 약 10개의 *DepsVal()/*Deps() 생성자 메서드를
   free function으로 전환(동작 보존, 호출부 기계적 수정). 필요시 service_reply.go(9)/
   service_pipeline.go(6)를 Runtime-interface 패턴으로 하위 패키지 추출(본격 재구조화).
3) scripts/check-responsibility-gate.sh PASS 확인.
4) scripts/verify_bot_tree_refactor.sh를 3파일 분할(service_session_adapters.go 포함)에 맞게 갱신.
5) go build ./... / go vet ./... / go test ./internal/... ./cmd/... green 최종 확인.

방식: TDD(green baseline 유지) + opus 4.8 서브에이전트 드리븐(usingsuperpowers).
  - Agent 호출 시 model 파라미터 생략(부모 opus 4.8 상속; "opus" alias는 4.7).
  - 트리가 커밋되어 있으니 worktree 격리/ git checkout 롤백 사용 가능.
  - move-only/동작 보존 우선. 파괴적·외부 쓰기(push/PR/worktree 삭제)는 명시 승인 후에만.
최종 응답은 한국어 합쇼체.
```
