# SSE 스트리밍 + 진행 알림 구현 플랜

- **작성일**: 2026-04-04
- **리뷰**: Claude opus + GPT 5.4 독립 리뷰 완료, 전건 반영
- **선행 작업**: CLI Proxy v6.9.14 업데이트, config alias 4-6 추가, 구버전 정리 완료

---

## 1. 목표

1. `!질문` 경로를 non-streaming → **SSE streaming** 전환
2. **2단계 진행 알림** (10초 / 40초) — 긴 생성 중 사용자 피드백
3. **사용자별 알림 설정** (Valkey) + `!리셋 알림끄기/켜기` 명령어
4. **스트리밍 전용 HTTP 클라이언트 분리** — dual timeout 이슈 해결

---

## 2. 배경

### 2.1 SSE 타이밍 실측 (CLI Proxy v6.9.14, 2026-04-04 측정)

| 모델 | reasoning | 첫 텍스트 delta | 텍스트 스트리밍 | 총 소요 | keepalive |
|---|---|---|---|---|---|
| gpt-5.3-codex-spark (프로덕션) | ~1.3초 | ~1.3초 | ~0.4초 | **~1.7초** | 없음 |
| gpt-5.2 xhigh | ~85초 | ~85초 | ~19초 | **~1분 45초** | 30초마다 |
| claude-opus-4-6-thinking (Antigravity) | 없음 | 0.07초 | ~2분 35초 | **~2분 35초** | 없음 |

### 2.2 SSE 이벤트 흐름

**GPT 계열** (reasoning → text):
```
response.created           → 즉시
response.in_progress       → +4ms
output_item.added(reasoning) → +0.3초
output_item.done(reasoning)  → reasoning 완료 (수초~수분)
output_item.added(message)
content_part.added
output_text.delta          → ★ 첫 텍스트 토큰
output_text.delta          → ~50ms 간격 반복
response.completed
```

**Claude 계열** (Antigravity 경유, 즉시 text):
```
response.created           → 즉시
response.in_progress       → 즉시
output_item.added(message) → +60ms (reasoning 없음)
content_part.added
output_text.delta          → ★ 0.07초에 시작, 중간에 thinking pause 있음
output_text.delta          → ~20ms 간격, 2분 이상 지속
response.completed
```

### 2.3 Dual Timeout 이슈

`CLIPROXY_TIMEOUT` (기본 1분)이 두 곳에 동시 사용됨:

| 사용처 | 동작 | SSE 영향 |
|---|---|---|
| `http.Client.Timeout` | 요청 전체 (연결 + 헤더 + body) | ⚠️ SSE body 수신 포함, 1분 초과 시 끊김 |
| `GenerationTimeout` (context deadline) | generation 파이프라인 | context 기반, 설정값으로 제어 가능 |

opus-4-6-thinking이 2분 35초 → `http.Client.Timeout` 1분이면 중간에 끊김.

---

## 3. 적용 범위

| 경로 | 파이프라인 | 생성기 | 적용 |
|---|---|---|---|
| `!질문` (`handleAsk`) | `runAnswerPipeline` | `s.generator` (CLIProxy) | ✅ |
| `!이미지` (`handleImageAnswer`) | `runAnswerPipeline` | `s.imageGen` (Gemini) | ❌ |
| `!시뮬` (`sim_handler`) | 자체 파이프라인 | `s.generator` 직접 호출 | ❌ |
| `!법률` (`law_handler`) | 자체 파이프라인 | `s.generator` 직접 호출 | ❌ |

---

## 4. 이미 적용된 변경 (이전 세션)

**파일: `internal/cliproxy/client.go`**

- ✅ `FirstTokenFunc` 타입 추가 (line 22-23)
- ✅ `buildResponseParams()` 리팩터 (line 213-246)
- ✅ `CompleteStream()` + `runStream()` 추가 (line 248-296)
- ✅ `Client.streamOpenai *openai.Client` 필드 (line 44)
- ✅ `ClientOptions.StreamTimeout` 필드 — **제거 대상** (후술 6.1.3)
- ✅ `newStreamHTTPClient()` 함수 — **삭제 대상** (후술 6.1.2)
- ✅ `NewClient()` — 두 클라이언트 생성

