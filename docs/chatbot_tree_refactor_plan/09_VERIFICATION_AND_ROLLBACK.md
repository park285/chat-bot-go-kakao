# Verification and Rollback

## 전체 검증 명령

최종 PR에서는 아래 순서대로 실행합니다.

```bash
gofmt -w internal/bot internal/app

go test ./internal/bot/...
go test ./internal/app/...
go test ./...

go vet ./...
scripts/check-responsibility-gate.sh
```

lint를 사용하는 환경이면 추가합니다.

```bash
golangci-lint run ./...
```

## 제공 스크립트 실행

이 문서 세트에 포함된 검증 스크립트를 저장소 루트에 복사한 뒤 실행합니다.

```bash
cp scripts/verify_bot_tree_refactor.sh ./scripts/verify_bot_tree_refactor.sh
chmod +x ./scripts/verify_bot_tree_refactor.sh
./scripts/verify_bot_tree_refactor.sh
```

## 최종 forbidden file 체크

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

## 최종 required file 체크

```bash
for f in \
  internal/bot/service_utils.go \
  internal/bot/service_userlock.go \
  internal/bot/command_dispatch.go \
  internal/bot/service_adapters.go \
  internal/bot/service_runtime_adapters.go \
  internal/bot/member_identity_events.go \
  internal/bot/userlock/userlock.go \
  internal/bot/userlock/memory.go \
  internal/bot/userlock/valkey.go
do
  test -f "$f" || { echo "required file missing: $f"; exit 1; }
done
```

## semantic 검색 체크

```bash
# bot 루트 wrapper 제거 확인
rg -n "newInMemoryUserLocker|NewValkeyUserLocker|ValkeyUserLocker" internal && exit 1 || true

# service_runtime.go에 남으면 안 되는 책임
rg -n "handleMemoryToggle|handleMemoryOnCommand|handleMemoryOffCommand" internal/bot/service_runtime.go && exit 1 || true
rg -n "func \(s \*Service\) acquireUserLock|func \(s \*Service\) rejectUserLockFailure" internal/bot/service_runtime.go && exit 1 || true
rg -n "commandLockTimeout|maxCommandJobTimeout|enqueueCommandJob" internal/bot/service_runtime.go && exit 1 || true

# adapter 위치 확인
rg -n "serviceAnswerRuntime|serviceProfileRuntime|serviceSessionRuntime|serviceSimRuntime" internal/bot/service_runtime_adapters.go
rg -n "newAdminchatController|handleHangangCommand|handleConvertCommand|handleMemoryToggle" internal/bot/service_adapters.go
```

## responsibility gate가 실패할 때

### 1. `service_runtime_adapters.go`가 400줄을 넘는 경우

절대 gate limit을 올리지 마세요. 파일을 아래처럼 다시 나눕니다.

```text
service_answer_profile_adapters.go
  serviceAnswerRuntime
  serviceProfileRuntime

service_session_sim_adapters.go
  serviceSessionRuntime
  serviceSimRuntime
```

### 2. `service_adapters.go`가 400줄을 넘는 경우

아래처럼 분리합니다.

```text
service_command_adapters.go
  hangang
  convert
  memory command

service_admin_adapter.go
  adminchat adapter
```

### 3. methods per receiver type가 실패하는 경우

이 리팩터링 때문인지 확인합니다. 단순 파일 이동으로는 receiver method count가 증가하지 않아야 합니다. 실패한다면 기존에도 잠재 실패였거나, 같은 receiver에 새 메서드를 추가한 것입니다. 이 작업에서는 새 동작 메서드를 만들지 말고 기존 메서드 이동만 해야 합니다.

## 롤백 전략

### 페이즈 단위 롤백

각 페이즈 문서의 롤백 명령을 사용합니다.

### 전체 롤백

```bash
git checkout main -- internal/bot internal/app
```

또는 작업 브랜치를 버립니다.

```bash
git checkout main
git branch -D refactor/bot-tree-consolidation
```

## PR 검토 기준

리뷰어가 확인할 핵심은 아래입니다.

```text
1. move-only diff인지
2. 기존 함수 시그니처가 유지되었는지
3. lock key format이 유지되었는지
4. commandHandlers map이 변경되지 않았는지
5. HandleIncoming 순서가 변경되지 않았는지
6. responsibility gate가 통과하는지
7. wrapper 제거 후 app import가 userlock 하위 패키지를 직접 보는지
```
