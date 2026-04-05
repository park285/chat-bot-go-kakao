# 일반 답변 파이프라인

목적: 사용자에게 보여줄 답변과 세션에 저장할 답변을 분리하고, actual model과 usage가 ask 경로를 통해 보존되게 만든다.

선행 문서: `01-OVERVIEW.md`, `10-SESSION-BOUNDARY.md`, `20-CLIPROXY-AND-PATCH-ADAPTER.md`
## 6) `internal/bot/service.go`

### 변경 목적
- bot 경계가 `cliproxy` DTO를 session 계층으로 누수시키지 않게 만든다.
- 모델 alias 충돌을 서비스 시작 시점에 차단한다.

### interface 치환

```go
type sessionStore interface {
    Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
    AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage session.Usage, model string) error
    AppendTurnPairManaged(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage session.Usage, model string) error
    Reset(ctx context.Context, roomID, threadID, userID string) error
}

type generator interface {
    Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type streamGenerator interface {
    CompleteStream(ctx context.Context, req *cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error)
}
```

### helper 추가

```go
func toSessionUsage(usage cliproxy.TokenUsage) session.Usage {
    return session.Usage{
        InputTokens:     usage.InputTokens,
        OutputTokens:    usage.OutputTokens,
        TotalTokens:     usage.TotalTokens,
        CachedInput:     usage.CachedInput,
        ReasoningOutput: usage.ReasoningOutput,
    }
}

func firstNonEmpty(values ...string) string {
    for _, value := range values {
        if trimmed := strings.TrimSpace(value); trimmed != "" {
            return trimmed
        }
    }

    return ""
}

func normalizeAllowedModels(models []string) []string {
    seen := make(map[string]struct{}, len(models))
    out := make([]string, 0, len(models))

    for _, model := range models {
        trimmed := strings.TrimSpace(model)
        if trimmed == "" {
            continue
        }

        key := strings.ToLower(trimmed)
        if _, ok := seen[key]; ok {
            continue
        }

        seen[key] = struct{}{}
        out = append(out, trimmed)
    }

    return out
}
```

### `NewService` 내부 대입 변경

```go
normalizedAllowedModels := normalizeAllowedModels(opts.SessionAllowedModels)
...
if err := validateUserFacingModelAliases(normalizedAllowedModels); err != nil {
    return nil, fmt.Errorf("validate session model aliases: %w", err)
}
...
sessionAllowedModels: normalizedAllowedModels,
```

### `validateServiceOptions` 보강

```go
func validateServiceOptions(opts *Options) error {
    if opts == nil {
        return nil
    }

    if err := validateUserFacingModelAliases(normalizeAllowedModels(opts.SessionAllowedModels)); err != nil {
        return fmt.Errorf("validate session allowed models: %w", err)
    }

    if !opts.StructuredOutputsEnabled {
        return nil
    }

    if len(opts.StructuredOutputSchema) == 0 {
        return errors.New("structured output schema is required when structured outputs are enabled")
    }

    if len(opts.StructuredOutputLawSchema) == 0 {
        return errors.New("structured output law schema is required when structured outputs are enabled")
    }

    if len(opts.StructuredOutputSimSchema) == 0 {
        return errors.New("structured output sim schema is required when structured outputs are enabled")
    }

    if opts.StructuredOutputRenderer == nil {
        return errors.New("structured output renderer is required when structured outputs are enabled")
    }

    return nil
}
```

> 주의: 이 파일은 `strings` import가 추가되어야 한다.

---

---

## 7) `internal/bot/service_structured_outputs.go`

### 변경 목적
- 사용자용 렌더링 결과와 저장용 canonical answer body를 분리한다.
- 세션과 memory capture가 UI decoration을 기억하지 않게 만든다.

### 전체 치환