**⚠️ 미완료 (최우선 작업)**:
- `runStream()`이 `c.openai`를 사용 중 → `c.streamOpenai`로 변경 필요 (line 269)

---

## 5. 변경 파일 목록 (14개)

| # | 파일 | 변경 | 신규 |
|---|---|---|---|
| 1 | `internal/cliproxy/client.go` | streamOpenai 분리 완성, Transport 공유, runStream 수정 | |
| 2 | `internal/cliproxy/client_test.go` | CompleteStream SSE mock 서버 테스트 | |
| 3 | `internal/config/config.go` | 3개 필드 추가 | |
| 4 | `internal/config/load_sections.go` | 환경변수 3개 로딩 | |
| 5 | `internal/config/validate.go` | 양수 + 순서 검증 | |
| 6 | `internal/config/config_test.go` | 새 env default/override/invalid 테스트 | |
| 7 | `configs/messages.ko.yml` | 메시지 7개 + bot.usage 업데이트 | |
| 8 | `internal/bot/notify_preference.go` | Valkey per-user 알림 설정 | ✅ |
| 9 | `internal/bot/notify_preference_test.go` | 알림 설정 테스트 | ✅ |
| 10 | `internal/bot/parser.go` | CommandNotifyOff/On + parseResetSubcommand | |
| 11 | `internal/bot/parser_test.go` | 새 명령어 파싱 테스트 | |
| 12 | `internal/bot/service.go` | streamGen 필드, 알림 로직, 핸들러, lock TTL | |
| 13 | `internal/bot/service_test.go` | 스트리밍 알림 + 토글 + failure 미전송 테스트 | |
| 14 | `internal/app/` (3파일) | 와이어링 | |

---

## 6. 상세 변경사항

### 6.1 `internal/cliproxy/client.go`

#### 6.1.1 `runStream()` → `c.streamOpenai` (최우선)

```go
// 변경 전 (현재 line 269)
stream := c.openai.Responses.NewStreaming(ctx, params)

// 변경 후
stream := c.streamOpenai.Responses.NewStreaming(ctx, params)
```

#### 6.1.2 Transport 인스턴스 공유 + `newStreamHTTPClient()` 삭제

`newStreamHTTPClient()` 함수를 삭제하고, `NewClient()`에서 Transport를 1번만 생성:

```go
func NewClient(...) *Client {
    normalizedOpt := withDefaultClientOptions(opt)
    normalizedOptPtr := &normalizedOpt
    transport := newTransport(normalizedOptPtr)  // 1번만 생성, connection pool 공유

    commonOpts := []option.RequestOption{
        option.WithBaseURL(normalizeBaseURL(baseURL)),
        option.WithAPIKey(strings.TrimSpace(apiKey)),
    }

    // non-streaming: http.Client.Timeout 적용 (기존 동작 유지)
    client := openai.NewClient(append(commonOpts,
        option.WithHTTPClient(&http.Client{
            Timeout:   normalizedOpt.Timeout,
            Transport: transport,
        }))...)

    // streaming: http.Client.Timeout 비활성 → context deadline만 사용
    streamClient := openai.NewClient(append(commonOpts,
        option.WithHTTPClient(&http.Client{
            Timeout:   0,
            Transport: transport,  // 같은 Transport 인스턴스
        }))...)

    return &Client{
        openai:       &client,
        streamOpenai: &streamClient,
        // ...
    }
}
```

**근거**: Transport 인스턴스를 공유하면 idle connection pool이 하나이므로 리소스 효율적. `newHTTPClient()` 함수도 필요 시 같은 패턴으로 정리.

#### 6.1.3 `ClientOptions.StreamTimeout` 제거

