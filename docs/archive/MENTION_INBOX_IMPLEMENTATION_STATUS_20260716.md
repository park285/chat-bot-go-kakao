# Mention inbox implementation status and completion record

Status: archived. Current behavior is owned by [`../MENTION_INBOX.md`](../MENTION_INBOX.md) and the
[`../current/runbooks/webhook-inbox.md`](../current/runbooks/webhook-inbox.md) runbook. The tool versions and
rollout checklist below are historical evidence from 2026-07-16, not current requirements.

이 문서는 mention inbox thread digest 변경에서 **코드로 구현된 범위**, **현재 환경에서 검증한 범위**, **아직 검증하거나 운영에 적용하지 않은 범위**를 분리해 기록합니다.

## 1. 구현 완료 범위

### 도메인 및 사용자 동작

- `MENTION_INBOX_ENABLED=true` 기본 활성화와 room/user별 opt-out을 추가했습니다.
- 동일 방의 멘션을 기본 수집하며 `is_mine`, self mention, disabled/banned room, disabled target user, banned user를 제외합니다.
- room/message/thread 식별자는 양의 64-bit 정수 문자열로 canonicalize합니다.
- 복귀 admission 시각을 기준으로 정확히 10분 이상 지난 pending item만 claim하고, 10분 미만 item은 `ignored/recent_return`으로 종료합니다.
- 한 digest는 최대 50건, 15,000 Unicode code point로 제한하며 남은 건수는 다음 사용자 활동으로 넘깁니다.
- root 복귀는 `chat_log_id`, 기존 thread 복귀는 관측 `thread_id`, scope는 `2`를 사용합니다.

### 저장소와 일관성

- `mention_inbox_items`, `mention_digest_claims` migration과 첫 delivery attempt 시각 보존 migration, schema verifier를 추가했습니다.
- webhook inbox INSERT와 mention capture/return 판정을 하나의 PostgreSQL transaction에서 실행합니다.
- duplicate webhook admission에서는 mention side effect를 다시 실행하지 않습니다.
- room/target advisory transaction lock을 정렬된 순서로 획득해 concurrent return과 cross-mention 교착을 방지합니다.
- claim ID와 `clientRequestId`를 결정적으로 만들고, Markdown body와 hash는 최초 CAS 성공 값만 재사용합니다.
- claim과 claimed item의 delivered 전이를 하나의 transaction으로 처리하고 경쟁 완료는 idempotent하게 수용합니다.
- 영구 validation/Iris 오류는 claim을 `failed`, claimed item을 `ignored/permanent_failure`로 같은 transaction에서 전이하고 item의 `claim_id`를 해제합니다.
- failure transaction이 성공한 뒤에만 원래 사용자 message pipeline을 계속하며, transaction 실패는 durable webhook retry로 되돌립니다.
- `delivered/failed` claim, terminal item 및 오래된 pending item을 bounded batch로 정리하는 prune loop를 추가했습니다.

### 전송과 런타임 통합

- Iris webhook의 `is_mine`을 `IncomingMessage`까지 보존합니다.
- digest 처리를 기존 member event, image, command 조기 반환보다 먼저 실행합니다.
- canonical nickname batch lookup 후 snapshot fallback을 사용하며 nickname을 trim, 제어문자 제거, 80 code point 제한, Markdown escape합니다.
- 기존 confirmed Markdown sender를 재사용해 body/thread/client request ID를 고정합니다.
- 재시도 가능한 발송 실패는 carrier webhook row의 durable 재시도 예산을 소모하지 않습니다. 발송 직전 `RecordDeliveryStart`가 첫 delivery attempt 시각을 고정하고, `RecordSendFailure` transaction이 실패 횟수 증가·3회 상한 판정·terminal 전이를 원자적으로 기록합니다. 상한 미만이면 claim을 `ready`로 남겨 다음 활동 트리거에서 재시도합니다. claim별 in-process lock이 중복 발송을 막고 repository row lock이 failure 상한과 단일 terminal 전이를 보장합니다. Iris `409 Conflict`는 동일 요청으로 bounded retry한 뒤 지속되면 terminal 처리하고, 첫 delivery attempt 후 144시간이 지난 retry도 Iris admission retention을 넘기기 전에 terminal 처리합니다. `Applied=false` 경쟁 결과는 metric 변경 없이 통과하며 기록 transaction 오류 시 ERROR 로그 후 원래 pipeline을 계속합니다.
- 발송 외 transient 오류(claim 적재·준비·완료)는 durable webhook retry로 전달합니다. permanent validation 또는 Iris permanent 오류는 `FailClaim` transaction으로 terminalize한 뒤 원래 command/image/message pipeline을 계속합니다.
- raw message text, raw identifier, 완성 URL, Markdown body를 로그나 metric label에 넣지 않습니다.

