# 코드베이스 cleanup 남은 작업 기준서 (2026-03-14)

## 목적

이 문서는 [CODEBASE_CLEANUP_AUDIT_20260313.md](/home/kapu/gemini/chat-bot-go-kakao/docs/CODEBASE_CLEANUP_AUDIT_20260313.md)를 끝까지 다시 읽지 않고도, **지금 실제로 남은 cleanup 작업만** 빠르게 확인하기 위한 짧은 기준서입니다.

- 먼저 이 문서를 봅니다.
- 세부 근거가 더 필요할 때만 메인 감사 문서를 엽니다.
- 기존 계획 문서는 그대로 두되, 이미 끝난 slice와 아직 남은 slice를 구분해서 읽습니다.

2026-03-14 추가 진행으로 `internal/app` / `internal/memoryapp` close tail 공통화, `internal/config` 후속 분리, `internal/memory/store.go` 후속 축소, `internal/bot/prompt_composer.go` 후속 분리, `internal/gemini` 후속 분리, 메인 감사 문서 stale TODO sync까지 완료됐습니다.

## 현재 남은 구현

- 2026-03-14 기준으로 이 cleanup backlog에서 **추가로 남은 구현은 없습니다.**
- 이후 새로운 cleanup 후보가 생기면 이 문서를 먼저 갱신합니다.

## 이번 세션까지 완료된 마지막 slice

### 1. `internal/memory/store.go` score pipeline / migration shell 축소 완료

- 완료 파일:
  - `internal/memory/store.go`
  - `internal/memory/store_test.go`
- 완료 내용:
  - `scoreSearchRow(...)` helper로 score combine 책임을 분리했습니다.
  - migration transaction shell을 `executeScopeMigration(...)`로 묶었습니다.

### 2. `internal/bot/prompt_composer.go` session turn normalization / safe filtering 분리 완료

- 완료 파일:
  - `internal/bot/prompt_composer.go`
  - `internal/bot/prompt_context_renderer.go`
  - `internal/bot/prompt_composer_test.go`
- 완료 내용:
  - `normalizeSessionTurns(...)` / `sessionTurnMessages(...)`로 session turn normalization을 분리했습니다.
  - `safeMemoryPromptRecords(...)`와 hit filtering helper로 safe filtering 경계를 더 좁혔습니다.

### 3. `internal/gemini` extraction prompt render / config helper 분리 완료

- 완료 파일:
  - `internal/gemini/client.go`
  - `internal/gemini/memory_extraction.go`
  - `internal/gemini/client_test.go`
- 완료 내용:
  - `buildMemoryExtractionPrompts(...)`와 `buildMemoryExtractionConfig(...)`를 추출해 extraction request 준비 책임을 분리했습니다.

### 4. stale TODO sync 완료

- 반영 파일:
  - `docs/CODEBASE_CLEANUP_AUDIT_20260313.md`
- 완료 내용:
  - `internal/security/text.go` base64 stdlib 전환 완료 상태를 문서에 sync했습니다.
  - import CLI env helper 공통화 완료 상태를 문서에 sync했습니다.

## 추천 실행 순서

- 현재 backlog 기준으로 남은 실행 순서는 없습니다.

## 다음 작업을 시작할 때 열 문서

- 가장 먼저: 이 문서
- 구조/근거가 더 필요하면: `docs/CODEBASE_CLEANUP_AUDIT_20260313.md`

## 메모

- 이 문서는 2026-03-14 기준으로 현재 코드와 감사 문서를 같이 대조해서 만든 짧은 기준서입니다.
- 이후 cleanup을 진행하면, 메인 감사 문서보다 이 문서를 먼저 갱신하는 편이 다음 세션에서 훨씬 빠릅니다.
