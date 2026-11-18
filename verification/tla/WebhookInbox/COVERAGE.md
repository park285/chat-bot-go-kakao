# 웹훅 수신 확인과 같은 파티션의 처리권

**결과:** 인증을 통과한 두 메시지에 대해 수신 확인, 메타데이터, HTTP 응답 규칙은 통과했다. **같은 파티션에서 한 건만 처리한다는 규칙은 DB 시계가 뒤로 갈 때 깨진다.** 두 설정은 같은 `Init`·`Next`를 검사한다. 기본 설정의 성공이 순서 보장을 뜻하지 않는다.

동기화 커밋: ecf07a060ed411156ced40b818bf91a039fdb0b8

`go.mod` 기준 소스: `shared-go/postgres` `v1.0.2` (`912e2620219e193e0bc84286f285e7dbbacd8f59`), `iris-client-go/v5` `v5.2.1` (`f46d4fc35e92aea675433e43fd1fcea2fd8136b8`). `README.md`의 Durable webhook admission 절과 `docs/current/runbooks/webhook-inbox.md`가 실행 파티션을 정의한다.

## 실행

저장소 루트에서 실행한다. 첫 명령은 통상 검사, 둘째는 알려진 결함의 재현이다.

```sh
cd verification/tla/WebhookInbox
export TLC_WORKERS=2 TLC_TIMEOUT_SECONDS=100
bash /home/kapu/work/iris-stack/tools/lint/verify-tools.sh tlc WebhookInbox.tla WebhookInbox.cfg
bash /home/kapu/work/iris-stack/tools/lint/verify-tools.sh tlc WebhookInbox.tla WebhookInboxBug.cfg
```

고정 `tla2tools` 배포본 1.7.4(TLC 배너 2.19)로 기본 설정은 종료 0, 생성 38,019개·서로 다른 상태 14,534개·깊이 22, 남은 상태 0개였다. 결함 설정은 종료 12, 여덟 동작 뒤 `OneProcessingPerPartition` 위반이었다. 두 검사 모두 TLC 표시 시간 1초 미만이다. 종료 12가 아닌 파싱 오류나 시간 초과를 반례로 해석하면 안 된다.

## 규칙과 위반 시 피해

| 규칙 | 보장하려는 내용과 피해 | 결과 |
|---|---|---|
| `AcknowledgedIsDurable` | 한 번이라도 200을 보낸 메시지는 보존 기간 안에서 재기동해도 커밋된 행이 남아야 하며, 아니면 발신자는 재시도를 멈췄는데 요청이 사라진다. | 통과 |
| `VisibleRowsHaveMetadata` | 공개된 모든 inbox 행에는 같은 트랜잭션에서 작성한 메타데이터가 있어야 하며, 아니면 `requireClaimMetadata`가 정상 본문까지 처리기에 넘기지 못한다. | 통과 |
| `AdmissionResponseMatchesResult` | 인증 후 수락·중복 수락은 200, 저장 실패·커밋 결과 불명은 503이어야 하며, 아니면 불필요한 재전송이나 유실이 생긴다. | 통과 |
| `OneProcessingPerPartition` | 같은 실행 파티션에서 동시에 `processing`인 행은 최대 하나여야 하며, 아니면 선행 명령을 정산하기 전에 후속 명령도 처리권을 얻는다. | **위반** |

HTTP 상태는 서버의 `WriteHeader` 호출이지 발신자가 응답을 읽었다는 뜻이 아니다. 커밋 성공 뒤 연결이 끊겨 503 또는 무응답이 되고 새 서명으로 다시 들어오는 경우도 허용한다.

## 코드와 모델의 대응

입구는 `internal/app/app_iris_webhook.go`의 `buildIrisDurableWebhookHandler`와 SDK `webhook/handler.go`의 `ServeHTTP`다. `acceptTransport`·`decodeAndValidate`·`reconcileMessageID` 뒤에서 시작한다. 키는 `internal/app/app_webhook_inbox.go`의 `buildWebhookInboxRuntime`이 주입한 `internal/bot/webhook_ordering.go:WebhookOrderingPartitionKey`, `internal/bot/types/execution_partition.go:OrderingPartitionKey` 및 `internal/storage/webhookinbox/repository.go`의 `StableMessageID`·`admissionRow`에 맞춘다. A와 B는 서로 다른 canonical ID, 같은 방·스레드·사용자·실행 lane이다. **방 전체에 FIFO를 요구하지 않는다.**

