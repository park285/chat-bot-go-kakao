# Schema snapshot golden runbook

Status: active
Scope: ChatBotGo migration 결과 스키마의 golden 비교, 적용된 migration 파일 고정, 운영 catalog 1회 대조

## 계약

`public.schema_migrations(filename, applied_at)`는 실제 실행만 기록합니다. 새 설치에는 `0055_chatbotgo_baseline.sql`의 영수증 하나, 이전 설치에는 `v12.0.1` (`3ece00ad477541918829de72899e2c4027f21c8d`)의 `0054`까지 52개가 있습니다. `v12.1.0` (`5198afdfaedfe3995d6fec04aa4498a1db75dc6a`)도 이 52개 완료 원장을 사용합니다. 둘을 섞지 않습니다. DB 원장 자체만으로 과거 SQL의 실행 바이트나 영수증 시각의 출처를 인증할 수는 없습니다. 기존 52개에는 SHA 열이 없으며, 원문 SHA는 그 릴리스의 `internal/storage/dbmigrate/testdata/applied_migrations.sha256`에 있습니다.

| 산출물 | 비교 대상 |
| --- | --- |
| `internal/testsupport/dbtest/queries/schema_snapshot.sql` | public의 catalog를 결정적으로 직렬화합니다. `TestSchemaSnapshotGolden`은 새 baseline 결과를 `internal/storage/dbmigrate/testdata/schema_snapshot.golden.sql`과 비교합니다. |
| `internal/storage/dbmigrate/testdata/applied_migrations.sha256` | `TestAppliedMigrationChecksumsPinned`가 실행된 baseline 원문의 바이트를 고정합니다. 구 릴리스 SQL은 현재 이미지에 넣지 않습니다. |
| `internal/testsupport/dbtest/queries/installation_privileges.sql` | 격리 비교에서 소유자·ACL·default ACL·DB 설정·시퀀스 속성을 확인합니다. |

## 전환·복구

- writer를 중지하고 복구점을 확보한 뒤, 빈 신규 DB는 현재 이미지의 `/app/db-migrate`만 실행합니다. DDL·DB 기본 timeout·실제 영수증을 한 트랜잭션에 넣습니다. 앱 테이블의 초기 seed 행은 없고 두 시퀀스는 첫 값 1부터 시작합니다. role·default privilege·인증 DB 초기화는 양쪽 모두 기존 `scripts/init-db` 계약을 따릅니다.
- 완료된 구 DB는 같은 명령이 읽기 전용 트랜잭션에서 정확한 원장과 필수 스키마를 확인하고 종료합니다. `--verify`는 빈 DB도 거절하는 읽기 전용 검사입니다. `DB_MIGRATE_RUNTIME_ROLE`은 필수이며 실제 런타임 DSN과 같은 principal이어야 합니다. 운영 Quadlet과 resume는 PostgreSQL·PgBouncer HBA가 명시한 `chatbot_runtime`을 사용합니다. migrator·관리자 자신의 EXECUTE 권한을 대신 검사하지 않습니다. 영수증의 추가·수정·삭제, 과거 SQL 재실행, 별도 adoption 행은 없습니다. `--app-only`는 migration 입력이 다른 릴리스 경계를 건너지 않습니다. 메타데이터·quota runtime pool은 새 연결에서 public 이외 사용자 스키마가 경로에 있으면 기동을 거절합니다.
- 기존 writer와 완료된 원장을 대상으로 한 정식 전환은 [설치 보존 경로](../../../deploy/README.md)의 `--no-build --installed-app-only`입니다. `0046`과 `0055`는 **해당 DB의 기본값** `idle_in_transaction_session_timeout='5min'`을 선언합니다. 52행이 있어도 이 DB 선언이 없고 새 세션에서 `0ms`라면 물리 계약 불일치입니다. 전체 원장이나 다른 role·서버·세션의 값이 이를 대신하지 않습니다. 후보는 writer를 정지하기 전에 거절해야 합니다. 원장에 `0046`을 다시 넣거나 전체 migration을 재실행하지 않습니다. 설정 복원은 앱 전환과 별도입니다. 승인을 받은 DB 소유자만 해당 DB default를 복원하고 새 연결의 값과 원장 불변을 확인합니다. PG 재시작은 필요 없고 기존 세션에는 소급되지 않습니다.
- 정상 접두 구간이라도 자동 완료하지 않습니다. writer 정지·백업 후 원장과 해당 지점의 실제 schema·데이터·직전 작업 결과를 대조합니다. 다음 SQL이 이미 실행되고 영수증만 빠진 경우가 아님을 독립적으로 확인한 경우에만 **고정한 구 릴리스의 `/app/db-migrate`**로 미적용 단계를 완료합니다. 전체 52개를 확인한 뒤 새 버전으로 전환합니다. 특히 `0018`은 파괴적 TRUNCATE이며 자동 재시도가 아닙니다. `0041`은 drain·종단 payload 정리·원자적 이관을 요구합니다. `0043`은 보존 행이 있으면 실제 `0041.applied_at`과 마지막 종단 시각에서 모두 7일이 지나야 합니다. 시간을 고쳐 통과시키지 않습니다.
- 구멍·미등록/혼합 원장·원장 없는 제품 객체·결과 불명·정확하지 않은 스키마는 거절합니다. 추측으로 원장을 수리하지 않습니다. 확인된 백업으로 복원하거나 별도 승인된 새 정방향 변경을 사용합니다. **어느 계보에서든 구 migrator 자동 재실행은 지원하지 않습니다.** 새 DB에는 구 영수증이 없으므로 구 이미지로 단순 되돌리지 않습니다.