스트리밍 timeout의 authoritative owner는 `bot.Service`이다. `cliproxy.Client`는 `http.Client.Timeout: 0`만 설정하고, 실제 timeout은 서비스 레이어에서 context deadline으로 제어한다.

```go
type ClientOptions struct {
    Logger                *slog.Logger
    Timeout               time.Duration  // non-streaming 전용
    // StreamTimeout 제거
    DialTimeout           time.Duration
    // ... 나머지 동일
}
```

#### 6.1.4 `FirstTokenFunc` 용도 명확화

```go
// FirstTokenFunc는 스트리밍에서 첫 번째 텍스트 토큰 수신 시 한 번 호출되는 콜백이다.
// TTFB(Time-To-First-Token) 메트릭 기록에 사용한다.
// 진행 알림 로직에서는 사용하지 않는다 (순수 타이머 기반).
type FirstTokenFunc func()
```

### 6.2 `internal/config/`

#### 6.2.1 `config.go` — 3개 필드

```go
CLIProxyStreamTimeout    time.Duration  // 스트리밍 generation context timeout (기본 3분)
StreamNotifyFirstDelay   time.Duration  // 1차 알림 지연 (기본 10초)
StreamNotifySecondDelay  time.Duration  // 2차 알림 지연 (기본 40초)
```

#### 6.2.2 `load_sections.go` — `applyBotClientTimeoutEnvConfig()`에 추가

```go
cfg.CLIProxyStreamTimeout = envDuration("CLIPROXY_STREAM_TIMEOUT", 3*time.Minute)
cfg.StreamNotifyFirstDelay = envDuration("STREAM_NOTIFY_FIRST_DELAY", 10*time.Second)
cfg.StreamNotifySecondDelay = envDuration("STREAM_NOTIFY_SECOND_DELAY", 40*time.Second)
```

#### 6.2.3 `validate.go` — 검증 3개

```go
// 양수 검증 (기존 appendPositiveDuration 패턴)
appendPositiveDuration(cfg.CLIProxyStreamTimeout, "CLIPROXY_STREAM_TIMEOUT", ...)
appendPositiveDuration(cfg.StreamNotifyFirstDelay, "STREAM_NOTIFY_FIRST_DELAY", ...)
appendPositiveDuration(cfg.StreamNotifySecondDelay, "STREAM_NOTIFY_SECOND_DELAY", ...)

// 순서 검증
if cfg.StreamNotifySecondDelay <= cfg.StreamNotifyFirstDelay {
    // "STREAM_NOTIFY_SECOND_DELAY must be greater than STREAM_NOTIFY_FIRST_DELAY"
}
```

#### 6.2.4 `config_test.go`

- 기본값 확인 (3분, 10초, 40초)
- 환경변수 오버라이드 확인
- second <= first 검증 실패 확인
- 음수/0 검증 실패 확인

### 6.3 `configs/messages.ko.yml`

#### 6.3.1 `bot.usage` 업데이트 — 새 명령어 안내 추가

```yaml
bot:
  usage: |-
    사용 가능한 명령:
    - !질문 질문내용
    - !이미지 질문내용 (이미지 전송 후 30초 이내)
    - !한강
    - !리셋
    - !리셋 메모리
    - !리셋 메모리끄기
    - !리셋 메모리켜기
    - !리셋 알림끄기
    - !리셋 알림켜기
    - !변환 마크다운텍스트
    예시: !질문 오늘 일정 정리해줘
```

#### 6.3.2 `bot.notify.*` 7개 키

```yaml
  notify:
    progress: "답변을 생성하고 있습니다. 잠시만 기다려주세요."
    progress_extended: "복잡한 질문이라 시간이 좀 더 걸리고 있습니다."
    disabled: "답변 생성 알림이 비활성화되었습니다."
    enabled: "답변 생성 알림이 다시 활성화되었습니다."
    already_disabled: "답변 생성 알림이 이미 비활성화되어 있습니다."
    already_enabled: "답변 생성 알림이 이미 활성화되어 있습니다."
    toggle_failed: "알림 설정을 변경하지 못했습니다. 잠시 후 다시 시도해주세요."
```

