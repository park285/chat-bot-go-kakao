# 코드베이스 cleanup 감사 및 리팩터링 TODO (2026-03-13)

## 목적

이 문서는 현재 `chat-bot-go-kakao` 코드베이스에서 확인된 다음 문제를 한 곳에 정리한 내부용 기준서입니다.

- 과도한 fallback 체인
- 과도한 `if` 분기와 수동 검증 분기
- 중복 bootstrap / health / helper 코드
- 직접 구현 대비 유지보수성이 낮은 유틸
- 라이브러리 도입으로 성능 또는 코드 품질 개선이 가능한 지점

빠르게 남은 작업만 보려면 [CODEBASE_CLEANUP_REMAINING_TODO_20260314.md](/home/kapu/gemini/chat-bot-go-kakao/docs/CODEBASE_CLEANUP_REMAINING_TODO_20260314.md)를 먼저 참고합니다.

이 문서의 1차 목적은 **리팩터링 우선순위를 고정**하는 것입니다.  
코드 수정은 별도 작업으로 진행합니다.

---

## 이번 감사의 판단 기준

이번 감사에서는 아래 기준으로 우선순위를 판단했습니다.

1. **변경 레버리지**
   - 한 번 정리하면 여러 기능·환경변수·서비스 경로에 동시에 이득이 있는가
2. **정책 드리프트 위험**
   - fallback / validation / health 정책이 여러 분기에 복제되어 있는가
3. **복잡도 집중도**
   - 로딩, 검증, transport, scoring, persistence 같은 서로 다른 책임이 한 함수/파일에 섞여 있는가
4. **의존성 정책**
   - 새 라이브러리보다 **기존 의존성 재활용 → stdlib 활용 → 새 의존성 추가** 순서를 우선하는가

추가 원칙:

- `internal/security/cache.go`처럼 **직접 구현 유지비가 실제로 큰 지점만** 새 라이브러리 도입 후보로 올립니다.
- `internal/app/app.go`, `internal/iris/client.go` 같은 구조 문제는 **새 의존성 없이 정리 가능**하므로 라이브러리 도입 대상이 아닙니다.

---

## 최우선 TODO 요약

### TODO-1. `internal/config/config.go` 분해

- **문제 요약:** `.env` 로딩, env fallback, `_FILE` 처리, role default, 수동 validation이 한 파일에 과도하게 몰려 있습니다.
- **영향:** 설정 추가 시 로딩/기본값/검증/문서 반영이 분산되어 drift가 나기 쉽습니다.
- **근거:** `internal/config/config.go#L166-L178`, `#L181-L252`, `#L351-L706`, `#L709-L932`
- **권장 리팩터 방향:** loader/defaults/validation을 분리하고, 1차로는 이미 사용하는 `validator/v10`를 재활용해 validation if-forest를 줄입니다.
- **2026-03-14 진행:** loader entrypoint를 `internal/config/load.go`로 분리하고, env section assembly와 role default 적용을 `internal/config/load_sections.go`로 옮겨 `config.go`는 `Config` 선언 중심으로 축소했습니다. 남은 큰 정리는 env section을 validator 경계와 더 맞추는 후속 소슬라이스입니다.
- **2026-03-14 추가 진행:** `internal/config/load_sections.go`를 shared/bot/memory runtime helper 경계로 다시 나누고, `internal/config/validate.go`에서 capture producer와 consumer 검증 책임을 bot/memory runtime 소유권에 맞게 재배치했습니다. TODO-1 범위는 현재 cleanup 기준에서 완료로 봅니다.

### TODO-2. `internal/app/app.go` + `internal/memoryapp/app.go` bootstrap/health 공통화

