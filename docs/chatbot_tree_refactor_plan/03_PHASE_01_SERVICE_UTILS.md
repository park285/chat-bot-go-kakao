# Phase 01. 소형 유틸 파일을 `service_utils.go`로 통합

## 목표

작은 유틸/alias 파일 4개를 하나로 합칩니다.

```text
internal/bot/contextutil.go
internal/bot/error_reply.go
internal/bot/capture_queue.go
internal/bot/transport_contract.go
```

이 네 파일은 독립 도메인 책임을 가진 파일이 아니라, bot service 내부에서 쓰는 작은 helper와 type alias입니다. 따라서 `service_utils.go`로 모아도 책임이 흐려지지 않습니다.

## 생성 파일

`patch_templates/service_utils.go`를 기준으로 `internal/bot/service_utils.go`를 생성합니다.

```bash
cp patch_templates/service_utils.go internal/bot/service_utils.go
```

또는 직접 생성하려면 아래 내용을 사용합니다.

```go
package bot

import (
	"context"
	"log/slog"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type IncomingMessage = bottypes.IncomingMessage

type IncomingMentionTarget = bottypes.IncomingMentionTarget

type MentionTarget = bottypes.MentionTarget

type ReplyCommand = bottypes.ReplyCommand

type ImageReplyCommand = draw.ImageReplyCommand

type MarkdownReplyCommand = bottypes.MarkdownReplyCommand

type managedTaskQueue interface {
	TrySubmitResult(workerpool.JobSpec) workerpool.ManagedSubmitResult
	CloseContext(context.Context) error
}

type detachedRequestDeadlineContextKey = bottypes.DetachedRequestDeadlineContextKey

func withDetachedTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	base := context.WithoutCancel(ctx)

	if timeout <= 0 {
		return base, func() {}
	}

	return context.WithTimeout(base, timeout)
}

func withoutCancelWithRequestDeadlineValue(ctx context.Context) context.Context {
	base := context.WithoutCancel(ctx)
	deadline, ok := ctx.Deadline()

	if !ok {
		return base
	}

	return context.WithValue(base, detachedRequestDeadlineContextKey{}, deadline)
}

func (s *Service) sendLoggedFailureReply(ctx context.Context, meta *messageContext, logKey, detail, messageKey, failureLog string) {
	if s.logger != nil {
		s.logger.Warn(logKey,
			slog.String("error", detail),
			slog.String("room", meta.RoomID),
		)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get(messageKey), replyPolicy{
		failureLog: failureLog,
	})
}
```

## 기존 파일 삭제

```bash
rm internal/bot/contextutil.go
rm internal/bot/error_reply.go
rm internal/bot/capture_queue.go
rm internal/bot/transport_contract.go
```

## 검증

```bash
gofmt -w internal/bot/service_utils.go

go test ./internal/bot/...
go test ./...
scripts/check-responsibility-gate.sh
```

## 검색 검증

```bash
test ! -f internal/bot/contextutil.go
test ! -f internal/bot/error_reply.go
test ! -f internal/bot/capture_queue.go
test ! -f internal/bot/transport_contract.go

rg -n "withDetachedTimeout|withoutCancelWithRequestDeadlineValue|sendLoggedFailureReply|captureTaskQueue" internal/bot
```

검색 결과는 `internal/bot/service_utils.go`와 실제 사용처만 나와야 합니다.

## 금지 변경

이 페이즈에서는 다음을 바꾸면 안 됩니다.

```text
함수명 변경
alias 공개 범위 변경
replyPolicy 동작 변경
context deadline 보존 방식 변경
```

## 롤백

```bash
git checkout -- internal/bot/contextutil.go \
  internal/bot/error_reply.go \
  internal/bot/capture_queue.go \
  internal/bot/transport_contract.go
rm -f internal/bot/service_utils.go
```