아래 저장소 파일의 기준 경로는 `internal/storage/webhookinbox/`, 공통 SQL은 위 버전의 `shared-go/postgres/pgstore/queries/`다. 각 동작은 외부에 효과가 보이는 한 지점이다. 같은 goroutine의 그 사이 로깅·함수 반환 등은 상태를 바꾸지 않는다.

| 동작 | 한 단계에 해당하는 소스 지점 |
|---|---|
| `AdmitInbox` | `repository.go:Repository.AdmitResult`가 **tx**로 `Store.Admit` → `admit_inbox.sql`을 실행한다. 같은 키의 advisory xact lock을 얻고 insert 또는 `ON CONFLICT ... DO NOTHING` 결과를 받는다. `phase=inserted`여도 타 트랜잭션에는 행이 없다. 잠금 대기는 상태 변화가 없다. |
| `InsertMetadata` | `queries/insert_metadata.sql` 문 하나가 현재 tx에 메타데이터를 넣는다. 조건부 `RecordAdmission`의 내부 자료는 관찰하지 않는다. 그 오류는 이후 rollback으로 나타난다. |
| `Commit` | `AdmitResult`의 `tx.Commit`이 DB에서 확정되는 순간 inbox·메타데이터가 함께 보이고 잠금이 풀린다. 식별자의 유일성은 `scripts/migrations/0041_irisdurable_inbox.sql`의 `uq_iris_webhook_inbox_identity`에 해당한다. |
| `CommitResult` | 같은 `tx.Commit` 호출이 클라이언트에 돌려준 결과다. 서버 확정과 분리했다. 성공과 응답 소실(`AdmissionOutcomeUnknown`) 둘 다 가능하다. |
| `Rollback` | 미확정 트랜잭션의 abort/rollback 완료다. 새 행의 준비 값은 사라진다. 중복 경로는 이미 존재하는 행을 그대로 두고 `pgxdb.RollbackDeferred` 뒤 `AdmissionDuplicate`를 돌려준다. |
| `WriteHeader` | `runtime.go:Runtime.AdmitMessage`의 오류·`ErrAlreadyAdmitted` 매핑을 거친 SDK `Handler.ServeHTTP`의 `w.WriteHeader` 호출이다. `acknowledged`·`wrongResponse`는 결과를 관찰하는 이력이지 제품의 저장 필드가 아니다. |
| `Redelivery` | 같은 canonical ID의 유효한 새 요청이 admission 경계에 도착한다. 발신자가 200을 못 읽었거나 503을 받아도 재도착할 수 있다. |
| `ProcessLoss` / `StartProcess` | 각각 프로세스 소실과 새 프로세스 기동이다. 소실 자체가 DB를 지우지 않는다. 이미 보낸 COMMIT은 프로세스가 죽은 뒤에도 확정될 수 있고, 연결 종료로 미확정 tx가 abort될 수도 있다. 기동 시 이전 HTTP 결과는 쓰지 않는다. 기존 `processing`의 토큰은 새 프로세스 소유가 아니다. |
| `ClaimBatch` | `runtime.go:Runtime.poll` → `pgstore.go:Repository.Claim` → 공통 `Store.ClaimBatch`의 `claim_inbox.sql` 한 문장이 `processing`을 확정한다. `inbox_heads.sql`은 스냅샷의 미종단 행 가운데 `(created_at,id)` 최소 하나를, `inbox_eligible.sql`은 그중 도래한 `pending`을 고른다(`InboxExplicitRecovery=true`). |
| `MarkSucceeded` | `repository_transitions.go:MarkSucceeded`·`transition` → `pgstore.go:inTransaction`의 COMMIT이다. 내부 `complete_inbox.sql`의 살아 있는 토큰으로 성공한 정산만 그린다. |

## 발견: DB 시각 역행 시 같은 키에 이중 처리권 (중간)

다음은 `WebhookInboxBug.cfg`의 실제 8단계 경로를 고정된 Go/SQL에 맞춰 읽은 것이다. 서버 시각의 두 표본 `2`, `1`은 예컨대 1마이크로초 차이다. 운영 시계를 바꾸거나 DB 실험을 한 결과는 아니다.

