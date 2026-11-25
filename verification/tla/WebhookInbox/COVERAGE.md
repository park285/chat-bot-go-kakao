# 웹훅 수신 확인과 같은 파티션의 처리권

**결과:** 같은 실행 파티션의 두 메시지에 대해 영속 수락, 메타데이터, HTTP 응답, 처리권 단일성 네 불변식이 모두 통과했다. DB 수락 시각이 역행해도 먼저 수락한 행이 `processing`이면 후속 행은 처리권을 얻지 못한다.

동기화 커밋: 5179c5e36dec6077164c3619ce41a2bcf34a9ce8

검사 대상은 `shared-go/postgres` `v1.0.4`의 [Inbox 수락 순서](https://github.com/park285/shared-go/blob/postgres/v1.0.4/README.md#inbox-수락-순서)와 `iris-client-go/v6` `v6.0.0`이다. `README.md`의 Durable webhook admission 절과 `docs/current/runbooks/webhook-inbox.md`가 실행 파티션을 정의한다.

13.0.0의 `0055` 기준선은 inbox 시퀀스 기본값, `(scope, message_id)` 유일성, 메타데이터 PK·FK와 미종단 선두 인덱스를 유지합니다. Valkey 어댑터 분리는 모델 진입 전의 변경입니다. 모델·설정·메타데이터 INSERT와 수락·처리권 SQL이 동일하여 아래 음성 대조 결과는 기존 기록을 재사용했습니다. 마이그레이션 러너와 nonce 구현을 이 모델로 검증한 것은 아닙니다. `v1.0.4`와 #204는 같은 SQL을 `pgxdb.Statement`로 실행하도록 옮겼고, 렌더한 선점·준비 SQL은 `v1.0.3`과 바이트 단위로 같습니다. 이 동기화에서 정상 모델은 31,087개 생성·12,190개 고유로 통과했고, `Older`를 `(insertedAt, rowID)` 비교로 되돌린 복사본은 `OneProcessingPerPartition` 위반(종료 12)으로 실패했습니다.

## 실행

저장소 루트에서 기본 설정의 네 불변식을 함께 검사한다.

```sh
TLC_WORKERS=2 bash scripts/ci/verify-tools.sh formal
```

고정 `tla2tools` 1.7.4(TLC 2.19), 작업자 2개로 생성 31,087개·고유 12,190개를 탐색했다. 깊이 22, 남은 상태 0개, 종료 0이다.

## 규칙과 위반 시 피해

| 규칙 | 보장하려는 내용과 피해 | 결과 |
|---|---|---|
| `AcknowledgedIsDurable` | 한 번이라도 200을 보낸 메시지는 보존 기간 안에서 재기동해도 커밋된 행이 남아야 하며, 아니면 발신자는 재시도를 멈췄는데 요청이 사라진다. | 통과 |
| `VisibleRowsHaveMetadata` | 공개된 모든 inbox 행에는 같은 트랜잭션에서 작성한 메타데이터가 있어야 하며, 아니면 `requireClaimMetadata`가 정상 본문까지 처리기에 넘기지 못한다. | 통과 |
| `AdmissionResponseMatchesResult` | 인증 후 수락·중복 수락은 200, 저장 실패·커밋 결과 불명은 503이어야 하며, 아니면 불필요한 재전송이나 유실이 생긴다. | 통과 |
| `OneProcessingPerPartition` | 같은 실행 파티션에서 동시에 `processing`인 행은 최대 하나여야 하며, 아니면 선행 명령을 정산하기 전에 후속 명령도 처리권을 얻는다. | 통과 |

HTTP 상태는 서버의 `WriteHeader` 호출이지 발신자가 응답을 읽었다는 뜻이 아니다. 커밋 성공 뒤 연결이 끊겨 503 또는 무응답이 되고 새 서명으로 다시 들어오는 경우도 허용한다.

## 코드와 모델의 대응

입구는 `internal/app/app_iris_webhook.go`의 `buildIrisDurableWebhookHandler`와 SDK `webhook/handler.go`의 `ServeHTTP`다. `acceptTransport`·`decodeAndValidate`·`reconcileMessageID` 뒤에서 시작한다. 키는 `internal/app/app_webhook_inbox.go`의 `buildWebhookInboxRuntime`이 주입한 `internal/bot/webhook_ordering.go:WebhookOrderingPartitionKey`, `internal/bot/types/execution_partition.go:OrderingPartitionKey` 및 `internal/storage/webhookinbox/repository.go`의 `StableMessageID`·`admissionRow`에 맞춘다. A와 B는 서로 다른 canonical ID, 같은 방·스레드·사용자·실행 lane이다. **방 전체에 FIFO를 요구하지 않는다.**

아래 저장소 파일의 기준 경로는 `internal/storage/webhookinbox/`, 공통 SQL은 위 버전의 `shared-go/postgres/pgstore/queries/`다. 각 동작은 외부에 효과가 보이는 한 지점이다. 같은 goroutine의 그 사이 로깅·함수 반환 등은 상태를 바꾸지 않는다.

| 동작 | 한 단계에 해당하는 소스 지점 |
|---|---|
| `AdmitInbox` | `repository.go:Repository.AdmitResult`가 **tx**로 `Store.Admit` → `admit_inbox.sql`을 실행한다. INSERT가 `(scope, ordering_key)`의 advisory xact lock을 얻은 CTE에서 읽으므로 `iris_webhook_inbox_id_seq`의 `nextval` 기본값으로 ID가 잠금 안에서 발급된다. 중복은 `ON CONFLICT ... DO NOTHING`이다. `phase=inserted`여도 타 트랜잭션에는 행이 없다. |
| `InsertMetadata` | `queries/insert_metadata.sql` 문 하나가 현재 tx에 메타데이터를 넣는다. 조건부 `RecordAdmission`의 내부 자료는 관찰하지 않는다. 그 오류는 이후 rollback으로 나타난다. |
| `Commit` | `AdmitResult`의 `tx.Commit`이 DB에서 확정되는 순간 inbox·메타데이터가 함께 보이고 잠금이 풀린다. 식별자의 유일성은 새 `scripts/migrations/0055_chatbotgo_baseline.sql`과 완료된 구 스키마에서 동일한 `uq_iris_webhook_inbox_identity UNIQUE (scope, message_id)`가 보장한다. |
| `CommitResult` | 같은 `tx.Commit` 호출이 클라이언트에 돌려준 결과다. 서버 확정과 분리했다. 성공과 응답 소실(`AdmissionOutcomeUnknown`) 둘 다 가능하다. |
| `Rollback` | 미확정 트랜잭션의 abort/rollback 완료다. 새 행의 준비 값은 사라진다. 중복 경로는 이미 존재하는 행을 그대로 두고 `pgxdb.RollbackDeferred` 뒤 `AdmissionDuplicate`를 돌려준다. |
| `WriteHeader` | `runtime.go:Runtime.AdmitMessage`의 오류·`ErrAlreadyAdmitted` 매핑을 거친 SDK `Handler.ServeHTTP`의 `w.WriteHeader` 호출이다. `acknowledged`·`wrongResponse`는 결과를 관찰하는 이력이지 제품의 저장 필드가 아니다. |
| `Redelivery` | 같은 canonical ID의 유효한 새 요청이 admission 경계에 도착한다. 발신자가 200을 못 읽었거나 503을 받아도 재도착할 수 있다. |
| `ProcessLoss` / `StartProcess` | 각각 프로세스 소실과 새 프로세스 기동이다. 소실 자체가 DB를 지우지 않는다. 이미 보낸 COMMIT은 프로세스가 죽은 뒤에도 확정될 수 있고, 연결 종료로 미확정 tx가 abort될 수도 있다. 기동 시 이전 HTTP 결과는 쓰지 않는다. 기존 `processing`의 토큰은 새 프로세스 소유가 아니다. |
| `ClaimBatch` | `runtime.go:Runtime.poll` → `pgstore.go:Repository.Claim` → `Store.ClaimBatch`의 `claim_inbox.sql` 한 문장이 `processing`을 확정한다. `inbox_heads.sql`이 같은 `(scope, ordering_key)`의 `pending`·`processing` 중 최소 `id`인 행을 먼저 고른다. `inbox_eligible.sql`은 그 행이 `pending`이고 `available_at <= now()`일 때만 허용한다(`InboxExplicitRecovery=true`). 여러 키의 적격 선두 사이에서만 `(available_at, created_at, id)`로 한도를 적용한다. 이 모델은 키 하나만 다룬다. |
| `MarkSucceeded` | `repository_transitions.go:MarkSucceeded`·`transition` → `pgstore.go:inTransaction`의 COMMIT이다. 내부 `complete_inbox.sql`의 살아 있는 토큰으로 성공한 정산만 그린다. |

## 과거 반례: v1.0.3 채택으로 닫힘

`v1.0.2`에서는 늦게 커밋한 B의 수락 시각이 A보다 이르면 A가 처리 중이어도 B가 선두가 됐다. pin을 올리기 전 모델의 기본 설정은 처리권을 검사하지 않아 통과했지만, 별도 설정은 두 행이 모두 `processing`이 되어 종료 12였다. `v1.0.3`에서는 B를 커밋해도 더 작은 ID의 A가 선두로 남는다. 시계 범위와 불변식은 바꾸지 않고 이 검사를 기본 설정으로 옮겼다.

## 검출력 확인

아래는 저장소 밖 사본에서 확인한 변이들이다. 첫 세 행은 기존 수락·응답 불변식의 검출 기록이고, 마지막 행은 새 기본 설정에서 선두 판정만 되돌려 재현한 결과다.

| 규칙 | 망가뜨린 경계 | 관찰한 결과 |
|---|---|---|
| `AcknowledgedIsDurable` | `Rollback`의 신규 행 실패 분기에서 `failed` 대신 `accepted`를 반환한다. | 삽입 → 취소 → 존재하지 않는 행에 200. 종료 12, `AcknowledgedIsDurable` 위반. |
| `VisibleRowsHaveMetadata` | 실제 `insert_metadata.sql` 사본의 INSERT CTE를 `SELECT created_at FROM iris_webhook_inbox WHERE scope = $1 AND message_id = $2`로 바꿨다. `Scan` 값은 있지만 쓰기는 없어 모델의 `Commit`에서 `UNCHANGED metadata`로 대응했다. | 삽입 → 메타데이터 문 성공 → 커밋 즉시 누락. 종료 12, `VisibleRowsHaveMetadata` 위반. SQL을 DB에서 실행한 테스트는 아니다. |
| `AdmissionResponseMatchesResult` | `WriteHeader`에서 `accepted`만 200, `duplicate`도 503으로 잘못 분류한다. | 종료 중 커밋 → 재기동 → 기존 행 충돌 → 중복 수락에 503. 종료 12, `AdmissionResponseMatchesResult` 위반. |
| `OneProcessingPerPartition` | `Older(a,b)`만 `(insertedAt, rowID)` 오름차순 비교로 되돌렸다. `ClockSamples={1,2}`와 기본 설정은 그대로다. | A `(id=1, 시각=2)`를 claim한 뒤 B `(id=2, 시각=1)`가 커밋되자 B도 claim됐다. 8단계 뒤 둘 다 `processing`, 종료 12, `OneProcessingPerPartition` 위반. |

## 한계와 재동기화

- 단일 DB·scope·실행 파티션, 메시지 2개, ID별 동시 HTTP 시도 1개, 순차 소비 루프 1개다. 삽입·메타데이터·커밋·응답 사이에 임의로 교차한다. 반복 재전송·프로세스 소실에 횟수 제한은 없다. 메시지 수·파티션 수를 일반화한 증명이나 진행성 검사가 아니다.
- `rowID`는 파티션 잠금 안에서 발급된 삽입 순번의 상대값이다. 실제 시퀀스는 증가폭 1, `CACHE 1`, `NO CYCLE`이며 실행 중 직접 ID 삽입과 `setval`을 하지 않는다는 계약을 전제로 한다. rollback·중복으로 생기는 번호의 구멍은 비교에 영향이 없다. 두 시각 표본은 증가·동률·역행을 모두 허용한다. claim은 `available_at <= now()`가 참이고 빈 슬롯이 있는 시점만 나타낸다. lease가 살아 있는 짧은 구간에서의 claim/성공 정산만 포함한다.
- 제품은 HTTP와 DB가 독립적으로 실패할 수 있다. 모델은 새 프로세스의 admission이 기존 연결의 tx 정리 뒤 시작하는 경우, 정상 metadata 조회·decode 및 단일 claim 문 효과를 다룬다. 문장 실행 중 바뀌는 MVCC 스냅샷·다중 poller·잠금 경합 전부, 오류별 지연, PG 디스크/복제 손실은 다루지 않는다. `processing` 도중 죽은 프로세스의 claim은 이 모델에서 회수하지 않는다. `pending` 재기동 보존은 보지만 모든 행의 최종 처리까지 보장하지 않는다.
- HMAC 계산·정규화·nonce·위조 방지, 파티션 키 인코딩·해시 충돌, recorder 부수 효과와 after-commit hook, 만료·회수·재시도·수동 검토·삭제, 실제 사용자 응답 순서, finalizer 개수·종료 예산·공유 클라이언트 close·writer guard는 검증하지 않았다. `repository_admission_order_test.go`는 잠금 대기와 커밋/취소, `admission_http_contract_test.go`는 SDK 상태 매핑을 별도로 검사한다. 이 모델은 그 테스트를 대신하지 않는다.
- 위 파일이나 두 의존성 버전이 바뀌면 각 동작의 가시화 시점을 다시 확인한다. 같은 시계 범위에서 기본 설정의 통과와 관련 변이의 불변식 위반을 확인한 뒤에만 동기화 커밋을 옮긴다.
