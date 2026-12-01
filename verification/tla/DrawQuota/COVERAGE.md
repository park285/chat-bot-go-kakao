# 이미지 생성 할당량과 공급자 호출 1회

**결과:** 같은 사용자의 메시지 2개, 메시지마다 겹칠 수 있는 처리 시도 2개, 날짜 2개, 한도 1과 2에서 다섯 불변식이 모두 통과했다. 사용량 행은 과금 뒤 환불되지 않은 draw 수와 항상 같고, 한 메시지의 공급자 호출은 한 번만 시작되며, 이미지를 보냈을 수 있는 draw는 환불되지 않는다.

동기화 커밋: 9eaa6114aa536cb8f62a12ca8b41b9bec6b505d9

검사 대상은 `internal/bot/quota`의 draw 원장과 사용량 SQL, 이를 부르는 `internal/bot/draw/{commands.go,request.go,reply.go}`, 작업 정산 순서를 정하는 `internal/bot/command_dispatch.go:submitManagedChildJob`과 `shared-go/v2` `v2.26.1`의 `pkg/workerpool/managed_pool.go`, 그리고 `internal/app/bot_builder_retention.go`의 만료·정리 순환이다. 쓰기는 모두 `internal/storage/statedb/statedb.go:Write`가 `shared-go/sqlite` `v1.0.3`의 단일 writer 트랜잭션으로 실행하므로, 아래 동작 하나는 트랜잭션 하나다.

## 실행

저장소 루트에서 실행한다.

```sh
TLC_WORKERS=2 bash scripts/ci/verify-tools.sh tlc verification/tla/DrawQuota/DrawQuota.tla
```

`TLC_WORKERS=2 bash scripts/ci/verify-tools.sh formal`도 이 모델을 함께 실행한다. 고정 `tla2tools` 1.7.4(TLC 2.19)와 작업자 2개로 생성 상태 13,877,576개, 고유 상태 2,964,316개, 깊이 27, 남은 상태 0개, 종료 코드 0이었다. 약 39초 걸린다.

## 규칙과 위반 시 피해

| 규칙 | 보장하려는 내용과 피해 | 결과 |
|---|---|---|
| `TypeOK` | 변수 범위. | 통과 |
| `UsageMatchesLedger` | 행이 있는 날짜의 `image_quota_usage.usage_count`는 그 날짜에 과금된 뒤 환불되지 않은 draw(`reserved`, `provider_started`, `handoff_completed`, `failed`, `outcome_unknown`) 수와 같다. 행이 없고 정리된 적도 없는 날짜에는 그런 draw가 없다. 이중 환불이면 한도를 넘는 유료 생성이 생기고, 환불 누락이면 사용자가 쓰지 않은 횟수를 잃는다. `refund_usage.sql`의 `max(0, usage_count - ?3)`가 음수를 0으로 덮으므로 사용량 열만 봐서는 이중 환불이 보이지 않는다. 그래서 같은 날짜에 과금 draw가 둘 이상 생기는 한도 2를 포함한다. | 통과 |
| `WithinLimit` | 한 날짜에 과금된 draw 수는 한도를 넘지 않는다. 넘으면 일일 한도를 초과한 유료 생성이 된다. | 통과 |
| `SingleProviderStart` | 메시지 하나의 `StartDraw` 성공, 즉 공급자 호출 시작은 최대 한 번이다. 아니면 같은 메시지로 유료 생성이 두 번 일어난다. | 통과 |
| `DeliveredStaysCharged` | 이미지를 보냈을 수 있는 메시지의 draw는 `provider_started`, `handoff_completed`, `outcome_unknown` 중 하나로 남는다. 아니면 결과를 받은 생성이 환불되거나 다시 생성된다. | 통과 |

## 코드와 모델의 대응

아래 SQL 파일의 기준 경로는 `internal/bot/quota/queries/`다. 토큰은 시도 식별자로, `claim_expires_at`과 현재 시각의 비교는 행마다 `rowLive`로 나타낸다.