스냅샷은 한 줄에 객체 하나를 기록합니다.

- relations: kind, persistence, reloptions, TOAST reloptions
- columns: `attnum` 순서, 타입, NOT NULL, identity, generated, default
- constraints: `contype <> 'n'`. PG18의 NOT NULL 제약은 컬럼 줄에 이미 있습니다. 다만 `NOT VALID`로 추가한 NOT NULL은
  컬럼 줄만으로 검증된 것과 구별되지 않으므로 제약 줄로도 남깁니다. 미검증 제약은 정의의 `NOT VALID`로 드러납니다.
- indexes: `pg_get_indexdef`. invalid 인덱스는 `INVALID`로 표시합니다.
- triggers: `NOT tgisinternal`와 `tgenabled`. FK 내부 트리거는 이름에 OID가 들어가므로 제외합니다.
- functions: identity 인자, `prokind`, `md5(pg_get_functiondef(oid))`

다음은 비교하지 않으므로 diff가 없어도 이 범위의 동일성은 증명되지 않습니다.

- extension 소속 객체(운영의 `pg_stat_statements` 등)와 extension 목록
- owner·grant, RLS 활성 여부와 policy, 통계
- sequence 파라미터(increment, cache 등)
- 컬럼 storage·compression·collation·statistics target, 테이블 replica identity
- view·materialized view 정의문

grant는 golden 밖이므로 migration이 정한 함수 EXECUTE 계약은 별도 DB 테스트가 고정합니다.
`0042_revoke_public_session_binding_execute.sql`은 `bind_explicit_session_thread(text,text,text,text)`,
`bind_session_thread(text,text,text,text)`, `bind_session_thread_internal(text,text,text,text,boolean,timestamptz)`의
PUBLIC EXECUTE만 회수합니다. 0051은 `bind_session_thread_internal`을 `(text,text,text,text,timestamptz)`로 다시 만들고
같은 migration에서 PUBLIC EXECUTE를 회수합니다. 세 함수의 EXECUTE는 함수 소유자(migrator)와 runtime의 명시 grant만 남고,
`TestSessionBindingExecuteMigrationRevokesOnlyPublic`이 운영과 같은 소유·grant 형태에서 소유 migrator 적용과
재실행, runtime의 `bind_explicit_session_thread` 호출 성공, 모니터형 비앱 role의 세 함수 호출 거부(`42501`)를
확인합니다. 전역 default privilege는 바꾸지 않았으므로 이후 migration이 새로 만드는 함수는 다시 PUBLIC
EXECUTE를 가집니다. 앱 전용 함수를 추가하거나 `DROP` 후 재생성하면 같은 migration에서 PUBLIC EXECUTE를
회수하고 이 테스트의 함수 목록을 넓힙니다. `CREATE OR REPLACE`는 기존 ACL을 유지합니다.

정렬은 `COLLATE "C"`로 고정합니다. 정의 안의 역슬래시·개행·CR·탭·FF·VT는 `\\`, `\n`, `\r`, `\t`, `\f`, `\v`로
이스케이프하고, 이 목록 밖의 제어문자가 남으면 `dbtest.SchemaSnapshot`이 실패합니다. 그때는 SQL의 이스케이프
목록을 넓히고 golden을 재생성합니다. `pg_get_*def`는 search_path로 보이지 않는 객체를 `public.`으로
한정하므로, 스냅샷은 `search_path=public` 세션에서 실행합니다.

## 다음 증분 작성

