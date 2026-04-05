# Image Generation: Per-User Quota + Fallback Chain

## Overview

`!그림` 명령의 이미지 생성에 인당 일일 쿼터를 도입하고, API key 기반 나노바나나2를 1순위, Vertex AI 기반 나노바나나Pro를 fallback으로 구성한다.

## Models

| 역할 | 모델 ID | 인증 | 코드명 |
|---|---|---|---|
| Primary | `gemini-3.1-flash-image-preview` | Gemini API key | 나노바나나2 |
| Fallback | `gemini-3-pro-image-preview` | Vertex AI ADC | 나노바나나Pro |

Primary가 에러를 반환하면 fallback 시도. 둘 다 실패하면 에러 반환.

### Initialization Modes

환경 변수 조합에 따라 3가지 모드로 초기화된다. Primary(API key) 경로는 기존 `GCP_PROJECT` 조건과 독립적으로 초기화한다.

| `GEMINI_IMAGE_API_KEY` | `GCP_PROJECT` | 결과 |
|---|---|---|
| set | set | API key + Vertex chain (primary → fallback) |
| set | empty | API key only (fallback 없음) |
| empty | set | Vertex only (기존 동작) |
| empty | empty | 이미지 생성 비활성 |

## Quota Rules

- 성공 시에만 1회 차감 (primary든 fallback이든 무관)
- 실패 시 무차감
- 쿼터 초과 시 primary + fallback 모두 차단 (`ErrQuotaExceeded` sentinel error)
- 성공 후 잔여량 안내 -- 이미지 전송 성공 후에만 별도 텍스트 reply (예: `"(남은 횟수: 3/5)"`). `sendDrawImage` 에러 시 잔여량 미전송.
- 리셋: KST 자정 (UTC+9) 기준 일일 리셋
- 기본값: 5장/일, `IMAGE_QUOTA_DAILY` 환경 변수로 설정 가능

## Architecture

### Fallback Chain (Decorator)

`chainedImageCreator`가 `imageCreator` 인터페이스를 구현한다.

```
chainedImageCreator
  ├─ primary:  apiKeyClient.GenerateImage  (나노바나나2, API key)
  └─ fallback: vertexClient.GenerateImage  (나노바나나Pro, Vertex AI)
```

두 클라이언트는 각각 별도의 `genai.Client`로 초기화된다. 기존 `NewAPIKeyModelAPI`를 재사용하여 primary 클라이언트를 생성한다.

#### Timeout Budget

전체 budget은 기존 `drawImageTimeout = 3분`을 유지한다.

- primary: 개별 timeout 90초. 90초 내 non-timeout 에러(4xx 등)로 빠르게 실패하면 남은 시간을 fallback에 넘김.
- fallback: 전체 budget 잔여 시간 사용 (최소 90초 보장).
- primary가 timeout으로 실패하면 fallback에 최소 90초가 남아 있어야 시도. 아니면 skip.

#### Fallback Error Classification

| 에러 유형 | 동작 |
|---|---|
| HTTP 4xx (400, 403 등), rate limit (429) | fallback 시도 |
| timeout / context deadline exceeded | 잔여 budget >= 90초면 fallback, 아니면 즉시 종료 |
| context canceled (사용자 취소) | 즉시 종료, fallback 미시도 |
| `gemini.ErrNoImagePart` (생성 거부) | 즉시 종료 -- 프롬프트 문제이므로 fallback해도 동일 |
| 인증 오류 (API key invalid) | fallback 시도 |

#### Fallback Telemetry

primary 실패 후 fallback 시도/성공/실패를 구분하는 structured log를 남긴다.

- `draw_primary_failed`: primary 에러 + fallback 시도 여부
- `draw_fallback_used`: fallback 성공/실패 결과

### Quota Enforcer (Handler-level)

`imageCreator` 인터페이스에 user ID가 없으므로, 쿼터는 handler 레벨 enforcer 패턴으로 처리한다.

실행 순서: `tryAcquireUserLock` -> `quotaEnforcer.Execute` (기존 user lock 안에서 quota 동작).

```go
remaining, err := s.quotaEnforcer.Execute(ctx, userID, func() (*DrawImageResult, error) {
    return s.imageCreator.GenerateImage(ctx, prompt, sys)
})
```

`quotaEnforcer.Execute` 흐름:

1. **Check** -- DB에서 오늘(KST) 사용량 조회, 초과 시 `ErrQuotaExceeded` 반환
2. **Execute** -- 콜백(이미지 생성) 실행
3. **Deduct** -- 성공 시에만 usage_count + 1, 실패 시 무차감
4. **Return** -- 잔여 횟수 반환

차감 실패 정책: 이미지 생성은 성공했으나 DB 차감이 실패하면 -- 이미지는 전송하되 운영 경고 로그(`quota_deduct_failed`)를 남긴다 (사용자에게 불이익 없음).

`ErrQuotaExceeded`는 `Used`, `Limit` 필드를 가진 typed error로 구현하여 메시지 템플릿 렌더링에 필요한 값을 전달한다.

KST 날짜 계산은 `func kstToday(now time.Time) time.Time` 형태로 분리한다. `time.Time`을 받아 `time.Time`(KST 자정)을 반환하여 SQL DATE 타입과의 정합성을 유지하고 테스트 시 시간 주입이 가능하도록 한다.

### DB Connection (bot 앱)

bot 앱에 PostgreSQL 직접 연결을 추가한다.