### 설정, 문서, 관측성

- global enable flag, disabled room/user 목록, retention, prune interval, prune batch 설정과 strict startup validation을 추가했습니다. 폐기된 target allowlist가 남아 있거나 parse 오류가 있으면 전체 ON으로 확대되지 않도록 시작을 차단합니다.
- record/resolve/claim/send counter, bounded phase/scope policy-block counter, digest item histogram, bounded pending gauge를 추가했습니다.
- `.env.example`과 `docs/MENTION_INBOX.md`에 운영 계약과 개인정보 경계를 기록했습니다.

## 2. 현재까지 수행한 검증

2026-07-16에 저장소가 요구하는 `go1.26.5`와 pinned PostgreSQL 18.4 image를 사용해 실제 저장소 gate를 실행했습니다.

- `GOWORK=off bash scripts/pre-commit-go-checks.sh`: 통과
- `DB_TESTS_ONLY=true bash scripts/ci/pre-push-gate.sh`: ephemeral PostgreSQL에서 `go test -count=1 ./...` 통과
- `FULL_PRE_PUSH=true bash scripts/ci/pre-push-gate.sh`: 통과
- `golangci-lint`: 0 issues
- bot/session/simstate race tests: 통과
- responsibility, cross-cutting boundary, modern Go, `go fix` drift, `go vet`, formatting gate: 통과
- SQL ownership, migration lint, DB access policy 및 workflow boundary gate: 통과
- bot, db-migrate, healthcheck canonical binary build: 통과
- strict performance budget: 4 packages, 8 benchmarks, `count=6`, `benchtime=100ms`로 통과
- ephemeral PostgreSQL 전체 package test와 migration/schema verifier: 통과
- `govulncheck v1.4.0 ./...`: 호출 가능한 취약점 0건

핵심 실행 명령은 다음과 같습니다.

```bash
GOWORK=off bash scripts/pre-commit-go-checks.sh
DB_TESTS_ONLY=true bash scripts/ci/pre-push-gate.sh
FULL_PRE_PUSH=true bash scripts/ci/pre-push-gate.sh
```

DB test는 `TEST_DATABASE_URL` 미설정으로 skip된 것이 아니라 gate가 생성한 disposable PostgreSQL에서 실행됐습니다. migration, admission/claim/failure/completion/prune transaction과 schema verifier를 포함한 전체 package suite가 같은 실행에서 통과했습니다.

### 영구 실패 blocker 조치 상태

최종 자체 리뷰에서 발견한 “permanent 오류 뒤 active claim이 남아 이후 메시지를 계속 가로막는 문제”는 코드 수준에서 다음과 같이 해소했습니다.

- claim terminal state `failed` 추가
- item terminal reason `permanent_failure` 추가
- `FailClaim` repository transaction 추가
- claim row와 관련 item row를 lock한 뒤 item의 claim reference 해제와 claim failure 전이를 원자적으로 commit
- 성공 시 원래 message pipeline 계속
- failure transaction 오류 시 webhook retry 유지
- `failed` claim retention prune 포함
- migration, schema verifier, repository/service/prune/metric tests 및 운영 문서 갱신

따라서 이 항목 자체와 로컬 code-quality gate는 더 이상 blocker가 아닙니다. 다만 이 기록은 로컬 최종 상태에 대한 증거이며, remote PR HEAD 반영과 사람 리뷰를 대체하지 않습니다.

## 3. 아직 완료하지 않은 검증 및 운영 작업

### 병합 전에 필요한 검증

- 검증된 로컬 변경을 remote PR HEAD에 반영
- 최종 remote HEAD와 검증한 tree가 동일한지 확인
- draft PR diff에 대한 사람의 코드 리뷰와 blocker 해소
- required review/check 정책 확인 후 Draft 해제

### 운영 배포 전에 필요한 작업

- 운영 PostgreSQL backup/restore 절차 확인
- `cmd/db-migrate`를 통한 `0024_mention_inbox.sql`, `0025_mention_digest_first_attempt.sql` 적용
- OpenBao 또는 배포 환경에 mention inbox 설정 추가
- disabled room/user 운영 목록 검토
- 실제 Kakao thread Markdown 표시와 redirect 링크 이동 실기기 확인
- duplicate webhook 및 transient retry에서 중복 digest가 없는지 확인
- metric/log 관측과 feature flag rollback 확인