- **문제 요약:** logger/tracing/valkey/ready/dependency/writeJSON/mapping helper가 두 서비스에서 반복됩니다.
- **영향:** 부트스트랩 정책 변경 시 두 앱이 쉽게 어긋납니다.
- **근거:** `internal/app/app.go#L221-L359`, `#L483-L616`, `internal/memoryapp/app.go#L126-L259`, `#L318-L370`
- **권장 리팩터 방향:** shared bootstrap, shared dependency status, shared JSON helper 계층으로 끌어올리고 각 앱에는 wiring만 남깁니다.
- **2026-03-14 진행:** bot admin runtime/dependency helper를 `internal/app`으로 모으고, ready/admin status의 상태 문자열 판정을 `ReadyStatusText(...)`로 공통화해 `internal/memoryapp`까지 같은 기준을 재사용하도록 정리했습니다.
- **2026-03-14 추가 진행:** `internal/app/bootstrap.go`에 logger/metrics/tracing/valkey 생성과 rollback cleanup을 묶은 shared runtime bootstrap helper를 추가해 `internal/app/app.go`와 `internal/memoryapp/app.go`가 같은 startup shell을 재사용하도록 정리했습니다. 남은 후속 후보는 dependency check builder와 close tail 공통화입니다.
- **2026-03-14 추가 진행:** `internal/app/health.go`에 bool/error ping 기반 dependency check builder를 추가해 bot/memory app이 valkey/postgres/HTTP dependency probe 선언을 같은 helper로 재사용하도록 정리했습니다. TODO-2의 남은 후속 후보는 close tail 공통화입니다.
- **2026-03-14 추가 진행:** `internal/app/close.go`에 runtime close tail helper를 추가해 `internal/app/app.go`와 `internal/memoryapp/app.go`가 trace/log/valkey 종료 tail과 에러 수집을 같은 순서로 재사용하도록 정리했습니다. TODO-2 범위는 현재 cleanup 기준에서 완료로 봅니다.

### TODO-3. `internal/iris/client.go` fallback probe 루프화

- **문제 요약:** `/ready -> /health -> OPTIONS /reply` fallback이 수동 분기로 복제되어 있습니다.
- **영향:** probe 정책 수정 시 중복 분기 누락이 발생하기 쉽습니다.
- **근거:** `internal/iris/client.go#L160-L199`, `#L202-L227`
- **권장 리팩터 방향:** probe 목록과 허용 status 규칙을 데이터화해 공통 evaluator 루프로 바꿉니다.
- **2026-03-13 진행:** `pingProbePolicy()` 기반 순회로 정리되어 probe 추가/순서 변경 시 중복 분기 수정이 줄었습니다.

### TODO-4. `internal/security/cache.go` 교체 검토

- **문제 요약:** TTL cache가 직접 구현되어 있고 eviction이 비결정적입니다.
- **영향:** guard hot path에서 캐시 정책 유지비가 큽니다.
- **근거:** `internal/security/cache.go#L13-L76`, 사용처 `internal/security/guard.go#L21-L75`
- **권장 리팩터 방향:** 새 의존성을 허용한다면 이 지점이 1순위입니다. 우선 후보는 `github.com/hashicorp/golang-lru/v2/expirable`입니다.
- **2026-03-14 진행:** `internal/security/cache.go`를 `hashicorp/golang-lru/v2/expirable` 래퍼로 교체하고 lifecycle 주석을 추가했습니다. 남은 주의점은 `Guard`를 process-scoped singleton으로 유지해 cleanup goroutine 가정을 깨지 않는 것입니다.

### TODO-5. `internal/memory/store.go` query/scoring/migration 분리

- **문제 요약:** `Search`와 `MigrateScope`가 query, scoring, transaction, row remap을 한곳에서 처리합니다.
- **영향:** 튜닝과 변경이 동시에 correctness 리스크로 이어집니다.
- **근거:** `internal/memory/store.go#L228-L306`, `#L386-L447`
- **권장 리팩터 방향:** search planning / score combiner / migration transaction helper로 분리하고 `db.Transaction(...)` 기반 shell만 남깁니다.
- **2026-03-14 현재 상태:** search planning과 scope migration 준비 helper는 이미 local helper로 분리됐습니다. 남은 다음 slice는 score pipeline과 row remap/transaction shell을 더 좁혀 public method를 추가로 얇게 만드는 것입니다.
- **2026-03-14 추가 진행:** `scoreSearchRow(...)`와 `executeScopeMigration(...)`를 추가해 score combiner와 migration transaction shell을 더 좁혔고, helper-focused test를 보강했습니다. TODO-5 범위는 현재 cleanup 기준에서 완료로 봅니다.

### TODO-6. `internal/bot/service.go` reply policy 공통화

- **문제 요약:** command 처리, error reply, metric/log 조합이 여러 경로에 반복됩니다.
- **영향:** 메시지 키와 metrics가 경로마다 어긋날 수 있습니다.
- **근거:** `internal/bot/service.go#L194-L247`, `#L249-L307`, `#L336-L436`
- **권장 리팩터 방향:** command dispatch map과 reply policy helper를 도입합니다.
- **2026-03-14 진행:** `internal/bot/service.go`에 command dispatch / reply helper를 정리했고, `internal/bot/admin_service.go`까지 admin reply 경로를 공통화했습니다. 이 slice 범위에서는 추가 정합화 blocker 없이 패키지/전체 검증을 통과했습니다.

