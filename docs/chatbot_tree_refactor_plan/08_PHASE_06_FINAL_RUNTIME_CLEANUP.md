# Phase 06. `service_runtime.go` 최종 정리

## 목표

앞선 페이즈에서 유틸, user lock, command, adapter를 옮겼다면 `service_runtime.go`는 메시지 runtime 흐름만 남아야 합니다.

최종적으로 `service_runtime.go`에 남길 책임은 아래입니다.

```text
Close()
HandleIncoming()
isPlainImageMessage()
logIncomingMessage()
image incoming routing
ask usage command
ask command
resolveActiveSessionUnderLock()
acquireAskLockForMutation()
observeIgnoredCommand()
```

## 제거되어야 하는 책임

```text
memory command handler
user lock acquire/reject 구현
command job helper
command lock timeout 계산
transport alias
context helper
공통 실패 응답 helper
```

## 검색 검증

아래 명령이 결과를 내면 아직 정리가 덜 된 것입니다.

```bash
rg -n "handleMemoryToggle|handleMemoryOnCommand|handleMemoryOffCommand" internal/bot/service_runtime.go
rg -n "func \(s \*Service\) acquireUserLock|func \(s \*Service\) rejectUserLockFailure" internal/bot/service_runtime.go
rg -n "commandLockTimeout|maxCommandJobTimeout|enqueueCommandJob" internal/bot/service_runtime.go
rg -n "captureTaskQueue|IncomingMessage =|ReplyCommand =|MarkdownReplyCommand =" internal/bot/service_runtime.go
rg -n "withDetachedTimeout|withoutCancelWithRequestDeadlineValue|sendLoggedFailureReply" internal/bot/service_runtime.go
```

## 남아도 되는 검색 결과

아래는 `service_runtime.go`에 남아도 됩니다.

```bash
rg -n "resolveActiveSessionUnderLock|acquireAskLockForMutation|newCommandRouter|handleIncomingAttachedImage|handleIncomingReferencedImage" internal/bot/service_runtime.go
```

이 함수들은 runtime entrypoint와 ask/session/image 흐름에 직접 연결됩니다.

## `HandleIncoming` 순서 유지

`HandleIncoming`의 처리 순서는 바꾸지 않습니다.

```text
1. nil/empty message guard
2. member identity event 처리
3. attached image 처리
4. referenced image 처리
5. parse command
6. messageContext 생성
7. incoming log
8. accepted command guard
9. observed image command 처리
10. command router dispatch
11. ignored command metric
```

이 순서를 바꾸면 이벤트, 이미지, 일반 command 사이의 우선순위가 달라질 수 있습니다.

## `askCommandController.handleAskCommand` 유지 불변식

아래 순서를 바꾸지 않습니다.

```text
1. banned user reject
2. active session resolve
3. ask user lock acquire
4. accepted metric observe
5. enqueue command job
6. queue full이면 release 후 failure reply
```

## 검증

```bash
gofmt -w internal/bot/service_runtime.go

go test ./internal/bot/...
go test ./...
scripts/check-responsibility-gate.sh
```

## 최종 파일 부재 확인

```bash
for f in \
  internal/bot/contextutil.go \
  internal/bot/error_reply.go \
  internal/bot/capture_queue.go \
  internal/bot/transport_contract.go \
  internal/bot/command_router.go \
  internal/bot/command_jobs.go \
  internal/bot/command_lock.go \
  internal/bot/user_lock.go \
  internal/bot/user_lock_memory.go \
  internal/bot/user_lock_valkey.go \
  internal/bot/service_user_lock.go \
  internal/bot/controllers.go \
  internal/bot/profile_runtime_adapter.go \
  internal/bot/session_runtime_adapter.go \
  internal/bot/sim_runtime_adapter.go \
  internal/bot/answer_runtime_adapter.go \
  internal/bot/adminchat_adapter.go \
  internal/bot/hangang_handler.go \
  internal/bot/convert_handler.go \
  internal/bot/member_identity_handler.go
do
  test ! -f "$f" || { echo "forbidden file still exists: $f"; exit 1; }
done
```

## 최종 파일 존재 확인

```bash
for f in \
  internal/bot/service_utils.go \
  internal/bot/service_userlock.go \
  internal/bot/command_dispatch.go \
  internal/bot/service_adapters.go \
  internal/bot/service_runtime_adapters.go \
  internal/bot/member_identity_events.go
do
  test -f "$f" || { echo "required file missing: $f"; exit 1; }
done
```