```go
package bot

import (
    "log/slog"
    "strings"

    "github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
    botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
)

const (
    structuredResponseFormatName    = "assistant_response"
    structuredLawResponseFormatName = "law_response"
    structuredSimResponseFormatName = "sim_response"
)

type answerOutput struct {
    ReplyText   string
    StorageText string
}

func (s *Service) shouldUseStructuredOutputs(commandKind CommandKind) bool {
    if s == nil || !s.structuredOutputsEnabled {
        return false
    }

    switch commandKind {
    case CommandAsk, CommandLaw, CommandSimStart, CommandSimAction:
        return true
    default:
        return false
    }
}

func (s *Service) structuredResponseFormat(commandKind CommandKind) *cliproxy.ResponseFormat {
    switch commandKind {
    case CommandAsk:
        return structuredResponseFormatForSchema(structuredResponseFormatName, s.structuredOutputSchema)
    case CommandLaw:
        return structuredResponseFormatForSchema(structuredLawResponseFormatName, s.structuredOutputLawSchema)
    case CommandSimStart, CommandSimAction:
        return structuredResponseFormatForSchema(structuredSimResponseFormatName, s.structuredOutputSimSchema)
    default:
        return nil
    }
}

func (s *Service) processAnswerOutput(meta *messageContext, promptText string, commandKind CommandKind, rawAnswer string) string {
    return s.prepareAnswerOutput(meta, promptText, commandKind, rawAnswer).ReplyText
}

func (s *Service) prepareAnswerOutput(meta *messageContext, promptText string, commandKind CommandKind, rawAnswer string) answerOutput {
    storageText := strings.TrimSpace(rawAnswer)
    replyText := s.renderAnswerOutput(rawAnswer)

    if !s.shouldUseStructuredOutputs(commandKind) || s.structuredOutputRenderer == nil {
        return answerOutput{ReplyText: replyText, StorageText: storageText}
    }

    parsed, parseMeta, err := botresponse.Parse(rawAnswer)
    if err != nil {
        s.logStructuredOutputFallback(meta, commandKind, "parse_failed", err)
        return answerOutput{ReplyText: replyText, StorageText: storageText}
    }

    if parseMeta.UsedFallback {
        s.logStructuredOutputFallback(meta, commandKind, "parse_recovered", nil)
    }

    storageText = strings.TrimSpace(parsed.AnswerBody)
    fallbackReply := s.renderAnswerOutput(storageText)

    rendered, err := s.structuredOutputRenderer.Render(&parsed, botresponse.RenderContext{
        Locale:      botresponse.ResolveLocale(promptText),
        CurrentTime: currentTimeInKSTNow(),
    })
    if err != nil {
        s.logStructuredOutputFallback(meta, commandKind, "render_failed", err)
        return answerOutput{ReplyText: fallbackReply, StorageText: storageText}
    }

    return answerOutput{
        ReplyText:   s.renderAnswerOutput(rendered),
        StorageText: storageText,
    }
}

func (s *Service) logStructuredOutputFallback(meta *messageContext, commandKind CommandKind, reason string, err error) {
    attrs := []any{slog.String("reason", reason)}

    if err != nil {
        attrs = append(attrs, slog.Any("error", err))
    }

    s.logAnswerPipelineStage(meta, commandKind, "structured_output_fallback", attrs)

    if s.logger == nil {
        return
    }

    logAttrs := []any{
        slog.String("room", meta.roomID),
        slog.String("user_id", meta.userID),
        slog.String("reason", reason),
    }

    if err != nil {
        logAttrs = append(logAttrs, slog.Any("error", err))
    }

    s.logger.Warn("structured_output_fallback", logAttrs...)
}

func structuredResponseFormatForSchema(name string, schema map[string]any) *cliproxy.ResponseFormat {
    if strings.TrimSpace(name) == "" || len(schema) == 0 {
        return nil
    }

    return &cliproxy.ResponseFormat{
        Name:   name,
        Schema: schema,
        Strict: true,
    }
}
```

---

---

## 8) `internal/bot/service_pipeline.go`

### 변경 목적
- ask 경로가 `actual model`, `usage`, `StorageText`를 모두 세션 append에 넘기게 만든다.
- compaction / capture가 reply decoration이 아니라 canonical answer body를 기준으로 움직이게 만든다.

### `generateFunc` 교체

```go
type generateFunc func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error)
```

### `runAnswerPipeline` 치환

```go
func (s *Service) runAnswerPipeline(
    ctx context.Context,
    meta *messageContext,
    promptText string,
    commandKind CommandKind,
    generationTimeout time.Duration,
    generate generateFunc,
) {
    if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
        s.handleGuardFailure(ctx, meta, err)

        return
    }

    s.logAnswerPipelineStage(meta, commandKind, "start", nil)

    s.resolveMemoryPreference(ctx, meta, commandKind)

    composer := newPromptComposer(s.prompts, s.guard, s.logger)
    if s.shouldUseStructuredOutputs(commandKind) {
        composer = newStructuredPromptComposer(s.prompts, s.guard, s.logger)
    }

    messages, err := s.composeAnswerMessages(ctx, meta, promptText, commandKind, composer)
    if err != nil {
        s.handleComposeError(ctx, meta, composer, err)

        return
    }

    answerResult, err := s.generateAnswer(ctx, meta, promptText, commandKind, generationTimeout, messages, generate)
    if err != nil {
        return
    }

    output := s.prepareAnswerOutput(meta, promptText, commandKind, answerResult.Text)
    if err := validateGeneratedAnswer(output.ReplyText); err != nil {
        s.handleAnswerBlocked(ctx, meta, err)

        return
    }

    if !s.sendAnswerAndLog(ctx, meta, commandKind, output.ReplyText) {
        return
    }

    s.finalizeAnswer(
        ctx,
        meta,
        promptText,
        output.StorageText,
        toSessionUsage(answerResult.Usage),
        firstNonEmpty(answerResult.Model, meta.sessionModel),
    )
}
```