### TODO-7. `internal/bot/prompt_composer.go` context block 렌더링 정리

- **문제 요약:** memory/knowledge block rendering과 safe filtering이 다단계 수동 로직으로 구성되어 있습니다.
- **영향:** 새 context block 추가 시 동일 패턴이 쉽게 복제됩니다.
- **근거:** `internal/bot/prompt_composer.go#L95-L188`
- **권장 리팩터 방향:** block descriptor, safe record join, renderer helper를 분리합니다.
- **2026-03-14 진행:** context block rendering helper를 `internal/bot/prompt_context_renderer.go`로 이동해 block descriptor / item render / template data 경계를 `prompt_composer.go`에서 분리했습니다. 남은 후속 후보는 session turn 정규화와 safe filtering 경계 축소입니다.
- **2026-03-14 추가 진행:** `normalizeSessionTurns(...)`, `sessionTurnMessages(...)`, `safeMemoryPromptRecords(...)`를 추가해 session turn normalization과 safe filtering helper 경계를 분리했습니다. TODO-7 범위는 현재 cleanup 기준에서 완료로 봅니다.

### TODO-8. `internal/gemini/client.go` 후처리 책임 축소

- **문제 요약:** prompt loading, SDK 호출, text extraction, JSON decode, candidate normalization이 한 client 파일에 섞여 있습니다.
- **영향:** provider 응답 형식 변경 시 수정 범위가 넓습니다.
- **근거:** `internal/gemini/client.go#L120-L160`, `#L230-L327`
- **권장 리팩터 방향:** response extraction/normalization을 별도 parser/normalizer 계층으로 분리합니다.
- **2026-03-14 진행:** memory extraction response parsing/normalization을 `internal/gemini/memory_extraction.go`로 이동해 SDK bootstrap/embedding 경로와 extraction 후처리 경계를 분리했습니다. 남은 후속 후보는 extraction prompt render/config 생성 helper를 더 명시적으로 좁히는 단계입니다.
- **2026-03-14 추가 진행:** `buildMemoryExtractionPrompts(...)`와 `buildMemoryExtractionConfig(...)`를 추출해 extraction prompt render/config 생성 helper까지 분리했습니다. TODO-8 범위는 현재 cleanup 기준에서 완료로 봅니다.

### TODO-9. import CLI env helper 중복 제거

- **문제 요약:** import command들이 env/string/int/duration helper와 dotenv parsing을 별도 구현합니다.
- **영향:** 작은 정책 차이가 쌓이면서 유지보수성이 나빠집니다.
- **근거:** `cmd/import-hololive/main.go#L91-L109`, `cmd/import-hololive-corpus/main.go#L205-L265`
- **권장 리팩터 방향:** shared helper로 먼저 통합하고, 필요 시에만 env 전용 라이브러리를 검토합니다.
- **2026-03-14 진행:** `internal/cmdutil/env.go`로 dotenv/env helper를 공통화했고, `cmd/import-hololive/main.go`와 `cmd/import-hololive-corpus/main.go`가 이를 사용하도록 정리했습니다. TODO-9 범위는 현재 cleanup 기준에서 완료로 봅니다.

---

## 상세 Findings

### [P1] `internal/config/config.go`가 fallback/if/직접 구현의 핵심 밀집 지점입니다

- **문제**
  - 설정 로딩, env 기본값, `_FILE` secret 처리, 역할별 기본값, 수동 검증 함수군이 한 파일에 과도하게 집중되어 있습니다.
- **영향**
  - 설정 추가/수정 시 변경 지점이 많고, bot/memory 역할별 정책이 drift하기 쉽습니다.
- **근거**
  - `internal/config/config.go#L166-L178`
  - `internal/config/config.go#L181-L252`
  - `internal/config/config.go#L351-L706`
  - `internal/config/config.go#L709-L932`
- **리팩터 방향**
  - `load`, `defaults`, `validation`, `env decoding`을 분리합니다.
  - webhook에서 이미 사용 중인 `validator/v10` 패턴을 config 검증에도 확장합니다.
  - 새 의존성 검토는 2차입니다.