| 동작 | 한 단계에 해당하는 소스 지점 |
|---|---|
| `Reserve` | `draw_operations.go:Enforcer.ReserveDraw`의 `statedb.Write` 트랜잭션 하나다. 새 행이면 `insert_draw.sql`과 `reserveDrawUsage`(`reserve_usage.sql`, `set_draw_remaining.sql`)를 실행한다. 기존 행이면 `replayDrawReservation`이 `ExpireDraws`(`expire_draws.sql`, `refund_usage.sql`)로 만료분을 먼저 정산하고 `read_draw.sql`로 상태를 읽는다. `released`이면 `reclaim_draw.sql`로 새 토큰과 현재 날짜를 넣고 그 날짜에 다시 과금한다. `released`가 아니면 `New=false`로 끝나고, `draw/commands.go:enqueueDrawJob`은 작업을 만들지 않는다. 한도 초과(`ExceededError`)면 삽입·만료 정산·회수가 모두 rollback된다. |
| `SkipStart` | 작업이 실행되지 않은 경우다. `submitManagedChildJob`의 거절, 큐 대기 만료, `executeDrawJob`의 `AcquirePaidWork` 거절이 해당한다. `state.result`가 비어 있고 `providerAttempted`가 거짓이므로 `finalizeDrawJob`은 `released`를 요청한다. |
| `Start` | `executeDrawJob` → `StartDraw` → `transition_draw.sql`의 `reserved` → `provider_started`다. 토큰이 같고 `claim_expires_at > tx.NowMS()`일 때만 적용된다. 실패하면 `state.result`가 `outcome_unknown`이 된다. |
| `Generate` | `request.go:handleDrawRequest`의 생성 결과다. 거절·이미지 없음·검증 실패는 `failed`, 그 밖의 오류는 `outcome_unknown`이고, 이미지가 있으면 발송 단계로 간다. |
| `CheckClaim` | `reply.go:sendDrawImage`의 `CheckDraw`(`check_draw.sql`, reader 연결, `time.Now().UnixMilli()`)다. 실패하면 보내지 않고 `outcome_unknown`으로 정산한다. |
| `SendImage` | 같은 함수의 `SendResponseMention`과 `SendImageReply`다. 확인과 발송 사이에 만료·정리가 끼어들 수 있다. 발송 오류여도 이미 전달됐을 수 있어 `delivered`를 참으로 둔다. 성공이면 `handoff_completed`, 실패면 `outcome_unknown`이다. |
| `Finish` | `finalizeDrawJob` → `FinishDraw` → `transitionDraw`가 한 트랜잭션에서 `transition_draw.sql`과, 결과가 `released`이고 과금된 draw면 `refund_usage.sql`을 실행한다. 적용되지 않으면 `ErrDrawClaimLost`이고 행은 그대로다. `managed_pool.go`는 `Run`이 돌아온 뒤에만(또는 실행하지 않고) `Finalize`를 부르므로 정산은 실행 단계 뒤에 온다. |
| `LeaseExpires` | 벽시계가 그 행의 `claim_expires_at`을 지난다. 행마다 따로 일어나므로 만료 순서를 모두 허용한다. |
| `Sweep` | `retention.go:ExpireDueDrawClaims`(`select_due_draws.sql` → `ExpireDraws`)와 inbox 복구가 부르는 `draw_expiry.go:InboxDrawReconciler.ReconcileInboxDraws`다. 만료된 `reserved`는 `released`와 환불, 만료된 `provider_started`는 `outcome_unknown`이 된다. |
| `NextDay` | KST 날짜가 바뀐다. |
| `PruneUsage` | `retention.go:PruneUsageBefore` → `prune_usage_before.sql`이다. 활성 draw(`reserved`, `provider_started`, `outcome_unknown`)가 가리키지 않는 과거 날짜 행만 지운다. 모델은 오늘보다 이른 모든 날짜를 허용하므로 실제 보존 기간(`AI_USAGE_RETENTION_DAYS`, 기본 30, 최소 7)보다 넓다. |

