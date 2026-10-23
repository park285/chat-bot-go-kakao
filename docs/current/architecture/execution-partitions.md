# Execution partition and worker timeout contract

이 문서는 webhook admission부터 durable inbox claim, command/draw worker, paid-work admission, timeout finalization까지의 직렬화 경계를 정의합니다. 이 계약은 worker 수나 queue 크기와 무관한 correctness contract입니다.

## Canonical execution partition

실행 partition은 `internal/bot/execution_lane.go`의 `ExecutionPartition`과 `ResolveExecutionPartition`에서만 결정합니다. durable inbox와 paid-work limiter는 서로 lane을 다시 추론하거나 key 문자열을 조립하지 않고 이 canonical 결과를 소비해야 합니다.

- identity: trim된 Kakao/Iris user ID
- lane: `standard` 또는 `draw`
- ordering partition key: durable inbox가 hash하기 전의 legacy-compatible raw key
- paid-work key: limiter가 사용하는 동일 identified key 또는 identity-less fallback key

`standard`에는 일반 질문과 일반 상태 변경 명령이 포함됩니다. `draw`에는 이미지 생성/수정 작업만 포함됩니다. 새로운 lane을 추가하려면 resolver, durable claim, limiter, persisted compatibility test, 동시성 행렬을 함께 변경해야 합니다.

## Ordering key와 ordering partition

`ordering_key`는 `room + thread`의 대화 경계입니다. `ordering_partition`은 그 대화 경계 안에서 실제로 순서를 보존할 실행 partition입니다.

| 조합 | 실행 관계 |
| --- | --- |
| A/standard + B/standard | 병렬 |
| A/standard + A/draw | 병렬 |
| A/standard + A/standard | 직렬 |
| A/draw + A/draw | 직렬 |
| identity 없음, 같은 room/thread | lane과 무관하게 기존 범위로 직렬 fallback |

같은 room/thread라는 이유만으로 identified user 전체를 다시 하나의 queue로 합치지 않습니다. 반대로 같은 사용자의 같은 lane 순서를 제거하지 않습니다.

## Identity-less fallback

user identity가 없으면 기존 canonical builder가 room/thread digest를 partition으로 사용합니다. 이 partition의 standard/draw는 직렬화되고 identified partition과는 분리됩니다. 구 schema의 NULL partition 활성 행은 0041 전환 전에 drain해야 하며 새 runtime은 이를 재생하지 않습니다.

paid-work limiter는 같은 room/thread에서 lane을 제거한 fallback key를 사용합니다. 따라서 identity-less `standard`와 `draw`가 서로 우회하지 못합니다. identity가 없는 작업을 임의의 가짜 user ID나 빈 문자열 + lane으로 분리하지 않습니다.

## Persisted key compatibility

identified partition의 hash 전 raw encoding은 다음과 같이 고정되어 있습니다.

```text
<trimmed-user-id>\x1f<lane>
```

repository는 이 raw key를 `sha256:<lowercase-hex>`로 변환합니다. 공용 inbox의 `ordering_key`는 `<room/thread digest>:<partition digest>`이며 각 digest의 기존 입력과 encoding은 유지합니다. 0041은 종단 receipt만 이관하므로 두 encoding의 활성 행이 함께 처리되지 않습니다.

이 encoding을 바꾸면 동일한 logical partition이 두 key로 갈라져 같은 사용자의 같은 lane 작업이 동시에 실행될 수 있습니다. 변경이 필요하면 migration과 drain 전략, golden contract test, rollout/rollback 절차를 먼저 설계해야 합니다. canonical builder 외부에서 separator나 persisted key를 직접 만들지 않습니다.

## Durable claim semantics

claim은 기존 PostgreSQL 원자성을 유지합니다.

- 대상 상태는 실행 가능한 `pending`이며 retry 대기도 같은 core 상태를 사용합니다.
- 같은 합성 `ordering_key`의 가장 앞선 non-terminal row만 claim합니다.
- 서로 다른 partition은 같은 room/thread에서도 함께 claim할 수 있습니다.
- `FOR UPDATE SKIP LOCKED`와 단일 `UPDATE ... RETURNING`, claim token으로 경쟁 소유를 막습니다.
- 만료 processing은 유한 복구가 재시도 상한을 판정한 뒤에만 claim할 수 있습니다.

worker 수, queue size, claim 제한 제거로 이 계약을 대체하지 않습니다.

## Paid-work admission

paid-work limiter는 `ExecutionPartition.PaidWorkKey()`만 사용합니다. 같은 사용자라도 `standard`와 `draw`는 서로 다른 slot을 사용하고, 같은 lane의 동시 진입은 제한합니다. durable inbox partition과 limiter key의 기준이 다르면 DB 단계와 admission 단계가 서로 다른 순서를 보장하게 되므로 별도 key builder를 만들지 않습니다.

## Command timeout budget

command ask worker의 바깥 deadline은 provider stream과 cleanup을 모두 포함해야 합니다.

```text
command.ask_timeout_ms >= AI_STREAM_TIMEOUT + command.cleanup_timeout_ms
```

기존 운영 예산을 새 환경변수 이름으로 표현하면 다음과 같습니다. 수치·계산은 유지하며, 이 표는 새 이름이 운영에 이미 반영되었다는 뜻이 아닙니다. ask timeout은 계산한 최소값 915000ms보다 30000ms 큽니다.

