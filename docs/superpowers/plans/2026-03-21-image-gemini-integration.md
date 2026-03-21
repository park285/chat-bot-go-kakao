# Image-Gemini Integration Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** `!이미지` 명령으로 수신한 이미지를 Gemini 3.1 Pro (`gemini-3.1-pro-preview`)에 전송하여 멀티모달 답변을 생성하는 기능 구현

**Architecture:** 기존 `handleIncomingImage`의 TODO를 Gemini vision 호출로 교체. `promptComposer`로 동일한 system/session/memory 프롬프트를 구성한 뒤, `cliproxy.Message` -> `genai.Content` 변환을 거쳐 이미지 InlineData와 함께 Gemini API 호출. exported `ImageGenerator` consumer-side interface로 bot 패키지와 gemini 패키지를 분리.

**Tech Stack:** Go 1.26, `google.golang.org/genai` SDK, stdlib testing (기존 패턴)

**Model:** `gemini-3.1-pro-preview` (Google AI Studio, 2026-02-19 preview)

---

## File Structure

| File | Action | Responsibility |
|------|--------|----------------|
| `internal/config/config.go` | Modify | `GeminiVisionModel` 필드 추가 |
| `internal/config/load_sections.go` | Modify | `GEMINI_VISION_MODEL` env 로드 (기본값 `gemini-3.1-pro-preview`) |
| `internal/gemini/client.go` | Modify | `visionModel` 필드, `NewClient` 시그니처 확장, `VisionModel()` accessor |
| `internal/gemini/vision.go` | Create | `CompleteWithImage` 메서드 + `buildVisionRequest` (message -> genai.Content 변환) |
| `internal/gemini/vision_test.go` | Create | `CompleteWithImage` 테스트 (fakeModelAPI 재사용) |
| `internal/bot/service.go` | Modify | exported `ImageGenerator` interface, `imageGen` 필드, `Options.ImageGen` |
| `internal/bot/image_handler.go` | Modify | TODO 교체 -> vision 파이프라인 (guard -> prompt -> generate -> validate -> send -> finalize) |
| `internal/bot/image_handler_test.go` | Create | 이미지 핸들러 통합 테스트 (성공/nil/에러/user lock 경합) |
| `internal/app/app.go` | Modify | Gemini vision client DI + `bot.image.vision_unavailable` require + `bot.image.download_success` require 제거 |
| `configs/messages.ko.yml` | Modify | `bot.image.vision_unavailable` 추가 |

**핵심 설계 결정:**
- `ImageGenerator` interface는 **exported** (app.go DI에서 cross-package 사용)
- `GEMINI_VISION_MODEL` 기본값은 `"gemini-3.1-pro-preview"` (스펙과 일치, GeminiAPIKey 있으면 자동 활성화)
- `promptComposer.Compose()`는 항상 마지막 메시지가 `{Role: "user"}` (prompt_composer.go:112)이므로 이미지 part를 마지막 user content에 안전하게 결합 가능
- `bot.image.download_success`는 vision 파이프라인에서 더 이상 사용하지 않으므로 required 목록에서 제거 (YAML은 유지)

---

### Task 1: Config - GeminiVisionModel 필드 추가

**Files:**
- Modify: `internal/config/config.go:57-60`
- Modify: `internal/config/load_sections.go:186-191`

- [ ] **Step 1: config.go에 필드 추가**

`internal/config/config.go` — `GeminiEmbeddingDim` 필드 뒤에 추가:

```go
GeminiVisionModel string
```

- [ ] **Step 2: load_sections.go에 env 로드 추가**

`internal/config/load_sections.go` — `applyMemoryGeminiEnvConfig` 함수 끝에 추가:

```go
cfg.GeminiVisionModel = env("GEMINI_VISION_MODEL", "gemini-3.1-pro-preview")
```

- [ ] **Step 3: 빌드 확인**

Run: `go build ./...`
Expected: PASS

- [ ] **Step 4: Commit**

```
feat(config): add GeminiVisionModel field for image analysis
```

---

### Task 2: Gemini Client - visionModel 필드 추가 및 NewClient 확장

**Files:**
- Modify: `internal/gemini/client.go:59-92`
- Modify: `internal/gemini/client_test.go`

- [ ] **Step 1: Client 구조체에 visionModel 필드 추가**

`internal/gemini/client.go` — `Client` struct에 `embeddingDim` 뒤에 추가:

```go
visionModel string
```

- [ ] **Step 2: NewClient 시그니처에 visionModel 파라미터 추가**

`internal/gemini/client.go:69` — 시그니처 변경:

```go
func NewClient(ctx context.Context, apiKey, indexModel, embeddingModel string, embeddingDim int, visionModel string, timeout time.Duration, prompts *prompt.Store, logger *slog.Logger) (*Client, error) {
```

Client 반환 블록에 추가:

```go
visionModel: strings.TrimSpace(visionModel),
```

`VisionModel()` accessor 추가 (`EmbeddingModel()` 바로 뒤):

```go
func (c *Client) VisionModel() string {
	return c.visionModel
}
```

- [ ] **Step 3: 기존 테스트 업데이트**

`internal/gemini/client_test.go`:

(a) `testClient` 헬퍼에 `visionModel: "vision-model"` 추가

(b) `TestNewClientUsesDefaultTimeoutAndTrimsModels` — `NewClient` 호출에 `" vision-model "` 인자 추가, `client.VisionModel() != "vision-model"` 검증 추가

(c) `TestNewClientPropagatesFactoryError` — `NewClient` 호출에 `"vision"` 인자 추가

- [ ] **Step 4: memory-service 쪽 NewClient 호출부 수정**

Run: `grep -rn "gemini.NewClient" internal/`

모든 호출부에 `visionModel` 인자 추가 (memory-service: `""`)

- [ ] **Step 5: 테스트 실행**

Run: `go test ./internal/gemini/...`
Expected: PASS

- [ ] **Step 6: 전체 빌드 확인**

Run: `go build ./...`
Expected: PASS

- [ ] **Step 7: Commit**

```
feat(gemini): add visionModel field to Client for multimodal support
```

---

### Task 3: Gemini Vision - CompleteWithImage 구현

**Files:**
- Create: `internal/gemini/vision.go`
- Create: `internal/gemini/vision_test.go`

- [ ] **Step 1: vision_test.go에 실패 테스트 작성**

`internal/gemini/vision_test.go` — 아래 테스트 케이스 전부 작성:

```go
package gemini

import (
	"errors"
	"strings"
	"testing"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestCompleteWithImageSuccess(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{Parts: []*genai.Part{{Text: "이미지에 고양이가 있습니다."}}},
		}},
	}}
	client := testClient(t, fake)

	messages := []cliproxy.Message{
		{Role: "system", Content: "시스템 프롬프트"},
		{Role: "user", Content: "이전 질문"},
		{Role: "assistant", Content: "이전 답변"},
		{Role: "user", Content: "이 사진 뭐야?"},
	}

	got, err := client.CompleteWithImage(t.Context(), messages, []byte("fake-png"), "image/png")
	if err != nil {
		t.Fatalf("CompleteWithImage() error = %v", err)
	}

	if got != "이미지에 고양이가 있습니다." {
		t.Fatalf("CompleteWithImage() = %q, want %q", got, "이미지에 고양이가 있습니다.")
	}

	if fake.generateModel != "vision-model" {
		t.Fatalf("model = %q, want %q", fake.generateModel, "vision-model")
	}

	if fake.generateConfig == nil || fake.generateConfig.SystemInstruction == nil {
		t.Fatal("SystemInstruction is nil")
	}

	sysParts := fake.generateConfig.SystemInstruction.Parts
	if len(sysParts) == 0 || sysParts[0].Text != "시스템 프롬프트" {
		t.Fatalf("SystemInstruction = %#v", sysParts)
	}

	contents := fake.generateContent
	if len(contents) == 0 {
		t.Fatal("contents is empty")
	}

	// 마지막 content는 user이고 text+image 2 parts
	lastContent := contents[len(contents)-1]
	if lastContent.Role != "user" || len(lastContent.Parts) != 2 {
		t.Fatalf("last content = %#v", lastContent)
	}

	if lastContent.Parts[0].Text != "이 사진 뭐야?" {
		t.Fatalf("last text part = %q", lastContent.Parts[0].Text)
	}

	if lastContent.Parts[1].InlineData == nil || lastContent.Parts[1].InlineData.MIMEType != "image/png" {
		t.Fatalf("last inline data = %#v", lastContent.Parts[1])
	}
}

func TestCompleteWithImageMultipleSystemMessages(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{Parts: []*genai.Part{{Text: "ok"}}},
		}},
	}}
	client := testClient(t, fake)

	messages := []cliproxy.Message{
		{Role: "system", Content: "system1"},
		{Role: "system", Content: "system2"},
		{Role: "user", Content: "질문"},
	}

	_, err := client.CompleteWithImage(t.Context(), messages, []byte("img"), "image/jpeg")
	if err != nil {
		t.Fatalf("CompleteWithImage() error = %v", err)
	}

	// 2개의 system message가 SystemInstruction에 병합
	sysParts := fake.generateConfig.SystemInstruction.Parts
	if len(sysParts) != 2 || sysParts[0].Text != "system1" || sysParts[1].Text != "system2" {
		t.Fatalf("SystemInstruction parts = %#v", sysParts)
	}
}

func TestCompleteWithImageGenerateError(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{generateErr: errors.New("api failed")})

	_, err := client.CompleteWithImage(t.Context(), []cliproxy.Message{
		{Role: "user", Content: "질문"},
	}, []byte("img"), "image/jpeg")
	if err == nil || !strings.Contains(err.Error(), "gemini vision generate") {
		t.Fatalf("CompleteWithImage() error = %v, want wrapped error", err)
	}
}

func TestCompleteWithImageEmptyResponse(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{generateResp: &genai.GenerateContentResponse{}})

	_, err := client.CompleteWithImage(t.Context(), []cliproxy.Message{
		{Role: "user", Content: "질문"},
	}, []byte("img"), "image/jpeg")
	if err == nil || !strings.Contains(err.Error(), "empty") {
		t.Fatalf("CompleteWithImage() error = %v, want empty error", err)
	}
}

func TestCompleteWithImageVisionModelEmpty(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{})
	client.visionModel = ""

	_, err := client.CompleteWithImage(t.Context(), []cliproxy.Message{
		{Role: "user", Content: "질문"},
	}, []byte("img"), "image/jpeg")
	if err == nil || !strings.Contains(err.Error(), "vision model not configured") {
		t.Fatalf("CompleteWithImage() error = %v, want vision model error", err)
	}
}
```

