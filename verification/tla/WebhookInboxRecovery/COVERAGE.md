# 웹훅 inbox의 lease 회수·재시도·수동 검토와 정산 펜싱

**결과:** 같은 실행 파티션의 메시지 2개(A가 먼저 수락), claim 4번, 최대 시도 2에서 세 불변식이 모두 통과했다. lease 만료와 복구, 재시도, 미실행 반납, 큐 대기 만료, 수동 검토, draw 증거 분류가 섞여도 파티션 순서가 지켜진다. lease가 살아 있는 claim의 행은 이전 claim의 늦은 정산이나 복구가 바꾸지 못한다.

동기화 커밋: 9eaa6114aa536cb8f62a12ca8b41b9bec6b505d9

검사 대상은 `shared-go/sqlite` `v1.0.3`의 `sqlitestore` inbox SQL과 `internal/storage/webhookinbox`의 정산·복구 경로다. 수락과 HTTP 응답은 `../WebhookInbox/`가, draw 원장 내부(과금, 공급자 호출 1회)는 `../DrawQuota/`가 검사한다. 이 모델은 draw 원장의 상태를 증거 값으로만 쓴다.

## 실행

저장소 루트에서 실행한다.

```sh
TLC_WORKERS=2 bash scripts/ci/verify-tools.sh tlc verification/tla/WebhookInboxRecovery/WebhookInboxRecovery.tla
```

`TLC_WORKERS=2 bash scripts/ci/verify-tools.sh formal`도 이 모델을 실행한다. 고정 `tla2tools` 1.7.4(TLC 2.19)와 작업자 2개로 생성 상태 17,331,379개, 고유 상태 3,540,305개, 깊이 25, 남은 상태 0개, 종료 코드 0이었다. 약 26초 걸린다.

## 규칙과 위반 시 피해

| 규칙 | 보장하려는 내용과 피해 | 결과 |
|---|---|---|
| `TypeOK` | 변수 범위. | 통과 |
| `ClaimFollowsPartitionOrder` | `processing`인 행은 같은 파티션의 앞선 행이 모두 `completed`나 `manual_review`일 때만 있다. 아니면 앞 명령이 끝나기 전이나 재시도를 기다리는 동안 뒤 명령이 실행돼 답장 순서가 뒤바뀐다. `manual_review` 행은 운영 보류라 뒤 행을 막지 않는다. | 통과 |
| `LiveClaimKeepsRow` | claim을 받은 실행은 lease가 만료되거나 자기 정산을 마칠 때까지 행을 쥔다. 그동안 행은 `processing`이고 토큰은 그 실행의 것이다. 아니면 lease 만료로 회수된 뒤 늦게 끝난 이전 실행이 새 소유자가 처리 중인 행을 `completed`, `pending`, `manual_review`로 바꾸거나, 복구가 lease가 살아 있는 행을 회수해 같은 메시지가 겹쳐 실행되거나 진행 중인 처리가 보류된다. 관찰 변수 `held`는 선점 때 참이 되고, 그 행의 lease 만료와 그 실행의 정산 때 거짓이 된다. 정산 조건을 옮긴 값이 아니라 행 상태와 비교하므로, 토큰 조건이 빠진 정산이나 lease를 보지 않는 복구가 있으면 위반이 된다. | 통과 |

## 코드와 모델의 대응

공통 SQL의 기준 경로는 `shared-go/sqlite/sqlitestore/queries/`, 저장소 SQL은 `internal/storage/webhookinbox/queries/`다. 정산과 복구는 모두 `statedb.Write` 트랜잭션 하나이며 `update_retry_errors.sql` 메타데이터 갱신을 함께 한다.