현재 PR에는 migration 실행, live secret/config 변경, redeploy, 실제 Kakao 발송을 포함하지 않습니다.

## 4. 재검증 및 rollout 실행 순서

### A. 개발 검증 환경

1. 저장소가 요구하는 Go `1.26.6`를 사용합니다.
2. `github.com/park285/*` private module을 읽을 수 있는 인증을 설정합니다.
3. 외부 DB를 직접 지정하지 않고 repository pre-push gate가 disposable PostgreSQL을 생성하도록 합니다.
4. `FULL_PRE_PUSH=true bash scripts/ci/pre-push-gate.sh`를 최종 remote 반영 대상 tree에서 재실행합니다.

### B. targeted test

```bash
go test ./internal/bot/mentioninbox ./internal/storage/webhookinbox -count=1
go test ./internal/bot ./internal/bot/irisreply -count=1
go test ./internal/config ./internal/app ./internal/platform/observability -count=1
go test ./internal/storage/dbmigrate -count=1
```

PostgreSQL test는 repository pre-push gate가 생성한 disposable DB에서 실행하고, 로그의 `TEST_DATABASE_URL exported` 및 전체 package 결과를 확인합니다.

### C. canonical gate

```bash
./scripts/build-go-binaries.sh
GOWORK=off ./scripts/pre-commit-go-checks.sh
FULL_PRE_PUSH=true ./scripts/ci/pre-push-gate.sh
```

full pre-push gate가 race, lint, canonical build, disposable PostgreSQL test, performance budget, vulnerability scan을 실행합니다. 모든 gate 결과를 최종 PR HEAD와 연결한 뒤 Draft를 해제합니다.

### D. migration 사전 점검

1. disposable PostgreSQL에 전체 migration을 처음부터 적용합니다.
2. `cmd/db-migrate`를 재실행해 idempotency를 확인합니다.
3. `VerifyRequiredSchema`와 `VerifyRequiredSchemaPGX`가 통과하는지 확인합니다.
4. partial unique index와 state consistency constraint를 integration test로 확인합니다.
5. ready/preparing claim의 `FailClaim`이 active index를 해제하고 새 return claim 생성을 허용하는지 확인합니다.
6. `ignored/permanent_failure` item과 `failed` claim이 retention prune되는지 확인합니다.
7. 기존 retry claim의 `first_attempt_at`이 보수적으로 `created_at`으로 backfill되고 이후 delivery attempt에서 갱신되지 않는지 확인합니다.
8. migration rollback은 테이블 drop보다 feature flag off와 forward-fix를 기본 전략으로 사용합니다.

### E. 제한적 rollout

1. migration을 먼저 적용합니다.
2. `MENTION_INBOX_ENABLED=false` 상태로 새 binary를 배포해 startup/schema 상태를 확인할 수 있습니다.
3. `MENTION_INBOX_DISABLED_ROOM_IDS`와 `MENTION_INBOX_DISABLED_USER_IDS`를 검토합니다.
4. global flag를 켜고 아래 smoke를 수행합니다.

### F. Kakao smoke

1. 10분 이내 복귀: digest가 없어야 합니다.
2. 정확히 10분 이상 지난 멘션 뒤 복귀: 복귀 메시지 thread에 digest가 한 번 보여야 합니다.
3. root 복귀와 기존 thread 복귀가 각각 올바른 thread에 표시되어야 합니다.
4. 링크가 원본 방의 정확한 메시지로 이동해야 합니다.
5. 동일 webhook 재처리와 transient send retry에서 Kakao 메시지가 중복되지 않아야 합니다.
6. 의도적으로 permanent 오류를 주입했을 때 claim이 `failed`, item이 `ignored/permanent_failure`로 종료되고 다음 command가 정상 처리되어야 합니다.
7. flag를 끄면 신규 capture와 send가 즉시 중지되어야 합니다.

## 5. 병합 및 운영 준비 완료 기준

PR을 ready-for-review로 바꾸기 전에는 다음이 모두 충족되어야 합니다.

- 최종 remote PR HEAD에서 disposable PostgreSQL integration test 통과
- canonical build, pre-commit 및 full pre-push gate 통과
- migration fresh apply와 schema verify 통과
- 사람 리뷰에서 blocker 없음

운영 활성화 전에는 추가로 다음이 필요합니다.

- 기본 ON 및 room/user opt-out rollout 승인
- 실기기 thread/redirect smoke 통과
- monitoring dashboard 또는 metric query 준비
- feature flag rollback 절차 확인