- [ ] **Step 2: 테스트 실행 - 실패 확인**

Run: `go test ./internal/gemini/... -run TestCompleteWithImage -v`
Expected: FAIL

- [ ] **Step 3: vision.go 구현**

`internal/gemini/vision.go`:

```go
package gemini

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

// CompleteWithImage는 멀티모달 프롬프트(텍스트+이미지)로 Gemini vision 모델을 호출한다.
func (c *Client) CompleteWithImage(ctx context.Context, messages []cliproxy.Message, imageData []byte, mimeType string) (string, error) {
	if c.visionModel == "" {
		return "", errors.New("vision model not configured")
	}

	visionCtx, cancel := context.WithTimeout(ctx, c.timeout)
	defer cancel()

	config, contents := buildVisionRequest(messages, imageData, mimeType)

	resp, err := c.models.GenerateContent(visionCtx, c.visionModel, contents, config)
	if err != nil {
		return "", fmt.Errorf("gemini vision generate: %w", err)
	}

	text := extractGenerateContentText(resp)
	if text == "" {
		return "", errors.New("gemini vision returned empty content")
	}

	return text, nil
}

func buildVisionRequest(messages []cliproxy.Message, imageData []byte, mimeType string) (*genai.GenerateContentConfig, []*genai.Content) {
	temperature := float32(1.0)
	config := &genai.GenerateContentConfig{
		Temperature: &temperature,
	}

	var contents []*genai.Content

	for _, msg := range messages {
		role := strings.ToLower(strings.TrimSpace(msg.Role))
		content := strings.TrimSpace(msg.Content)

		if content == "" {
			continue
		}

		switch role {
		case "system":
			appendSystemInstruction(config, content)
		case "assistant":
			contents = append(contents, &genai.Content{
				Role:  "model",
				Parts: []*genai.Part{{Text: content}},
			})
		default:
			contents = append(contents, &genai.Content{
				Role:  "user",
				Parts: []*genai.Part{{Text: content}},
			})
		}
	}

	if len(imageData) > 0 {
		appendImageToLastUser(&contents, imageData, mimeType)
	}

	return config, contents
}

// appendImageToLastUser는 마지막 user content에 이미지 part를 추가한다.
// promptComposer.Compose()는 항상 user 메시지로 끝나므로 lastIdx >= 0이 보장됨.
// 방어적으로 user content가 없으면 새로 생성.
func appendImageToLastUser(contents *[]*genai.Content, imageData []byte, mimeType string) {
	for i := len(*contents) - 1; i >= 0; i-- {
		if (*contents)[i].Role == "user" {
			(*contents)[i].Parts = append((*contents)[i].Parts, &genai.Part{
				InlineData: &genai.Blob{Data: imageData, MIMEType: mimeType},
			})

			return
		}
	}

	*contents = append(*contents, &genai.Content{
		Role: "user",
		Parts: []*genai.Part{
			{InlineData: &genai.Blob{Data: imageData, MIMEType: mimeType}},
		},
	})
}

func appendSystemInstruction(config *genai.GenerateContentConfig, text string) {
	part := &genai.Part{Text: text}

	if config.SystemInstruction == nil {
		config.SystemInstruction = &genai.Content{Parts: []*genai.Part{part}}

		return
	}

	config.SystemInstruction.Parts = append(config.SystemInstruction.Parts, part)
}
```

