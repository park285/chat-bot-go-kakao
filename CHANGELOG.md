# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **PostgreSQL image:** 배포 helper의 기본 PostgreSQL image를 hololive-bot이 빌드하던 gosu 재빌드 image(`iris-stack-postgres:19.0-gosu-…`)에서 공식 `docker.io/library/postgres:19.0-alpine`으로 바꿨습니다. 이 태그는 대상 플랫폼별로 고정한 image ID(arm64 `085329dbeb20…`, amd64 `44b6eb1a664b…`)를 가리킬 때만 받아들입니다. 실행 중인 image와 다르므로 첫 재배포는 지금처럼 `ALLOW_PG_IMAGE_SWAP=1`이 필요합니다.
- 배포 helper가 체크아웃에 이미 있는 `logs/` 디렉터리도 runtime 소유자·그룹, `0750`, 기본 SELinux label로 맞춥니다. 저장소가 `logs/.gitkeep`을 추적하므로 root가 만든 새 release clone에서는 이 디렉터리가 root 소유 `usr_t`로 남아, 봇이 `chmod /app/logs: permission denied`로 기동하지 못했습니다.
- **PostgreSQL 19 `ON CONFLICT DO SELECT`:** 닉네임 projection 동기화 상태 잠금과 AI 사용량 예약이 기본 키를 자기 값으로 덮는 더미 UPDATE 대신 `DO SELECT FOR UPDATE`로 기존 행을 잠급니다. 잠금 강도는 같고 호출마다 새 행 버전과 WAL을 쓰지 않습니다. 세션 삭제 준비의 tombstone 확인은 잠금 없는 `DO SELECT`로 바꿨으며, 세션 advisory lock과 `RowsAffected() == 1` 계약은 그대로입니다.

## r1.0.1 - 2026-11-24

