# Image Generation: Per-User Quota + Fallback Chain

## Overview

`!그림` 명령의 이미지 생성에 인당 일일 쿼터를 도입하고, API key 기반 나노바나나2를 1순위, Vertex AI 기반 나노바나나Pro를 fallback으로 구성한다.

## Models

| 역할 | 모델 ID | 인증 | 코드명 |
|---|---|---|---|
| Primary | `gemini-3.1-flash-image-preview` | Gemini API key | 나노바나나2 |
| Fallback | `gemini-3-pro-image-preview` | Vertex AI ADC | 나노바나나Pro |

Primary가 에러를 반환하면 fallback 시도. 둘 다 실패하면 에러 반환.

## Quota Rules

- 성공 시에만 1회 차감 (primary든 fallback이든 무관)
- 실패 시 무차감
- 쿼터 초과 시 primary + fallback 모두 차단
- 성공 후 잔여량 안내 (예: `"(남은 횟수: 3/5)"`)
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

두 클라이언트는 각각 별도의 `genai.Client`로 초기화된다.

### Quota Enforcer (Handler-level)

`imageCreator` 인터페이스에 user ID가 없으므로, 쿼터는 handler 레벨 enforcer 패턴으로 처리한다.

```go
remaining, err := s.quotaEnforcer.Execute(ctx, userID, func() (*DrawImageResult, error) {
    return s.imageCreator.GenerateImage(ctx, prompt, sys)
})
```

`quotaEnforcer.Execute` 흐름:

1. **Check** -- DB에서 오늘(KST) 사용량 조회, 초과 시 즉시 에러 반환
2. **Execute** -- 콜백(이미지 생성) 실행
3. **Deduct** -- 성공 시에만 usage_count + 1, 실패 시 무차감
4. **Return** -- 잔여 횟수 반환

### DB Schema

```sql
CREATE TABLE image_quota_usage (
    user_id     TEXT NOT NULL,
    used_date   DATE NOT NULL,  -- KST 기준
    usage_count INT  NOT NULL DEFAULT 0,
    PRIMARY KEY (user_id, used_date)
);
```

차감 쿼리: `INSERT ... ON CONFLICT (user_id, used_date) DO UPDATE SET usage_count = usage_count + 1 RETURNING usage_count` (atomic).

### Environment Variables

| 변수 | 기본값 | 용도 |
|---|---|---|
| `GEMINI_IMAGE_API_KEY` | `""` | 나노바나나2 API key 인증 |
| `GEMINI_IMAGE_FALLBACK_MODEL` | `gemini-3-pro-image-preview` | Fallback 모델 ID |
| `IMAGE_QUOTA_DAILY` | `5` | 인당 일일 쿼터 |

### Wiring (app.go)

```
buildGeminiClient (기존 Vertex AI)
  + buildImageAPIKeyClient (새로, API key 기반)

primaryCreator  <- apiKeyClient.GenerateImage  (나노바나나2)
fallbackCreator <- vertexClient.GenerateImage  (나노바나나Pro)
chainedCreator  <- chainedImageCreator{primary, fallback}
quotaEnforcer   <- NewQuotaEnforcer(quotaRepo, dailyLimit)

Service{
    imageCreator:  chainedCreator,
    quotaEnforcer: quotaEnforcer,
}
```

### Backward Compatibility

`GEMINI_IMAGE_API_KEY`가 비어 있으면 chain 없이 기존 Vertex AI 단독으로 동작한다. 기존 동작 유지.

## New Packages / Files

| 경로 | 역할 |
|---|---|
| `internal/bot/chained_image_creator.go` | `chainedImageCreator` 구현 |
| `internal/bot/quota_enforcer.go` | `QuotaEnforcer` + `QuotaRepo` 인터페이스 |
| `internal/postgres/image_quota_repo.go` | PostgreSQL `QuotaRepo` 구현 |
| `migrations/NNNN_image_quota_usage.sql` | DB 마이그레이션 |

기존 파일 수정:

| 경로 | 변경 |
|---|---|
| `internal/config/config.go` | 새 환경 변수 struct 필드 추가 |
| `internal/config/load_sections.go` | 환경 변수 로드 |
| `internal/gemini/client.go` | API key 기반 클라이언트 팩토리 추가 |
| `internal/app/app.go` | wiring: chain + quota enforcer 조립 |
| `internal/bot/draw_handler.go` | `quotaEnforcer.Execute` 호출, 잔여량 메시지 |
| `internal/bot/service.go` | `quotaEnforcer` 필드 추가 |
| `configs/messages.ko.yml` | 쿼터 초과/잔여량 메시지 템플릿 |
| `.env.example` | 새 환경 변수 예시 |