1. **A 삽입.** `admit_inbox.sql`이 파티션 잠금을 얻고 `clock_timestamp()`를 `created_at=2`로 기록한다. A의 순번은 먼저 발급된다.
2. **A 메타데이터.** `insert_metadata.sql`이 같은 tx에서 A의 행을 참조한다.
3. **A 커밋.** `AdmitResult`의 COMMIT으로 A가 `pending`이 되고 잠금이 풀린다. HTTP 응답을 기다리지 않고도 consumer가 행을 볼 수 있다.
4. **B 삽입.** DB 벽시계가 약간 뒤로 간 상태에서 같은 키의 다음 tx가 잠금을 얻는다. B는 더 큰 `id`지만 `created_at=1`이다. 키 잠금은 시각을 단조 증가시키지 않는다.
5. **B 메타데이터.** B의 메타데이터까지 준비됐지만 아직 COMMIT하지 않는다.
6. **A 처리권 획득.** 시계가 A의 `available_at`에 다시 도달한 뒤 `Runtime.poll`이 실행된다. B는 보이지 않아 `ClaimBatch`가 A를 `processing`으로 확정한다. A의 lease는 아직 살아 있고 finalizer는 실행 전이다.
7. **B 커밋.** B가 이제 `pending`이다. `available_at`도 이미 도래했다.
8. **B 처리권 획득.** 빈 큐·finalizer 슬롯이 있는 다음 `poll`에서 `inbox_heads.sql`은 `created_at=1`인 B를 `created_at=2`인 A보다 먼저 고른다. 해당 head인 B만 검사하므로 `claim_inbox.sql`은 B도 `processing`으로 바꾼다. 두 행은 실제 DB 키가 같고 `Runtime.submit`은 키별로 처리권을 다시 검사하지 않는다. 별도 writer나 lease 만료는 필요 없다.

아래는 `statechart`가 생성한 위반 경로다. 전체 상태 수가 도표 한도 500을 넘어 이 경로만 그렸다. 시각·행 순번은 위 재생 절차에 적었다. 시각화 실행에서만 임시 `JAVA` 실행기가 도구의 고정 `-workers 1`을 2로 치환했으며, 같은 고정 jar를 사용했고 `tlc.out`에서 두 worker를 확인했다. `statechart` 종료 1은 규칙 위반을 나타낸다.

```mermaid
---
title: "같은 실행 파티션의 두 요청"
---
stateDiagram-v2
  state "Legend" as legend {
    lg0: Breaks OneProcessingPerPartition
    lg1: Path to the OneProcessingPerPartition bug
  }
  class lg0 breaks
  class lg1 bugPath
  s0: A 대기 #183; B 대기
  s1: A 행 준비 #183; B 대기
  s2: A 메타데이터 준비 #183; B 대기
  s3: A 저장됨 #183; B 대기
  s4: A 저장됨 #183; B 행 준비
  s5: A 저장됨 #183; B 메타데이터 준비
  s6: A 처리 중 #183; B 메타데이터 준비
  s7: A 처리 중 #183; B 저장됨
  s8: A 처리 중 #183; B 처리 중
  [*] --> s0
  s0 --> s1: 행 삽입
  s1 --> s2: 메타데이터 삽입
  s2 --> s3: 커밋
  s3 --> s4: 행 삽입
  s4 --> s5: 메타데이터 삽입
  s5 --> s6: 처리권 획득
  s6 --> s7: 커밋
  s7 --> s8: 처리권 획득
  classDef breaks fill:#ffecee,stroke:#e72e3b,stroke-width:2.5px,color:#cd2834
  class s0 bugPath
  class s1 bugPath
  class s2 bugPath
  class s3 bugPath
  class s4 bugPath
  class s5 bugPath
  class s6 bugPath
  class s7 bugPath
  class s8 breaks
  class s8 bugPath
```

## 검출력 확인

저장소 밖 별도 사본에서 표의 변경을 하나씩 적용했다. 첫 세 행은 기본 설정, 마지막은 결함 설정을 썼다. 각각 TLC가 명시한 위반명과 종료 코드이며, 검사기 오류를 실패 증거로 세지 않았다.

