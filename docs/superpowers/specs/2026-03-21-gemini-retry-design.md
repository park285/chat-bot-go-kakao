# Gemini GenerateContent Retry Design

## Problem

`google.golang.org/genai` SDK v1.50.0의 `GenerateContent` 호출에 내장 재시도가 없다.
업로드(`maxRetryCount = 3`)에만 재시도가 구현되어 있고, `sendRequest` -> `doRequest` 경로는 단일 시도 후 에러를 반환한다.

프로덕션에서 Gemini Vision API가 504 DEADLINE_EXCEEDED를 반환하며 사용자에게 "답변을 생성하지 못했습니다" 에러가 노출되었다.

```
ERR generation_failed error="gemini vision generate: generate gemini content:
    Error 504, Message: Deadline expired before operation could complete.,
    Status: DEADLINE_EXCEEDED" generation_timeout=1m30s
```

## Scope

`modelAPI` 인터페이스의 `GenerateContent` 메서드에 재시도를 적용한다.

### In Scope

- `GenerateContent` 호출의 transient error 재시도
- Exponential backoff with jitter
- Context deadline 잔여시간 기반 재시도 스킵
- 재시도 로그 (`slog.Warn`)

### Out of Scope

- `EmbedContent` 재시도: 비동기 큐 소비자에서 DLQ 기반 메시지 단위 재시도가 이미 존재
- HTTP timeout 조정: 별도 이슈
- 서버 측 timeout (`x-server-timeout`) 제어: SDK가 미지원

## Design

### Retrying Decorator

`modelAPI` 인터페이스를 감싸는 `retryingModelAPI` 구조체를 도입한다.

```go
type retryingModelAPI struct {
    inner  modelAPI
    logger *slog.Logger
}
```

- `GenerateContent`: 재시도 로직 적용
- `EmbedContent`: 패스스루 (inner 직접 위임)

### Retry Policy

| Parameter | Value | Rationale |
|-----------|-------|-----------|
| Max retries | 2 (총 3회 시도) | SDK 업로드 재시도와 동일 |
| Base delay | 1s | Google API 권장 초기 지연 |
| Max delay | 4s | Vision 응답 대기 시간 대비 짧은 backoff |
| Backoff | Exponential (1s, 2s) + jitter | Thundering herd 방지 |
| Jitter | 50-100% of base | 균등 분산 |

### Retryable Errors

`genai.APIError` 값 타입의 `Code` 필드로 판별한다.

| Code | Meaning | Retry? |
|------|---------|--------|
| 429 | Rate limited | Yes |
| 500 | Internal server error | Yes |
| 502 | Bad gateway | Yes |
| 503 | Service unavailable | Yes |
| 504 | Gateway timeout | Yes |
| Others | Client error / non-transient | No |

### Context Deadline Guard

재시도 전 `ctx.Deadline()` 잔여시간이 backoff delay보다 짧으면 즉시 반환한다.
이로써 `generationTimeout=1m30s`에서 Gemini 서버 504가 90초 후 반환되는 경우,
잔여시간 부족으로 불필요한 재시도를 자동 스킵한다.

### Integration Point

`client.go`의 `newModelAPI` 함수에서 `genaiModelAdapter`를 `retryingModelAPI`로 감싼다.

```go
var newModelAPI = func(ctx context.Context, apiKey string, timeout time.Duration, logger *slog.Logger) (modelAPI, error) {
    // ... genai.NewClient ...
    return &retryingModelAPI{
        inner:  genaiModelAdapter{client: client},
        logger: logger,
    }, nil
}
```

### Logging

재시도 발생 시 `slog.Warn`으로 기록한다.

```
WRN gemini_retry attempt=1 error="Error 504, ..." model=gemini-2.0-flash-001
```

## Files Changed

| File | Change |
|------|--------|
| `internal/gemini/retry.go` | 신규: `retryingModelAPI`, `isRetryable`, `retryDelay` |
| `internal/gemini/retry_test.go` | 신규: 재시도 동작 테스트 (성공/스킵/최대 초과/context 만료) |
| `internal/gemini/client.go` | `newModelAPI` 시그니처에 `logger` 추가, 데코레이터 적용 |
| `internal/gemini/client_test.go` | 기존 테스트 호환성 확인 (mock이 `modelAPI` 직접 구현) |

## Testing Strategy

Table-driven 테스트로 다음 시나리오를 커버한다:

1. **첫 시도 성공**: 재시도 없이 즉시 반환
2. **Retryable error 후 성공**: 1회 실패 -> 재시도 성공
3. **Non-retryable error**: 재시도 없이 즉시 반환
4. **Max retries 초과**: 3회 모두 실패 -> 마지막 에러 반환
5. **Context cancelled**: 재시도 전 context 취소 -> 원래 에러 반환
6. **EmbedContent 패스스루**: 재시도 없이 inner 직접 위임 확인
