# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **TwentyQ 퇴역:** 스택에서 TwentyQ를 내리면서 렌더한 `.golangci.yml`의 twentyq 경계 규칙과, 임시 PostgreSQL helper `scripts/ci/lib/ephemeral-postgres.sh`가 만들던 TwentyQ 소유권 표식·sentinel·`TWENTYQ_*` 환경 변수를 지웠습니다.
- **완료된 전환 경로 퇴역:** PostgreSQL 18→19 전환과 내부 PgBouncer 퇴역이 운영에서 끝나, `chatbotgo-redeploy.sh`의 `--pg-major-upgrade` 모드와 `scripts/lib/chatbotgo-pg-major.sh`, `scripts/db/maintenance/pg-major-*.sql`, `.pg-major.pending` 거부, PgBouncer 정지·writer 보류 검사와 그 시험을 지웠습니다. 과거 migration(0024~0048) 본문만 다시 적용하던 dbmigrate 시험도 지웠습니다. 그 가운데 현재 schema 계약을 지키던 부분(세션 바인딩 함수의 PUBLIC EXECUTE 회수, notice 무효과 제약과 검증기, 바인딩 trigger·FK 누락 검출)은 현재 schema 기준 시험으로 남겼습니다. hololive-seoul의 `/var/lib/chat-bot-go-kakao/{pgbouncer,pgbouncer.rollback,pg-major}`는 2026-11-25에 `/var/lib/iris-stack-retired-20261125/`로 옮겼습니다.
- **Valkey 상태 이관기 퇴역:** 운영 DB가 `imported` 영수증을 받아 이관이 끝났으므로 `chat-bot --import-valkey-state`·`--verify-valkey-source`, `internal/storage/valkeyimport`와 영역별 importer, 배포 helper의 `--source-run-id`·이관 secret·`stage.py record-source` 기록, 설치 앱 경로의 이관용 incumbent 검사, 런타임 검증의 `--released-db`·`--released-app` 모드를 지웠습니다. 새 DB는 `chat-bot --fresh-install --target-id=<uuid>`(배포 helper `--fresh-install`)로 초기화하고, `imported`·`fresh` 영수증이 있는 DB의 재배포는 그대로입니다. 이관 전 백업(`pending_legacy`)으로 복구한 DB는 이 버전으로 기동할 수 없습니다. `--installed-app missing-db-default`가 migration 자격 불일치와 틀린 암호·CA 거절도 확인합니다.

## r1.0.4 - 2026-11-25

- **PostgreSQL healthcheck:** `pg_hba.conf`가 컨테이너 healthcheck(`127.0.0.1`에서 `chatbot_runtime`으로 접속하는 `pg_isready`)를 `hostssl` `scram-sha-256`으로 받습니다. #182에서 `chatbot_runtime` TCP 접속을 pooler 주소로 좁힌 뒤로 이 접속이 `host all chatbot_runtime all reject`에 걸려 30초마다 `pg_hba.conf rejects connection` FATAL 로그를 남겼습니다. `pg_isready`는 거부도 응답으로 보므로 health 판정은 바뀌지 않습니다.
- **봇 계정이 없는 방의 답장 실패:** Iris `/reply-status`가 `failed`와 `reason: room_not_joined`를 돌려주면(미참가·나가기·강퇴·계정 변경) 답장 확인이 `iris.ErrPermanent`로 끝납니다. 멘션 요약은 재시도 예산을 쓰지 않고 바로 실패로 닫힙니다. iris-client-go를 v6.0.0으로 올렸습니다. Fallback delta: none.

## r1.0.3 - 2026-11-25

- **PostgreSQL 코드 규칙:** 운영 SQL을 모두 `shared-go/postgres` v1.0.4의 `pgxdb.Statement`로 읽고 `pgxdb.Exec`·`Query`·`QueryRow`·`Queue`로 실행합니다. 원시 SQL 문자열을 받던 지역 인터페이스는 `pgxdb.Querier`로 바꿨으며 실행하는 SQL은 바뀌지 않습니다. 스택 ast-grep 규칙 `go-postgres-conventions.yml` 대신 golangci-lint forbidigo가 pgx·pgxpool의 SQL 직접 실행, `BeginFunc`, 트랜잭션 직접 `Rollback`, `pgxpool.New`를 거부합니다. 실행 시점에 SQL이 정해지는 migration 파일 본문·요구 조건 실행, `SET CONSTRAINTS` 복원, cutover 테이블 잠금과 shared-go dbmigrate 세션 설정 콜백만 줄 단위 `nolint`로 둡니다.
- **형식 검증 동기화:** `WebhookInbox` 모델의 동기화 커밋을 `5179c5e36`과 `shared-go/postgres` v1.0.4로 옮겼습니다. 모델은 바뀌지 않았고, 정상 모델 통과와 순서 비교를 되돌린 복사본의 위반을 다시 확인했습니다.

## r1.0.2 - 2026-11-25

- **PostgreSQL image:** 배포 helper의 기본 PostgreSQL image를 hololive-bot이 빌드하던 gosu 재빌드 image(`iris-stack-postgres:19.0-gosu-…`)에서 공식 `docker.io/library/postgres:19.0-alpine`으로 바꿨습니다. 이 태그는 대상 플랫폼별로 고정한 image ID(arm64 `085329dbeb20…`, amd64 `44b6eb1a664b…`)를 가리킬 때만 받아들입니다. 실행 중인 image와 다르므로 첫 재배포는 지금처럼 `ALLOW_PG_IMAGE_SWAP=1`이 필요합니다.
- 배포 helper가 체크아웃에 이미 있는 `logs/` 디렉터리도 runtime 소유자·그룹, `0750`, 기본 SELinux label로 맞춥니다. 저장소가 `logs/.gitkeep`을 추적하므로 root가 만든 새 release clone에서는 이 디렉터리가 root 소유 `usr_t`로 남아, 봇이 `chmod /app/logs: permission denied`로 기동하지 못했습니다.
- **PostgreSQL 19 `ON CONFLICT DO SELECT`:** 닉네임 projection 동기화 상태 잠금과 AI 사용량 예약이 기본 키를 자기 값으로 덮는 더미 UPDATE 대신 `DO SELECT FOR UPDATE`로 기존 행을 잠급니다. 잠금 강도는 같고 호출마다 새 행 버전과 WAL을 쓰지 않습니다. 세션 삭제 준비의 tombstone 확인은 잠금 없는 `DO SELECT`로 바꿨으며, 세션 advisory lock과 `RowsAffected() == 1` 계약은 그대로입니다.

