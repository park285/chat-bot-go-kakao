# Bot Image Pipeline Simplify

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** `/simplify` 리뷰에서 발견된 10개 이슈를 모두 수정하여 이미지 파이프라인 및 bot 패키지 품질을 개선한다.

**Architecture:** 답변 오케스트레이션 공통 파이프라인 추출(guard -> compose -> generate -> validate -> send -> finalize), 이미지 다운로드 전 사전 검증 이동, 비전 이중 타임아웃 제거, 부수적 품질 개선 9건.

**Tech Stack:** Go 1.26.x, testify 미사용 (stdlib testing), golangci-lint v2

---

## File Map

| File | Action | Responsibility |
|------|--------|---------------|
| `internal/gemini/vision.go` | Modify | vision 이중 timeout 제거 |
| `internal/bot/service.go` | Modify | `generateFunc` 타입 + `runAnswerPipeline` 추출, `handleAsk` 단순화, `rejectIfBanned` 추출 |
| `internal/bot/image_handler.go` | Modify | 다운로드 전 사전 검증, `handleImageAnswer` 단순화, `generateImageAnswer`/`ensureImageGenerationAvailable` 제거 |
| `internal/bot/image_handler_test.go` | Modify | 사전 검증 테스트 추가, guard-before-download 테스트 |
| `internal/bot/pending_image.go` | Modify | TTL sweep 추가 |
| `internal/bot/pending_image_test.go` | Modify | sweep 테스트 추가 |
| `internal/bot/attachment.go` | Modify | 전용 HTTP 클라이언트 |
| `internal/bot/attachment_test.go` | Modify | HTTP 클라이언트 테스트 |
| `internal/bot/admin_service.go` | Modify | 래퍼 계층 축소 |

---

## Task 1: vision.go 이중 타임아웃 제거

**Issue #1:** `CompleteWithImage`가 `context.WithTimeout(ctx, 2*time.Minute)`를 하드코딩하지만, 호출자(`bot.Service`)가 이미 `newGenerationContext`로 타임아웃을 설정한 컨텍스트를 전달한다. Go 컨텍스트에서 부모 deadline이 더 짧으면 자식의 timeout은 무시되므로, 현재 기본 설정(generation timeout 45s)에서 이 2분은 사실상 무효 코드다.

`c.timeout`(기본 20s)으로 되돌리면 비전 요청이 20s로 단축되는 회귀가 발생한다. 따라서 `CompleteWithImage` 자체의 timeout을 제거하고, 호출자 컨텍스트에 위임한다 (`embed()`도 `c.timeout`을 쓰지만, vision은 다른 특성을 가지므로 호출자가 제어하는 것이 적절).

**Files:**
- Modify: `internal/gemini/vision.go:8,21-22`
- Test: `internal/gemini/vision_test.go` (기존 테스트)

- [ ] **Step 1: 수정 — 자체 timeout 제거, `time` import 제거**

```go
// vision.go imports: "time" 제거
// vision.go:21-22 변경
-	visionCtx, cancel := context.WithTimeout(ctx, 2*time.Minute)
-	defer cancel()
-
-	config, contents := buildVisionRequest(messages, imageData, mimeType)
-
-	resp, err := c.models.GenerateContent(visionCtx, c.visionModel, contents, config)
+	config, contents := buildVisionRequest(messages, imageData, mimeType)
+
+	resp, err := c.models.GenerateContent(ctx, c.visionModel, contents, config)
```

- [ ] **Step 2: 기존 테스트 통과 확인**

Run: `go test ./internal/gemini/... -v -run CompleteWithImage`
Expected: PASS (기존 5개 테스트 모두 통과, 테스트의 fake API는 timeout에 의존하지 않음)

- [ ] **Step 3: Commit**

```
fix(gemini): remove redundant vision timeout shadowed by caller context
```

---

## Task 2: 이미지 다운로드 전 사전 검증

**Issue #2+#4:** `imageGen` nil 체크와 `guard.EnsureSafe`가 다운로드 후 실행. 비전 비활성 또는 unsafe prompt 시 불필요한 네트워크 I/O 발생.

**Files:**
- Modify: `internal/bot/image_handler.go:38-77`
- Test: `internal/bot/image_handler_test.go`