### 6.4 `internal/bot/notify_preference.go` (신규)

#### 인터페이스

```go
type notifyPreference interface {
    IsNotifyEnabled(ctx context.Context, userID string) (bool, error)
    SetNotifyEnabled(ctx context.Context, userID string, enabled bool) error
}
```

#### Valkey 구현

- 키 패턴: `chatbot:notify:pref:{userID}` (기존 `chatbot:*` prefix 관례)
- 값: `"0"` = disabled, 키 없음 = enabled (기본값)
- TTL: 무제한 (`0`) — 사용자 설정이므로 expire 안 함
- 알림 전송 직전에만 조회 (빠른 응답에서는 Valkey 호출 없음)

#### no-op 기본 구현

```go
// notifyPref가 nil일 때 사용. 항상 enabled 반환.
type noopNotifyPreference struct{}

func (noopNotifyPreference) IsNotifyEnabled(_ context.Context, _ string) (bool, error) {
    return true, nil
}

func (noopNotifyPreference) SetNotifyEnabled(_ context.Context, _ string, _ bool) error {
    return nil
}
```

#### 영속성 결정

Valkey에 저장하는 이유:
- bot-local 기능 (memory-service 관여 불필요)
- 빠른 읽기 (HTTP 호출 없음)
- 기존 sim state, session 저장 패턴과 동일

트레이드오프:
- Valkey restart/flush 시 기본값(enabled)으로 복귀
- 이는 의도된 동작: 사용자가 알림을 끈 상태에서 복귀해도 안전 (알림이 켜지는 것은 무해)

### 6.5 `internal/bot/parser.go`

```go
const (
    // 기존 ...
    CommandNotifyOff CommandKind = "notify_off"
    CommandNotifyOn  CommandKind = "notify_on"
)

func parseResetSubcommand(rest string) ParsedCommand {
    switch strings.TrimSpace(rest) {
    // 기존 case들 ...
    case "알림끄기":
        return ParsedCommand{Accepted: true, Kind: CommandNotifyOff}
    case "알림켜기":
        return ParsedCommand{Accepted: true, Kind: CommandNotifyOn}
    default:
        return ParsedCommand{}
    }
}
```

### 6.6 `internal/bot/service.go` — 핵심 변경

#### 6.6.1 새 인터페이스 + 필드 (compile-time 안전)

```go
// type assertion 대신 별도 필드를 사용하여 compile-time 안전성 확보
type streamGenerator interface {
    CompleteStream(ctx context.Context, req cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (string, error)
}

type Service struct {
    // 기존 ...
    generator               generator
    streamGen               streamGenerator    // nil이면 non-streaming fallback
    streamGenerationTimeout time.Duration      // CLIPROXY_STREAM_TIMEOUT (기본 3분)
    streamNotifyFirstDelay  time.Duration      // 1차 알림 (기본 10초)
    streamNotifySecondDelay time.Duration      // 2차 알림 (기본 40초)
    notifyPref              notifyPreference   // per-user 알림 설정
    // ...
}

type Options struct {
    // 기존 ...
    StreamGenerationTimeout time.Duration
    StreamNotifyFirstDelay  time.Duration
    StreamNotifySecondDelay time.Duration
    NotifyPreference        notifyPreference
}
```

#### 6.6.2 `NewService` — streamGen 자동 탐지