- **2026-03-14 진행**
  - `load.go`와 `load_sections.go`로 loader/orchestration을 분리해 `config.go`의 책임을 줄였습니다.
  - validation은 이미 별도 파일로 정리돼 있으므로, 다음 정리는 env section을 memory/bot validation 경계에 맞춰 더 좁히는 단계입니다.
- **2026-03-14 추가 진행**
  - `load_sections.go`를 shared runtime, bot runtime, memory runtime helper로 다시 정리해 env assembly 경계가 현재 서비스 소유권과 검증 helper 묶음에 더 가깝게 맞춰졌습니다.
  - `validate.go`에서는 bot이 실제 쓰는 capture producer 설정(`MEMORY_INDEX_TIMEOUT`, `MEMORY_INDEX_*`)을 `ValidateBot()`으로 옮기고, memory service consumer/DLQ 설정은 `ValidateMemory()` 전용으로 좁혔습니다.
  - TODO-1은 현재 감사 기준에서 완료입니다.

### [P1] bot/memory-service bootstrap과 health plumbing이 중복되어 있습니다

- **문제**
  - 두 앱이 유사한 bootstrap, dependency health, ready cache, JSON response helper를 반복합니다.
- **영향**
  - 운영 정책, readiness, metrics 노출 정책, dependency check가 두 서비스 사이에서 쉽게 달라집니다.
- **근거**
  - `internal/app/app.go#L221-L359`
  - `internal/app/app.go#L483-L616`
  - `internal/memoryapp/app.go#L126-L259`
  - `internal/memoryapp/app.go#L318-L370`
- **리팩터 방향**
  - 공통 helper를 `internal/app`의 shared sublayer 또는 별도 공통 패키지로 올립니다.
  - app wiring만 서비스별 코드에 남깁니다.
- **2026-03-14 진행**
  - logger/metrics/tracing/valkey bootstrap과 rollback cleanup이 `internal/app/bootstrap.go`로 공통화됐습니다.
  - 헬스 라우트 공통화 이후 dependency check builder도 `internal/app/health.go` helper로 묶었습니다.
  - `internal/app/close.go`로 runtime close tail을 공통화해 `App.Close`와 `memoryapp.App.Close`가 trace/log/valkey tail과 에러 수집을 재사용하도록 정리했습니다.
  - TODO-2는 현재 감사 기준에서 완료입니다.

### [P2] `internal/iris/client.go`의 readiness fallback은 데이터 기반 정책으로 바뀌어야 합니다

- **문제**
  - 세 단계 probe가 거의 동일한 오류 판정을 반복합니다.
- **영향**
  - fallback 정책 변경 시 분기 누락 가능성이 높습니다.
- **근거**
  - `internal/iris/client.go#L160-L199`
  - `internal/iris/client.go#L202-L227`
- **리팩터 방향**
  - probe 목록, 허용 status, permanent/non-permanent 판정을 구조체 기반으로 정의합니다.

### [P2] `internal/memory/store.go`는 query/scoring/transaction 책임이 과하게 혼합되어 있습니다

- **문제**
  - `Search`는 HNSW tuning, SQL selection, semantic filter, freshness score, sort를 한 메서드에 합칩니다.
  - `MigrateScope`는 begin/rollback/commit/panic handling을 직접 씁니다.
- **영향**
  - 성능 튜닝과 correctness 변경이 결합되어 리뷰 난이도가 높습니다.
- **근거**
  - `internal/memory/store.go#L228-L306`
  - `internal/memory/store.go#L386-L447`
- **리팩터 방향**
  - `Search`: search plan / score combine / truncate 단계로 분리
  - `MigrateScope`: `db.Transaction(...)` shell과 scope prep / row remap helper 분리
  - 현재는 `applySearchSessionSettings`, `scanSearchRows`, `buildSearchResults`, search plan, migration request prep이 분리된 상태입니다.
  - 다음 slice는 score combiner와 row remap/transaction helper를 더 좁혀 public method 길이를 줄이는 쪽으로 제한합니다.
- **2026-03-14 추가 진행**
  - `scoreSearchRow(...)`를 추가해 score combine과 result assembly 경계를 더 분리했습니다.
  - `executeScopeMigration(...)`를 추가해 `MigrateScope(...)`의 transaction shell과 result bookkeeping을 더 얇게 만들었습니다.
  - TODO-5는 현재 감사 기준에서 완료입니다.