- [ ] **Step 1: 테스트 추가 — vision nil일 때 다운로드 미발생 확인**

`image_handler_test.go`에 추가:

```go
func TestHandleIncomingImage_VisionNilSkipsDownload(t *testing.T) {
	t.Parallel()

	downloadAttempted := false
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		downloadAttempted = true
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, nil, nil)
	svc.pendingImages.Store("user-1", "prompt", &messageContext{roomID: "room-1", userID: "user-1"})

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, "user-1"))

	assertSingleReply(t, replier.messages, "vision_unavailable")

	if downloadAttempted {
		t.Fatal("download should not be attempted when imageGen is nil")
	}
}
```

- [ ] **Step 2: 테스트 추가 — unsafe prompt일 때 다운로드 미발생 확인**

```go
func TestHandleIncomingImage_UnsafePromptSkipsDownload(t *testing.T) {
	t.Parallel()

	downloadAttempted := false
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		downloadAttempted = true
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: "answer"}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, blockedGuard{}, nil, Options{CaptureTimeout: 50 * time.Millisecond})
	svc.imageGen = imageGen
	svc.pendingImages.Store("user-1", "unsafe prompt", &messageContext{roomID: "room-1", userID: "user-1"})

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, "user-1"))

	assertSingleReply(t, replier.messages, "safety_blocked")

	if downloadAttempted {
		t.Fatal("download should not be attempted for unsafe prompt")
	}

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}
}
```

- [ ] **Step 3: 테스트 실패 확인**

Run: `go test ./internal/bot/... -v -run "VisionNilSkipsDownload|UnsafePromptSkipsDownload"`
Expected: FAIL (현재 다운로드가 먼저 발생하므로)

- [ ] **Step 4: 구현 — `handleIncomingImage`에 사전 검증 추가**

`image_handler.go`의 `handleIncomingImage`를 수정:

```go
func (s *Service) handleIncomingImage(ctx context.Context, msg *IncomingMessage, imageURL string) {
	userID := strings.TrimSpace(msg.UserID)
	if userID == "" {
		return
	}

	pending, ok := s.pendingImages.Take(userID)
	if !ok {
		return
	}

	if !s.ensureImageGenerationAvailable(ctx, pending.meta) {
		return
	}

	if err := s.guard.EnsureSafe(pending.prompt); err != nil {
		s.handleGuardFailure(ctx, pending.meta, err)

		return
	}

	if s.logger != nil {
		s.logger.Info("image_download_attempt",
			slog.String("room", pending.meta.roomID),
			slog.String("user_id", userID),
			slog.String("image_url", imageURL),
		)
	}

	result, err := downloadImage(ctx, imageURL)
	if err != nil {
		s.logImageDownloadFailure(userID, err, imageURL)
		s.sendReplyWithPolicy(ctx, pending.meta, s.messages.Get("bot.image.download_failed"), replyPolicy{
			failureLog: "send image download failure message failed",
		})

		return
	}

	if s.logger != nil {
		s.logger.Info("image_download_success",
			slog.String("room", pending.meta.roomID),
			slog.String("user_id", userID),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	s.handleImageAnswer(ctx, pending, result)
}
```

- [ ] **Step 5: 전체 테스트 통과 확인**

Run: `go test ./internal/bot/... -v -run HandleIncomingImage`
Expected: PASS (기존 4개 + 신규 2개 전부 통과)

- [ ] **Step 6: Commit**

```
refactor(bot): move vision availability and guard check before image download
```

---

## Task 3: 답변 파이프라인 공통화

**Issue #3:** `handleImageAnswer`+`generateImageAnswer`가 `handleAsk` 오케스트레이션(guard -> load -> compose -> generate -> validate -> send -> finalize)을 거의 그대로 복제.

**Guard 이중 실행 참고:** Task 2에서 `handleIncomingImage`에 `guard.EnsureSafe`를 추가했으므로, 이미지 경로는 다운로드 전(Task 2)과 파이프라인 진입 시(`runAnswerPipeline`) 두 번 guard를 실행한다. 이는 의도된 동작이다:
- guard는 regex 기반 stateless 검사로 나노초 수준이며 idempotent
- 텍스트 경로와 이미지 경로 모두 `runAnswerPipeline` 내부에서 동일한 guard 보장을 유지
- Task 2의 guard는 "불필요한 다운로드 방지" 최적화, 파이프라인의 guard는 "답변 생성 직전 안전 보장"이라는 서로 다른 목적