```go
func NewService(..., generator generator, ...) (*Service, error) {
    // ...
    var sg streamGenerator
    if impl, ok := generator.(streamGenerator); ok {
        sg = impl
    }

    np := opts.NotifyPreference
    if np == nil {
        np = noopNotifyPreference{}
    }

    return &Service{
        generator:               generator,
        streamGen:               sg,
        streamGenerationTimeout: defaults.PositiveDuration(opts.StreamGenerationTimeout, 3*time.Minute),
        streamNotifyFirstDelay:  defaults.PositiveDuration(opts.StreamNotifyFirstDelay, 10*time.Second),
        streamNotifySecondDelay: defaults.PositiveDuration(opts.StreamNotifySecondDelay, 40*time.Second),
        notifyPref:              np,
        // ...
    }, nil
}
```

#### 6.6.3 `commandHandlers` 등록

```go
var commandHandlers = map[CommandKind]commandHandler{
    // 기존 ...
    CommandNotifyOff: (*Service).handleNotifyOffCommand,
    CommandNotifyOn:  (*Service).handleNotifyOnCommand,
}
```

#### 6.6.4 `handleAskCommand` — user lock TTL 수정

```go
func (s *Service) handleAskCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
    if s.rejectIfBanned(meta) {
        return
    }

    // 스트리밍 가능 시 streamGenerationTimeout(3분), 아니면 기존 generationTimeout(1분)
    lockTimeout := s.generationTimeout
    if s.streamGen != nil {
        lockTimeout = s.streamGenerationTimeout
    }

    release, ok := s.acquireUserLock(ctx, meta, userLockScopeAsk, lockTimeout+userLockSlack)
    if !ok {
        return
    }
    defer release()

    s.metrics.ObserveBotAskAccepted()
    s.handleAsk(ctx, meta, parsed.Prompt)
}
```

#### 6.6.5 `handleAsk` — 스트리밍 + 2단계 알림

```go
func (s *Service) handleAsk(ctx context.Context, meta *messageContext, promptText string) {
    timeout := s.generationTimeout
    if s.streamGen != nil {
        timeout = s.streamGenerationTimeout
    }

    s.runAnswerPipeline(ctx, meta, promptText, CommandAsk, timeout,
        func(ctx context.Context, messages []cliproxy.Message) (string, error) {
            req := cliproxy.CompletionRequest{
                Messages:       messages,
                CacheKey:       promptCacheKey(meta),
                AllowWebSearch: true,
            }

            // 스트리밍 미지원 → 기존 경로
            if s.streamGen == nil {
                return s.generator.Complete(ctx, req)
            }

            // 스트리밍 + 알림 goroutine
            doneCh := make(chan struct{})
            go s.runStreamNotifiers(ctx, meta, doneCh)

            answer, err := s.streamGen.CompleteStream(ctx, req, nil)
            close(doneCh)
            return answer, err
        })
}
```

#### 6.6.6 `runStreamNotifiers` — 2단계 타이머

```go
func (s *Service) runStreamNotifiers(ctx context.Context, meta *messageContext, doneCh <-chan struct{}) {
    // 1차 알림 (10초)
    select {
    case <-time.After(s.streamNotifyFirstDelay):
        s.maybeSendNotify(ctx, meta, "bot.notify.progress")
    case <-doneCh:
        return
    case <-ctx.Done():
        return
    }

    // 2차 알림 (나머지 시간: 40초 - 10초 = 30초)
    remaining := s.streamNotifySecondDelay - s.streamNotifyFirstDelay
    select {
    case <-time.After(remaining):
        s.maybeSendNotify(ctx, meta, "bot.notify.progress_extended")
    case <-doneCh:
        return
    case <-ctx.Done():
        return
    }
}
```

#### 6.6.7 `maybeSendNotify` — select race 방지 + context 분리 + 로깅

