# 이미지 메시지 처리 - Gemini 3.1 Pro (`gemini-3.1-pro-preview`) 연동 설계

## 배경

카카오톡 사용자가 `!이미지 <질문>` 명령 후 이미지를 전송하면, Gemini 3.1 Pro (`gemini-3.1-pro-preview`)가 이미지를 직접 보고 답변을 생성하는 기능.

## 완료된 작업 (2026-03-21)

### chatbot-go-kakao (커밋 b1f7f5a)

- `!이미지` 커맨드 파서 (`CommandAskImage`, `CommandAskImageTip`)
- pending image store (30초 TTL, in-memory sync.Mutex)
- attachment JSON 파싱 (`Type "2"` + `url` 필드 이중 조건)
- 이미지 다운로드 헬퍼 (`downloadImage` — HTTP GET, 20MB 상한)
- `HandleIncoming` 이미지 메시지 인터셉트
- 테스트: `extractImageURL` 테이블 드리븐, `pendingImageStore` TTL/overwrite 등
- 메시지 템플릿: `bot.image.usage/waiting/download_failed/download_success`
- `app.go` 메시지 require 등록

### Iris (커밋 6cf2048, 3f83de8)

- `WebhookRouter.kt`: `!이미지` 프리픽스 → chatbotgo, `resolveImageRoute(Type "2")` → chatbotgo
- `H2cDispatcher.kt`: 텍스트 라우팅 실패 시 `resolveImageRoute` fallback
- `ObserverHelper.kt`: 이미지 메시지(Type "2") 라우팅 허용, **attachment 복호화** 추가
- 테스트: `!이미지` 라우팅, `resolveImageRoute` 케이스

### CDN 다운로드 검증 결과

- 카카오 CDN (`talk.kakaocdn.net`) HTTP GET 다운로드 **성공 확인**
- URL에 `credential`, `expires`, `signature` 파라미터 포함 (시간 제한 있음)
- 테스트 이미지: 124,896 bytes, image/png

## 남은 작업: Gemini 3.1 Pro (`gemini-3.1-pro-preview`) 연동

### 아키텍처

```
!이미지 + 텍스트만  -->  pending 저장 + "이미지를 보내주세요" 응답
이미지 수신 (30초내)  -->  이미지 다운로드 --> promptComposer (기존 공유) --> Gemini 3.1 Pro (`gemini-3.1-pro-preview`) --> 응답
텍스트 전용 (!질문)   -->  promptComposer --> CLIProxy (기존 경로, 변경 없음)
```

### 1. Config 추가

파일: `internal/config/config.go`, `internal/config/load_sections.go`

```go
// config.go — Config 구조체에 추가
GeminiVisionModel string

// load_sections.go — applyMemoryGeminiEnvConfig 또는 별도 함수
cfg.GeminiVisionModel = env("GEMINI_VISION_MODEL", "gemini-3.1-pro-preview")
```

- `GeminiAPIKey`: 기존 공유 (이미 존재)
- `GeminiTimeout`: 기존 공유 (이미 존재)
- `GeminiVisionModel`: 새로 추가 (env: `GEMINI_VISION_MODEL`)

### 2. Gemini Client 확장

파일: `internal/gemini/client.go`

```go
// Client 구조체에 추가
visionModel string

// NewClient 파라미터에 visionModel 추가 (빈 문자열이면 vision 비활성)

// 새 메서드
func (c *Client) CompleteWithImage(ctx context.Context, messages []cliproxy.Message, imageData []byte, mimeType string) (string, error)
```

내부 동작:
1. `[]cliproxy.Message` -> `[]*genai.Content` 변환
   - system role -> `GenerateContentConfig.SystemInstruction`
   - user/assistant turns -> `genai.Content` (role: "user"/"model")
2. 마지막 user content에 이미지 part 추가:
   ```go
   &genai.Part{InlineData: &genai.Blob{Data: imageData, MIMEType: mimeType}}
   ```
3. `c.models.GenerateContent(ctx, c.visionModel, contents, config)` 호출
4. 기존 `extractGenerateContentText` 재사용하여 응답 텍스트 추출

