# `service_runtime_adapters.go` layout template

`service_runtime_adapters.go`에는 하위 패키지 Runtime interface 구현체만 넣습니다.

## Import block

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

## Section order

```text
1. serviceAnswerRuntime
2. answerDepsVal
3. answer runtime compile assertion
4. serviceProfileRuntime
5. profileDepsVal
6. profile runtime compile assertion
7. serviceSessionRuntime
8. sessionCmdDeps
9. serviceSimRuntime
10. simDepsVal
11. sim runtime compile assertion
```

## Source files to paste from

```text
internal/bot/answer_runtime_adapter.go
internal/bot/profile_runtime_adapter.go
internal/bot/session_runtime_adapter.go
internal/bot/sim_runtime_adapter.go
```

## Keep compile assertions

```go
var _ answer.Runtime = serviceAnswerRuntime{}
var _ profile.Runtime = serviceProfileRuntime{}
var _ sim.Runtime = serviceSimRuntime{}
```

`sessioncmd.Runtime` assertion은 기존 파일에 없으므로 새로 추가하지 않아도 됩니다. 추가하고 싶다면 별도 behavior-neutral PR에서 처리합니다.