**Files:**
- Modify: `internal/bot/service.go:462-508` — `generateFunc` 타입 + `runAnswerPipeline` 추출, `handleAsk` 단순화
- Modify: `internal/bot/image_handler.go:79-168` — `handleImageAnswer` 단순화, `generateImageAnswer` 제거

- [ ] **Step 1: `runAnswerPipeline` 추출 + `handleAsk` 단순화**

`service.go`에 추가 (기존 `handleAsk` 바로 위):

```go
// generateFunc는 조립된 메시지로 답변을 생성한다.
type generateFunc func(ctx context.Context, messages []cliproxy.Message) (string, error)

func (s *Service) runAnswerPipeline(ctx context.Context, meta *messageContext, promptText string, generate generateFunc) {
	if err := s.guard.EnsureSafe(promptText); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	sessionState, contextBlock := s.loadPromptInputs(ctx, meta, promptText)
	composer := newPromptComposer(s.prompts, s.guard, s.logger)

	messages, err := composer.Compose(
		sessionState,
		contextBlock.PersonalHits,
		contextBlock.PersonalRecords,
		contextBlock.KnowledgeHits,
		contextBlock.Knowledge,
		promptText,
	)
	if err != nil {
		s.handleComposeError(ctx, meta, composer, err)

		return
	}

	generationCtx, cancel := s.newGenerationContext(ctx)
	defer cancel()

	answer, err := generate(generationCtx, messages)
	if err != nil {
		s.handleGenerationError(ctx, meta, promptText, err)

		return
	}

	if err := validateGeneratedAnswer(answer); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)

		return
	}

	if !s.sendAnswer(ctx, meta, answer) {
		return
	}

	s.finalizeAnswer(ctx, meta, promptText, answer)
}
```

그리고 기존 `handleAsk`를 다음으로 교체:

```go
func (s *Service) handleAsk(ctx context.Context, meta *messageContext, promptText string) {
	s.runAnswerPipeline(ctx, meta, promptText, func(ctx context.Context, messages []cliproxy.Message) (string, error) {
		return s.generator.Complete(ctx, cliproxy.CompletionRequest{
			Messages:       messages,
			CacheKey:       promptCacheKey(meta),
			AllowWebSearch: true,
		})
	})
}
```

- [ ] **Step 2: `handleImageAnswer` 단순화, `generateImageAnswer` 제거**

`image_handler.go`에서 `handleImageAnswer`를 다음으로 교체:

```go
func (s *Service) handleImageAnswer(ctx context.Context, pending *pendingImageQuestion, result *ImageDownloadResult) {
	meta := pending.meta

	if !s.tryAcquireUserLock(ctx, meta) {
		return
	}

	defer s.releaseUserLock(meta)

	s.runAnswerPipeline(ctx, meta, pending.prompt, func(ctx context.Context, messages []cliproxy.Message) (string, error) {
		return s.imageGen.CompleteWithImage(ctx, messages, result.Data, result.MIMEType)
	})
}
```

`generateImageAnswer` 함수 전체 삭제. `ensureImageGenerationAvailable`은 Task 2에서 `handleIncomingImage`로 이동했으므로 여기서도 제거. `"fmt"` import 제거.

- [ ] **Step 3: 전체 bot 테스트 통과 확인**

Run: `go test ./internal/bot/... -count=1`
Expected: PASS

- [ ] **Step 4: lint 통과 확인**

Run: `golangci-lint run ./internal/bot/...`
Expected: PASS

- [ ] **Step 5: Commit**

```
refactor(bot): extract runAnswerPipeline to unify text and image answer flows
```

---

## Task 4: 이미지 질문 메트릭 보정

**Issue #7:** 이미지 질문에 `ObserveBotAskAccepted()` 메트릭이 누락되어 지표가 왜곡된다.