## 검출력 확인

아래 변이는 저장소 밖 사본에 하나씩 넣었다. 다른 불변식이 먼저 위반되는 변이는 대상 불변식만 둔 설정으로 다시 실행했다. 변이 없는 원본은 위 결과대로 통과했다.

| 규칙 | 망가뜨린 경계 | 관찰한 결과 |
|---|---|---|
| `UsageMatchesLedger` | `transition_draw.sql`이 이미 `released`인 행에도 `released` 전이를 허용한다(이중 환불). | 한도 2. m1 예약 → 작업 미실행 → m2 예약 → m1 만료 → 만료 정산 환불 → m1 정산 환불. 깊이 7, 종료 12. |
| `UsageMatchesLedger` | `transitionDraw`의 환불 조건에서 `changed == DrawReleased`를 뺀다. | 한도 1. 예약 → 공급자 시작에서 환불. 깊이 3, 종료 12. |
| `WithinLimit` | `reserve_usage.sql`의 `WHERE image_quota_usage.usage_count < ?3`을 뺀다. | 한도 1. 두 메시지 예약. 깊이 3, 종료 12. |
| `SingleProviderStart` | `reclaim_draw.sql`이 `outcome_unknown`도 회수한다. | 기본 설정에서는 `UsageMatchesLedger`가 먼저 위반됐다(깊이 5). 대상만 둔 설정: 예약 → 시작 → 만료 → 재전달 예약 → 시작. 깊이 6, 종료 12. |
| `DeliveredStaysCharged` | `expire_draws.sql`이 만료된 `provider_started`도 `released`로 바꾸고 환불한다. | 기본 설정에서는 `SingleProviderStart`가 먼저 위반됐다(깊이 6). 대상만 둔 설정: 예약 → 시작 → 생성 → 확인 → 발송 → 만료 → 재전달 예약. 깊이 8, 종료 12. |

## 범위와 한계

- 사용자 1명, 메시지 2개, 메시지마다 시도 2개, 날짜 2개, 한도 1과 2다. 같은 메시지의 재전달은 언제든 겹칠 수 있게 두어 inbox 처리권보다 넓게 탐색한다. 진행성(모든 draw가 언젠가 정산됨)은 검사하지 않는다.
- 면제 방·사용자와 한도 0은 제외했다. 이때 `charged`가 거짓이라 사용량을 건드리지 않는다. 모델의 draw는 모두 과금 대상이다.
- 날짜는 트랜잭션 시점의 `day`로 둔다. 실제로는 `e.now()`를 트랜잭션 직전에 읽어 자정 근처에서는 전날로 과금될 수 있다. 최소 보존 기간이 7일이라 그 날짜 행이 이미 정리됐을 수는 없다.
- `prune_draw_operations.sql`의 draw 행 삭제는 제외했다. 같은 메시지의 inbox 행이 남아 있으면 지우지 않으므로, 재전달은 기존 draw를 본다. inbox 보존 기간 뒤의 재전달은 inbox 계약 밖이다.
- 소유자·대상 불일치 오류와 DB 오류의 rollback, `remaining` 표시값, 사용자 메시지, `ReportProcessingUnknown`, `classify_inbox.sql`의 inbox 상태 분류는 검증하지 않았다. 해당 경로는 `quota/draw_operations_test.go`, `storage/webhookinbox/repository_draw_recovery_test.go`, `app/usage_retention_draw_integration_test.go`가 따로 검사한다.
- 위 파일이나 `shared-go/sqlite`·`shared-go/v2` 버전이 바뀌면 각 동작의 트랜잭션 경계를 다시 확인한다. 기본 설정의 통과와 위 변이의 위반을 다시 확인한 뒤에만 동기화 커밋을 옮긴다.