genai SDK 사용법 (공식 문서 기반):
```go
// System instruction
config := &genai.GenerateContentConfig{
    SystemInstruction: &genai.Content{
        Parts: []*genai.Part{{Text: systemPrompt}},
    },
    Temperature: &temperature,
}

// Multimodal user message
parts := []*genai.Part{
    {Text: "질문 텍스트"},
    {InlineData: &genai.Blob{Data: imageBytes, MIMEType: "image/png"}},
}
contents := []*genai.Content{{Parts: parts, Role: "user"}}

result, err := client.Models.GenerateContent(ctx, "gemini-3.1-pro-preview", contents, config)
```

### 3. Bot Service 인터페이스

파일: `internal/bot/service.go`

```go
// consumer-side interface
type imageGenerator interface {
    CompleteWithImage(ctx context.Context, messages []cliproxy.Message, imageData []byte, mimeType string) (string, error)
}

// Service 구조체에 추가
imageGen imageGenerator // optional, nil이면 이미지 fallback 불가
```

### 4. image_handler.go 수정

파일: `internal/bot/image_handler.go`

현재 TODO 부분을 실제 Gemini 호출로 교체:

```go
// 현재:
// TODO: Gemini 3.1 Pro (`gemini-3.1-pro-preview`) 연동 후 실제 응답 생성
s.sendReplyWithPolicy(ctx, pending.meta,
    s.messages.Get("bot.image.download_success"), ...)

// 변경:
// 1. promptComposer.Compose() 호출 (기존 프롬프트 구성 공유)
// 2. s.imageGen.CompleteWithImage(ctx, messages, result.Data, result.MIMEType)
// 3. 응답 전송 + session 저장 + memory capture
```

handleAsk 흐름을 참고하되, generator 호출만 imageGen으로 교체:
- guard.EnsureSafe (프롬프트 검증)
- loadPromptInputs (session + memory)
- promptComposer.Compose (프롬프트 구성)
- imageGen.CompleteWithImage (Gemini 호출) <-- 여기만 다름
- validateGeneratedAnswer (응답 검증)
- sendAnswer (응답 전송)
- finalizeAnswer (session 저장 + memory capture)

### 5. DI Wiring

파일: `internal/app/app.go`

`buildBotService` 함수에서:
1. `GeminiAPIKey`와 `GeminiVisionModel`이 모두 설정된 경우에만 Gemini 클라이언트 생성
2. `bot.NewService`에 optional `imageGenerator` 전달
3. `gemini.NewClient`에 `visionModel` 파라미터 추가

### 6. 에러 처리

- Gemini API 실패 -> 기존 `bot.errors.generation_failed` 메시지 재사용
- 이미지 다운로드 실패 -> `bot.image.download_failed` (이미 구현됨)
- `imageGen`이 nil -> 이미지 다운로드 성공해도 "기능 준비 중" 메시지 응답

### 7. 테스트

- `CompleteWithImage`: `modelAPI` mock으로 메시지 변환 + 이미지 part 포함 검증
- `handleIncomingImage` 통합: stub `imageGenerator`로 이미지 경로 검증
- 기존 `handleAsk` 경로 회귀 테스트

## 파일 변경 요약

| 파일 | 변경 내용 |
|------|-----------|
| `internal/config/config.go` | `GeminiVisionModel` 필드 추가 |
| `internal/config/load_sections.go` | `GEMINI_VISION_MODEL` env 로드 |
| `internal/gemini/client.go` | `visionModel` 필드, `CompleteWithImage` 메서드 |
| `internal/bot/service.go` | `imageGenerator` 인터페이스, `imageGen` 필드, `NewService` 파라미터 |
| `internal/bot/image_handler.go` | TODO 교체 -> Gemini 호출 + 응답 파이프라인 |
| `internal/app/app.go` | Gemini 클라이언트 DI, `bot.NewService` 호출 수정 |
| docker-compose 환경변수 | `GEMINI_VISION_MODEL` 추가 |

## 주의사항

- genai Go SDK 공식 문서 참고 필수 (Context7: `/googleapis/go-genai`)
- `InlineData`만 사용 (HTTP URL 직접 전달 불가, `FileData`는 GCS URI 전용)
- 카카오 CDN URL에 `expires` 파라미터 있음 -> 다운로드는 pending 30초 내 즉시 수행 (현재 구현 OK)
- `cliproxy.Message` -> `genai.Content` 변환 시 role 매핑: "system" -> SystemInstruction, "user" -> "user", "assistant" -> "model"
- promptComposer 출력 공유: 동일한 system prompt, session, memory context 사용
- 기존 CLIProxy 경로 변경 없음