**Files:**
- Modify: `internal/bot/image_handler.go` — `handleAskImageCommand`에 메트릭 추가

- [ ] **Step 1: 구현 — `handleAskImageCommand`에 메트릭 추가**

`image_handler.go`의 `handleAskImageCommand`, ban/userID 체크 통과 후 `pendingImages.Store` 앞에 추가:

```go
func (s *Service) handleAskImageCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.isBannedUser(meta) {
		s.observeIgnoredCommand()
		s.logBannedUser(meta)

		return
	}

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		s.observeIgnoredCommand()

		return
	}

	s.metrics.ObserveBotAskAccepted()

	s.pendingImages.Store(userID, parsed.Prompt, meta)
	// ... rest unchanged
```

- [ ] **Step 2: 테스트 추가 — 메트릭 호출 검증**

`image_handler_test.go`에 추가:

```go
func TestHandleAskImageCommand_RecordsAskAccepted(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	imageGen := &stubImageGenerator{reply: "answer"}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, metrics)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: "room-1",
		UserID: "user-1",
		Text:   "!질문이미지 이 사진 뭐야?",
	})

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1", metrics.askAccepted)
	}
}
```

참고: `stubMetrics`에 `askAccepted` 필드가 없으면 추가. `ObserveBotAskAccepted()` 구현에서 `s.askAccepted++`.

- [ ] **Step 3: 테스트 통과 + lint 확인**

Run: `go test ./internal/bot/... -count=1 && golangci-lint run ./internal/bot/...`
Expected: PASS

- [ ] **Step 4: Commit**

```
fix(bot): record ask-accepted metric for image questions
```

---

## Task 5: pending image store TTL sweep

**Issue #5:** `pendingImageStore`에 TTL sweep이 없어 이미지 미전송 시 엔트리가 무기한 잔류.

**Files:**
- Modify: `internal/bot/pending_image.go:26-35`
- Test: `internal/bot/pending_image_test.go`

- [ ] **Step 1: 테스트 추가 — Store 시 만료 엔트리 정리 확인**

`pending_image_test.go`에 추가:

```go
func TestPendingImageStore_StoreSweepsExpired(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	store.Store("user-old", "old prompt", &messageContext{})

	store.mu.Lock()
	store.items["user-old"].storedAt = time.Now().Add(-31 * time.Second)
	store.mu.Unlock()

	store.Store("user-new", "new prompt", &messageContext{})

	store.mu.Lock()
	_, oldExists := store.items["user-old"]
	_, newExists := store.items["user-new"]
	store.mu.Unlock()

	if oldExists {
		t.Fatal("expired entry should be swept on Store")
	}

	if !newExists {
		t.Fatal("new entry should exist after Store")
	}
}
```

- [ ] **Step 2: 테스트 실패 확인**

Run: `go test ./internal/bot/... -v -run StoreSweepsExpired`
Expected: FAIL

- [ ] **Step 3: 구현 — `Store`에 opportunistic sweep 추가**

`pending_image.go`의 `Store` 메서드 수정:

```go
func (s *pendingImageStore) Store(userID, prompt string, meta *messageContext) {
	s.mu.Lock()
	defer s.mu.Unlock()

	now := time.Now()

	for id, item := range s.items {
		if now.Sub(item.storedAt) > pendingImageTTL {
			delete(s.items, id)
		}
	}

	s.items[userID] = &pendingImageQuestion{
		prompt:   prompt,
		meta:     meta,
		storedAt: now,
	}
}
```

- [ ] **Step 4: 전체 테스트 통과 확인**

Run: `go test ./internal/bot/... -v -run PendingImage`
Expected: PASS (기존 5개 + 신규 1개)

- [ ] **Step 5: Commit**

```
fix(bot): sweep expired entries on pending image store write
```

---

## Task 6: ban check 공통화

**Issue #6:** `handleAskCommand`, `handleAskUsageCommand`, `handleAskImageCommand`에 동일한 ban 체크 보일러플레이트가 반복.

**Files:**
- Modify: `internal/bot/service.go` — `rejectIfBanned` 헬퍼 추출, 3개 핸들러 단순화

- [ ] **Step 1: `rejectIfBanned` 헬퍼 추출**

