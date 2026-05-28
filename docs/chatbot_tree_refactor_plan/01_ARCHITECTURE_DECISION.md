# Architecture Decision: `internal/bot` 트리 정리 기준

## 문제 정의

현재 `internal/bot` 루트는 기능 자체보다 “연결 코드”가 여러 작은 파일로 흩어져 있는 상태입니다. 파일 수가 많다는 것 자체보다 더 큰 문제는, 파일명이 실제 책임 경계를 정확히 말하지 못한다는 점입니다.

대표적인 혼재는 다음과 같습니다.

```text
작은 유틸 파일 산재
  contextutil.go
  error_reply.go
  capture_queue.go
  transport_contract.go

command 흐름 산재
  command_router.go
  command_jobs.go
  command_lock.go

user lock 중복 wrapper
  user_lock.go
  user_lock_memory.go
  user_lock_valkey.go
  service_user_lock.go
  userlock/

adapter glue 산재
  profile_runtime_adapter.go
  session_runtime_adapter.go
  sim_runtime_adapter.go
  answer_runtime_adapter.go
  adminchat_adapter.go
  hangang_handler.go
  convert_handler.go
```

## 중요한 제약: responsibility gate

저장소에는 `scripts/check-responsibility-gate.sh`가 있으며 기본 제한은 다음과 같습니다.

```text
production file lines <= 400
test file lines <= 400
funcs per production file <= 40
methods per receiver type <= 40
struct fields <= 45, 일부 allowlist 제외
function spans <= 180 lines
```

이 제약 때문에 “소형 adapter 전부를 `service_adapters.go` 하나에 통합”하는 계획은 최적이 아닙니다. answer/profile/session/sim/adminchat/hangang/convert/memory command/controller marker를 모두 하나로 합치면 400줄 제한을 넘거나, 추후 1~2개 메서드 추가만으로 gate가 깨질 가능성이 큽니다.

따라서 최종 구조는 adapter를 두 파일로 나눕니다.

```text
service_adapters.go
  얇은 command/handler adapter
  controller marker structs
  adminchat glue
  hangang command
  convert command
  memory command

service_runtime_adapters.go
  하위 package Runtime interface 구현체
  serviceAnswerRuntime
  serviceProfileRuntime
  serviceSessionRuntime
  serviceSimRuntime
```

## 포함/제외 매트릭스

| 대상 | 처리 | 이유 |
|---|---|---|
| `contextutil.go` | `service_utils.go`로 병합 | context helper 2개뿐인 유틸 |
| `error_reply.go` | `service_utils.go`로 병합 | 공통 실패 응답 helper |
| `capture_queue.go` | `service_utils.go`로 병합 | 작은 queue interface |
| `transport_contract.go` | `service_utils.go`로 병합 | type alias 묶음 |
| `command_router.go` | `command_dispatch.go`로 병합 | command kind dispatch의 본체 |
| `command_jobs.go` | `command_dispatch.go`로 병합 | dispatch 이후 async 실행 흐름 |
| `command_lock.go` | `command_dispatch.go`로 병합 | command queue 기반 lock TTL 계산 |
| `user_lock.go` | `service_userlock.go`로 병합 | bot-specific lock key policy |
| `service_user_lock.go` | `service_userlock.go`로 병합 | lock reject/log/release 처리 |
| `user_lock_memory.go` | 삭제 | `userlock.NewInMemoryLocker()` 직접 사용 |
| `user_lock_valkey.go` | 삭제 | `userlock.NewValkeyLocker()` 직접 사용 |
| `profile_runtime_adapter.go` | `service_runtime_adapters.go`로 병합 | runtime interface adapter |
| `session_runtime_adapter.go` | `service_runtime_adapters.go`로 병합 | runtime interface adapter |
| `sim_runtime_adapter.go` | `service_runtime_adapters.go`로 병합 | runtime interface adapter |
| `answer_runtime_adapter.go` | `service_runtime_adapters.go`로 병합 | runtime interface adapter |
| `adminchat_adapter.go` | `service_adapters.go`로 병합 | command/admin glue |
| `hangang_handler.go` | `service_adapters.go`로 병합 | 얇은 command handler |
| `convert_handler.go` | `service_adapters.go`로 병합 | 얇은 command handler |
| memory command handlers | `service_adapters.go`로 이동 | command handler 성격 |
| `member_identity_handler.go` | `member_identity_events.go`로 rename | adapter가 아니라 이벤트 처리 |
| `law_adapter.go` | 유지 | 크고 복잡한 law package boundary |
| `draw_adapter.go` | 유지 | image/draw 도메인 boundary |
| `image_adapter.go` | 유지 | image 도메인 boundary |
| `chatstats_adapter.go` | 유지 | analytics 도메인 boundary |
| `iris_adapter.go` | 유지 | transport/client boundary |

## 최종 책임 경계

```text
service.go
  Service 생성과 dependency validation

service_deps.go
  Service dependency group 생성

service_runtime.go
  외부 메시지 entrypoint와 ask/image runtime flow

service_utils.go
  bot 패키지 내부 공통 유틸/alias

service_userlock.go
  bot-specific lock key 정책과 lock acquire/release/reject

command_dispatch.go
  command routing, async command job, command lock timeout

service_adapters.go
  얇은 command/handler adapter glue

service_runtime_adapters.go
  하위 패키지 Runtime interface adapter glue

member_identity_events.go
  member nickname/profile event 처리

userlock/
  user lock의 순수 계약과 구현
```

## 성공 기준

아래 조건이 모두 참이면 이 구조 정리는 완료된 것으로 봅니다.

```bash
go test ./...
go vet ./...
scripts/check-responsibility-gate.sh

rg -n "newInMemoryUserLocker|NewValkeyUserLocker|ValkeyUserLocker" internal
rg -n "command_router.go|command_jobs.go|command_lock.go|contextutil.go|error_reply.go|capture_queue.go|transport_contract.go" .
```

첫 번째 `rg`는 결과가 없어야 합니다. 두 번째 `rg`도 문서/계획 파일을 제외하면 결과가 없어야 합니다.