| 규칙 | 망가뜨린 경계 | 관찰한 결과 |
|---|---|---|
| `AcknowledgedIsDurable` | `Rollback`의 신규 행 실패 분기에서 `failed` 대신 `accepted`를 반환한다. | 삽입 → 취소 → 존재하지 않는 행에 200. 종료 12, `AcknowledgedIsDurable` 위반. |
| `VisibleRowsHaveMetadata` | 실제 `insert_metadata.sql` 사본의 INSERT CTE를 `SELECT created_at FROM iris_webhook_inbox WHERE scope = $1 AND message_id = $2`로 바꿨다. `Scan` 값은 있지만 쓰기는 없어 모델의 `Commit`에서 `UNCHANGED metadata`로 대응했다. | 삽입 → 메타데이터 문 성공 → 커밋 즉시 누락. 종료 12, `VisibleRowsHaveMetadata` 위반. SQL을 DB에서 실행한 테스트는 아니다. |
| `AdmissionResponseMatchesResult` | `WriteHeader`에서 `accepted`만 200, `duplicate`도 503으로 잘못 분류한다. | 종료 중 커밋 → 재기동 → 기존 행 충돌 → 중복 수락에 503. 종료 12, `AdmissionResponseMatchesResult` 위반. |
| `OneProcessingPerPartition` | `ClaimBatch` 선행 행 검사에서 `processing`을 제외했다. 이미 알려진 시계 역행 없이도 검출되는지 확인하려고 **이 사본에서만** `ClockSamples={1}`로 고정했다. | 두 행 커밋 → A claim → A 정산 전 B claim. 종료 12, `OneProcessingPerPartition` 위반. |

## 한계와 재동기화

- 단일 DB·scope·실행 파티션, 메시지 2개, ID별 동시 HTTP 시도 1개, 순차 소비 루프 1개다. 삽입·메타데이터·커밋·응답 사이에 임의로 교차한다. 반복 재전송·프로세스 소실에 횟수 제한은 없다. 메시지 수·파티션 수를 일반화한 증명이나 진행성 검사가 아니다.
- `rowID`는 성공한 삽입끼리의 발급 순서다. rollback·중복 처리로 소모되는 실제 sequence 번호의 구멍은 비교에 영향이 없다. 두 시각 표본은 증가·동률·역행을 모두 허용한다. claim은 `available_at <= now()`가 참이고 빈 슬롯이 있는 시점만 나타낸다. lease가 살아 있는 짧은 구간에서의 claim/성공 정산만 포함하며, DB 벽시계와 Go 시계의 전체 동작을 흉내 내지 않는다.
- 제품은 HTTP와 DB가 독립적으로 실패할 수 있다. 모델은 새 프로세스의 admission이 기존 연결의 tx 정리 뒤 시작하는 경우, 정상 metadata 조회·decode 및 단일 claim 문 효과를 다룬다. 문장 실행 중 바뀌는 MVCC 스냅샷·다중 poller·잠금 경합 전부, 오류별 지연, PG 디스크/복제 손실은 다루지 않는다. `processing` 도중 죽은 프로세스의 claim은 이 모델에서 회수하지 않는다. `pending` 재기동 보존은 보지만 모든 행의 최종 처리까지 보장하지 않는다.
- HMAC 계산·정규화·nonce·위조 방지, 파티션 키 인코딩·해시 충돌, recorder 부수 효과와 after-commit hook, 만료·회수·재시도·수동 검토·삭제, 실제 사용자 응답 순서, finalizer 개수·종료 예산·공유 클라이언트 close·writer guard는 검증하지 않았다. `repository_admission_order_test.go`는 잠금 대기와 커밋/취소, `admission_http_contract_test.go`는 SDK 상태 매핑을 별도로 검사한다. 이 모델은 그 테스트를 대신하지 않는다.
- 위 파일이나 두 의존성 버전이 바뀌면 각 동작의 가시화 시점을 다시 확인하고 두 설정과 변이 검사를 돌린 뒤에만 동기화 커밋을 옮긴다. 결함을 없앴다면 **동일한 규칙과 시계 범위**로 재현되지 않는지 확인한 뒤 기본 설정에 순서 규칙을 포함한다.