```go
func (s *Service) maybeSendNotify(ctx context.Context, meta *messageContext, msgKey string) {
    // select race 방지: ctx가 이미 취소된 경우 전송하지 않음
    if ctx.Err() != nil {
        s.logNotifyEvent(meta, msgKey, "skipped_ctx_done")
        return
    }

    // per-user 설정 확인
    enabled, err := s.notifyPref.IsNotifyEnabled(ctx, meta.userID)
    if err != nil && s.logger != nil {
        s.logger.Warn("notify_preference_check_failed",
            slog.Any("error", err), slog.String("user_id", meta.userID))
    }
    if !enabled && err == nil {
        s.logNotifyEvent(meta, msgKey, "skipped_pref_disabled")
        return
    }

    // 알림 전송: Iris client timeout(10초)에 의존
    // sendReplyWithPolicy 내부에서 context.WithoutCancel을 사용하므로
    // 별도 WithTimeout 래핑은 불필요 (이중 래핑 방지)
    s.sendReplyWithPolicy(ctx, meta, s.messages.Get(msgKey),
        replyPolicy{failureLog: "send stream notify failed"})

    s.logNotifyEvent(meta, msgKey, "sent")
}

func (s *Service) logNotifyEvent(meta *messageContext, msgKey, event string) {
    if s.logger == nil {
        return
    }
    s.logger.Debug("stream_notify",
        slog.String("room", meta.roomID),
        slog.String("user_id", meta.userID),
        slog.String("msg_key", msgKey),
        slog.String("event", event))
}
```

**`maybeSendNotify` context 설계 근거**:
- `sendReplyWithPolicy` → `sendReply` → `replyContext`가 내부적으로 `context.WithoutCancel(ctx)`를 적용함
- 따라서 `maybeSendNotify`에서 별도 `context.WithTimeout(context.WithoutCancel(ctx), 10s)`를 설정해도 실제 전송 경로에서 무시됨
- 실제 전송 timeout은 Iris client의 `http.Client.Timeout` (10초, `IRIS_HTTP_TIMEOUT_SECONDS`)이 제어
- 이중 래핑 대신 Iris client timeout에 의존하는 것으로 결정

#### 6.6.8 알림 토글 핸들러 (`handleMemoryToggle` 패턴 재사용)

```go
func (s *Service) handleNotifyOffCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
    s.handleNotifyToggle(ctx, meta, false)
}

func (s *Service) handleNotifyOnCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
    s.handleNotifyToggle(ctx, meta, true)
}

func (s *Service) handleNotifyToggle(ctx context.Context, meta *messageContext, enable bool) {
    current, err := s.notifyPref.IsNotifyEnabled(ctx, meta.userID)
    if err != nil && s.logger != nil {
        s.logger.Warn("notify_preference_check_failed",
            slog.Any("error", err), slog.String("user_id", meta.userID))
    }

    if err == nil && current == enable {
        var msg string
        if enable {
            msg = s.messages.Get("bot.notify.already_enabled")
        } else {
            msg = s.messages.Get("bot.notify.already_disabled")
        }
        s.sendReplyWithPolicy(ctx, meta, msg, replyPolicy{failureLog: "send notify already toggled"})
        return
    }

    if setErr := s.notifyPref.SetNotifyEnabled(ctx, meta.userID, enable); setErr != nil {
        if s.logger != nil {
            s.logger.Warn("notify_preference_set_failed",
                slog.Any("error", setErr), slog.String("user_id", meta.userID))
        }
        s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.notify.toggle_failed"),
            replyPolicy{failureLog: "send notify toggle failure"})
        return
    }

    var msg string
    if enable {
        msg = s.messages.Get("bot.notify.enabled")
    } else {
        msg = s.messages.Get("bot.notify.disabled")
    }
    s.sendReplyWithPolicy(ctx, meta, msg, replyPolicy{failureLog: "send notify toggle"})
}
```

### 6.7 `internal/app/` — 와이어링

#### 6.7.1 `app.go` — `requiredBotMessageKeys`에 7개 추가

```go
"bot.notify.progress",
"bot.notify.progress_extended",
"bot.notify.disabled",
"bot.notify.enabled",
"bot.notify.already_disabled",
"bot.notify.already_enabled",
"bot.notify.toggle_failed",
```

#### 6.7.2 `bot_builder.go` — `bot.Options`에 전달