### [P2] `internal/security/cache.go`는 새 라이브러리 도입이 정당한 드문 예외입니다

- **문제**
  - TTL과 eviction을 자체 구현하고 있으며 만석 시 첫 key 삭제로 축출합니다.
- **영향**
  - 예측 불가능한 eviction과 자체 캐시 정책 유지비가 발생합니다.
- **근거**
  - `internal/security/cache.go#L13-L76`
  - `internal/security/guard.go#L21-L75`
- **리팩터 방향**
  - 단순 TTL/LRU 목적이면 `hashicorp/golang-lru/v2/expirable`를 우선 검토합니다.
  - 더 높은 throughput이 실증적으로 필요할 때만 `ristretto` 계열을 검토합니다.
- **2026-03-14 진행**
  - `expirable` 기반 래퍼로 교체를 완료했고, focused/package/repository verification이 통과했습니다.
  - 남은 검증 포인트는 singleton lifecycle 가정 문서화와 향후 throughput benchmark 여부뿐입니다.

### [P2] `internal/bot/service.go`는 command/reply/error policy가 반복됩니다

- **문제**
  - usage/reset/ask 처리와 compose/generation/guard failure 응답이 metrics/log/reply 조합만 다르게 반복됩니다.
- **영향**
  - 응답 메시지 키, metric count, logging policy가 쉽게 어긋납니다.
- **근거**
  - `internal/bot/service.go#L194-L247`
  - `internal/bot/service.go#L249-L307`
  - `internal/bot/service.go#L336-L436`
- **리팩터 방향**
  - 공통 reply policy helper와 command dispatch map을 도입합니다.
- **2026-03-14 진행**
  - `internal/bot/service.go`와 `internal/bot/admin_service.go`에 reply helper를 공통화해 usage/reset/admin/error reply 경로의 send+log 중복을 줄였습니다.
  - 이 항목은 현재 감사 기준에서는 완료로 보고, 후속 관심사는 `prompt_composer`와 memory slice로 이동합니다.

### [P2] `internal/memoryqueue/stream.go`는 stream entry 처리/재시도 분기가 여전히 응집이 높습니다

- **문제**
  - `reclaim`, `consume`, `handleEntry`, `retry` 경로가 같은 entry iteration과 nil-response 처리 규칙을 반복합니다.
- **영향**
  - stream 소비 정책을 바꿀 때 reclaim/read/retry 세 경로가 쉽게 따로 움직입니다.
- **근거**
  - `internal/memoryqueue/stream.go#L232-L334`
- **2026-03-13 진행**
  - `withDefaultConsumerOptions`, `processEntries`, `xreadgroup`, `ignoreNilValkey`, `handleFailedEntry`, `publishRetryTask`로 공통 경로를 추출해 중첩 if/else와 반복 루프를 줄였습니다.
- **남은 정리 방향**
  - DLQ 조회/재시도 쪽도 `ignoreNilValkey`류 공통 decode helper까지 확장할 수 있지만, 현재는 behavior risk를 줄이기 위해 소비 경로만 정리한 상태입니다.

### [P2] `internal/bot/prompt_composer.go`는 block rendering 규칙이 수동 로직에 묶여 있습니다

- **문제**
  - memory/knowledge rendering과 safe filter가 descriptor 없이 수동으로 구성되어 있습니다.
- **영향**
  - context block이 늘수록 중복이 누적됩니다.
- **근거**
  - `internal/bot/prompt_composer.go#L95-L188`
- **리팩터 방향**
  - block descriptor와 safe record join helper를 분리합니다.
- **2026-03-14 진행**
  - context block descriptor/render/template helper를 `internal/bot/prompt_context_renderer.go`로 이동해 `prompt_composer.go`의 메시지 오케스트레이션과 분리했습니다.
  - 남은 다음 후보는 session turn normalization과 safe filtering의 추가 분리입니다.
- **2026-03-14 추가 진행**
  - `normalizeSessionTurns(...)`와 `sessionTurnMessages(...)`로 session turn normalization을 분리했습니다.
  - `safeMemoryPromptRecords(...)`와 hit filtering helper로 safe filtering 경계를 더 좁혔습니다.
  - TODO-7은 현재 감사 기준에서 완료입니다.

### [P2] `internal/gemini/client.go`는 extraction 후처리와 embedding 경로가 여전히 같은 파일에 있었습니다

