# `service_adapters.go` layout template

`service_adapters.go`에는 얇은 command/handler adapter만 넣습니다.

## Import block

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

## Section order

```text
1. controller marker structs
2. adminchat type aliases
3. adminchat meta conversion
4. adminchat controller factory
5. admin command handler
6. hangang command handler
7. convert command handler
8. memory command handler
```

## Source files to paste from

```text
internal/bot/controllers.go
internal/bot/adminchat_adapter.go
internal/bot/hangang_handler.go
internal/bot/convert_handler.go
internal/bot/service_runtime.go, memoryCommandController methods only
```

## Do not include

```text
answer/profile/session/sim runtime adapters
law_adapter.go
draw_adapter.go
image_adapter.go
chatstats_adapter.go
iris_adapter.go
member_identity_events.go
```
