# Phase 00. 기준선 고정과 리팩터링 보호선 설정

## 목표

코드를 옮기기 전에 현재 동작 기준선을 고정합니다. 이 페이즈에서는 코드 변경을 하지 않습니다. 목적은 “어디까지가 순수 이동이고, 어디서부터 동작 변경인지”를 구분할 수 있게 만드는 것입니다.

## 작업 브랜치 생성

```bash
git checkout main
git pull --ff-only
git checkout -b refactor/bot-tree-consolidation
```

## 기준 테스트

```bash
go test ./...
go vet ./...
```

프로젝트에서 lint가 이미 CI에 포함되어 있다면 같이 실행합니다.

```bash
golangci-lint run ./...
```

저장소 responsibility gate도 먼저 실행합니다.

```bash
scripts/check-responsibility-gate.sh
```

## 기준 파일 존재 확인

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
  test -f "$f" || { echo "missing baseline file: $f"; exit 1; }
done
```

## 현재 의존 검색

```bash
rg -n "withDetachedTimeout|withoutCancelWithRequestDeadlineValue" internal/bot
rg -n "sendLoggedFailureReply" internal/bot
rg -n "captureTaskQueue" internal/bot
rg -n "IncomingMessage|ReplyCommand|MarkdownReplyCommand" internal/bot

rg -n "commandRouter|commandHandlers|enqueueCommandJob|commandLockTimeout" internal/bot

rg -n "newInMemoryUserLocker|NewValkeyUserLocker|ValkeyUserLocker|userLockScope|acquireUserLock" internal

rg -n "serviceProfileRuntime|serviceSessionRuntime|serviceSimRuntime|serviceAnswerRuntime|newAdminchatController" internal/bot
```

## 기준선 저장

```bash
mkdir -p .tmp/refactor-baseline

git rev-parse HEAD > .tmp/refactor-baseline/head.txt
find internal/bot -maxdepth 2 -type f | sort > .tmp/refactor-baseline/internal-bot-files.txt

git status --short
```

`git status --short`는 비어 있어야 합니다.

## 완료 기준

```bash
go test ./...
go vet ./...
scripts/check-responsibility-gate.sh
git status --short
```

모두 통과하고 working tree가 깨끗하면 Phase 01로 넘어갑니다.