- 세션·고정·활성 포인터·이미지 참조·감사·제재·웹훅 nonce와 writer lease의 정본을 PostgreSQL로 옮겼습니다. Valkey에는 질문 도움말과 큐 포화 안내의 중복 억제만 남습니다.
- 운영 앱은 Sentinel 대신 DB 0의 단일 TLS 캐시에 연결합니다. 기존 writer·이관 전용 읽기·신규 캐시 계정은 분리합니다.
- 배포 helper가 writer를 차단한 뒤 후보로 구 Valkey 상태를 이관하고 PostgreSQL 영수증을 확인해야 봇을 기동합니다. 원본 기록을 맡는 플랫폼 helper `/opt/iris-stack/valkey-ha/stage.py`는 writer를 정지하기 전과 기록 직전에 경로 전체가 root 소유이고 그룹·기타 쓰기 권한·심볼릭 링크·POSIX ACL이 없으며 `--contract`가 `record-source-confirmed-commit-2`인지 확인하고, 기록 호출에도 이 값을 넘겨 helper가 같은 프로세스에서 다시 확인하게 합니다. 신규 DB는 빈 설치를 명시해야 하며, 완료된 배포는 원본을 다시 읽지 않습니다.
- 의존성을 최신 안정판으로 올렸습니다. `anthropic-sdk-go`를 v2.13.0으로 옮겨 마지막 메시지에 이미지를 붙일 때 user·assistant 메시지 내용을 직접 갱신하고, SDK가 API 키를 `Authorization: Bearer` 헤더로 보냅니다. YAML 파서는 `go.yaml.in/yaml/v4` v4.0.0, `google.golang.org/api` v0.316.0, `openai-go/v3` v3.105.0 등 Go 모듈과 빌드·실행 기반 이미지(golang 1.27.4-trixie, distroless static-debian13) digest, Dockerfile 프런트엔드 1.29.0, `actions/setup-python` v7.1.0, govulncheck 핀 v1.10.0을 갱신했습니다.
- Valkey 클라이언트가 TLS 1.3만 씁니다. Valkey HA 서버가 이미 `tls-protocols "TLSv1.3"`만 받으므로 운영 동작은 같고, TLS 1.2까지 내려가던 클라이언트 설정을 서버와 맞췄습니다.
- **PostgreSQL 직접 연결:** 내부 `chatbotgo-pgbouncer`를 없앴습니다. runtime도 migration처럼 `postgres:5432`에 verify-full TLS로 직접 연결하고, transport 사전 검사는 두 자격을 role(`chatbot_runtime`, `chatbot_migrator`)로 구분하고 데이터베이스 `chatbot`만 받습니다. role 정합 뒤 migration 전에 새 one-shot `chatbotgo-db-runtime-check`가 봇과 같은 `bot.env`·CA·네트워크로 실제 TLS/SCRAM 접속을 확인합니다. init script는 runtime role을 `NOBYPASSRLS`로 맞추고, runtime role에 다른 role 멤버십이 있으면 배포를 멈춥니다. runtime role은 권한 검사와 GRANT가 모두 끝난 뒤에만 `LOGIN`을 받습니다. 인증 확인은 봇과 같은 pool 설정 해석을 거치므로 `pool_*` 옵션이 든 URL도 받습니다. HBA는 runtime SCRAM을 `chatbotgo.network`(`172.24.0.0/16`)에서만 받고, init script는 pooler 인증 DB·role·lookup 함수를 더 만들지 않습니다. 배포 helper는 pooler 설정·이미지 검사 대신 두 pool 합계가 29 이하인지 `--installed-app-only`를 포함한 모든 모드에서 먼저 확인하고 봇 설정 검증도 같은 상한을 지키며, 이전 pooler가 실행 중이면 role 재설정 전에 정지를 확인합니다. role 재설정 동안에는 `chatbot_runtime` 신규 로그인을 막고 남은 세션이 없을 때만 진행합니다. Quadlet이 바뀌므로 전환은 전체 재배포로만 할 수 있습니다. 운영자는 재배포 전에 `systemctl mask --now chatbotgo-bot.service`로 구 봇을 멈춘 뒤 `/etc/stack-secrets/chatbotgo/bot.env`의 `DATABASE_URL`을 `postgres:5432`로 바꿔야 하며, pooler 컨테이너·서비스나 설치된 pooler unit이 남아 있는 동안 봇이 영구 mask(`--runtime` 아님)되지 않았거나 봇 컨테이너가 남아 있으면 helper가 거절합니다. 미리 mask해도 지금 설치된 세대가 `.rollback` 복구점이 되며, writer 정지 뒤 활성화를 마치지 못한 배포의 재시도만 기존 `.rollback`을 유지합니다. PostgreSQL major 전환은 설치된 unit이 복구점으로 남아 있을 때만 시작하고, 복원 뒤 role 정합을 다시 실행해 복원된 GRANT의 멤버십·CREATE 권한을 검사한 뒤에만 runtime `LOGIN`을 엽니다. 전환이 중단됐을 때 PostgreSQL 컨테이너 정지·이전 unit 복원·봇의 영구 mask와 컨테이너 부재 중 하나라도 확인되지 않으면 기동 안내 대신 실패한 단계를 알립니다. 남은 `/var/lib/chat-bot-go-kakao/pgbouncer*`, `/etc/stack-secrets/chatbotgo/pgbouncer`, 데이터베이스 `chatbot_auth`, role `chatbot_pgbouncer_auth`는 승인 후 따로 정리합니다.
- **PostgreSQL 코드 규칙:** 상태 이관과 저장소 코드의 Go 문자열 SQL을 패키지별 `queries/*.sql`과 `sqlutil.MustQuery`로 옮겼습니다. 테이블 이름이 바뀌는 cutover 잠금·검사와 migration 단계 래퍼는 `.sql.tpl`에 둡니다. `pgx.BeginFunc`·`BeginTxFunc`와 직접 `tx.Rollback`을 쓰던 세션 catalog·만료 정리·migration·설치 검증·cutover 트랜잭션은 `Begin`/`BeginTx`와 `pgxdb.RollbackDeferred`(저장점은 새 `pgwrite.Savepoint`)로 바꿨습니다. 요청 ctx가 취소되거나 시간을 넘겨도 ROLLBACK을 보내고 연결을 버리지 않습니다. 저장점 롤백이 실패하면 원본 만료 같은 허용 오류로 넘기지 않고 이관을 실패시킵니다. 만료 정리 주기는 `lifecycle.RunTickerLoop`로 돌리고, 웹훅 nonce·inbox 범위 이름은 `webhookinbox.Scope` 하나만 씁니다. 새 스택 ast-grep 규칙(`.ast-grep/rules/go-postgres-conventions.yml`)이 운영 Go 코드의 인라인 SQL, `pgx.BeginFunc`·`BeginTxFunc`, 트랜잭션 직접 `Rollback`, `pgxpool.New`를 `verify-tools.sh scan`에서 거부합니다.

## r1.0.0 - 2026-11-22