| 동작 | 한 단계에 해당하는 소스 지점 |
|---|---|
| `Claim` | `runtime.go:Runtime.poll` → `inbox_store.go:Repository.Claim` → `Store.ClaimBatch`가 `claim_candidates.sql`과 `claim_inbox.sql`을 실행한다. 파티션별로 `pending`·`processing` 행 중 `min(id)`인 선두가 `pending`일 때만 선점하고, `attempts`를 1 올리며 새 토큰과 lease를 쓴다. `available_at`, 배치 한도, 빈 슬롯은 추상화해 언제든 선점할 수 있게 둔다. |
| `DrawProgress` | 그 메시지 draw 원장의 변화다. `none` → `live`(예약), `live` → `none`(공급자 시작 전 해제나 만료 환불), `live` → `started`(`provider_started` 뒤 claim 만료, 또는 `outcome_unknown` 정산), `live` → `done`(`handoff_completed`, `failed`)이다. `started`와 `done`은 끝 상태다. 이전 실행을 포함한 어느 실행이든 일으킬 수 있게 환경 동작으로 둔다. |
| `HandlerDone` | 핸들러와 `tracker.go:processingTracker`가 합친 결과다. 증거가 `live`·`started`면 `ReserveDraw`가 `New=false`를 돌려주고 `ReportProcessingUnknown`이 `unknown`을 만든다. `done`이면 `success`나 `unknown`, `none`이면 `success`, `failed`, `permanent`, `unknown` 중 하나다. |
| `NotRun` | 핸들러가 돌지 않은 경우다. 큐 거절이나 종료로 `handlerRan`이 거짓이면 `unattempted`, `runtime.go:Runtime.submit`에서 큐 대기 시간이 이미 지났으면 `stale`이다. |
| `Settle` | `runtime_finalize.go:Runtime.finalize` → `repository_transitions.go`다. `success`는 `MarkSucceeded` → `complete_inbox.sql`(토큰, `processing`, `lease_until > now`)이다. `failed`는 `MarkRetry`가 선점 때 읽은 시도 수(`item.Attempts`, `repository_transitions.go:32`)로 판정해 한도 전이면 `release_inbox_at.sql`(토큰, `processing`, lease 검사 없음), 한도에 닿으면 `markDead`다. 모델도 선점 때의 시도 수를 실행 기록에 저장해 쓴다. `permanent`·`unknown`과 한도 소진은 `markDead` → `manual_review_inbox.sql`(토큰, `processing`)이다. `unattempted`는 `MarkUnattempted` → `defer_inbox_until.sql`(시도 수 1 감소)이다. `stale`은 `MarkStaleClaim` → `select_stale_claim.sql`(토큰, `processing`, `lease_until > now`) → `reconcileInbox(stale=true)`이다. 조건이 맞지 않으면 행은 그대로다. |
| `LeaseExpires` | 벽시계가 `lease_until`을 지난다. 처리 중 언제든 일어나게 두었다. 설정 검증(`internal/config/worker_profile.go:maximumProcessingEnvelopeMS`)이 lease를 큐 대기·시도·정리 시간의 합보다 길게 요구하므로, 실제로 핸들러보다 먼저 만료되는 것은 프로세스 정지나 시계 이동 때다. |
| `RecoverExpired` | `runtime.go:recoverExpiredClaims` → `inbox_store.go:RecoverExpiredClaims` → `repository_recovery.go:reconcileInbox(stale=false)`가 한 트랜잭션에서 `select_expired_inbox.sql`, `quota/draw_expiry.go:InboxDrawReconciler.ReconcileInboxDraws`(draw claim이 살아 있으면 blocked로 제외), `classify_inbox.sql`, `Store.ApplyInboxRecovery`(`apply_inbox_recovery.sql`, 같은 토큰·`lease_until`·`attempts`일 때만)를 실행한다. 판정은 `started` → `manual_review`, `done` → `completed`, 시도 한도 → `manual_review`, 그 밖 → `pending`이다. |
| `SweepStalePending` | `runtime.go:sweepStaleRows` → `MarkStaleBefore` → `select_stale_inbox.sql`(큐 최대 대기보다 오래된 `pending`) → `reconcileInbox(stale=true)`다. `started`면 `manual_review`, 그 밖은 `completed`(`inbox age exceeded`)다. 나이는 추상화해 언제든 정리될 수 있게 둔다. |

## 검출력 확인

아래 변이는 저장소 밖 사본에 하나씩 넣었다. 변이 없는 원본은 위 결과대로 통과했다.

| 규칙 | 망가뜨린 경계 | 관찰한 결과 |
|---|---|---|
| `ClaimFollowsPartitionOrder` | `claim_candidates.sql`의 선두 집합을 `pending` 행만으로 계산한다. | A 선점 → B 선점. 깊이 3, 종료 12. |
| `LiveClaimKeepsRow` | `release_inbox_at.sql`에서 `claim_token = ?3`을 뺀다. | A 선점(t1) → lease 만료 → 복구로 `pending` → A 선점(t2) → t1 결과 `failed` → t1 정산이 t2가 쥔 행을 `pending`으로. 깊이 7, 종료 12. |
| `LiveClaimKeepsRow` | `manual_review_inbox.sql`에서 `claim_token = ?3`을 뺀다. | 같은 순서에서 t1의 `unknown` 정산이 t2가 쥔 행을 `manual_review`로. 깊이 7, 종료 12. |
| `LiveClaimKeepsRow` | `complete_inbox.sql`에서 `claim_token = ?3`을 뺀다. | 같은 순서에서 t1의 `success` 정산이 t2가 쥔 행을 `completed`로. 깊이 7, 종료 12. |
| `LiveClaimKeepsRow` | `select_expired_inbox.sql`에서 `lease_until < ?2`를 뺀다. | A 선점 → 복구가 lease가 살아 있는 행을 회수. 깊이 3, 종료 12. |

