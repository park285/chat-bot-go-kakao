# 실행 기록 — internal/bot 트리 정리

체크포인트 커밋: **`c130a03d4`** — `refactor(bot): internal/bot 루트 glue/adapter 책임별 통합`
(133 files changed, +6052 / −11738; `internal/` 만 포함, `docs/` 제외)

## 1. 실행 환경 (계획 대비 전제 변경)

이 문서 세트는 `origin/main` 스냅샷 기준으로 작성되었으나, 실제 로컬 트리는 별도의 **"전면 재설계" WIP**(미커밋 ~11k줄, 6 커밋 ahead)가 **하위 패키지 추출 방향**으로 진행 중이었다. 즉 계획(루트 내 통합)과 진행 중 작업(서브패키지 추출)이 일부 상반된 상태였다.

사용자 지시(`현재 상황을 반영해 플랜을 일부수정해서 진행 [목적성은 동일]`)에 따라, **목적(루트 glue 정리 · move-only · responsibility gate 준수)은 유지하고 계획을 현재 트리 기준으로 재도출**하여 실행했다.

- baseline: `go build/vet/test (./internal/... ./cmd/...)` green 확인 후 시작 (TDD 안전망).
- 실행 방식: phase별 opus 4.8 서브에이전트 + parent 직접 검증 (move-only 충실성·gate·green).

## 2. 실행한 통합 (move-only, 동작 변경 없음)

| 통합 결과 파일 | 원본 | 함수/줄 |
|---|---|---|
| `service_utils.go` | contextutil.go + error_reply.go + capture_queue.go + transport_contract.go | 3 / 63 |
| `service_userlock.go` | user_lock.go + service_user_lock.go + user_lock_memory.go(삭제) + user_lock_valkey.go(삭제) + service_runtime.go의 `acquireUserLock`/`rejectUserLockFailure`/lock const | 8 / 192 |
| `command_dispatch.go` | command_router.go + command_jobs.go + command_lock.go | 10 / 240 |
| `service_runtime_adapters.go` | answer_runtime_adapter.go + sim_runtime_adapter.go | 35 / 216 |
| `service_session_adapters.go` | profile_runtime_adapter.go + session_runtime_adapter.go | 13 / 103 |
| `service_adapters.go` | adminchat_adapter.go + convert_runtime_adapter.go + hangang_runtime_adapter.go + memorycmd_runtime_adapter.go + memberidentity_runtime_adapter.go | 23 / 289 |

userlock wrapper 제거에 따라 호출부 수정: `service_options_defaults.go`(`userlock.NewInMemoryLocker()` 직접 사용), `internal/app/bot_runtime.go`(`*userlock.ValkeyLocker`), `internal/app/bot_builder_image.go`(`userlock.NewValkeyLocker()`), `service_runtime_test.go`(테스트 호출 swap).

## 3. 계획 대비 변경(deviation)

1. **member_identity rename(원 Phase 05) 폐기.** 재설계가 도메인 로직을 `memberidentity/` 하위 패키지로 이미 분리하여 루트에는 thin runtime adapter만 남았다. 따라서 `member_identity_events.go`로의 rename은 무의미하며, thin glue로서 `service_adapters.go`에 흡수했다.
2. **adapter 2파일 → 3파일 분할.** responsibility gate의 **파일당 함수 40개** 제약 때문. answer(17)+sim(18)+profile(8)+session(5)=48 함수로 원안의 단일 `service_runtime_adapters.go`(answer/profile/session/sim)는 40을 초과한다. plan `09_VERIFICATION_AND_ROLLBACK.md`가 명시한 fallback 분할 구조를 채택해 `service_session_adapters.go`(profile/session)를 추가했다.
3. **rollback 명령 미사용.** 미커밋 재설계와 한 트리에 섞여 있어 `git checkout -- <file>`은 재설계 변경을 날릴 위험이 있어 사용하지 않았다(대신 phase별 green 검증으로 진행).

## 4. 검증 결과

- `go build ./internal/... ./cmd/...` green, `go vet ./internal/... ./cmd/...` green.
- `go test ./internal/... ./cmd/... -count=1` 전부 pass.
- 신규 adapter 3파일 모두 400줄·40함수 게이트 충족(위 표).
- `service_userlock.go`: lock key format(`bot:lock:...`) 3개 분기 byte-identical 보존.
- `command_dispatch.go`: `commandHandlers` 38개 엔트리, `enqueueCommandJob` lock release 순서, `commandLockTimeout` 공식, inline path 모두 보존.
- `service_runtime.go`: lock/command/adapter 책임 제거, runtime entrypoint(`HandleIncoming`, ask/image flow, `resolveActiveSessionUnderLock`, `acquireAskLockForMutation`)만 유지.

> 주의: `go build ./...`(전체)은 아래 5-2 사유로 깨진다. 검증은 `./internal/... ./cmd/...` 범위로 수행했다.

## 5. 알려진 후속 과제

1. **bot.Service 메서드 48개 (gate 40 초과).** 재설계가 만든 god-object 기존 부채로, move-only 통합으로는 해소되지 않는다(메서드 수 불변). 사용자 결정에 따라 **본격 subpackage 추출(Runtime-interface 패턴)**로 별도 진행 예정 — 응집 메서드 그룹을 하위 패키지로 옮겨 Service 메서드 수를 낮추고 루트 파일도 함께 줄인다.
2. **`patch_templates/*.go`가 빌드/게이트 오염.** 이 디렉터리의 `service_utils.go`/`service_userlock.go`는 `package bot` 선언이라 `go build ./...`를 깨고, `bot.Service` 메서드를 중복 집계해 gate 카운트를 부풀린다. 통합이 끝났으므로 stale 템플릿은 `.go` 확장자 제거 또는 삭제가 필요하다.
3. **`.claude/worktrees/agent-*` 잠긴 worktree 11개.** `scripts/check-responsibility-gate.sh`가 `.claude`를 스캔 제외하지 않아 11개 worktree를 중복 집계한다(실제 gate 결과 오염). 정리 권장.
4. **`scripts/verify_bot_tree_refactor.sh` 갱신 필요.** required_files가 `service_runtime_adapters.go`+`service_adapters.go`만 요구한다. 3파일 분할에 맞춰 `service_session_adapters.go`를 반영해야 한다.

## 6. 정리 후 루트 구성 (production)

- **통합 결과(6):** service_utils, service_userlock, command_dispatch, service_runtime_adapters, service_session_adapters, service_adapters
- **core Service(13):** service, service_deps, service_context, service_options, service_options_defaults, service_runtime, service_factories, service_interfaces, service_metrics, service_pipeline, service_reply, service_session_contracts, service_structured_outputs
- **도메인 adapter(plan 제외, 6):** law_adapter, draw_adapter, image_adapter, chatstats_adapter, iris_adapter, iris_adapter_payload
- **기타(3):** protection, image_answer_bridge, incoming_mentions
- **하위 패키지:** adminchat, answer, chatstats, cliproxy, convert, draw, hangang, image, law, memberidentity, memcapture, memorycmd, parse, profile, promptcomposer, quota, response, sanitize, sessioncmd, sim, types, userlock

> Go는 동일 package를 하위 폴더로 분리할 수 없고, 루트 adapter/glue는 `Service` 비공개 메서드에 의존하므로 그대로 subpackage로 옮길 수 없다. gate(≤400줄·≤40함수)가 파일 분할을 강제하므로, 이 규모의 `package bot`은 본질적으로 다수 파일을 갖는다. 추가 축소는 5-1의 Runtime-interface 추출로만 가능하다.