- 새 기준선의 스키마 스냅샷 golden(`internal/storage/dbmigrate/testdata/schema_snapshot.golden.sql`)과 그 비교 시험을 제거했습니다. 스냅샷 SQL은 유지하며 계보 검증은 legacy를 고정 commit의 golden과, 같은 실행의 다른 DB를 fresh 스냅샷과 비교합니다. 운영 catalog 대조의 기준은 운영과 같은 major에서 새로 만든 DB의 스냅샷입니다. 적용 SQL 원문 고정(`applied_migrations.sha256`)은 그대로입니다.
- **PostgreSQL 19:** 시험·검증 이미지를 `postgres:19.0-alpine`(digest 고정)으로 올리고, Quadlet의 `io_workers`(PG 19에서 제거)를 `io_min_workers=3`·`io_max_workers=8`로 바꿉니다. 데이터 볼륨은 새 `chat-bot-go-kakao_pgdata19`(`chatbotgo-pgdata19.volume`)이고 계약 SQL은 `00-assert-pg19-runtime.sql`·`pg19-runtime-contract.sql`입니다. 18 데이터는 재배포 스크립트의 `--pg-major-upgrade`가 dump/restore로 옮기며, 역할·설정·권한·스키마·행 지문이 원본과 같아야 설치를 확정합니다. 기존 볼륨과 dump는 롤백용으로 남깁니다. 기존 배포에 새 볼륨이 없으면 일반 재배포는 `ALLOW_PG_IMAGE_SWAP=1`이어도 writer 정지 전에 거부합니다. installed-app 교체의 runtime·migration 수납 검사는 PostgreSQL major 19를 요구합니다. 정본 PostgreSQL은 Hololive `5e9b9b1f8`(r1.0.0) recipe 빌드(`iris-stack-postgres:19.0-gosu-5e9b9b1f8…`, gosu `go1.27.4`)이며 provenance 검사도 이 revision을 요구합니다. inbox 백로그 스냅샷 계획 시험은 PG 19 플래너가 고르는 `idx_iris_webhook_inbox_pending_age` 부분 인덱스도 종료 행을 읽지 않는 계획으로 받아들입니다.
- 버전 번호를 1.0.0으로 다시 시작하고 tag를 `r<version>`으로 씁니다. 재배포와 installed-app 교체는 `r<VERSION>` annotated tag가 HEAD를 가리킬 때만 진행합니다.
- 빌드, 수동 pre-commit 검사, 전체 pre-push, 수동 보안 워크플로에서 스택 공용 resolver로 golangci-lint와 govulncheck를 준비합니다. 두 도구의 버전은 pre-push 게이트에 고정하고 실행 파일을 바꾸는 환경 변수는 거부합니다.
- 공용 lint 매트릭스는 빌드 제약에서 도출한 구성마다 모듈 전체(`./...`)와 해당 독립 도구를 검사하고, 추적 중인 수기 Go 파일이 검사 범위에서 빠지면 실패합니다. 수동 pre-commit 검사의 `patch` 모드는 스테이징된 트리를 독립 Git 저장소에 복원합니다. 두 모드 모두 외부 `GOFLAGS`의 테스트 필터를 배제하고 privacylog 테스트를 실행하며, 매트릭스 실행 전에 호출자의 Git 인증 설정으로 의존성을 받습니다.
- 공용 lint 설정이 `unsafe` import를 거부합니다(depguard). 이 저장소에는 현재 `unsafe` 사용이 없습니다.

## v13.0.1 - 2026-11-19

- `--no-build --installed-app-only`를 추가했습니다. 릴리스 checkout·후보 OCI는 교체하되 기존 PostgreSQL·PgBouncer·Quadlet·로그의 소스와 마운트는 옮기지 않습니다. v12.1.0의 52개 완료 원장 또는 실제 신규 기준선 head만 writer 정지 전후에 같은 자격과 후보의 `db-migrate --verify`로 수용합니다. migration 실행, 비밀 재발급, role 정합, 인프라 재기동은 없습니다.
- 앱 전환은 동일 bridge·네트워크 서비스와 실제 컨테이너 연결을 확인합니다. 수용 전에는 writer 전용 systemd 정책이 재부팅 기동·자동 restart를 막고, 해당 부팅에서 살아 있는 배포자의 일회용 허가로만 후보를 시작합니다. 이전 이미지·checkout·프로필과 시도 영수증을 보존합니다. 병합될 수 있는 start job을 단독 소유 증거로 해석하지 않으며 결과 불명 시 보상 정지·재시도·롤백을 하지 않습니다. `--app-only`와 `--resume-activation`의 범위는 그대로입니다.