`0055`는 빈 DB 전용입니다. 새 단계는 `scripts/migrations/` 바로 아래의 다음 연속 `NNNN_name.sql`(소문자 ASCII)로 작성하고 `manifest.txt`에 `NNNN NNNN_name.sql` 한 줄, `internal/storage/dbmigrate/testdata/applied_migrations.sha256`에 실제 원문 SHA를 추가합니다. 두 계보 모두 같은 suffix를 같은 순서로 실행합니다. 구 52개를 baseline 영수증으로 대체하거나 그 앞에 과거 SQL을 끼워 넣지 않습니다.

필수 스키마가 바뀌면 `internal/storage/dbmigrate/queries/after_NNNN_name.sql`에 **누락된 계약 하나당 설명 한 행**을 반환하는 읽기 전용 쿼리를 둡니다. 기존 단계가 보장한 계약을 새 필수열 조건으로 소급 변경하지 않습니다. 각 `after_` 쿼리는 대응 영수증 이후에만 적용되고 이후 head에서도 검사됩니다. 이전 요구를 의도적으로 퇴역하는 증분은 해당 이전 검사의 적용 구간을 실제 후속 영수증으로 한정합니다. `--verify`·봇 기동·activation resume는 전체 head만 수용합니다.

`Apply`는 기존 head를 읽기 전용으로 검증합니다. 작업이 필요할 때만 공식 migrator의 동일 advisory key를 트랜잭션 안에 잡고 public 원장·적용 지점의 필수 객체를 다시 확인합니다. 정확한 접두사가 아니면 실행하지 않습니다. 남은 SQL·실제 영수증·최종 스키마 검사를 한 트랜잭션으로 확정합니다. 각 SQL 파일을 실행한 직후, 새 영수증을 넣기 전에 기존 원장과 이번 호출에서 이미 기록한 모든 파일명·적용 시각을 대조합니다. 다르면 다음 파일을 실행하지 않고 전체를 롤백합니다. 마지막 영수증 기록 후에도 전체 원장을 확인합니다.

지연 FK와 제약 트리거도 파일을 넘기지 않습니다. 파일을 실행한 뒤 그때 존재하는 지연 가능한 제약만 스키마와 이름으로 한정해 즉시 검사합니다. 기존 원장을 대조하고 새 영수증을 기록·검증한 뒤 `INITIALLY DEFERRED` 제약만 다시 지연 상태로 돌립니다. 따라서 다음 파일에서 처음 만드는 제약에도 선언한 초기 모드가 적용됩니다. 같은 스키마에 초기 모드가 다른 동명 제약이 있으면 PostgreSQL의 `SET CONSTRAINTS`로 구별할 수 없으므로 전체 적용을 거부합니다. 각 파일은 다음 파일의 보완 없이 자체 제약을 만족해야 하며, 파일 내에서 제약 시점을 바꿀 때도 해당 이름을 한정하고 트랜잭션 전체의 `ALL` 모드를 바꾸지 않습니다.

각 단계의 함수 본문 검사를 다시 켜므로 fresh와 legacy가 같은 조건을 적용합니다. SQL은 트랜잭션 제어를 할 수 없는 블록 안에서 실행합니다. 새 SQL은 제품 객체를 `public`으로 한정하고 기존 원장·잠금·역사 데이터의 수동 조작, 별도 세션·외부 효과, `CREATE INDEX CONCURRENTLY`, 롤백 불가능한 기존 시퀀스 조작(`nextval` 기본값 포함)을 사용하지 않습니다. 정상적인 행/DDL 롤백과 달리 PostgreSQL 시퀀스 전진은 롤백되지 않습니다.

`TestOrderedIncrements`는 새 DB·완료 baseline·실제 구 52개 DB에 필수열 추가와 후속 DML을 실행합니다. 마지막 SQL 오류·COMMIT 시도·필수열/인덱스 훼손, 보류 단계·원장 구멍, role 이름 schema의 동명 객체, 원래 영수증 시각과 2회 실행 결과를 검사합니다. `TestIncrementWritersShareAdvisoryLock`은 별도 세션과 경합하는 쓰기 경로를 검사합니다.

## 격리 검증

```bash
DB_TESTS_ONLY=true DB_TEST_PKGS='./cmd/db-migrate ./internal/storage/dbmigrate ./internal/platform/analytics ./scripts' bash scripts/ci/pre-push-gate.sh
bash scripts/verify/chatbotgo-lineage.sh
scripts/verify/chatbotgo-runtime.sh preference
scripts/verify/chatbotgo-runtime.sh --released-db preference
```