```go
&bot.Options{
    // 기존 ...
    StreamGenerationTimeout: in.Cfg.CLIProxyStreamTimeout,
    StreamNotifyFirstDelay:  in.Cfg.StreamNotifyFirstDelay,
    StreamNotifySecondDelay: in.Cfg.StreamNotifySecondDelay,
    NotifyPreference:        notifyPrefStore,
}
```

`notifyPrefStore`는 `buildBotRuntime`에서 Valkey client로 생성:
```go
notifyPrefStore := bot.NewValkeyNotifyPreference(in.ValkeyClient)
```

#### 6.7.3 `bot_builder_clients.go` — `cliproxy.ClientOptions` 변경 없음

`StreamTimeout` 필드가 제거되었으므로 기존 코드 그대로.

---

## 7. 테스트 목록

### 7.1 `internal/cliproxy/client_test.go`

- SSE mock HTTP 서버로 `CompleteStream` 정상 응답 확인
- 스트림 중간 에러 처리 확인
- `onFirstToken` 콜백 호출 확인
- breaker 동작 확인 (스트리밍 경로)

### 7.2 `internal/config/config_test.go`

- `CLIPROXY_STREAM_TIMEOUT` 기본값 3분 확인
- `STREAM_NOTIFY_FIRST_DELAY` 기본값 10초 확인
- `STREAM_NOTIFY_SECOND_DELAY` 기본값 40초 확인
- 환경변수 오버라이드 확인
- second <= first 검증 실패 확인
- 음수/0 검증 실패 확인

### 7.3 `internal/bot/parser_test.go`

- `!리셋 알림끄기` → `CommandNotifyOff` 파싱
- `!리셋 알림켜기` → `CommandNotifyOn` 파싱

### 7.4 `internal/bot/notify_preference_test.go`

- 기본값 (키 없음 → enabled) 확인
- SetNotifyEnabled(false) → IsNotifyEnabled → false 확인
- SetNotifyEnabled(true) → 키 삭제 → 기본값 복귀 확인
- no-op 구현 테스트

### 7.5 `internal/bot/service_test.go`

- 스트리밍 generator가 있을 때 `handleAsk`가 스트리밍 경로 사용 확인
- 스트리밍 generator가 nil일 때 non-streaming fallback 확인
- 10초 후 1차 알림 전송 확인
- 40초 후 2차 알림 전송 확인
- 빠른 응답 (< 10초) 시 알림 없음 확인
- generation failure 후 알림 미전송 확인
- 알림 비활성화 사용자에게 알림 미전송 확인
- 알림 토글 (on → off, off → on, 이미 동일 상태, 에러) 테스트

---

## 8. 구현 순서

1. **CLIProxy Client 완성** — `runStream` → `streamOpenai`, Transport 공유, `StreamTimeout` 제거
2. **Config** — 3개 필드 + 환경변수 + 검증 + 테스트
3. **Messages** — 7개 키 + `bot.usage` 업데이트
4. **Notify Preference** — 새 파일 + 테스트
5. **Parser** — `CommandNotifyOff/On` + 테스트
6. **Service** — `streamGen` 필드, `handleAsk` 수정, lock TTL, 알림 goroutine, 토글 핸들러 + 테스트
7. **App 와이어링** — Options + required keys
8. **검증** — `go test ./...` + `./scripts/pre-commit-go-checks.sh` + `./scripts/build-go-binaries.sh`

---

## 9. 환경변수 요약

| 환경변수 | 기본값 | 설명 |
|---|---|---|
| `CLIPROXY_STREAM_TIMEOUT` | `3m` | 스트리밍 generation context timeout |
| `STREAM_NOTIFY_FIRST_DELAY` | `10s` | 1차 진행 알림 발송 기준 |
| `STREAM_NOTIFY_SECOND_DELAY` | `40s` | 2차 진행 알림 발송 기준 (> first) |

기존 `CLIPROXY_TIMEOUT` (기본 1분)은 non-streaming 경로에서만 사용 (변경 없음).

