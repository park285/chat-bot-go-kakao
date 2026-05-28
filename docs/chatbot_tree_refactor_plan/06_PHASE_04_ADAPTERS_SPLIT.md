# Phase 04. adapter glue를 두 파일로 최적 통합

## 목표

runtime adapter와 얇은 command handler를 정리합니다. 단, 하나의 `service_adapters.go`에 전부 몰아넣지 않습니다. 현재 저장소의 responsibility gate를 지키기 위해 두 파일로 나눕니다.

```text
internal/bot/service_adapters.go
internal/bot/service_runtime_adapters.go
```

## 왜 두 파일인가

초기 목표였던 “소형 runtime adapter 전부를 `service_adapters.go` 하나로 통합”은 직관적으로는 좋아 보이지만, 실제로는 위험합니다.

합치려는 파일들의 대략적 크기는 다음과 같습니다.

```text
answer_runtime_adapter.go    약 116줄
sim_runtime_adapter.go       약 109줄
profile_runtime_adapter.go   약 61줄
session_runtime_adapter.go   약 47줄
adminchat_adapter.go         약 68줄
hangang_handler.go           약 32줄
convert_handler.go           약 35줄
memory command handlers      약 50줄 이상
controllers.go               약 17줄
```

모두 하나로 넣으면 400줄 책임 게이트를 넘거나, 다음 기능 추가 때 바로 gate가 깨질 가능성이 큽니다. 따라서 다음처럼 분리합니다.

```text
service_runtime_adapters.go
  serviceAnswerRuntime
  serviceProfileRuntime
  serviceSessionRuntime
  serviceSimRuntime

service_adapters.go
  controller marker structs
  adminchat adapter
  hangang handler
  convert handler
  memory command handler
```

## 04-A. `service_runtime_adapters.go` 생성

대상 파일:

```text
internal/bot/answer_runtime_adapter.go
internal/bot/profile_runtime_adapter.go
internal/bot/session_runtime_adapter.go
internal/bot/sim_runtime_adapter.go
```

새 파일:

```text
internal/bot/service_runtime_adapters.go
```

권장 import block:

```go
package bot

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sim"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)
```

이동 순서:

```text
1. serviceAnswerRuntime
2. answerDepsVal()
3. var _ answer.Runtime = serviceAnswerRuntime{}
4. serviceProfileRuntime
5. profileDepsVal()
6. var _ profile.Runtime = serviceProfileRuntime{}
7. serviceSessionRuntime
8. sessionCmdDeps()
9. serviceSimRuntime
10. simDepsVal()
11. var _ sim.Runtime = serviceSimRuntime{}
```

## 04-B. `service_adapters.go` 생성

대상 파일:

```text
internal/bot/controllers.go
internal/bot/adminchat_adapter.go
internal/bot/hangang_handler.go
internal/bot/convert_handler.go
```

추가 이동 대상:

```text
service_runtime.go 안의 memoryCommandController methods
```

새 파일:

```text
internal/bot/service_adapters.go
```

권장 import block:

```go
package bot

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
)
```

이동 순서:

```text
1. controller marker structs
2. adminchat type aliases
3. adminchatMetaFromMessageContext()
4. newAdminchatController()
5. messageContextFromAdminchatMeta()
6. adminController.handleAdminCommand()
7. hangangController.handleHangangCommand()
8. hangangController.sendHangangError()
9. convertController.handleConvertTipCommand()
10. convertController.handleConvertCommand()
11. memoryCommandController.handleMemoryOffCommand()
12. memoryCommandController.handleMemoryOnCommand()
13. memoryCommandController.handleMemoryToggle()
```

`memoryCommandController.handleMemoryToggle()`는 `slog`를 쓰므로 `log/slog` import가 필요합니다.

## 04-C. 기존 파일 삭제

```bash
rm internal/bot/controllers.go
rm internal/bot/answer_runtime_adapter.go
rm internal/bot/profile_runtime_adapter.go
rm internal/bot/session_runtime_adapter.go
rm internal/bot/sim_runtime_adapter.go
rm internal/bot/adminchat_adapter.go
rm internal/bot/hangang_handler.go
rm internal/bot/convert_handler.go
```

## 04-D. `service_runtime.go`에서 제거할 memory command methods

아래 함수들은 `service_adapters.go`로 이동합니다.

```go
func (s memoryCommandController) handleMemoryOffCommand(...)
func (s memoryCommandController) handleMemoryOnCommand(...)
func (s memoryCommandController) handleMemoryToggle(...)
```

## 유지해야 할 파일

아래 adapter들은 이번 통합 대상이 아닙니다.

```text
internal/bot/law_adapter.go
internal/bot/draw_adapter.go
internal/bot/image_adapter.go
internal/bot/chatstats_adapter.go
internal/bot/iris_adapter.go
```

이 파일들은 단순 runtime glue가 아니라 각 도메인 경계와 더 깊게 묶여 있습니다. 특히 `law_adapter.go`는 law package dependency mapping과 law meta 변환, answer finalization까지 포함하므로 이번 범위에 넣지 않습니다.

## 검증

```bash
gofmt -w \
  internal/bot/service_adapters.go \
  internal/bot/service_runtime_adapters.go \
  internal/bot/service_runtime.go

go test ./internal/bot/...
go test ./...
scripts/check-responsibility-gate.sh
```

## 검색 검증

```bash
rg -n "serviceAnswerRuntime|serviceProfileRuntime|serviceSessionRuntime|serviceSimRuntime" internal/bot
```

결과는 `internal/bot/service_runtime_adapters.go`에 집중되어야 합니다.

```bash
rg -n "newAdminchatController|handleHangangCommand|handleConvertCommand|handleMemoryToggle" internal/bot
```

결과는 `internal/bot/service_adapters.go`와 실제 호출부만 나와야 합니다.

```bash
rg -n "handleMemoryToggle" internal/bot/service_runtime.go
```

결과가 없어야 합니다.

## 책임 게이트 사전 점검

```bash
wc -l internal/bot/service_adapters.go internal/bot/service_runtime_adapters.go
```

각 파일은 400줄 미만이어야 합니다.

## 롤백

```bash
git checkout -- \
  internal/bot/controllers.go \
  internal/bot/answer_runtime_adapter.go \
  internal/bot/profile_runtime_adapter.go \
  internal/bot/session_runtime_adapter.go \
  internal/bot/sim_runtime_adapter.go \
  internal/bot/adminchat_adapter.go \
  internal/bot/hangang_handler.go \
  internal/bot/convert_handler.go \
  internal/bot/service_runtime.go

rm -f internal/bot/service_adapters.go internal/bot/service_runtime_adapters.go
```