`service.go`의 `isBannedUser`/`logBannedUser` 근처에 추가:

```go
// rejectIfBanned는 차단된 사용자이면 무시 메트릭을 기록하고 true를 반환한다.
func (s *Service) rejectIfBanned(meta *messageContext) bool {
	if !s.isBannedUser(meta) {
		return false
	}

	s.observeIgnoredCommand()
	s.logBannedUser(meta)

	return true
}
```

- [ ] **Step 2: 3개 핸들러에서 중복 제거**

`handleAskCommand`(service.go):
```go
func (s *Service) handleAskCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}
	// ... rest unchanged
```

`handleAskUsageCommand`(service.go):
```go
func (s *Service) handleAskUsageCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}
	// ... rest unchanged
```

`handleAskImageCommand`(image_handler.go):
```go
func (s *Service) handleAskImageCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}
	// ... rest unchanged
```

- [ ] **Step 3: 테스트 + lint 통과 확인**

Run: `go test ./internal/bot/... -count=1 && golangci-lint run ./internal/bot/...`
Expected: PASS

- [ ] **Step 4: Commit**

```
refactor(bot): extract rejectIfBanned to deduplicate ban check across handlers
```

---

## Task 7: 전용 이미지 다운로드 HTTP 클라이언트

**Issue #8:** `downloadImage`가 `http.DefaultClient`를 사용하여 전용 timeout 제어가 불가.

**Files:**
- Modify: `internal/bot/attachment.go:54`
- Test: `internal/bot/attachment_test.go`

- [ ] **Step 1: 구현 — 전용 HTTP 클라이언트 추가**

`attachment.go`에 추가 및 수정:

```go
const imageDownloadTimeout = 15 * time.Second

var imageHTTPClient = &http.Client{
	Timeout: imageDownloadTimeout,
}
```

`downloadImage` 내 `http.DefaultClient.Do(req)` -> `imageHTTPClient.Do(req)`:

```go
-	resp, err := http.DefaultClient.Do(req)
+	resp, err := imageHTTPClient.Do(req)
```

`"time"` import 추가.

- [ ] **Step 2: 테스트 추가 — 클라이언트 timeout 검증**

`attachment_test.go`에 추가. context timeout이 아닌 HTTP 클라이언트 자체 timeout이 작동하는지 검증:

```go
func TestDownloadImage_ClientTimeout(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		time.Sleep(2 * time.Second)
		w.WriteHeader(http.StatusOK)
	}))
	defer server.Close()

	orig := imageHTTPClient
	imageHTTPClient = &http.Client{Timeout: 50 * time.Millisecond}

	t.Cleanup(func() { imageHTTPClient = orig })

	_, err := downloadImage(t.Context(), server.URL+"/slow.jpg")
	if err == nil {
		t.Fatal("expected timeout error from HTTP client")
	}
}
```

- [ ] **Step 3: 테스트 통과 + lint 확인**

Run: `go test ./internal/bot/... -v -run "DownloadImage|ExtractImage" && golangci-lint run ./internal/bot/...`
Expected: PASS

- [ ] **Step 4: Commit**

```
fix(bot): use dedicated HTTP client with timeout for image download
```

---

## Task 8: admin 래퍼 계층 축소

**Issue #9:** `runOperatorIDAction` -> `handleOperatorMemoryAction` -> `handleNamedOperatorMemoryAction` 3단 래퍼. 중간 래퍼는 에러만 다시 감싸는 무의미한 계층.

**Files:**
- Modify: `internal/bot/admin_service.go:57-67,72-82,292-329`

- [ ] **Step 1: 호출부에서 `runOperatorIDAction` 직접 사용**

`executeAdminCommand`의 두 호출부를 수정:

```go
AdminActionMemoryDelete: func() (string, error) {
	return s.runOperatorIDAction(ctx, principal, command,
		func(id string) error { return s.admin.memory.DeleteMemory(ctx, principal.UserID, id) },
		"메모리 삭제 실패",
		"메모리 삭제 완료: id=%s",
	)
},
```