- **문제**
  - prompt render, JSON schema, text extraction, candidate normalization이 API orchestration과 같은 파일에 섞여 있었습니다.
- **영향**
  - extraction response 형식 변경 시 수정 범위가 넓고 embedding 경로와 리뷰 관심사가 뒤섞였습니다.
- **근거**
  - `internal/gemini/client.go#L120-L160`
  - `internal/gemini/client.go#L230-L327`
- **리팩터 방향**
  - extraction parsing/normalization을 별도 file/helper 계층으로 이동하고 embedding 경로는 독립적으로 유지합니다.
- **2026-03-14 진행**
  - extraction 전용 타입과 parsing/normalization helper를 `internal/gemini/memory_extraction.go`로 이동했습니다.
  - 다음 후보는 extraction prompt render/config 생성 helper를 더 작게 자르는 단계입니다.
- **2026-03-14 추가 진행**
  - `buildMemoryExtractionPrompts(...)`와 `buildMemoryExtractionConfig(...)`를 추출해 extraction request 준비 책임을 더 작게 나눴습니다.
  - TODO-8은 현재 감사 기준에서 완료입니다.

### [P3] `internal/security/text.go`는 stdlib 우선 정리 여지가 있습니다

- **문제**
  - base64 scanning/normalization이 수동 구현으로 유지됩니다.
- **영향**
  - edge-case 유지보수 비용이 증가합니다.
- **근거**
  - `internal/security/text.go#L130-L196`
- **리팩터 방향**
  - `encoding/base64`의 `RawStdEncoding`, `RawURLEncoding`, `Strict` 조합을 우선 활용합니다.
  - detection policy만 로컬에 남깁니다.
- **2026-03-14 현재 상태**
  - `decodeBase64Candidate(...)`와 `candidateBase64Encodings(...)`로 stdlib 기반 decoder selection이 이미 반영됐습니다.
  - 남은 작업은 구현이 아니라 문서 sync뿐이었고, 이번 문서에서 반영했습니다.

### [P3] import CLI env helper는 작지만 반복되는 직접 구현입니다

- **문제**
  - env/string/int/duration helper와 dotenv parsing이 command별로 따로 존재합니다.
- **영향**
  - 작은 차이가 누적되면서 운영 행동이 미묘하게 달라질 수 있습니다.
- **근거**
  - `cmd/import-hololive/main.go#L91-L109`
  - `cmd/import-hololive-corpus/main.go#L205-L265`
- **리팩터 방향**
  - shared helper로 먼저 통합하고, 반복이 더 커질 때만 env 라이브러리 도입을 검토합니다.
- **2026-03-14 현재 상태**
  - `internal/cmdutil/env.go`로 shared helper 통합이 이미 반영됐습니다.
  - 남은 판단은 env 라이브러리를 굳이 추가할지 여부뿐이며, cleanup backlog 기준에서는 완료입니다.

---

## 라이브러리 도입/대체 후보

### 우선 원칙

라이브러리 도입 판단 순서는 아래와 같이 고정합니다.

1. **기존 의존성 재활용**
2. **stdlib 활용**
3. **새 의존성 추가**

### 기존 의존성 재활용

#### `validator/v10`

- **대상:** `internal/config/config.go`
- **이유:** 이미 webhook payload 검증에 사용 중입니다.
- **현재 근거:** `internal/iris/webhook.go#L15-L25`
- **권장 사용법:** config struct validation으로 일부 수동 `if` 검증을 대체

### stdlib 우선 적용

#### `encoding/base64`

- **대상:** `internal/security/text.go`
- **이유:** stdlib decoder selection 기반 cleanup이 이미 반영됐고, 이 문서에는 완료 근거만 유지합니다.
- **2026-03-14 상태:** `decodeBase64Candidate(...)`와 `candidateBase64Encodings(...)`가 `RawStdEncoding` / `RawURLEncoding` / `Strict` 조합을 사용합니다.

### 새 의존성 추가 후보

#### `github.com/hashicorp/golang-lru/v2/expirable`

- **대상:** `internal/security/cache.go`
- **도입 우선순위:** 높음
- **도입 이유:** 직접 구현 TTL cache 유지비가 실제로 큼

#### `github.com/caarlos0/env/v11` + `github.com/joho/godotenv`

- **대상:** `internal/config/config.go`
- **도입 우선순위:** 중간 이하
- **도입 이유:** config env decoding 반복 감소 가능
- **주의:** 기존 방식 분해만으로 충분하면 도입하지 않는 편이 더 보수적입니다.

