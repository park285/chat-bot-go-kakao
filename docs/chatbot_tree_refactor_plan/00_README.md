# chat-bot-go-kakao `internal/bot` 트리 정리 실행 문서 세트

이 문서 세트는 `chat-bot-go-kakao`의 `internal/bot` 루트에 산재한 소형 유틸, user lock wrapper, command dispatch, service adapter glue를 안전하게 정리하기 위한 페이즈별 작업문서입니다.

기준 스냅샷은 대화 중 확인한 `main` 계열 파일 구조이며, 핵심 파일들은 다음 책임을 가지고 있었습니다.

- `service.go`: `Service` 생성, dependency validation, build
- `service_deps.go`: `serviceCoreDeps`, `serviceAsyncDeps`, `serviceFeatureDeps`, `serviceSessionDeps`, `serviceRuntimeConfig`
- `service_runtime.go`: `HandleIncoming`, ask flow, image incoming flow, memory command 일부, user lock 일부
- `command_router.go`, `command_jobs.go`, `command_lock.go`: command dispatch, async job, lock timeout
- `user_lock.go`, `user_lock_memory.go`, `user_lock_valkey.go`, `service_user_lock.go`: bot-specific lock policy와 wrapper 혼재
- `contextutil.go`, `error_reply.go`, `capture_queue.go`, `transport_contract.go`: 작은 유틸/alias 산재
- `profile_runtime_adapter.go`, `session_runtime_adapter.go`, `sim_runtime_adapter.go`, `answer_runtime_adapter.go`, `adminchat_adapter.go`, `hangang_handler.go`, `convert_handler.go`: service adapter/handler glue 산재
- `member_identity_handler.go`: 단순 adapter가 아니라 이벤트 처리 도메인 로직

## 이 문서 세트의 최종 결론

초기 아이디어처럼 모든 runtime adapter를 `service_adapters.go` 하나에 몰아넣으면 현재 저장소의 responsibility gate를 깨뜨릴 가능성이 큽니다. 저장소의 `scripts/check-responsibility-gate.sh`는 기본적으로 production Go 파일 400줄 제한, 파일당 함수 40개 제한, 함수 180줄 제한을 검사합니다. 따라서 “하나로 합치기”가 아니라 “책임이 같은 범위끼리, gate를 넘지 않는 크기로 합치기”가 최적입니다.

최종 트리는 아래가 목표입니다.

```text
internal/bot/
  service.go
  service_deps.go
  service_options.go
  service_options_defaults.go
  service_runtime.go

  service_utils.go
  service_userlock.go
  command_dispatch.go
  service_adapters.go
  service_runtime_adapters.go
  member_identity_events.go

  userlock/
    userlock.go
    memory.go
    valkey.go
```

`service_adapters.go`와 `service_runtime_adapters.go`를 둘로 나누는 것이 이 계획의 핵심 최적화입니다.

- `service_adapters.go`: controller marker, adminchat, hangang, convert, memory command처럼 얇은 command/adapter glue
- `service_runtime_adapters.go`: answer/profile/session/sim runtime interface adapter

이렇게 나누면 adapter 산재 문제를 해결하면서도 400줄 책임 게이트를 지킬 수 있습니다.

## 권장 PR 분할

```text
PR 1. service_utils.go 통합
PR 2. userlock 경계 정리
PR 3. command_dispatch.go 통합
PR 4. service_adapters.go + service_runtime_adapters.go 통합
PR 5. member_identity rename + 최종 runtime cleanup
```

각 PR은 반드시 독립적으로 `go test ./...`가 통과해야 합니다. 중간 상태에서 컴파일이 깨지는 대형 PR은 피해야 합니다.

## 파일 목록

```text
00_README.md
01_ARCHITECTURE_DECISION.md
02_PHASE_00_BASELINE.md
03_PHASE_01_SERVICE_UTILS.md
04_PHASE_02_USERLOCK_BOUNDARY.md
05_PHASE_03_COMMAND_DISPATCH.md
06_PHASE_04_ADAPTERS_SPLIT.md
07_PHASE_05_MEMBER_IDENTITY.md
08_PHASE_06_FINAL_RUNTIME_CLEANUP.md
09_VERIFICATION_AND_ROLLBACK.md
10_REVIEW_CHECKLIST.md
patch_templates/service_utils.go
patch_templates/service_userlock.go
patch_templates/service_adapters_layout.md
patch_templates/service_runtime_adapters_layout.md
scripts/verify_bot_tree_refactor.sh
manifest.json
```

## 실행 원칙

1. 동작 변경을 하지 않습니다. 이 작업은 구조 정리입니다.
2. 파일 이동과 wrapper 제거를 한 페이즈 안에서 섞지 않습니다.
3. 하위 패키지에 이미 존재하는 구현은 bot 루트에서 다시 감싸지 않습니다.
4. `member_identity`는 adapter가 아니므로 adapter 통합 파일에 넣지 않습니다.
5. `law_adapter.go`, `draw_adapter.go`, `image_adapter.go`, `chatstats_adapter.go`, `iris_adapter.go`는 이번 범위에서 제외합니다. 크기와 책임이 다르기 때문입니다.
6. 각 페이즈마다 `go test ./...`를 실행합니다.
7. 마지막에 `scripts/check-responsibility-gate.sh`를 실행합니다.