```go
AdminActionDLQRequeue: func() (string, error) {
	return s.runOperatorIDAction(ctx, principal, command,
		func(id string) error { return s.admin.memory.RequeueCaptureDLQ(ctx, principal.UserID, id) },
		"DLQ 재시도 실패",
		"DLQ 재시도 요청 완료: id=%s",
	)
},
```

- [ ] **Step 2: 중간 래퍼 2개 삭제**

`handleOperatorMemoryAction`과 `handleNamedOperatorMemoryAction` 함수 전체 삭제 (admin_service.go:313-329).

- [ ] **Step 3: 테스트 + lint 통과 확인**

Run: `go test ./internal/bot/... -v -run Admin && golangci-lint run ./internal/bot/...`
Expected: PASS

- [ ] **Step 4: Commit**

```
refactor(bot): collapse admin operator action wrappers to single layer
```

---

## Task 9: ImageGenerator 인터페이스 개선

**Issue #10:** `ImageGenerator`가 `[]cliproxy.Message`를 직접 노출하여 provider 세부사항이 bot 레이어에 누출.

**Files:**
- Modify: `internal/bot/service.go:44-47`

- [ ] **Step 1: 현재 구조 확인 및 제한사항 평가**

현재 인터페이스:
```go
type ImageGenerator interface {
	CompleteWithImage(ctx context.Context, messages []cliproxy.Message, imageData []byte, mimeType string) (string, error)
}
```

`[]cliproxy.Message`는 텍스트 `generator` 인터페이스의 `cliproxy.CompletionRequest`와 비대칭이며, provider 교체 비용이 크다.

근본적 개선(bot-package 전용 메시지 타입 + adapter 레이어)은 `generator` 인터페이스도 함께 변경해야 하므로 범위가 크다.

- [ ] **Step 2: 최소 개선 — 이미지 입력을 구조체로 통합**

현재 `imageData []byte, mimeType string` 파라미터를 `ImageDownloadResult`를 직접 사용하도록 변경:

```go
type ImageGenerator interface {
	CompleteWithImage(ctx context.Context, messages []cliproxy.Message, image *ImageDownloadResult) (string, error)
}
```

`internal/gemini/vision.go`의 `CompleteWithImage` 시그니처도 함께 변경:

```go
func (c *Client) CompleteWithImage(ctx context.Context, messages []cliproxy.Message, image *bot.ImageDownloadResult) (string, error) {
```

**주의:** 이 변경은 `bot` -> `gemini` 방향의 import cycle을 유발할 수 있다. `ImageDownloadResult`가 `bot` 패키지에 있으므로, gemini에서 bot을 import할 수 없다.

해결 방안:
- A) `ImageDownloadResult`를 별도 공유 패키지로 이동 (과도한 추상화)
- B) 인터페이스 파라미터를 `imageData []byte, mimeType string`으로 유지하되 호출부에서 구조체 사용 (현 상태 유지)
- C) 인터페이스에 bot-local 타입 `ImageInput`을 정의하고, gemini 측은 raw params 유지

**결론: 현재 구조에서 실질적 이점이 없으므로 skip.** `[]cliproxy.Message` 의존은 `generator` 인터페이스 전체 리디자인 시 함께 해결해야 할 과제로 기록만 한다.

- [ ] **Step 3: 향후 과제 기록**

이 이슈는 리팩터링 우선순위가 낮은 아키텍처 개선이므로, 현재 상태를 유지하고 향후 provider 추상화 리팩터링 시 함께 처리한다. 코드 변경 없음.

---

## Summary

| Task | Issue(s) | Risk | LOC delta (est.) |
|------|----------|------|------------------|
| 1 | #1 vision redundant timeout | Low | -3 |
| 2 | #2 + #4 pre-download checks | Low | +15 (impl) +40 (test) |
| 3 | #3 pipeline dedup | Medium | +45 (pipeline) -90 (dedup) |
| 4 | #7 image metrics | Low | +2 |
| 5 | #5 pending TTL sweep | Low | +8 (impl) +20 (test) |
| 6 | #6 ban check dedup | Low | +8 (helper) -12 (dedup) |
| 7 | #8 HTTP client | Low | +5 (impl) +15 (test) |
| 8 | #9 admin wrappers | Low | -17 |
| 9 | #10 interface | N/A | 0 (skip) |