```text
AI_STREAM_TIMEOUT           = 900000ms
command.cleanup_timeout_ms  =  15000ms
command.ask_timeout_ms      = 945000ms
```

검증은 `internal/config/command_timeout_budget.go`에서 공통 `workerbudget.ValidateAskTimeout` 계산을 사용합니다. 명시적 worker profile이 계약을 위반하면 startup에서 실패하며 값을 자동 수정하지 않습니다. 적용된 profile 값은 그대로 bot `AsyncOptions`와 runtime `JobSpec.Timeout`으로 전달됩니다.

Toss 주식 명령은 인증, 종목 검색, 가격·시장·차트 조회와 카드 렌더링을 하나의 managed command job에서 수행합니다. `command.stock_timeout_ms`는 이 전체 작업의 상한이며 240000ms 이상이어야 합니다. 기준 운영값은 240000ms이고, 더 작은 명시적 worker profile은 startup validation에서 거부합니다.

## Timeout finalization and retry

managed command job이 timeout되면 generation context는 이미 취소되어 있으므로 사용자 실패 안내에는 이를 재사용하지 않습니다. workerpool이 제공하는 cancellation-independent cleanup context와 `command.cleanup_timeout_ms`를 사용합니다.

- timeout 실패 안내 전송 성공: `JobOutcomePermanentFailure`, durable row terminal 처리, 같은 webhook row의 provider 재호출 금지
- timeout 실패 안내 전송 실패: retryable failure, payload 유지 및 재시도 허용
- shutdown, panic, cancellation: 기존 retry 정책 유지

command/draw finalizer는 `sync.Once` 또는 동등한 보장으로 lock release, quota cleanup, durable child completion, outcome 기록을 한 번만 수행해야 합니다. `BeginManagedChild`의 completion callback도 자체 exactly-once guard를 유지합니다.

Draw mutation 잠금은 동기 준비·durable 예약부터 `finalizeDrawJob`의 실제 정산·응답 종료까지
release-owned로 유지합니다. 준비 시간이 끝난 뒤 새 child timeout이 시작되므로 queue/job budget을
잠금 TTL로 대신 사용하지 않습니다. 취소나 cleanup deadline 경과도 잠금을 조기 해제하지 않습니다.
Durable operation lease는 queue + job + cleanup + slack 예산으로 별도 계산하며, 잠금 해제 뒤의
inbox completion callback까지 세션 변경 잠금으로 보호한다는 뜻은 아닙니다.

## Draw edit state selection

이미지 생성/수정 여부는 prompt keyword로 판정하지 않습니다. `변경`, `삭제`, `this image`, `previous image`, `change`, `remove` 같은 문자열은 edit evidence가 아닙니다.

edit은 다음 중 실제 image bytes가 있는 경우에만 선택합니다.

- 현재 메시지의 이미지 첨부
- 이미지 메시지에 대한 명시적 reply
- 현재 thread 또는 open-chat anchor에서 조회한 유효한 `DrawState`

metadata만 있고 bytes가 없는 state는 폐기합니다. room root의 오래된 state는 암묵적으로 재사용하지 않습니다. root에서 edit하려면 이미지 첨부나 이미지 reply 같은 명시적 연결이 필요합니다. output guard와 안전 재검사는 이 선택 정책과 별개이며 우회하지 않습니다.

## Provider envelope and breaker accounting

이미지 provider terminal envelope는 다음과 같이 분류합니다.

| status/result | 결과 | breaker |
| --- | --- | --- |
| `failed` + result 없음 | `ErrNoGeneratedImage` | 제외 |
| `failed` + result 있음 | contradictory/malformed envelope | failure |
| `completed` + result 없음 | malformed envelope | failure |
| `completed` + 정상 base64 result | 성공 | success |

`ErrNoGeneratedImage`는 개별 요청에서 이미지가 생성되지 않은 정상적 결과이며 provider 전체 장애가 아닙니다. 반복되어도 circuit breaker를 열어서는 안 됩니다.

SSE `error`, `response.error`, `response.failed`, `response.incomplete` 이벤트는 위 result envelope와 구별되는 종단 실패이며 즉시 `ErrStreamFailed`를 반환합니다. 이후 이벤트를 읽지 않으므로 뒤따르는 `response.completed`가 성공으로 바꾸거나 EOF가 no-image로 바꾸지 못합니다. 오류에는 공급자 응답 본문을 포함하지 않으며 breaker failure로 집계합니다.

## Change checklist

동시성, timeout, draw state 또는 provider 분류를 변경하는 PR은 최소 다음을 검증합니다.

- persisted raw key와 digest golden test
- cross-user/cross-lane 병렬성 및 same-lane 직렬성
- PostgreSQL claim/retry/legacy barrier/경쟁 claim
- paid-work limiter와 inbox의 canonical partition 일치
- 614999ms 실패, 615000ms 통과, explicit value 보존, legacy 계산
- independent cleanup context와 terminal/retry 분기, exactly-once cleanup
- keyword-only fresh generation과 image-bytes evidence
- no-image breaker exclusion과 malformed envelope failure
- `go test ./...`, 관련 PostgreSQL integration test, `go test -race` 및 repository CI
