# Schema snapshot golden runbook

Status: active
Scope: ChatBotGo migration 결과 스키마의 golden 비교, 적용된 migration 파일 고정, 운영 catalog 1회 대조

## 계약

migration ledger(`schema_migrations`)는 filename과 적용 시각만 기록합니다. 이미 적용된 파일을 고쳐도
운영 DB에는 다시 적용되지 않으므로 fresh DB와 운영 스키마만 갈라집니다. `0024_mention_inbox.sql`을 적용 후
수정했고, 운영 DB를 맞추려고 `0036_mention_inbox_terminal_failure.sql`이 같은 제약을 다시 만든 선례가 있습니다.
아래 세 산출물이 이 drift를 막습니다.

| 산출물 | 검사 | 역할 |
| --- | --- | --- |
| `internal/testsupport/dbtest/queries/schema_snapshot.sql` | `dbtest.SchemaSnapshot` | public 스키마 catalog의 결정적 직렬화. 테스트와 운영 대조가 같은 파일을 실행 |
| `internal/storage/dbmigrate/testdata/schema_snapshot.golden.sql` | `TestSchemaSnapshotGolden` | manifest 전체를 fresh DB에 적용한 결과. 인덱스·제약·트리거 제거 같은 회귀를 diff로 드러냄 |
| `internal/storage/dbmigrate/testdata/applied_migrations.sha256` | `TestAppliedMigrationChecksumsPinned` | manifest의 모든 migration 파일 sha256. 적용된 파일의 in-place 수정과 삭제를 막음 |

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

스키마를 줄이는 작업(baseline squash 등)에서 이 범위의 동일성이 필요해지면 그 작업 전에 직렬화를 먼저
확장합니다.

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

## 스키마를 바꾸는 변경

1. 새 migration 파일과 `scripts/migrations/manifest.txt` 항목을 추가하고 `TestManifestOrder` 기대값을 갱신합니다.
2. 새 파일의 checksum을 pin 파일 끝에 추가합니다. `TestAppliedMigrationChecksumsPinned`가 실패하면서 추가할 줄을
   그대로 출력합니다.

   ```bash
   cd scripts/migrations
   sha256sum NNNN_name.sql >> ../../internal/storage/dbmigrate/testdata/applied_migrations.sha256
   sha256sum -c --strict --quiet ../../internal/storage/dbmigrate/testdata/applied_migrations.sha256
   ```

3. 저장소의 일회용 PostgreSQL 하니스로 golden을 재생성하고, 생성된 diff가 의도한 스키마 변경과 일치하는지
   리뷰한 뒤 같은 커밋에 포함합니다.

   ```bash
   SCHEMA_SNAPSHOT_UPDATE=1 DB_TESTS_ONLY=true DB_TEST_PKGS=./internal/storage/dbmigrate \
     bash scripts/ci/pre-push-gate.sh
   ```

4. 이미 pin된 파일은 고치지 않고 새 migration을 추가합니다. pin을 고칠 수 있는 경우는 어느 DB에도 적용된 적
   없는 파일(같은 미게시 브랜치에서 막 추가한 파일)뿐이며, 그 사실을 리뷰에서 밝힙니다.

`schema_snapshot.sql`을 바꾸면 golden도 함께 재생성합니다. `pg_get_functiondef`가 오류를 내는 aggregate가
public에 추가되면 스냅샷이 실패하므로, 그때는 직렬화를 확장합니다.

## 운영 catalog 1회 대조

이 절차는 운영 DB 읽기이므로 코드 변경 작업에서 실행하지 않습니다. `stack-platform-ops`의 PostgreSQL runbook이
정한 guarded read(`default_transaction_read_only=on`)로만 실행합니다. 대상 host, container, database, role은
그 runbook의 ChatBotGo 행을 따르며 여기에 옮겨 적지 않습니다. 쓰기, DDL, 복구는 이 절차에 포함되지 않습니다.

1. 비교 기준을 맞춥니다. 운영 `schema_migrations`의 filename 목록을 bounded read로 확인하고, 대조할 커밋의
   `manifest.txt`와 같은지 봅니다. 운영에 아직 적용되지 않은 migration이 있으면 그 migration이 들어오기 전 커밋의
   golden과 비교합니다.
2. 같은 guarded read prefix로 `show transaction_read_only`가 `on`이고 `show search_path`가 `public`인지 증명합니다.
3. 저장소 checkout의 스냅샷 SQL을 stdin으로 넘겨 실행합니다. `-At`, `--no-psqlrc`, `search_path=public`이 있어야
   출력이 golden과 같은 모양이 됩니다. 출력은 스키마 정의만 담지만 저장소 밖의 작업 디렉터리에 둡니다.

   ```bash
   ssh <host> 'sudo podman exec -i -e PGOPTIONS="-c default_transaction_read_only=on -c search_path=public" <container> \
     psql -U <role> -d <database> --no-psqlrc -v ON_ERROR_STOP=1 -At -f -' \
     < internal/testsupport/dbtest/queries/schema_snapshot.sql > <workdir>/chatbotgo-schema-snapshot.txt
   diff -u internal/storage/dbmigrate/testdata/schema_snapshot.golden.sql <workdir>/chatbotgo-schema-snapshot.txt
   ```

4. 기대 결과는 diff 없음입니다. 차이가 있으면 운영 DB를 고치지 말고 줄마다 객체와 원인 후보(적용 후 수정된
   migration, 수동 maintenance DDL, 실패한 `CREATE INDEX CONCURRENTLY` 등)를 기록합니다. 스키마를 맞추는 작업은
   별도 승인을 받아 새 migration으로 수행합니다.

golden은 테스트 이미지(PostgreSQL 18.6)의 deparse 결과입니다. 운영 PostgreSQL major 버전이 다르면
`pg_get_*def` 표기만 다른 줄이 생길 수 있으므로 버전을 함께 기록합니다. 테스트 하니스에서는 `db-migrate`로 만든
DB에 같은 `psql` 명령을 실행한 출력이 golden과 바이트 단위로 같음을 확인했습니다.

fresh 스키마와 운영 스키마가 같다는 이 증거는 baseline squash, 은퇴 테이블 drop, 인덱스 제거처럼 스키마를
줄이는 작업의 전제입니다. 그런 migration은 golden 재생성 diff로 제거 범위를 드러냅니다.
