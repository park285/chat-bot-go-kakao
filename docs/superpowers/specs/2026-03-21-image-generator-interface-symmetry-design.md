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

### Request struct (`cliproxy/client.go`)

```go
// ImageCompletionRequest는 이미지 포함 멀티모달 완성 요청을 나타낸다.
type ImageCompletionRequest struct {
    Messages  []Message
    ImageData []byte
    MIMEType  string
}
```

`CompletionRequest`와 나란히 `cliproxy` 패키지에 배치.
초기 설계에서는 consumer 측(bot)에 두려 했으나,
`bot` -> `admin` -> `memory` -> `gemini` 전이 경로로 인해
`gemini`가 `bot`을 import하면 cycle 발생. 두 패키지 모두 이미 `cliproxy`를 import하므로
import 그래프 변경 없이 해결.

### Interface change (`bot/service.go`)

```go
type ImageGenerator interface {
    CompleteWithImage(ctx context.Context, req cliproxy.ImageCompletionRequest) (string, error)
}
```

### Implementation change (`gemini/vision.go`)

```go
func (c *Client) CompleteWithImage(ctx context.Context, req cliproxy.ImageCompletionRequest) (string, error) {
    // req.Messages, req.ImageData, req.MIMEType 사용
}
```

import 변경 없음 (gemini는 이미 cliproxy import 중).

### Call site change (`bot/image_handler.go`)

```go
return s.imageGen.CompleteWithImage(ctx, cliproxy.ImageCompletionRequest{
    Messages:  messages,
    ImageData: result.Data,
    MIMEType:  result.MIMEType,
})
```

### Import graph

```
Before: gemini -> cliproxy <- bot
After:  gemini -> cliproxy <- bot  (변경 없음)
```

## Affected files

| File | Change |
|------|--------|
| `internal/cliproxy/client.go` | `ImageCompletionRequest` struct 추가 |
| `internal/bot/service.go` | interface 시그니처 변경 |
| `internal/bot/image_handler.go` | 호출부 struct literal 전환 |
| `internal/gemini/vision.go` | 메서드 시그니처 + 필드 참조 |
| `internal/bot/image_handler_test.go` | stub 시그니처 + 호출부 |
| `internal/gemini/vision_test.go` | 호출부 struct literal 전환 |

## Out of scope

- `cliproxy.Message` 의존 제거 (option C)
- Provider 교체 대비 추상화 (option A)
- `generator` + `ImageGenerator` 인터페이스 합치기