---

## 10. 리뷰 결과 반영 사항

두 번의 독립 리뷰 (Claude opus, GPT 5.4)에서 나온 발견사항 전건 반영:

### Blocking (2건 — Claude opus)

| ID | 항목 | 반영 |
|---|---|---|
| B1 | user lock TTL이 스트리밍 timeout에 맞지 않음 | `handleAskCommand`에서 `streamGenerationTimeout` 사용 (6.6.4) |
| B2 | `runStream()`의 `c.openai` → `c.streamOpenai` 변경이 최우선 | 구현 순서 1번으로 지정 (6.1.1) |

### Warning (9건)

| ID | 출처 | 항목 | 반영 |
|---|---|---|---|
| W1 | Claude | 알림 goroutine context lifecycle | `sendReplyWithPolicy` 내부 `WithoutCancel` 동작에 의존, Iris client timeout이 실제 제어자 (6.6.7) |
| W2 | Claude | `bot.usage` 미업데이트 | 새 명령어 안내 추가 (6.3.1) |
| W3 | Claude | Transport 인스턴스 미공유 | `newTransport()` 1번 호출, 양쪽 공유 (6.1.2) |
| W4 | Claude | Breaker 오염 가능성 | 초기 구현에서 공유 유지, `breakerExcludesError`가 `DeadlineExceeded` 제외하므로 대부분 안전. 모니터링 후 분리 |
| W5 | Claude | Valkey 키 네이밍 패턴 불일치 | `chatbot:notify:pref:{userID}`로 변경 (6.4) |
| W6 | GPT | `maybeSendNotify` 10초 deadline 무보장 | `WithTimeout` 제거, Iris client timeout에 의존 명시 (6.6.7) |
| W7 | GPT | Valkey flush 시 설정 초기화 | TTL 무제한 설정 + 동작 문서화 (6.4) |
| W8 | GPT | 환경변수 양수 검증 누락 | `validate.go`에 3개 양수 검증 추가 (6.2.3) |
| W9 | GPT | select race: stale 알림 | `ctx.Err()` 재확인 추가 (6.6.7) |

### Improvement (6건)

| ID | 출처 | 항목 | 반영 |
|---|---|---|---|
| I1 | Claude | type assertion → 별도 필드 | `Service.streamGen` 필드 (compile-time) (6.6.1) |
| I2 | Claude | `bot.stream.*` → `bot.notify.*` | 키 구조 통합 (6.3.2) |
| I3 | Claude | `FirstTokenFunc` 용도 불명확 | TTFB 메트릭용으로 명시 (6.1.4) |
| I4 | GPT | `notifyPref` default contract | `noopNotifyPreference` 기본 구현 (6.4) |
| I5 | GPT | `StreamTimeout` 이중 소유 | `ClientOptions.StreamTimeout` 제거 (6.1.3) |
| I6 | GPT | 알림 로그/메트릭 부재 | `logNotifyEvent` 추가 (6.6.7) |

---

## 11. 리스크

| 항목 | 설명 | 완화 |
|---|---|---|
| `http.Client.Timeout = 0` | context leak 시 연결 무한 유지 | generation context에 항상 deadline 있음 (3분) |
| Valkey preference 휘발 | restart/flush 시 기본값 복귀 | 의도된 동작, 안전한 방향 (enabled로 복귀) |
| Breaker 공유 | 스트리밍 실패가 비스트리밍 breaker 오염 가능 | `DeadlineExceeded` 이미 제외, 모니터링 후 분리 |
| 2단계 알림 + generation failure | 10초에 알림 → 11초에 실패 → 알림 + 에러 2건 | 카톡 인스레드 전송이므로 자연스러운 UX |
| `CLIPROXY_STREAM_TIMEOUT` vs `CLIPROXY_TIMEOUT` 혼동 | 두 변수가 다른 용도 | 변수명에 STREAM 명시, 문서화 |
