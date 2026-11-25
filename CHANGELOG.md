# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **PostgreSQL healthcheck:** `pg_hba.conf`가 컨테이너 healthcheck(`127.0.0.1`에서 `chatbot_runtime`으로 접속하는 `pg_isready`)를 `hostssl` `scram-sha-256`으로 받습니다. #182에서 `chatbot_runtime` TCP 접속을 pooler 주소로 좁힌 뒤로 이 접속이 `host all chatbot_runtime all reject`에 걸려 30초마다 `pg_hba.conf rejects connection` FATAL 로그를 남겼습니다. `pg_isready`는 거부도 응답으로 보므로 health 판정은 바뀌지 않습니다.
- **봇 계정이 없는 방의 답장 실패:** Iris `/reply-status`가 `failed`와 `reason: room_not_joined`를 돌려주면(미참가·나가기·강퇴·계정 변경) 답장 확인이 `iris.ErrPermanent`로 끝납니다. 멘션 요약은 재시도 예산을 쓰지 않고 바로 실패로 닫힙니다. iris-client-go를 v6.0.0으로 올렸습니다. Fallback delta: none.

## r1.0.3 - 2026-11-25

- **PostgreSQL 코드 규칙:** 운영 SQL을 모두 `shared-go/postgres` v1.0.4의 `pgxdb.Statement`로 읽고 `pgxdb.Exec`·`Query`·`QueryRow`·`Queue`로 실행합니다. 원시 SQL 문자열을 받던 지역 인터페이스는 `pgxdb.Querier`로 바꿨으며 실행하는 SQL은 바뀌지 않습니다. 스택 ast-grep 규칙 `go-postgres-conventions.yml` 대신 golangci-lint forbidigo가 pgx·pgxpool의 SQL 직접 실행, `BeginFunc`, 트랜잭션 직접 `Rollback`, `pgxpool.New`를 거부합니다. 실행 시점에 SQL이 정해지는 migration 파일 본문·요구 조건 실행, `SET CONSTRAINTS` 복원, cutover 테이블 잠금과 shared-go dbmigrate 세션 설정 콜백만 줄 단위 `nolint`로 둡니다.
- **형식 검증 동기화:** `WebhookInbox` 모델의 동기화 커밋을 `5179c5e36`과 `shared-go/postgres` v1.0.4로 옮겼습니다. 모델은 바뀌지 않았고, 정상 모델 통과와 순서 비교를 되돌린 복사본의 위반을 다시 확인했습니다.

## r1.0.2 - 2026-11-25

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

