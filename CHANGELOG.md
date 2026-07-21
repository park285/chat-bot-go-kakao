# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `v<version>` 형식을 사용합니다.
버전 관리 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다. 기존
`[날짜-SHA]` 항목은 버전 관리 도입 전의 실제 commit 기준점이며 추정 버전이나 새 tag를
뜻하지 않습니다.

## 미출시

### 추가

- `iris-client-go v1.1.0`의 generic file reply를 `bot.Service`의 선택적 capability로
  연결했습니다. caller-owned `ReaderAt`과 SDK-owned path descriptor 수명, 필수
  `clientRequestId`, thread 및 reply-status 계약을 보존하며 downstream 중복 retry를
  추가하지 않습니다.

## v0.1.0 - 2026-07-15

### 수정

- CLIProxy stream이 success terminal event 없이 끝나거나 error terminal event 뒤 payload를
  보내는 경우 fail-closed 처리합니다. provider status와 image text는 bounded·content-free
  error로 바꿔 외부 응답 본문이 log나 사용자 답변에 노출되지 않습니다.
- 비활성 `websearch.Pipeline`의 typed nil이 interface에 주입되어 `!질문` 처리 중 panic을
  일으키던 문제를 수정했습니다. 활성·비활성 주입 경로를 모두 회귀 test로 고정했습니다.
- managed finalizer ownership을 command, draw, chatstats, webhook inbox에 연결했습니다. pool이
  finalizer를 claim한 경우 caller가 중복 finalize하지 않고, claim하지 않은 rejection만 durable
  inbox가 직접 복구합니다.

### 관측성

- worker diagnostics와 metric에 finalizer queue, running, delayed, timeout, panic, quiescence
  상태를 추가하고 close drain deadline test를 보강했습니다.

### 릴리즈

- 루트 `VERSION`을 build metadata와 연결하고 SemVer 릴리즈 검증 절차를 도입했습니다.

## [2026-07-14-f69cfe2bb]

### 수정

- standalone output guard의 encoded·segmented 우회와 bounded decode 경계를 강화했습니다.
- draw state의 Valkey alias migration을 원자화하여 부분 이전과 상태 유실을 막았습니다.

## [2026-07-12-75427d143]

### 추가

- managed worker runtime과 PostgreSQL durable webhook inbox를 통합했습니다.
- admission, retry, dead-letter, processing lock, bounded shutdown을 durable state machine으로
  묶어 process panic이나 restart 뒤에도 승인된 webhook을 복구합니다.

## [2026-07-11-fe38a2dc8]

### 수정

- H3 server shutdown과 deployment provenance를 강화하고 PostgreSQL 18 volume·ephemeral test
  database ownership 경계를 맞췄습니다.
- SQL validation의 fail-open 경로, quota 보상, projection 정합 문제를 수정했습니다.

## [2026-07-07-6b9b96bc3]

### 변경 (호환성 변경)

- Iris inbound webhook에 HMAC을 필수화했습니다. legacy token fallback과 runtime schema
  bootstrap을 제거하고 migration-owned schema만 허용합니다.

## [2026-07-04-46545b4f6]

### 추가

- `iris-client-go v0.28.0`을 채택하고 webhook HMAC verify-when-present rollout을
  배선했습니다. 이 기준점의 `IRIS_WEBHOOK_REQUIRE_HMAC` 기본값은 `false`였습니다.
- shared `dbmigrate`, JSON request decoder, OpenAI Responses completion core를 채택했습니다.

## [2026-06-22-e98a472e0]

### 보안

- pprof와 runtime readiness 인증, H3 certificate reload, mTLS, systemd·container non-root,
  Valkey publish, image quota·vision gate·draw state 상한을 강화했습니다.
- CLIProxy circuit breaker의 half-open 영구 단락과 profile CDN 원본 노출을 수정했습니다.

## [2026-06-10-6cd52531e]

### 보안

- prompt injection guard가 encoded·segmented 우회를 차단하고 block 관측과 자동 mute를
  지원하도록 강화했습니다.

## [2026-06-06-3806c600f]

### 변경 (호환성 변경)

- production inbound h2c 경로를 제거하고 HTTP/3 단일 transport로 전환했습니다.
- healthcheck와 H3 server를 `shared-go`의 `healthprobe`, `h3` package에 위임하고 readiness가
  H3 probe와 rendered OpenBao env를 fail-closed 검증하도록 했습니다.

## [2026-06-04-7df694958]

### 변경 (호환성 변경)

- 별도 pgvector memory service를 퇴역시키고 in-process PostgreSQL agent-memory pipeline으로
  전환했습니다.
- PostgreSQL 18 runtime, 명시적 SQL migration, nickname-history SSOT reconciler와 memory
  recall query를 정비했습니다.

## [2026-05-25-255afe723]

### 변경

- vendored utility를 독립 `shared-go` module로 전환하고 dependency를 갱신했습니다.
- Iris worker profile fetch와 bot pool wiring을 도입하고 LLM prompt-injection 방어를
  추가했습니다.

## [2026-05-10-d52632070]

### 변경

- ChatBotGo의 Iris client와 webhook transport 기본값을 HTTP/3로 전환했습니다.

## [2026-03-30-da86b91e5]

### 변경

- Iris 연동을 `iris-client-go v0.9.0` SDK로 이전하고 image upload를 Gemini Files API에
  맞췄습니다.

## [2026-03-13-18c7aee8]

### 추가

- ChatBotGo standalone repository를 초기화했습니다.
- webhook answer pipeline, Valkey session memory, memory service, admin API와 배포 script의
  초기 구조를 추가했습니다.
