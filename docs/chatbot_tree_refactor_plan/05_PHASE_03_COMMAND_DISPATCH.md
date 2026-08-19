# Phase 03. command router/job/lock을 `command_dispatch.go`로 통합

## 목표

command 관련 세 파일을 하나의 흐름으로 정리합니다.

```text
internal/bot/command_router.go
internal/bot/command_jobs.go
internal/bot/command_lock.go
```

이 세 파일은 서로 독립된 도메인이 아니라 하나의 command 처리 흐름입니다.

```text
ParseCommand 결과
  -> commandRouter.dispatch
  -> commandHandlers map
  -> handler 내부에서 필요 시 enqueueCommandJob
  -> commandLockTimeout으로 lock TTL 계산
```

## 생성 파일

새 파일:

```text
internal/bot/command_dispatch.go
```

import block은 아래로 시작합니다.

```go
package bot

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sim"
)
```

## 이동 순서

아래 순서 그대로 붙입니다.

```text
1. type commandHandler
2. type commandRouter
3. newCommandRouter()
4. commandRouter.dispatch()
5. commandHandlers map
6. type inlineCommandJobsContextKey
7. withInlineCommandJobs()
8. enqueueCommandJob()
9. inlineCommandJobs()
10. releaseCommandLock()
11. askLockTimeout()
12. imageLockTimeout()
13. commandLockTimeout()
14. maxCommandJobTimeout()
```

이 순서는 리뷰를 쉽게 하기 위한 순서입니다. 먼저 “무엇을 실행할지”가 나오고, 그 다음 “어떻게 비동기로 실행할지”, 마지막에 “lock TTL을 어떻게 계산할지”가 나옵니다.

## 기존 파일 삭제

```bash
rm internal/bot/command_router.go
rm internal/bot/command_jobs.go
rm internal/bot/command_lock.go
```

## 반드시 유지해야 하는 불변식

### 1. `commandHandlers` map의 key와 handler를 바꾸지 않습니다.

이 페이즈는 dispatch 구조 정리이지 command 정책 변경이 아닙니다.

금지 예시:

```text
CommandAskImage를 imageController가 아닌 다른 controller로 이동
CommandReset을 sessionController가 아닌 다른 controller로 이동
CommandSessionLoad handler 이름 변경
```

### 2. `enqueueCommandJob`의 lock release 순서를 바꾸지 않습니다.

기존 순서:

```go
result := s.commandPool.TrySubmitResult(workerpool.JobSpec{
	Context: ctx,
	Run: func(jobCtx context.Context) {
		run(jobCtx, jobMeta)
	},
	Finalize: finalize,
})
if !result.Accepted && !result.FinalizerClaimed {
	finalize(ctx, workerpool.JobOutcomeRejected)
}
```

`Accepted`와 `FinalizerClaimed`를 함께 확인해야 queue 거절 시 callback ownership이 정확히 한 곳에 남습니다.

### 3. inline command job 동작을 바꾸지 않습니다.

테스트에서 inline mode를 쓰는 경우가 있으므로 다음 흐름을 유지합니다.

```go
if s.inlineCommandJobs || inlineCommandJobs(ctx) {
	defer releaseCommandLock(release)
	run(jobCtx, jobMeta)
	return true
}
```

### 4. lock timeout 계산식을 바꾸지 않습니다.

```go
queuedBatches := (queueSize + workers - 1) / workers
return time.Duration(queuedBatches+2)*max(jobTimeout, maxJobTimeout) + userLockSlack
```

이 식은 queue에 밀린 작업까지 고려해 lock TTL을 계산합니다.

## 검증

```bash
gofmt -w internal/bot/command_dispatch.go

go test ./internal/bot/...
go test ./...
scripts/check-responsibility-gate.sh
```

## 검색 검증

```bash
test ! -f internal/bot/command_router.go
test ! -f internal/bot/command_jobs.go
test ! -f internal/bot/command_lock.go

rg -n "commandRouter|commandHandlers|enqueueCommandJob|commandLockTimeout|maxCommandJobTimeout" internal/bot
```

결과는 `internal/bot/command_dispatch.go`와 실제 사용처만 나와야 합니다.

## 롤백

```bash
git checkout -- \
  internal/bot/command_router.go \
  internal/bot/command_jobs.go \
  internal/bot/command_lock.go
rm -f internal/bot/command_dispatch.go
```