- [ ] **Step 4: 테스트 실행 - 통과 확인**

Run: `go test ./internal/gemini/... -run TestCompleteWithImage -v`
Expected: PASS

- [ ] **Step 5: Lint 확인**

Run: `golangci-lint run ./internal/gemini/...`
Expected: PASS

- [ ] **Step 6: Commit**

```
feat(gemini): implement CompleteWithImage for multimodal vision
```

---

### Task 4: Bot Service - exported ImageGenerator interface 및 DI 추가

**Files:**
- Modify: `internal/bot/service.go`

**중요:** interface는 처음부터 **exported** `ImageGenerator`로 선언. `Options.ImageGen` 필드도 exported type 사용하여 app.go에서 cross-package 설정 가능.

- [ ] **Step 1: ImageGenerator interface 정의**

`internal/bot/service.go` — `generator` interface 뒤에 추가:

```go
// ImageGenerator는 이미지 포함 멀티모달 완성을 제공한다.
type ImageGenerator interface {
	CompleteWithImage(ctx context.Context, messages []cliproxy.Message, imageData []byte, mimeType string) (string, error)
}
```

- [ ] **Step 2: Service 구조체에 imageGen 필드 추가**

`internal/bot/service.go` — `Service` struct 내 `generator` 필드 뒤에 추가:

```go
imageGen ImageGenerator
```

- [ ] **Step 3: Options에 ImageGen 필드 추가**

`internal/bot/service.go` — `Options` struct에 추가:

```go
ImageGen ImageGenerator
```

`NewService` 내 Service 생성 블록에 추가:

```go
imageGen: opts.ImageGen,
```

- [ ] **Step 4: 전체 빌드 확인**

Run: `go build ./...`
Expected: PASS

- [ ] **Step 5: Commit**

```
feat(bot): add exported ImageGenerator interface for vision support
```

---

### Task 5: Image Handler - Gemini Vision 파이프라인 구현

**Files:**
- Modify: `internal/bot/image_handler.go`
- Create: `internal/bot/image_handler_test.go`
- Modify: `configs/messages.ko.yml` (`bot.image.vision_unavailable` 추가)
- Modify: `internal/app/app.go` (require 목록 수정)

- [ ] **Step 1: 메시지 템플릿에 vision_unavailable 추가**

`configs/messages.ko.yml` — `download_success` 뒤에 추가:

```yaml
    vision_unavailable: "이미지 분석 기능이 아직 준비되지 않았습니다."
```

- [ ] **Step 2: app.go require 목록 수정**

`internal/app/app.go` `loadBotStores` — require 목록에서:
- `"bot.image.download_success"` 제거 (vision 파이프라인에서 미사용)
- `"bot.image.vision_unavailable"` 추가

- [ ] **Step 3: image_handler_test.go 작성**

`internal/bot/image_handler_test.go` — 기존 패키지 테스트 패턴 따라서 stub 기반.

테스트 케이스:
- `TestHandleIncomingImage_VisionSuccess` — imageGen 성공 -> answer reply + session append + memory capture
- `TestHandleIncomingImage_VisionNil` — imageGen nil -> `bot.image.vision_unavailable` 메시지 전송
- `TestHandleIncomingImage_VisionError` — imageGen 에러 -> `bot.errors.generation_failed` 전송
- `TestHandleIncomingImage_UserLockContention` — 동일 유저 처리 중 -> `bot.errors.already_processing` 전송

(구현 에이전트가 기존 bot 패키지의 fake/stub 패턴을 참고하여 테스트 코드를 작성)

- [ ] **Step 4: 테스트 실행 - 실패 확인**

Run: `go test ./internal/bot/... -run TestHandleIncomingImage -v`
Expected: FAIL

- [ ] **Step 5: handleIncomingImage 수정**

`internal/bot/image_handler.go` — 다운로드 성공 후 TODO 블록을 아래로 교체:

