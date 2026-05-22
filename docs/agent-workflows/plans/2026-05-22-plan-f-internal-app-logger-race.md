# Plan F — internal/app Logger Race Follow-up

**Date:** 2026-05-22 (작성), 2026-05-23 (사용자 승인)
**Status:** Proposed
**Origin:** Plan D Phase 1 worker가 `go test ./... -race` 실행 시 발견. HEAD에서도 동일 실패 → **pre-existing race**, Plan D 회귀 아님.
**Independent of:** Plan A, B, C, D, E

---

## Goal

`internal/app/logger`의 `TestNewLoggerUsesKSTTimestamp` data race를 해결한다. 현재 main HEAD (`168e11830`)에서도 재현되는 pre-existing 이슈로, Plan D Phase 1과 무관하나 `go test ./... -race` 통과를 위해 필수.

## Background

- Plan D Phase 1 final validation에서 `GOWORK=off go test ./... -count=1 -race` 실행 시 FAIL
- 실패 지점: `internal/app.TestNewLoggerUsesKSTTimestamp`
- HEAD에서도 동일 실패 → race는 Plan D 변경 이전에 존재
- Plan D 자체 패키지(`internal/bot`, `internal/bot/draw`)는 race 깨끗

## Architecture

`internal/app/logger.go` 또는 인접 코드에서 KST timezone 설정 시 `time.Local` 같은 전역 mutable state를 race-prone하게 접근하는 것으로 추정. 정확한 race 지점은 Task 1에서 race detector 출력으로 확인.

## Tech Stack

Go 1.26.3, `sync.Once`/`atomic` (필요 시), 또는 `time.LoadLocation` cached 전략.

## Execution

`executing-plans` — 단일 worker로 충분.

---

## Success Criteria

1. `cd /home/kapu/work/iris-stack/chat-bot-go-kakao && go test -race ./internal/app -run TestNewLoggerUsesKSTTimestamp -count=10` → 10/10 PASS
2. `go test -race ./... -count=1` 전체 PASS (다른 pre-existing race는 별도 follow-up)
3. KST timestamp 기능 동작 변경 0 (회귀 0)

## File Map

- 분석: race 출력 + `internal/app/logger.go` + 호출처
- Modify: `internal/app/logger.go` (또는 logger 초기화 코드)
- Test: 기존 `TestNewLoggerUsesKSTTimestamp` 유지, 필요 시 race 검증 패턴 추가

---

## Task 1 — race 원인 파악

- [ ] **Step 1.1: race 출력 캡처**

```bash
cd /home/kapu/work/iris-stack/chat-bot-go-kakao
go test -race ./internal/app -run TestNewLoggerUsesKSTTimestamp -count=1 -v 2>&1 | tee /tmp/race-output.txt
```

기록: WARNING/DATA RACE 블록의 stack trace, goroutine, 읽기/쓰기 위치.

- [ ] **Step 1.2: race 지점 핀포인트**

stack trace에서 file:line 추출. logger 초기화 vs test 환경 setup의 race인지, 테스트 자체의 race인지 판단.

## Task 2 — fix

- [ ] **Step 2.1: 수정 방식 결정**

옵션:
- (A) `sync.Once`로 timezone load 1회만
- (B) test에서 `time.Local` 갱신 대신 fixture 사용
- (C) logger에서 timezone parameter를 외부에서 주입

- [ ] **Step 2.2: 수정 적용 + 검증**

```bash
go test -race ./internal/app -run TestNewLoggerUsesKSTTimestamp -count=10
```
Expected: 10/10 PASS.

## Task 3 — 전체 race 확인

- [ ] **Step 3.1: 전체 race 테스트**

```bash
go test -race ./... -count=1
```

Expected: pre-existing race가 logger 외에 있다면 별도 plan으로 분리.

---

## Validation

```bash
cd /home/kapu/work/iris-stack/chat-bot-go-kakao
go test -race ./internal/app -count=10
go test -race ./... -count=1
./scripts/pre-commit-go-checks.sh
```

## Stop Rules

- race 원인이 test setup이 아닌 production code면 production 영향 평가 (Plan D Phase 1 commit 전에 결정)
- 다른 패키지 race 추가 발견 → 별도 plan

## Risk Gates

| Gate | Trigger | Mitigation |
|---|---|---|
| **Production behavior change** | logger timezone 처리 변경 | 기존 log line format 회귀 가드 |
| **다른 race 발견** | 전체 race test에서 추가 발견 | 발견 시 별도 plan (F.1, F.2...) |