첫 명령에서 역사 회귀만 고정한 Git commit을 읽습니다. 둘째 명령은 로컬 PG19 이미지와 `v12.0.1`의 실제 migrator 이미지 `3e1128c3538d5fc6d136e3e926aba3cfcb867245fef99b1e51d90567928bbce2`를 사용합니다(arm64 실행 지원 필요). pull·운영 DSN 없이 전용 network namespace에 설치하고, 종료 시 출력한 `/tmp/chatbotgo-lineage.*`에 실제 catalog·ACL·seed/sequence dump, 변경 전후 전체 dump, 개별 로그와 종료 코드를 남깁니다. 정상 prefix의 영수증 보존, 0043 보존 거절, full legacy 무변경, 단일 baseline, 거절·중단의 무변경을 비교합니다. 두 계보는 각자의 골든과 비교합니다. `bind_session_thread_internal`과 `check_chatbot_inbox_resolution`의 본문 안 설명을 새 설치에서만 제거했으므로 두 `pg_get_functiondef` digest는 의도적으로 다릅니다. 기존 함수를 바꾸거나 본문을 정규화해 비교하지 않습니다.

두 Docker target의 실제 embedded 입력도 검증하려면 disposable 로컬 이미지 ID를 추가로 전달합니다. 운영 서비스 이름이나 실행 중인 이미지 태그를 덮어쓰지 않습니다.

```bash
images=$(mktemp -d)
podman build --pull=never -f deploy/docker/Dockerfile --target bot --iidfile "$images/bot" .
podman build --pull=never -f deploy/docker/Dockerfile --target bot-workspace \
  --build-context shared_go_workspace=../shared-go --build-context iris_client_go_workspace=../iris-client-go \
  --iidfile "$images/workspace" .
bash scripts/verify/chatbotgo-lineage.sh "$(cat "$images/bot")" "$(cat "$images/workspace")"
```

스키마 변경은 이미 실행된 파일을 편집하지 않고, 양 계보에 적용할 실제 변경과 영수증 규칙을 함께 정의합니다. 의도한 변경의 골든 diff를 별도로 리뷰합니다.

## 운영 catalog 1회 대조

이 절차는 운영 DB 읽기이므로 코드 변경 작업에서 실행하지 않습니다. `stack-platform-ops`의 PostgreSQL runbook이
정한 guarded read(`default_transaction_read_only=on`)로만 실행합니다. 대상 host, container, database, role은
그 runbook의 ChatBotGo 행을 따르며 여기에 옮겨 적지 않습니다. 쓰기, DDL, 복구는 이 절차에 포함되지 않습니다.

1. 읽기 전용으로 원장 계보를 확인합니다. baseline이면 현행 golden, 완료된 legacy이면 고정 Git commit의 golden을 선택해 `<workdir>/expected-schema`로 준비합니다. 부분 설치에는 완료된 head의 golden을 쓰지 않습니다.
2. 같은 guarded read prefix로 `show transaction_read_only`가 `on`이고 `show search_path`가 `public`인지 증명합니다.
3. 저장소 checkout의 스냅샷 SQL을 stdin으로 넘겨 실행합니다. `-At`, `--no-psqlrc`, `search_path=public`이 있어야
   출력이 golden과 같은 모양이 됩니다. 출력은 스키마 정의만 담지만 저장소 밖의 작업 디렉터리에 둡니다.

   ```bash
   ssh <host> 'sudo podman exec -i -e PGOPTIONS="-c default_transaction_read_only=on -c search_path=public" <container> \
     psql -U <role> -d <database> --no-psqlrc -v ON_ERROR_STOP=1 -At -f -' \
     < internal/testsupport/dbtest/queries/schema_snapshot.sql > <workdir>/chatbotgo-schema-snapshot.txt
   diff -u <workdir>/expected-schema <workdir>/chatbotgo-schema-snapshot.txt
   ```

4. 기대 결과는 diff 없음입니다. 차이가 있으면 운영 DB를 고치지 말고 줄마다 객체와 원인 후보(적용 후 수정된
   migration, 수동 maintenance DDL, 실패한 `CREATE INDEX CONCURRENTLY` 등)를 기록합니다. 스키마를 맞추는 작업은
   별도 승인을 받아 새 migration으로 수행합니다.

golden은 테스트 이미지(PostgreSQL 18.6)의 deparse 결과입니다. 운영 PostgreSQL major 버전이 다르면
`pg_get_*def` 표기만 다른 줄이 생길 수 있으므로 버전을 함께 기록합니다. 테스트 하니스에서는 `db-migrate`로 만든
DB에 같은 `psql` 명령을 실행한 출력이 golden과 바이트 단위로 같음을 확인했습니다.

fresh 스키마와 운영 스키마가 같다는 이 증거는 baseline squash, 은퇴 테이블 drop, 인덱스 제거처럼 스키마를
줄이는 작업의 전제입니다. 그런 migration은 golden 재생성 diff로 제거 범위를 드러냅니다.
