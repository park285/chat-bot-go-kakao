# cliproxy 결과 모델과 memory patch 어댑터

목적: CompletionResult에 actual model을 실어 나르고, memory patch adapter가 structured output과 usage를 제대로 전달하도록 만든다.

선행 문서: `01-OVERVIEW.md`, `10-SESSION-BOUNDARY.md`
## 3) `internal/bot/cliproxy/client.go`

### 변경 목적
- 실제 응답 모델 alias를 결과에 포함시킨다.
- 이후 세션 메모리에는 “사용자가 요청한 모델”이 아니라 “실제 사용된 모델”이 저장되도록 만든다.

### `CompletionResult` 교체

```go
type CompletionResult struct {
    Text  string
    Usage TokenUsage
    Model string
}
```

### 추가할 helper

```go
func (c *Client) resolvedModel(req *CompletionRequest) string {
    if req == nil {
        return strings.TrimSpace(c.defaultModel)
    }

    if override := strings.TrimSpace(req.Model); override != "" {
        return override
    }

    return strings.TrimSpace(c.defaultModel)
}
```

### `Complete` 치환

```go
func (c *Client) Complete(ctx context.Context, req *CompletionRequest) (CompletionResult, error) {
    resolvedModel := c.resolvedModel(req)
    params := c.buildResponseParams(req)

    if c.breaker == nil {
        response, err := c.openai.Responses.New(ctx, params)
        if err != nil {
            return CompletionResult{}, fmt.Errorf("create completion response: %w", err)
        }

        return completionResultFromResponse(response, resolvedModel), nil
    }

    output, err := executeWithBreaker(c.breaker, func() (CompletionResult, error) {
        response, err := c.openai.Responses.New(ctx, params)
        if err != nil {
            return CompletionResult{}, fmt.Errorf("create completion response: %w", err)
        }

        return completionResultFromResponse(response, resolvedModel), nil
    })
    if err != nil {
        return CompletionResult{}, fmt.Errorf("execute completion breaker: %w", err)
    }

    return output, nil
}
```

### `CompleteStream` / `runStream` 치환

```go
func (c *Client) CompleteStream(ctx context.Context, req *CompletionRequest, onFirstToken FirstTokenFunc) (CompletionResult, error) {
    resolvedModel := c.resolvedModel(req)
    params := c.buildResponseParams(req)

    if c.breaker == nil {
        output, err := c.runStream(ctx, &params, resolvedModel, onFirstToken)
        if err != nil {
            return CompletionResult{}, fmt.Errorf("streaming completion: %w", err)
        }

        return output, nil
    }

    output, err := executeWithBreaker(c.breaker, func() (CompletionResult, error) {
        return c.runStream(ctx, &params, resolvedModel, onFirstToken)
    })
    if err != nil {
        return CompletionResult{}, fmt.Errorf("execute streaming breaker: %w", err)
    }

    return output, nil
}

func (c *Client) runStream(ctx context.Context, params *responses.ResponseNewParams, requestedModel string, onFirstToken FirstTokenFunc) (CompletionResult, error) {
    stream := c.streamOpenai.Responses.NewStreaming(ctx, *params)
    defer func() { _ = stream.Close() }()

    var buf strings.Builder
    var usage TokenUsage

    model := strings.TrimSpace(requestedModel)
    notified := false

    for stream.Next() {
        event := stream.Current()

        switch event.Type {
        case "response.completed":
            completed := event.AsResponseCompleted()
            usage = tokenUsageFromResponse(completed.Response.Usage)

            if completedModel := strings.TrimSpace(completed.Response.Model); completedModel != "" {
                model = completedModel
            }
        case "response.output_text.delta":
            if !notified && onFirstToken != nil {
                onFirstToken()
                notified = true
            }

            buf.WriteString(event.Delta)
        default:
            continue
        }
    }

    if err := stream.Err(); err != nil {
        return CompletionResult{}, fmt.Errorf("streaming completion: %w", err)
    }

    return CompletionResult{
        Text:  strings.TrimSpace(buf.String()),
        Usage: usage,
        Model: model,
    }, nil
}
```

### `completionResultFromResponse` 치환

```go
func completionResultFromResponse(response *responses.Response, requestedModel string) CompletionResult {
    if response == nil {
        return CompletionResult{Model: requestedModel}
    }

    model := strings.TrimSpace(response.Model)
    if model == "" {
        model = strings.TrimSpace(requestedModel)
    }

    return CompletionResult{
        Text:  strings.TrimSpace(response.OutputText()),
        Usage: tokenUsageFromResponse(response.Usage),
        Model: model,
    }
}
```

---

---

## 4) `internal/session/memoryv2/cliproxy_adapter.go`

### 변경 목적
- memory patch generator의 structured output strictness가 실제 cliproxy 경계까지 전달되게 만든다.
- usage만 보존하고 schema는 버리는 반쪽 구현을 끝낸다.

### 전체 치환

```go
package memoryv2

import (
    "context"
    "encoding/json"
    "errors"
    "fmt"

    "github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

type CliproxyCompletionClient struct {
    client *cliproxy.Client
}

func NewCliproxyCompletionClient(client *cliproxy.Client) *CliproxyCompletionClient {
    return &CliproxyCompletionClient{client: client}
}

func (client *CliproxyCompletionClient) Complete(ctx context.Context, req CompletionRequest) (CompletionResult, error) {
    if client == nil || client.client == nil {
        return CompletionResult{}, errors.New("cliproxy completion client unavailable")
    }

    messages := make([]cliproxy.Message, 0, len(req.Messages))
    for i := range req.Messages {
        messages = append(messages, cliproxy.Message{
            Role:    req.Messages[i].Role,
            Content: req.Messages[i].Content,
        })
    }

    outReq := &cliproxy.CompletionRequest{
        Messages:        messages,
        Model:           req.Model,
        ReasoningEffort: req.ReasoningEffort,
    }

    if req.StructuredOutput != nil {
        schema := map[string]any{}
        if err := json.Unmarshal(req.StructuredOutput.Schema, &schema); err != nil {
            return CompletionResult{}, fmt.Errorf("decode structured schema: %w", err)
        }

        outReq.ResponseFormat = &cliproxy.ResponseFormat{
            Name:   req.StructuredOutput.Name,
            Schema: schema,
            Strict: req.StructuredOutput.Strict,
        }
    }

    res, err := client.client.Complete(ctx, outReq)
    if err != nil {
        return CompletionResult{}, fmt.Errorf("complete cliproxy request: %w", err)
    }

    return CompletionResult{
        Text: res.Text,
        Usage: RequestUsage{
            InputTokens:     res.Usage.InputTokens,
            OutputTokens:    res.Usage.OutputTokens,
            TotalTokens:     res.Usage.TotalTokens,
            CachedInput:     res.Usage.CachedInput,
            ReasoningOutput: res.Usage.ReasoningOutput,
        },
    }, nil
}
```

---

---

## 5) `internal/session/memoryv2/patch_generator.go`

### 변경 목적
- 인터페이스와 실제 구현의 `context.Context` 계약을 맞춘다.

### 전체 치환

```go
package memoryv2

import "context"

type PatchGenerator interface {
    GeneratePatch(ctx context.Context, in PatchGenInput) (Patch, error)
}

type PatchGenInput struct {
    ExistingState CanonicalState
    ExistingIndex ExistingIndex
    Turns         []Turn
}
```

---