- `internal/app/app.go`에서 `DATABASE_URL` 환경 변수로 `*sql.DB` pool 생성
- memory-service의 sql.DB 패턴을 참고하되 bot quota용으로 단순화: `CREATE TABLE IF NOT EXISTS`를 startup 시 항상 실행 (별도 bootstrap 게이트 없음)
- `App.Close()`에 DB pool close 추가
- PostgreSQL 연결 실패 시 quota 비활성 (이미지 생성은 동작, 무제한 모드)

### DB Schema

```sql
CREATE TABLE IF NOT EXISTS image_quota_usage (
    user_id     TEXT NOT NULL,
    used_date   DATE NOT NULL,  -- KST 기준
    usage_count INT  NOT NULL DEFAULT 0,
    PRIMARY KEY (user_id, used_date)
);
```

차감 쿼리: `INSERT INTO image_quota_usage (user_id, used_date, usage_count) VALUES ($1, $2, 1) ON CONFLICT (user_id, used_date) DO UPDATE SET usage_count = image_quota_usage.usage_count + 1 RETURNING usage_count` (atomic).

### Environment Variables

| 변수 | 기본값 | 용도 |
|---|---|---|
| `GEMINI_IMAGE_API_KEY` | `""` | 나노바나나2 API key 인증 (비어있으면 Vertex 단독) |
| `GEMINI_IMAGE_FALLBACK_MODEL` | `gemini-3-pro-image-preview` | Fallback 모델 ID |
| `IMAGE_QUOTA_DAILY` | `5` | 인당 일일 쿼터 |
| `DATABASE_URL` | `""` | bot 앱 PostgreSQL 연결 (quota 저장용) |

`GEMINI_IMAGE_API_KEY`는 기존 `GEMINI_APIKEY`/`GEMINI_API_KEY` alias 패턴을 따른다.

### Wiring (app.go)

```
buildGeminiClient (기존 Vertex AI)
  + NewAPIKeyModelAPI 재사용 (API key 기반 primary)

primaryCreator  <- apiKeyImageCreator  (나노바나나2, API key)
fallbackCreator <- vertexImageCreator  (나노바나나Pro, Vertex AI)
chainedCreator  <- chainedImageCreator{primary, fallback, timeoutBudget}
quotaRepo       <- NewPostgresQuotaRepo(db)
quotaEnforcer   <- NewQuotaEnforcer(quotaRepo, dailyLimit)

bot.Options{
    ImageCreator:  chainedCreator,
    QuotaEnforcer: quotaEnforcer,
    ...
}
```

Startup 시 API key client 초기화 실패 -> warn 로그 후 Vertex 단독 degrade.

### Backward Compatibility

- `GEMINI_IMAGE_API_KEY`가 비어 있으면 chain 없이 기존 Vertex AI 단독으로 동작한다.
- `DATABASE_URL`이 비어 있으면 quota 미적용 (무제한).

### Message Templates

`configs/messages.ko.yml`에 추가:

```yaml
bot.draw.quota_exceeded: "일일 이미지 생성 한도에 도달했습니다. ({{.Used}}/{{.Limit}})"
bot.draw.quota_remaining: "(남은 횟수: {{.Remaining}}/{{.Limit}})"
```

`internal/app/app.go`의 필수 메시지 키 검증 목록에 위 두 키를 추가한다.

## New Packages / Files

| 경로 | 역할 |
|---|---|
| `internal/bot/chained_image_creator.go` | `chainedImageCreator` 구현 + timeout budget |
| `internal/bot/quota_enforcer.go` | `QuotaEnforcer` + `QuotaRepo` 인터페이스 + `ErrQuotaExceeded` |
| `internal/bot/quota_repo_postgres.go` | PostgreSQL `QuotaRepo` 구현 + KST 날짜 유틸 |

기존 파일 수정:

| 경로 | 변경 |
|---|---|
| `internal/config/config.go` | 새 환경 변수 struct 필드 추가 |
| `internal/config/load_sections.go` | 환경 변수 로드 (`GEMINI_IMAGE_API_KEY` alias 포함) |
| `internal/app/app.go` | wiring: DB pool, chain, quota enforcer 조립 + 필수 메시지 키 추가 + startup degrade 로직 |
| `internal/bot/draw_handler.go` | `quotaEnforcer.Execute` 호출, `ErrQuotaExceeded` 분기, 잔여량 텍스트 reply |
| `internal/bot/service.go` | `Options`/`Service`에 `QuotaEnforcer` 필드 추가 |
| `configs/messages.ko.yml` | 쿼터 초과/잔여량 메시지 템플릿 |
| `.env.example` | 새 환경 변수 예시 + primary/fallback 역할 주석 |

## Test Plan

| 시나리오 | 검증 |
|---|---|
| primary 성공 | fallback 미호출, quota 1 차감, 잔여량 반환 |
| primary 실패 -> fallback 성공 | quota 1 차감, fallback telemetry 로그 |
| primary + fallback 모두 실패 | 무차감 |
| quota 초과 | `ErrQuotaExceeded`, imageCreator 미호출 |
| KST 날짜 경계 | 23:59 KST vs 00:01 KST 차감 분리 |
| `GEMINI_IMAGE_API_KEY` 미설정 | Vertex 단독, chain 미생성 |
| `DATABASE_URL` 미설정 | quota 미적용 (무제한) |
| DB 차감 실패 | 이미지 전송 성공, 운영 경고 로그 |
| timeout budget | primary 90초 초과 시 fallback 전환 |
| API key only 모드 | `GCP_PROJECT` 없이 `GEMINI_IMAGE_API_KEY`만으로 동작 |
| context canceled | fallback 미시도, 즉시 종료 |
| `ErrNoImagePart` | fallback 미시도 (프롬프트 문제) |
| 이미지 전송 실패 | 잔여량 안내 미전송 |