## 범위와 한계

- 파티션 하나, 메시지 2개, 선점 4번, 시도 한도 2다(시험용 프로필 값은 6, `internal/config/testdata/stack-worker-profile.json:10`). 진행성(모든 행이 끝남)은 검사하지 않는다.
- 첫 실행에서 "공급자 시작 뒤 같은 메시지를 다시 선점하지 않는다"를 규칙으로 두었더니 반례가 나왔다(깊이 7). 실행 t1이 lease를 넘겨 계속 도는 동안 복구가 행을 `pending`으로 돌린다. 그 뒤 t1이 draw를 예약하고 공급자를 시작하고, 행이 t2로 다시 선점된다. 코드를 읽어 이 순서가 가능함을 확인했다. draw 예약과 전송 직전 확인은 inbox 토큰이나 lease를 보지 않고 `draw_operations`의 자체 토큰만 쓴다(`internal/bot/quota/queries/insert_draw.sql`, `reclaim_draw.sql`, `check_draw.sql:3`). t2는 `ReserveDraw`에서 `New=false`를 받고, `internal/bot/draw/commands.go:129-134`가 `ReportProcessingUnknown`을 불러 행을 `manual_review`로 보낸다. 공급자 중복 호출은 DrawQuota의 `SingleProviderStart`가 막는다. 남는 피해는 두 가지로 추론한다. t1이 이미지를 보내도 행은 `manual_review`로 남아 운영자에게 거짓 보류가 보인다. 그 사이 같은 파티션의 B가 처리되면 A의 이미지가 B의 답장보다 늦게 갈 수 있다. 처리기가 lease를 넘겨 도는 것은 lease가 벽시계로 비교되므로 프로세스 정지나 벽시계가 앞으로 뛸 때다. 설정 검증이 lease를 실행 envelope보다 길게 강제한다. inbox 토큰은 정산만 막고 실행 중인 처리기의 부수 효과는 막지 않는다는 lease 방식의 한계라서, 그 규칙은 두지 않고 이 순서는 한계로 남긴다. 실제 실행으로 재현하지는 않았다.
- 복구 판정이 공급자 시작 증거(`provider_started`, `outcome_unknown`)를 `manual_review`로 보내고 draw claim이 살아 있는 행을 건너뛰는 것은 한 트랜잭션 안의 대응이라, 순서를 탐색해서 얻을 것이 없다. 모델은 이 대응을 `EvidenceVerdict`와 `Reconcile`의 `live` 제외로 옮겨 쓰기만 하고, 검사는 `internal/storage/webhookinbox/repository_draw_recovery_test.go`의 `TestRuntimeDrawStaleClaimUsesDurableEvidence`, `TestDrawPendingStaleSweepUsesDurableEvidence`, `TestDrawRecoverySkipsLiveClaims`가 맡는다.
- 디코드 실패(`markDead`), 선점 오류 뒤 `release_claim_token.sql` 반납, 종료 행 정리, `dead_resolution.go:ResolveDead`는 모델에 없다. `ResolveDead`는 메타데이터를 `closed_without_replay`로 표시하고 대기 답장을 막을 뿐 행을 되살리지 않는다. `completed`·`manual_review` 행을 `pending`이나 `processing`으로 되돌리는 SQL이 없다는 것은 코드를 읽어 확인했다.
- `ApplyInboxRecovery`는 `time.Now()`로 `available_at`·`terminal_at`을 쓴다. 트랜잭션 시각과 다를 수 있지만 상태 판정에는 쓰이지 않는다.
- 위 파일이나 `shared-go/sqlite` 버전이 바뀌면 각 동작의 트랜잭션 경계와 SQL 조건을 다시 확인한다. 기본 설정의 통과와 위 변이의 위반을 다시 확인한 뒤에만 동기화 커밋을 옮긴다.