### `handleAsk`의 closure 교체

```go
func (s *Service) handleAsk(ctx context.Context, meta *messageContext, promptText string) {
    timeout := s.generationTimeout
    if s.streamGen != nil {
        timeout = s.streamGenerationTimeout
    }

    s.runAnswerPipeline(ctx, meta, promptText, CommandAsk, timeout,
        func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
            req := cliproxy.CompletionRequest{
                Messages:       messages,
                CacheKey:       promptCacheKey(meta),
                AllowWebSearch: true,
                Model:          meta.sessionModel,
                Temperature:    meta.sessionTemperature,
            }

            if format := s.structuredResponseFormat(CommandAsk); format != nil {
                req.ResponseFormat = format
            }

            if s.streamGen == nil {
                return s.generator.Complete(ctx, &req)
            }

            doneCh := make(chan struct{})
            go s.runStreamNotifiers(ctx, meta, doneCh)

            answer, err := s.streamGen.CompleteStream(ctx, &req, nil)
            close(doneCh)

            if err != nil {
                return cliproxy.CompletionResult{}, fmt.Errorf("streaming generation: %w", err)
            }

            return answer, nil
        })
}
```

### `executeGenerate` / `generateAnswer` 치환

```go
func (s *Service) executeGenerate(
    ctx context.Context,
    messages []cliproxy.Message,
    generate generateFunc,
) (cliproxy.CompletionResult, error) {
    type generationResult struct {
        answer cliproxy.CompletionResult
        err    error
    }

    resultCh := make(chan generationResult, 1)

    go func() {
        answer, err := generate(ctx, messages)
        resultCh <- generationResult{answer: answer, err: err}
    }()

    select {
    case <-ctx.Done():
        return cliproxy.CompletionResult{}, fmt.Errorf("generation context done: %w", ctx.Err())
    case result := <-resultCh:
        return result.answer, result.err
    }
}

func (s *Service) generateAnswer(
    ctx context.Context,
    meta *messageContext,
    promptText string,
    commandKind CommandKind,
    generationTimeout time.Duration,
    messages []cliproxy.Message,
    generate generateFunc,
) (cliproxy.CompletionResult, error) {
    generationCtx, cancel := s.newGenerationContext(ctx, generationTimeout)
    defer cancel()

    generateStartedAt := time.Now()

    s.logAnswerPipelineStage(meta, commandKind, "generation_started", []any{
        slog.Duration("generation_timeout", generationTimeout),
    })

    answer, err := s.executeGenerate(generationCtx, messages, generate)
    if err != nil {
        s.logAnswerPipelineStage(meta, commandKind, "generation_failed", []any{
            slog.Duration("elapsed", time.Since(generateStartedAt)),
            slog.Any("error", err),
        })

        s.handleGenerationError(ctx, meta, promptText, generationTimeout, err)

        return cliproxy.CompletionResult{}, fmt.Errorf("generate answer: %w", err)
    }

    s.logAnswerPipelineStage(meta, commandKind, "generation_succeeded", []any{
        slog.Duration("elapsed", time.Since(generateStartedAt)),
        slog.Int("answer_length", utf8.RuneCountInString(strings.TrimSpace(answer.Text))),
    })

    return answer, nil
}
```

### `finalizeAnswer` 치환

```go
func (s *Service) finalizeAnswer(ctx context.Context, meta *messageContext, promptText, storageAnswer string, usage session.Usage, model string) {
    appendCtx, cancel := s.newSessionAppendContext(ctx)
    defer cancel()

    model = strings.TrimSpace(model)

    var appendErr error

    if meta.activeSessionID != "" {
        appendErr = s.sessions.AppendTurnPairManaged(appendCtx, meta.activeSessionID, meta.roomID, meta.userID, promptText, storageAnswer, usage, model)
    } else {
        keys := meta.sessionKeyArgs()
        appendErr = s.sessions.AppendTurnPair(appendCtx, keys.roomID, keys.threadID, keys.userID, promptText, storageAnswer, usage, model)
    }

    if appendErr != nil && s.logger != nil {
        s.logger.Warn("session_append_failed", slog.Any("error", appendErr))
    }

    if meta.activeSessionID != "" && s.metadataRepo != nil && appendErr == nil {
        if incrErr := s.metadataRepo.IncrementTurnCount(appendCtx, meta.activeSessionID, promptText); incrErr != nil && s.logger != nil {
            s.logger.Warn("session_metadata_incr_failed", slog.Any("error", incrErr), slog.String("session_id", meta.activeSessionID))
        }
    }

    if s.memoryCapture != nil && meta.memoryEnabled {
        s.memoryCapture.Enqueue(ctx, meta.roomID, meta.userID, meta.captureThreadID(), promptText, storageAnswer)
    }
}
```

---
