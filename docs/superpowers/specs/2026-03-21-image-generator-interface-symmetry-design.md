# ImageGenerator Interface Symmetry Refactoring

## Problem

`generator`와 `ImageGenerator` 인터페이스 시그니처가 비대칭:

```go
// generator — request struct 사용
type generator interface {
    Complete(ctx context.Context, req cliproxy.CompletionRequest) (string, error)
}

// ImageGenerator — 개별 파라미터 나열
type ImageGenerator interface {
    CompleteWithImage(ctx context.Context, messages []cliproxy.Message, imageData []byte, mimeType string) (string, error)
}
```

## Goal

`ImageGenerator`에 request struct를 도입하여 `generator`와 동일한 패턴으로 통일.
Provider 교체나 `cliproxy.Message` 의존 제거는 범위 밖.

## Design

### Request struct (`bot/service.go`)

```go
// ImageCompletionRequest는 이미지 포함 멀티모달 완성 요청을 나타낸다.
type ImageCompletionRequest struct {
    Messages  []cliproxy.Message
    ImageData []byte
    MIMEType  string
}
```

`CompletionRequest`는 cliproxy 고유 필드(`CacheKey`, `AllowWebSearch`)가 있어 provider 측 소속이 적합하고,
`ImageCompletionRequest`는 provider-agnostic 필드만 있어 consumer 측(bot) 소속이 적합하다.

### Interface change (`bot/service.go`)

```go
type ImageGenerator interface {
    CompleteWithImage(ctx context.Context, req ImageCompletionRequest) (string, error)
}
```

### Implementation change (`gemini/vision.go`)

```go
import "github.com/kapu/chat-bot-go-kakao/internal/bot"

func (c *Client) CompleteWithImage(ctx context.Context, req bot.ImageCompletionRequest) (string, error) {
    // req.Messages, req.ImageData, req.MIMEType 사용
}
```

`gemini` -> `bot` import 추가. `bot` -> `gemini` 경로 없으므로 cycle 없음.

### Call site change (`bot/image_handler.go`)

```go
return s.imageGen.CompleteWithImage(ctx, ImageCompletionRequest{
    Messages:  messages,
    ImageData: result.Data,
    MIMEType:  result.MIMEType,
})
```

### Import graph

```
Before: gemini -> cliproxy <- bot
After:  gemini -> cliproxy <- bot
        gemini -> bot (new, no cycle)
```

## Affected files

| File | Change |
|------|--------|
| `internal/bot/service.go` | struct 정의 + interface 시그니처 |
| `internal/bot/image_handler.go` | 호출부 struct literal 전환 |
| `internal/gemini/vision.go` | 메서드 시그니처 + bot import + 필드 참조 |
| `internal/bot/image_handler_test.go` | stub 시그니처 + 호출부 |
| `internal/gemini/vision_test.go` | 호출부 struct literal 전환 |

## Out of scope

- `cliproxy.Message` 의존 제거 (option C)
- Provider 교체 대비 추상화 (option A)
- `generator` + `ImageGenerator` 인터페이스 합치기