### 이번 감사에서 새 의존성 도입이 불필요한 영역

- `internal/app/app.go`
- `internal/memoryapp/app.go`
- `internal/iris/client.go`
- `internal/bot/service.go`
- `internal/bot/prompt_composer.go`

이 영역들은 **구조 정리로 해결 가능한 문제**가 중심이므로 새 의존성을 추가하지 않는 편이 맞습니다.

---

## 권장 실행 순서

아래 순서는 2026-03-14 기준으로 이미 모두 소비된 historical sequence입니다.

### 1단계 — 구조 정리

1. `internal/config/config.go` 분해
2. `internal/app/app.go` / `internal/memoryapp/app.go` 공통 bootstrap 정리
3. `internal/iris/client.go` fallback probe 루프화
4. 남은 구조 정리는 `dependencyStatus`/close tail 공통화와 `internal/bot/prompt_composer.go` 정리로 이어갑니다.

### 2단계 — 복잡도 축소

4. `internal/memory/store.go`의 `Search` / `MigrateScope` 분리
5. `internal/bot/prompt_composer.go` block renderer/helper 정리
6. `internal/gemini/client.go` 후처리 분리

### 3단계 — 표적 라이브러리 대체

7. `internal/security/text.go`의 base64 처리 stdlib 전환
8. import CLI env helper 공통화 또는 env 라이브러리 도입 검토

### 완료된 항목

- `internal/memory/store.go` score pipeline / migration shell 후속 축소
- `internal/bot/prompt_composer.go` session turn normalization / safe filtering 후속 분리
- `internal/gemini` extraction prompt render / config helper 후속 분리
- `internal/bot/service.go` reply policy 공통화
- `internal/security/cache.go` 교체 적용
- `internal/security/text.go` base64 stdlib 전환
- import CLI env helper 공통화
- `internal/config` loader/orchestration 1차 분리
- `internal/app` / `internal/memoryapp` shared runtime bootstrap 추출

---

## 검증 범위와 한계

### 직접 확인한 범위

- `internal/config/config.go`
- `internal/app/app.go`
- `internal/memoryapp/app.go`
- `internal/iris/client.go`
- `internal/iris/webhook.go`
- `internal/bot/service.go`
- `internal/bot/prompt_composer.go`
- `internal/memory/store.go`
- `internal/security/cache.go`
- `internal/security/guard.go`
- `internal/security/rulepack.go`
- `internal/security/text.go`
- `internal/cliproxy/client.go`
- `internal/gemini/client.go`
- `cmd/import-hololive/main.go`
- `cmd/import-hololive-corpus/main.go`

### 이번 감사에서 확인한 검증 증거

- 팀 read-only audit 실행 및 종료 확인
- `go test ./...` 통과 보고 확인
- `go vet ./...` 통과 보고 확인
- `go build ./cmd/bot ./cmd/memory-service` 통과 보고 확인
- `golangci-lint run` 통과 보고 확인
- code-reviewer / architect 교차검증 반영

### 아직 직접 검증하지 않은 항목

- 각 리팩터 후 실제 성능 향상 폭
- cache library 간 벤치마크 비교
- `caarlos0/env` / `godotenv` 전환 비용 대비 효과
- `internal/security/text.go`의 base64 policy 변경 후 false positive / false negative 변화

---

## 2026-03-13 후속 구현 메모

이번 문서 후속 작업에서 아래 저위험 정리를 적용했습니다.

- `internal/iris/client.go`
  - readiness fallback을 `pingProbePolicy()` 순회로 정리
  - `ClientOptions` 기본값 주입을 helper로 분리
- `internal/iris/webhook.go`
  - `WebhookHandlerOptions` 기본값 주입을 helper로 분리
- `internal/memoryqueue/stream.go`
  - `ConsumerOptions` 기본값 주입을 helper로 분리
- `internal/cliproxy/client.go`
  - 빈 base URL 입력 시 `"/v1"`가 생성되지 않도록 보강

남은 리스크는 더 넓은 구조 분해(`internal/config`, app bootstrap 공통화, memory store 분리)이며, 이번 변경은 동작 보존 범위의 국소 정리에 한정했습니다.

즉, 이 문서는 **현재 구조에 대한 우선순위 기준서**이며, 성능 수치는 후속 구현 단계에서 별도 측정이 필요합니다.