```go
meta := pending.meta

if !s.tryAcquireUserLock(ctx, meta) {
	return
}
defer s.releaseUserLock(meta)

if s.imageGen == nil {
	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.image.vision_unavailable"),
		replyPolicy{failureLog: "send vision unavailable message failed"},
	)

	return
}

if err := s.guard.EnsureSafe(pending.prompt); err != nil {
	s.handleGuardFailure(ctx, meta, err)

	return
}

sessionState, contextBlock := s.loadPromptInputs(ctx, meta, pending.prompt)

composer := newPromptComposer(s.prompts, s.guard, s.logger)

messages, composeErr := composer.Compose(
	sessionState,
	contextBlock.PersonalHits,
	contextBlock.PersonalRecords,
	contextBlock.KnowledgeHits,
	contextBlock.Knowledge,
	pending.prompt,
)
if composeErr != nil {
	s.handleComposeError(ctx, meta, composer, composeErr)

	return
}

generationCtx, cancel := s.newGenerationContext(ctx)
defer cancel()

answer, genErr := s.imageGen.CompleteWithImage(generationCtx, messages, result.Data, result.MIMEType)
if genErr != nil {
	s.handleGenerationError(ctx, meta, pending.prompt, genErr)

	return
}

if validErr := validateGeneratedAnswer(answer); validErr != nil {
	s.handleAnswerBlocked(ctx, meta, validErr)

	return
}

if !s.sendAnswer(ctx, meta, answer) {
	return
}

s.finalizeAnswer(ctx, meta, pending.prompt, answer)
```

- [ ] **Step 6: 테스트 실행 - 통과 확인**

Run: `go test ./internal/bot/... -run TestHandleIncomingImage -v`
Expected: PASS

- [ ] **Step 7: Lint 확인**

Run: `golangci-lint run ./internal/bot/...`
Expected: PASS

- [ ] **Step 8: Commit**

```
feat(bot): replace image handler TODO with Gemini vision pipeline
```

---

### Task 6: App DI - Gemini Vision Client 와이어링

**Files:**
- Modify: `internal/app/app.go` (buildBotService)
- Modify: memory-service 쪽 `gemini.NewClient` 호출부 (Task 2에서 이미 수정됨 — 확인만)

- [ ] **Step 1: buildBotService에 Gemini vision client 생성**

`internal/app/app.go` — `buildBotService` 내부, `bot.NewService` 호출 직전에:

```go
var imageGen bot.ImageGenerator

if cfg.GeminiAPIKey != "" && cfg.GeminiVisionModel != "" {
	geminiClient, geminiErr := gemini.NewClient(
		ctx, cfg.GeminiAPIKey,
		cfg.GeminiIndexModel, cfg.GeminiEmbeddingModel, cfg.GeminiEmbeddingDim,
		cfg.GeminiVisionModel,
		cfg.GeminiTimeout, promptStore, logger,
	)
	if geminiErr != nil {
		logger.Warn("gemini_vision_client_init_failed", slog.Any("error", geminiErr))
	} else {
		imageGen = geminiClient
	}
}
```

`bot.Options`에 `ImageGen: imageGen` 전달.

import에 `"github.com/kapu/chat-bot-go-kakao/internal/gemini"` 추가 (아직 없다면).

- [ ] **Step 2: 전체 빌드 확인**

Run: `go build ./...`
Expected: PASS

- [ ] **Step 3: 전체 테스트 실행**

Run: `go test ./...`
Expected: PASS

- [ ] **Step 4: Commit**

```
feat(app): wire Gemini vision client into bot service DI
```

---

### Task 7: 회귀 테스트 및 최종 검증

- [ ] **Step 1: 전체 테스트**

Run: `go test ./...`
Expected: ALL PASS

- [ ] **Step 2: Lint**

Run: `golangci-lint run`
Expected: PASS

- [ ] **Step 3: 빌드 스크립트**

Run: `./scripts/build-go-binaries.sh`
Expected: PASS

- [ ] **Step 4: pre-commit 게이트**

Run: `./scripts/pre-commit-go-checks.sh`
Expected: PASS

- [ ] **Step 5: 기존 handleAsk 회귀**

Run: `go test ./internal/bot/... -run TestHandleAsk -v`
Expected: PASS

---

## Notes

- `GeminiVisionModel` 기본값 `"gemini-3.1-pro-preview"` — `GeminiAPIKey` 설정 시 자동 활성화
- `GeminiAPIKey` 미설정 시 imageGen = nil -> `bot.image.vision_unavailable` graceful fallback
- `InlineData`만 사용 (HTTP URL 직접 전달 불가, `FileData`는 GCS URI 전용)
- genai SDK role 매핑: `"system"` -> `SystemInstruction`, `"user"` -> `"user"`, `"assistant"` -> `"model"`
- `promptComposer.Compose()`는 항상 user 메시지로 끝남 (prompt_composer.go:112) -> 이미지 결합 안전
- temperature 1.0 (Gemini 3 계열 공식 권장값 — 낮추면 looping/성능 저하 가능)
- 기존 CLIProxy 경로(`!질문`) 변경 없음
