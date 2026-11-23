# Deploy Assets

## Image

- `docker/Dockerfile`: 운영 target `bot`은 게시 모듈만 사용합니다. helper는 `podman build --platform <target host platform> --target bot`으로 빌드하고 실제 `/app/chat-bot`에서 `go version -m`을 읽어 후보 release의 `go.mod`·`go.sum`과 대조합니다. 개발용 `bot-workspace`는 `--build-context shared_go_workspace=../shared-go --build-context iris_client_go_workspace=../iris-client-go`로 빌드합니다. 개발 산출물은 운영 pin/checksum 검증을 대신하지 않습니다.

## Quadlet

- `quadlet/chat-bot-go-kakao/`: rootful Podman Quadlet units installed to `/etc/containers/systemd/chat-bot-go-kakao/` by `scripts/chatbotgo-redeploy.sh` only. PostgreSQL and the bot start at boot; preflight and migration one-shots run only from the helper. PostgreSQL still requires hololive-bot's `admin-dashboard-ingress-firewall.service` for its existing published admin/exporter port.
- `chatbotgo-runtime.conf` and `chatbotgo-migrator.conf` are shared drop-ins (symlinked per unit, dereferenced on install) so that preflights run with exactly the bot or migrator configuration.
- `postgres/`: `pg_hba.conf`, liveness and runtime-role check scripts mounted read-only into PostgreSQL. The helper executes the existing runtime check after role reconciliation, using the PostgreSQL container's existing runtime secret in place to authenticate as `chatbot_runtime` through `postgres:5432` with verify-full. PostgreSQL and the bot use `HealthOnFailure=stop`.
- The bot joins only `chatbotgo.network` (`chat-bot-go-kakao_default`, `172.24.0.0/16`, interface `pm-cbgk`).
- Every read-only unit sets `ReadOnlyTmpfs=false`; the only writable paths are the explicit `Tmpfs=` mounts (`noexec,nosuid,nodev`) and bind mounts.

## Valkey

ChatBotGo는 자체 Valkey를 띄우지 않습니다. 후보 앱 입력은 `VALKEY_URL=rediss://100.100.1.8:16380/0`, `VALKEY_USERNAME=chatbotgo-cache`, `VALKEY_PASSWORD_FILE=/run/chatbotgo/secrets/valkey-cache-password`, `VALKEY_TLS_CA_FILE=/run/chatbotgo/certs/iris-ca.pem`입니다. 새 principal은 도움말·큐 포화 안내에만 접근합니다. 구 `chatbotgo` 자격이나 이관 자격을 재사용하지 않습니다. Sentinel 입력, 다른 호스트·DB 번호, 평문 연결은 허용하지 않습니다. 직접 연결 전환 자체로는 복제·AOF·데이터를 해제하지 않습니다.

### 구 상태를 PostgreSQL로 넘기는 최초 배포

1. 변경 전에 대상 DB·기존 image/checkout·worker profile·unit·환경 파일, 구 Valkey primary의 AOF·데이터 볼륨과 복구점을 보존합니다. 구 CBGK 그룹의 TLS 주소 `100.100.1.8:16380/0`, CA, primary 역할, 최신 복제 지점, `INFO server`의 **run_id**(40자리 소문자 hex)를 대조합니다. Hololive의 `:16379`는 원본이 아닙니다. 주소만 같아도 재시작·승격 후의 다른 run_id로 대체하면 안 됩니다. 이 run_id는 2단계의 `standalone-persistent` 선택에만 쓰며 배포 인자가 아닙니다. writer를 처음 drain하기 전에 `/opt/iris-stack/valkey-ha/stage.py`와 모든 상위 경로가 root 소유이고 그룹·기타 쓰기, 심볼릭 링크, POSIX ACL이 없는지, `python3 -I /opt/iris-stack/valkey-ha/stage.py --contract`가 `record-source-confirmed-commit-1`을 출력하는지 확인합니다.
2. 구 `chatbotgo` 자격이 아직 유효할 때 iris-stack Valkey 계획의 1·2단계대로 HA 차단과 기존 앱 자격의 직접 읽기·쓰기를 확인하고, `stage.py standalone-persistent chatbotgo --source-run-id=<1단계_run_id> --ha-fenced-direct-rw-verified`를 선택해 같은 원본 볼륨으로 재기동합니다. 재기동은 별도 승인 작업입니다. 재기동한 세대의 `INFO server` run_id를 읽습니다. `fence-import`는 이 `standalone-persistent` 세대에서만 선택할 수 있습니다. 플랫폼 담당자가 일회성 `chatbotgo-import` 읽기 전용 principal의 암호 파일과 같은 값의 전용 rootful Podman secret `chatbotgo-valkey-import-password`를 준비합니다. 이 principal은 구 primary에 만들지 않습니다. iris-stack `tools/ops/prepare-valkey-ha.py --stage fence-import --import-password-file <호스트-배포-트리-밖의-전용파일>`이 fence ACL에만 넣고, `stage.py fence-import`는 실행 중인 원본의 ACL USERS가 default·operator·health뿐이 아니면 거절합니다. importer는 DB 0 전체 키를 분류할 수 있어야 합니다. 업무별 읽기 외에 INFO·TIME·DBSIZE, CLIENT INFO, ACL USERS·DRYRUN과 WATCH·MULTI·EXEC를 허용합니다. ACL 변경, 값·만료·서버 설정 변경은 금지합니다. 구 writer를 drain·mask하고 모든 수신·자동 복구 경로를 차단한 뒤 **구 `chatbotgo` principal을 제거해 이미 인증한 연결도 종료**합니다. `off` 표시, 빈 lease 하나, 새 암호만으로는 충분하지 않습니다. 이관용 암호는 bot/migrator env나 공용 디렉터리에 넣지 않습니다. helper는 불변 secret ID를 비루트 이관 컨테이너에 0400으로 마운트하고 값을 출력하지 않습니다. 그다음 플랫폼 담당자가 `stage.py fence-import chatbotgo --source-run-id=<standalone-persistent_세대의_run_id> --old-writers-fenced`를 선택해 같은 원본 볼륨으로 재기동합니다. 재기동한 원본이 1단계와 같은 볼륨인지 확인하고, 새 세대의 `INFO server` run_id를 읽습니다. 배포에는 이 fence-import 세대의 run_id를 씁니다.
3. **기존 Sentinel 설치는 full 경로**입니다. 기존 writer drain → 영구 `chatbotgo-bot.service` mask·inactive 및 bot 컨테이너 부재를 확인한 뒤 승인된 direct `bot.env`를 게시합니다. 실행 중인 구 writer가 파일 교체 중 재기동할 수 있으면 게시하지 않습니다. 전체 경로의 pooler 정지·role 정합·공유 인프라 영향, 정확한 후보 release checkout/이미지와 복구 입력을 별도로 승인한 다음 그 checkout에서 `sudo ./scripts/chatbotgo-redeploy.sh --no-build --source-run-id=<fence-import_세대의_run_id>`를 실행합니다. `--no-build`도 실제 배포입니다.
4. helper는 migration이 생성한 대상 DB의 `target_id` UUID를 로컬 PostgreSQL에서 독립적으로 읽습니다. 기존 검증을 통과한 후보의 DB 연결 경로·역할을 사용하며, 별도 이관용 PG 계정을 요구하지 않습니다. `--source-run-id`가 있으면 writer를 정지하기 전과 기록 직전에 `/opt/iris-stack/valkey-ha/stage.py`와 모든 상위 경로가 root 소유이고 그룹·기타 쓰기, 심볼릭 링크, POSIX ACL이 없는지, 그 helper의 `--contract`가 `record-source-confirmed-commit-1`인지 확인합니다. 영수증이 `pending_legacy`이면 이관기보다 먼저 `python3 -I /opt/iris-stack/valkey-ha/stage.py record-source chatbotgo --source-run-id=… --target-id=…`로 이 원본 세대와 영수증의 대상 UUID를 Valkey 단계 기록에 남깁니다. 플랫폼 helper는 PG 대상 행을 `FOR SHARE`로 잠근 채 UUID와 disposition을 확인하고 기록을 디스크에 반영한 뒤, 같은 세션에서 COMMIT 응답을 확인하고 잠금을 풉니다. 그동안 이관기의 `FOR UPDATE NOWAIT`는 `cannot lock cutover receipt`로 실패합니다. 기록이 거절되면 이관기를 실행하지 않습니다. writer가 영구 mask·inactive/failed이고 컨테이너가 없는 상태에서 `/app/chat-bot --verify-valkey-source --target-id=… --source-run-id=…` → `--import-valkey-state` → 읽기 전용 원본 재검증 순으로 실행합니다. 같은 UUID·원본 run_id·ACL·쓰기 카운터를 확인합니다. 전체 SCAN과 DBSIZE, TTL, 2초 시계 오차, 원본 16,384키·384 MiB dataset 한도를 검사합니다. 미분류 키, 원본 변경, PG에 남은 writer, 자료 대조 실패는 중단 조건입니다. nonce는 원시 재생 키의 SHA-256과 원래 절대 만료만 저장합니다. 대상의 `imported` 영수증을 다시 읽은 뒤에만 writer를 엽니다.
5. **새 DB**에 선행 앱·상태가 없음을 확인한 경우에만 `sudo ./scripts/chatbotgo-redeploy.sh --no-build --fresh-install`을 사용합니다. 최초 migration 때만 발행되는 `pending_fresh`, 독립 조회한 `--target-id=…`, 비어 있는 업무 테이블을 모두 요구합니다. 기존 설치·빈 Valkey·미해결 시도의 재시작은 신규 초기화 근거가 아닙니다.
6. 이미 `imported`/`fresh`인 DB의 일반 재배포는 source 옵션 없이 영수증만 검사하며 구 원본·이관 암호를 읽지 않습니다. `--app-only`와 `--resume-activation`도 완료 영수증을 요구하며 migration/import 대용이 아닙니다. `--infra-only`는 봇과 이관기를 기동하지 않습니다.
7. 원본 run_id·대상 UUID·권한 불일치, 영수증 누락, COMMIT 또는 컨테이너 종료 응답 유실이면 **두 writer 모두 기동하지 않습니다**. `valkey-import.pending`에는 후보 이미지·대상 UUID·원본 선택만 기록합니다. 이 파일이나 `installed-app.pending/transition`이 있으면 자동 재실행하지 않습니다. 이미 DB에 영수증이 생겼어도 호스트 단계가 미확정이면 기동하지 말고 실제 프로세스·mask, 원본 run_id와 쓰기 차단, 대상 UUID·영수증·원본 볼륨을 독립 대조합니다. 기존 영수증을 수정하거나 재생하지 않습니다. 원본 AOF·볼륨은 보존하며, AOF 해제와 이관 ACL 회수는 수용 이후 별도 작업입니다.

`--no-build --installed-app-only`는 기존의 보호된 direct 설정·자격·환경 파일·인프라가 이미 후보와 **동일한** 경우에만 사용할 수 있습니다. 옛 `chatbotgo`를 후보 `chatbotgo-cache`로 바꾸거나 Sentinel→direct로 바꾸는 최초 운영 전환은 full 경로를 사용합니다. 보호 입력을 바꾼 뒤 installed-app-only 검사를 통과시키려 하지 마십시오. 보호 입력 변경이 없는 리허설에서는 검증한 incumbent image로 정지 전후 원장 지문을 대조하고, writer mask 후 기존 migrator 자격으로 migration과 후보 검증을 수행한 뒤 같은 원본·영수증 검사로 이관합니다. 이미 전환된 설치의 앱 교체에는 원본 옵션이 필요하지 않습니다.

`sudo ./scripts/chatbotgo-redeploy.sh --no-build --app-only`는 bot만 교체합니다. 기존 revision과 후보 사이의 migration SQL·실행 코드가 같고 PostgreSQL이 healthy여야 합니다. PostgreSQL 원본·host 값, unit·HBA 설정이 실행 중 설정 identity와 다르거나 runtime pool 합계가 연결 예산을 넘으면 설치·writer 정지 전에 거절합니다. role 재설정·infra 재기동·migration 없이 transport/provider preflight → writer drain → 현재 runtime 인증 → bot 재생성을 수행합니다. `--infra-only`는 배포된 writer가 없는 새 호스트 또는 mask된 restore 준비 상태에서만 허용하며, transport preflight → writer mask/정지 확인 → PostgreSQL·role 정합 → runtime 인증까지만 수행합니다. migration과 bot 기동은 하지 않습니다. `--pg-major-upgrade`는 PostgreSQL 18 클러스터를 새 `chat-bot-go-kakao_pgdata19` 볼륨의 19 클러스터로 옮깁니다. 설치 전에 기존 배포와 복구점이 될 설치된 Quadlet unit, 활성 18 서버와 방화벽 unit, 다른 볼륨의 원본, 새 볼륨 부재, DB 크기 세 배 이상의 여유 공간, init-db 밖 역할이 비특권인지 확인합니다. 사전 검사를 통과하면 `/var/lib/chat-bot-go-kakao/.pg-major.pending`을 기록하고 writer를 정지합니다. 18 서버의 `pg_dump`(custom)와 역할·ACL·스키마·시퀀스·행 지문은 `/var/lib/chat-bot-go-kakao/pg-major/<UTC 시각>/`(0700, 파일 0600)에 저장하고 18을 정지합니다. 새 PostgreSQL의 init-db와 role 정합·PG19 계약 뒤 init-db 밖 역할·역할 설정·DB 설정·DB 권한을 옮기고 `pg_restore --single-transaction --exit-on-error`로 복원합니다. 복원이 원본의 GRANT를 다시 적용하므로 runtime 로그인을 다시 막고 role 정합을 한 번 더 실행해, 복원된 멤버십과 CREATE 권한을 검사한 뒤에만 `LOGIN`을 엽니다. 지문이 같을 때만 설치를 확정하고 표식을 지운 뒤 migration·bot 순서를 잇습니다. 확정 전 실패는 PostgreSQL을 정지하고 이전 unit과 host 값을 되돌리며, bot은 mask된 채로 두고 표식을 남깁니다. PostgreSQL 컨테이너 정지, 이전 unit 복원, bot의 영구 mask·비활성·컨테이너 부재 중 하나라도 확인하지 못하면 재개 안내 없이 복구 미확인으로 보고합니다. 표식이 있으면 모든 모드가 거부합니다. 이전 볼륨과 dump는 자동으로 지우지 않습니다. 기존 배포에 새 볼륨이 없으면 일반 재배포는 `ALLOW_PG_IMAGE_SWAP=1`이어도 writer 정지 전에 거부합니다.

**이전 기준선 전환 기록:** v12.1.0 → v13.0.1에서는 별도로 준비한 깨끗한 후보 릴리스 checkout의 `--no-build --installed-app-only`로 원장을 변경하지 않고 교체했습니다. 아래 설치 보호·작업 소유권 검사는 현재도 적용됩니다. Valkey 상태 승계가 필요한 릴리스의 순서와 예외는 위 절을 따릅니다.

운영자는 `sudo` 전에 후보 coordinator의 게시 출처를 확인합니다. 후보는 신뢰할 수 있는 위치에 준비한 root 소유·타 사용자 쓰기 불가의 독립 clone이며, 외부 worktree·object alternates·config include 없이 공식 annotated tag의 detached HEAD여야 합니다. 기존 서비스 사용자 소유 checkout의 `.git`을 후보에 복사하거나 그 위치에서 root로 Git·hook·filter·스크립트를 실행하지 않습니다. 선행 SHA는 기존 `.git/HEAD`의 고정된 바이트와 실행 OCI에서 읽고, ancestry·VERSION·UTC·보호 blob은 **후보의 신뢰된 object store**에서 검증합니다. 설치 Quadlet은 원본 drop-in symlink를 역참조한 root 소유 0644 일반 파일이 정상입니다. 링크로 되돌리지 않고 원본 target 바이트와 비교합니다. runtime 인증 검사도 검증한 선행 blob을 기존 PostgreSQL 컨테이너에 stdin으로 전달합니다.

1. 후보의 VERSION·SHA·UTC·플랫폼을 OCI에, 보호 blob·unit·상위 MCS 정책·실행 중 mount와 서비스 세대를 기존 설치에 대조합니다. Podman bridge ID뿐 아니라 호스트 인터페이스·gateway/subnet·`chatbotgo-network.service` invocation, PostgreSQL·writer의 실제 연결 ID와 host veth가 같은 bridge의 포트인지 확인합니다. 권한이 분리된 후보 검사는 설치된 MCS level·네트워크 ID에 고정합니다.
2. `/app/db-migrate --verify`는 승인된 입력과 동일한 기존 secret으로 직접 `chatbot_migrator@postgres:5432/chatbot`에 연결해 정확한 head와 실제 스키마·권한을 검사합니다. v12.1.0의 기대값은 `legacy` 52행입니다. 빈 DB, 부분·혼합·손상 원장, 미적용 suffix는 writer 정지 전에 거절합니다. 후보 runtime 자격의 실제 인증·TLS, provider·프로필까지 통과해야 합니다. 정지 뒤 같은 후보와 자격으로 다시 검사해 계보·행수·적용 시각을 포함한 원장 지문이 그대로인지 확인합니다. role·비밀·기존 Quadlet·보간 env는 교체하지 않습니다.
3. 정지 전 writer에만 영구 service drop-in을 추가하고 manager를 reload합니다. `Restart=no`, 빈 `RestartForceExitStatus`, 현재 부팅에서 배포자의 살아 있는 flock과 일회용 허가가 필요한 `ExecCondition` 때문에 수용 전에는 재부팅이나 실패가 새 writer를 자동으로 띄우지 않습니다. stop 확인 후 앱 이미지만 원자적으로 게시하며, 별도로 준비한 후보 상태는 보존합니다. 실제 start job·permit invocation·OCI·CID·Go 1.27.4/PGO/모듈·`/health`·`/ready`·인증된 loaded profile·worker 집합·`NRestarts=0`·보호 인프라가 모두 일치해야 수용 증거를 기록합니다. 그 뒤에만 자기 drop-in을 제거하고 manager를 reload해 원래 `Restart=always`와 같은 실행 세대를 확인합니다. PostgreSQL·방화벽의 재기동은 없습니다.
4. `installed-app-<후보 SHA>/`에 직전 state·이미지·checkout·프로필과 단계별 증거가 남습니다. `installed-app.pending` 또는 `installed-app.transition`은 미해결 전환입니다. 같은 시도를 다시 내거나 다른 모드로 우회하지 않습니다. 실패 시 원래 종료 코드·job·invocation·CID·실제 unit 상태를 읽습니다. **systemd는 여러 start를 같은 job에 병합할 수 있습니다.** job·image·CID가 일치해도 단독 소유를 뜻하지 않으므로 기동 요청 이후에는 보상 mask/stop·자동 재시도·롤백을 하지 않습니다. 실행 여부가 불명하면 `outcome_unknown`으로 보존합니다. 이 경로는 migration invocation을 만들지 않으므로 resume 대상도 아닙니다.

직접 migration은 성공했지만 그다음 bot 기동이 실패해 컨테이너가 없는 경우에는 `--app-only`를 사용하지 않습니다. 같은 부팅에서 성공한 마지막 `chatbotgo-db-migrate.service`의 systemd invocation ID와 그때 사용한 불변 이미지, 현재 DB의 정확한 계보(기존 52개 또는 신규 baseline 한 개)·필수 스키마·함수·권한·DB timeout을 같은 읽기 전용 snapshot에서 확인합니다. 복구 전 PostgreSQL의 실행 세대와 설정, 기존 worker profile과 마운트, 이전 복구 입력이 그대로인지 확인합니다. 패키징만 수정한 경우에는 kapu에서 실제 운영 UID/GID로 이미지 속 공개 설정 파일을 읽고 성공한 migration 후보와 세 바이너리의 바이트를 비교합니다.

승인 후 `sudo ./scripts/chatbotgo-redeploy.sh --no-build --resume-activation <invocation-id>`로 봇 기동만 재개합니다. 직접 migration·role 정합·비밀 교체·인프라 재기동은 하지 않습니다. 조건을 증명하지 못하면 차단 상태를 유지하고, 기동 시도 뒤 실패하면 기존 절차로 봇을 다시 차단합니다. 정상 종료 뒤에도 `/health`·`/ready`·인증된 loaded profile·실행 이미지·`NRestarts`를 확인한 후에만 서비스 복구로 판정합니다.

`quadlet.env`가 없으면 helper는 systemd 조회 성공과 bot 컨테이너 부재를 먼저 확인합니다. 기존 unit이나 컨테이너가 남았거나 조회 결과가 불명이면 첫 설치로 판단하지 않습니다. 최초 mask 직전에는 보호된 `.fresh-install.pending`에 후보 이미지 ID를 기록하고 상태 파일 게시 후 제거합니다. 그 사이 중단된 설치는 같은 후보의 기록과 컨테이너 부재를 재확인한 경우에만 재개하므로, 기존 설치의 상태 유실을 신규 설치로 바꾸지 않습니다.

The production metrics listener binds inside the container and requires a bearer token of at least 32 bytes. By default, the redeploy helper renders `CHATBOTGO_METRICS_AUTH_TOKEN_FILE=/run/chatbotgo/certs/metrics-auth-token` into the bot env; health and readiness endpoints remain on their existing listeners and do not use this token.

`cmd/bot` requires `/run/chatbotgo/worker-profile/stack-worker-profile.json`. The runtime drop-in binds only the dedicated host directory `/etc/stack-secrets/chatbotgo/worker-profile`, read-only; podman refuses to create the container when the source is missing. Atomic replacement of the file is visible through this directory mount; the running process still loads it only at startup. The redeploy script validates the exact candidate image/profile before stopping the bot. Credentials retain their separate certs/secrets/vertex mounts; the bot never receives the migrator directory or the whole secret root.

AI 설정은 [직접 API 일괄 전환](../README.md#직접-api-설정-일괄-전환) 계약을 따릅니다. `CLIPROXY_*`와 `CHAT_PROVIDER=cliproxy`를 새 바이너리와 함께 사용할 수 없으며 자동 변환·호환 경로는 없습니다. OpenAI 답변 또는 활성 draw에는 `OPENAI_API_KEY[_FILE]`, DeepSeek 답변에는 별도의 `DEEPSEEK_API_KEY[_FILE]`가 필요합니다. native-only·draw 비활성은 이 두 키를 요구하지 않습니다.

재배포 preflight는 검증된 immutable 후보 이미지의 `/app/chat-bot --check-ai-providers`를 기존 bot 중지·인프라 변경 전에 실행합니다. bot unit과 같은 순서의 env(`bot.env` → 이번 배포의 후보 `bot-interpolated.env.candidate` → 고정 `Environment=` 순으로 우선. bot의 `bot-interpolated.env`는 writer 정지 뒤 교체)와 컨테이너의 secret mount를 `config.LoadBot()`으로 읽으며, canonical worker profile의 draw 활성 상태에 따라 필요한 공급자의 공식 HTTPS models endpoint만 인증 검사합니다. 호스트에서 Go 소스를 컴파일하거나 모듈을 내려받지 않으므로 `--no-build`는 이미지 내부 바이너리로 검증합니다. 기존 이미지 provenance 검사의 `go version -m`용 Go 도구는 계속 필요합니다.

공급자별 요청 제한은 전체 5초, 연결·TLS handshake 각각 2초이며 재시도나 redirect는 허용하지 않습니다. 인증 실패 시 응답 본문·키를 출력하지 않고 배포를 중단합니다. 이 검사는 생성·편집 모델의 가용성과 비용을 검증하지 않습니다. 운영 키·모델·환경변수 전환과 배포는 별도 승인 대상입니다.

2026-10-23 09:58 KST에 kt032를 `f07ca6c7d54e20f90084aca9548f01acfcdadd9b`의 `release-f07ca6c7d54e-r1` 이미지로 전환했습니다. 기존 eMudhra CA 차단 bundle·실행 설정을 보존한 amd64 후보를 kapu에서 빌드·검증하고 전송했으며 원격 빌드는 없었습니다. 승인된 `common.env`·`bot.env` 이관 후 후보의 공식 OpenAI models 인증, H3 health/readiness, 인증된 `/ready/runtime`, metrics의 무인증 401·인증 200, 기존 worker profile hash 일치를 확인했습니다. 실행 환경의 `CLIPROXY_*`는 0개이며 일반 답변의 Vertex 모델과 그림 모델·timeout·프로필은 바꾸지 않았습니다. PostgreSQL·Valkey는 기존 보안 이미지를 유지했고 재생성되지 않았습니다. 유료 생성·메시지 발송 스모크는 하지 않았습니다.

당시 공유 infra 설정의 immutable ID를 유지하기 위해 배포 호출에는 정본 `POSTGRES_IMAGE=iris-stack-postgres:18.6-gosu-abfbf36aa6e8db5967697d0a8bca82d3c2c9c2b8`를 명시했습니다. 이 태그가 실행 중인 보안 이미지와 같은 ID임을 먼저 확인했고, helper의 provenance·전환 검사가 이를 다시 검증했습니다. `ALLOW_PG_IMAGE_SWAP`은 사용하지 않았습니다.

첫 직접 API 전환 당시의 직전 복구 이미지는 CA 차단을 포함한 `release-c25aee241d97-r2`였습니다. 아래 후속 배포 후 현재·직전 두 release만 남기는 보존 정책에 따라 해당 태그를 양 호스트에서 제거했습니다. 더 오래된 proxy 기반 바이너리를 복구하려면 검증된 이미지 재준비, 전용 proxy의 명시적 재활성화, 구형 AI 설정 이름·키 파일 참조 복원을 함께 승인받아야 합니다. 비밀값 없는 이전 설정 자료는 kapu의 `/home/kapu/work/releases/chatbotgo-direct-ai-f07ca6c7d54e/rollback-ai-settings.json`에 보존했습니다. 이미지나 구 설정만 되돌려서는 복구되지 않습니다.

### 전용 CLIProxy 퇴역 — 2026-10-23

제공된 `local://dedicated-proxy-retirement-results.json`과 `local://proxy-retirement-consumer-health.json`의 완료 기록에 따르면 kapu·kt032 양쪽의 `cliproxy-chatbotgo-compose.service`는 disabled·inactive(dead)이며, 전용 컨테이너와 8788 listener는 각각 0개입니다. 전용 bind 데이터·설정·이미지·launcher는 복구용으로 보존했습니다. kapu의 공유 8787과 공개 API는 그대로 유지하며, 다른 봇 컨테이너는 재생성하지 않았습니다. 제공된 후속 상태 기록은 ChatBotGo·TwentyQ의 healthy 및 health/readiness 성공, Hololive 내부 readiness 성공, 공유 공개 API health `ok`를 보고합니다. 이는 기존 관측 기록이며 이 문서 수정에서 다시 조회하거나 유료 생성·메시지 발송을 한 결과가 아닙니다.

2026-10-23 13:29 KST에 후속 정리 revision `a4efff5edf9cffe9722a9a04a2b36f9d1f3c7a75`를 kt032에 배포했습니다. 영상 full-static 초안은 폐기했고 기존 정책을 유지하며 실패 안내 문구·grounding 테스트 fixture만 독립적으로 반영했습니다. kapu의 전체 게시 게이트(PostgreSQL 통합·generation 포함 race·lint·NilAway·취약점 검사)와 실제 메시지 로더 스모크를 통과한 소스로 이미지를 만들었습니다. 기존 CA bundle·런타임 설정·source layer 보존과 이미지 안 메시지 파일 일치를 확인한 뒤 원격 no-build helper로 적용했습니다.

배포 후 실제 H3 health/readiness, 무인증 `/ready/runtime`의 401과 관리자 인증 성공, 배포된 메시지 로더, metrics의 무인증 401·인증 200, loaded/source worker profile hash 일치를 확인했습니다. 기존 모델·timeout·프로필과 CA 차단을 유지했으며 PostgreSQL·Valkey는 재생성하지 않았습니다. 기동 이후 새 오류는 관측되지 않았고 유료 생성·메시지 발송은 하지 않았습니다.

현재 `release-a4efff5edf9c-r1`과 직전 `release-f07ca6c7d54e-r1`을 양 호스트에 보존합니다. 즉시 롤백은 `f07ca6c7d54e` checkout·이미지와 현재 직접 API 설정을 사용하므로 전용 proxy 재기동이 필요하지 않습니다. 운영 코드나 실패 경로의 신규 fallback은 없습니다.

Use repository scripts for operational restarts:

```bash
sudo ./scripts/chatbotgo-redeploy.sh
```

For read-only status, use the unit and container names:

```bash
systemctl status chatbotgo-postgres.service chatbotgo-bot.service
sudo podman ps --filter name=chatbotgo
```

## Prepared database and cache policy (not deployed)

These source changes do **not** authorize production migration, sync, recreation, HBA reload or policy activation. The normal redeploy command will activate the prepared infrastructure flags and run new migrations; do not run it against production until the prerequisites below are approved. Keep the previous image, Quadlet units and compatible profile as one rollback unit.

### Runtime database connection

- 운영 runtime `DATABASE_URL`과 `DATABASE_MIGRATION_URL`은 모두 `postgres:5432`에 직접 연결하며 role로 구분합니다(`chatbot_runtime`, `chatbot_migrator`). routing override·multi-host·keyword DSN은 배포 정책상 거절합니다. 두 경로 모두 `sslmode=verify-full`과 `/run/chatbotgo/certs/iris-ca.pem`을 사용합니다. DB capacity 값과 runtime URL의 실제 소유 파일은 `bot.env`이며 common.env 또는 호스트 shell 값은 그 값을 덮지 않습니다.
- PostgreSQL HBA는 runtime SCRAM을 `chatbotgo.network`(`172.24.0.0/16`)에서만 허용합니다. 앱은 pgx `cache_statement`와 startup `statement_timeout`(10s)·`idle_in_transaction_session_timeout`·`lock_timeout`을 backend 세션에 직접 적용합니다. 일반 acquire 5s 외의 별도 대기열은 없습니다.
- 전체 배포·최초 설치 모두 transport/provider preflight → writer drain/정지 확인 → 이전 내부 PgBouncer가 남아 있으면 정지 확인 → PostgreSQL 준비·기존 init script의 role 정합 → 실제 runtime 인증 → 직접 migration → 위의 Valkey 상태 이관/DB 영수증 확인 → 봇 재생성 순서입니다. 같은 비밀번호 bootstrap도 SCRAM salt를 바꾸므로 role을 재설정하기 전에 `chatbot_runtime`을 `NOLOGIN`으로 막고 남은 세션이 없는지 `pg_stat_activity`로 확인합니다. 세션이 남아 있으면 자격 변경과 migration 전에 멈추며, role은 다음 재배포의 init script가 `LOGIN`으로 되돌릴 때까지 로그인할 수 없습니다. init script는 멤버십·CREATE 권한 검사와 GRANT가 모두 끝난 뒤에만 `LOGIN`을 주므로, 검사에서 거절된 role도 `NOLOGIN`으로 남습니다.
- writer 정지 뒤 실패하면 자동 rollback·migration 재시도를 하지 않습니다. bot unmask·기동·최종 health/image 검증 실패에도 writer를 다시 mask·정지합니다. Podman 조회 오류는 컨테이너 부재로 취급하지 않으며, mask·정지를 확인하지 못하면 원래 실패 코드를 유지하고 `writer hold is unconfirmed`를 보고합니다. 이때 실제 unit·container 상태를 확인하기 전에는 복구를 진행하지 마십시오. 직전 unit·state/image·보간 env는 `.rollback`으로 보존합니다. writer를 정지한 배포는 활성화를 마칠 때까지 `/var/lib/chat-bot-go-kakao/.activation.pending`을 남기고, 이 표식이 있는 재시도만 기존 `.rollback`을 유지합니다. 운영자가 미리 mask한 경우처럼 표식이 없으면 지금 설치된 세대가 새 `.rollback`이 됩니다. 외부 worker profile, 인증서와 비밀, 이전 PostgreSQL HBA/checkout은 승인된 운영 복구점으로 별도 보존해야 합니다. endpoint/HBA와 호환 image/profile을 함께 되돌리는 운영 결정 없이 구 bot만 재시작하면 안 됩니다. 검증 완료 뒤의 로그 추적 중단은 writer를 정지하지 않습니다.
- 내부 PgBouncer를 쓰던 설치의 전환은 Quadlet unit이 바뀌므로 `--app-only`·`--installed-app-only`로는 할 수 없고 전체 재배포가 필요합니다. 재배포 전에 운영자가 `systemctl mask --now chatbotgo-bot.service`로 구 봇을 멈추고 재부팅해도 기동하지 않게 한 뒤, `/etc/stack-secrets/chatbotgo/bot.env`를 백업하고 `DATABASE_URL`을 `postgres:5432`로 바꿔야 합니다. 구 HBA는 풀러 주소에서만 runtime 인증을 허용하므로, 봇이 다시 기동할 수 있는 채로 파일을 바꾸면 재시작이나 재부팅 때 접속이 거부됩니다. helper는 내부 PgBouncer 컨테이너나 서비스, 설치된 `chatbotgo-pgbouncer.container`가 남아 있는 동안 봇이 영구 mask(`--runtime` 아님)되어 멈춰 있지 않거나 봇 컨테이너가 남아 있거나 URL이 직접 연결이 아니면 writer 정지 전에 거절합니다. 이 단계에서 거절되면 백업한 `bot.env`를 되돌리고 `systemctl unmask chatbotgo-bot.service` 뒤 봇을 시작합니다. 남은 `/var/lib/chat-bot-go-kakao/pgbouncer*`, `/etc/stack-secrets/chatbotgo/pgbouncer`, 데이터베이스 `chatbot_auth`, role `chatbot_pgbouncer_auth`는 helper가 지우지 않습니다. 정리는 별도 승인 후 운영자가 수행합니다.

### Worker-profile path migration (W-17)

Before using this unit layout, the secrets owner must prepare the following approved move, not copy credentials into a new tree:

- Master: `/home/kapu/work/stack-secrets/hosts/hololive-seoul/chatbotgo/stack-worker-profile.json` → `chatbotgo/worker-profile/stack-worker-profile.json` under the same host master.
- Host: `/etc/stack-secrets/chatbotgo/worker-profile/stack-worker-profile.json`; container: `/run/chatbotgo/worker-profile/stack-worker-profile.json`.
- In `/home/kapu/work/stack-secrets/hosts/hololive-seoul/manifest`, replace the old file row with the new relative file path and add the `chatbotgo/worker-profile` directory row. Prepared metadata is directory `0750 root:chatbotgo-runtime`, file `0640 root:chatbotgo-runtime`; encode the verified numeric runtime group GID in the manifest's `<mode> <uid> <gid> <relative-path>` format. Do not guess a GID or change existing credential rows. The wrapper already resolves this runtime group.
- This directory contains only the profile, not env files, credentials, symlinks to credentials, or private keys. Preserve the directory inode when atomically replacing its profile file. Separately approve master/manifest edits and scoped sync; none were performed here.
- Validate the selected image with the new path and a compatible profile, and rehearse atomic file replacement in a disposable bind mount. Rollback must select the prior compatible image/profile/layout together; an old image alone is insufficient. Remove the obsolete source/manifest path only as part of the approved paired cutover.

### PostgreSQL transport and session policy (D-03/D-06/D-07/D-14)

- Redeploy invokes `/app/db-migrate --check-database-transport runtime` with bot mounts and `--check-database-transport migration` with migrator mounts before stopping the writer or starting infrastructure, including first installation. These parse actual credentials and TLS/CA without connecting. Both require `postgres:5432`, database `chatbot` and the role of the selected credential (`chatbot_runtime` or `chatbot_migrator`); routing overrides are rejected without printing DSNs. After PostgreSQL configuration and role reconciliation, and before migration, the one-shot `chatbotgo-db-runtime-check` runs `/app/db-migrate --verify-installed-runtime` with the bot's `bot.env`, rendered env, CA mount and `chatbotgo.network`, so a stale password or wrong database in `DATABASE_URL` stops the deployment with the writer still stopped.
- Both credentials explicitly select `sslmode=verify-full` and the approved CA. Real SAN validation for `postgres` and exporter TLS remain activation prerequisites.
- PostgreSQL HBA preserves admin/nightly sockets and direct migrator/exporter policy. Runtime SCRAM is accepted only from `chatbotgo.network` (`172.24.0.0/16`). Existing `01-init-chatbot-roles.sh` owns role setup, not application migrations. Preserve an authorized admin socket recovery session during cutover.
- Migration **0046_database_idle_transaction_timeout.sql** sets the dynamically quoted current database's `idle_in_transaction_session_timeout=5min` as owner. This is a backstop for **new sessions**; refresh pools after approved migration. Runtime statement timeout and migrator command/advisory/session budgets remain independent; no new global lock timeout is introduced.
- Server command flags prepare TCP keepalive **60s/10s/6**. No `tcp_user_timeout`, WAL, logging or work_mem change is included. Recreation affects all clients and requires separate approval.
- The Quadlet units provide `PGAPPNAME=chatbotgo-bot` and `chatbotgo-migrator`. DSN application-name overrides must not erase those identities; per-pool metadata/quota attribution belongs to the runtime pool configuration. Exporter/nightly identities remain with their existing external owners. `application_name` does not split pg_stat_statements query identities.

### Connection budget (D-08)

`max_connections=40`, superuser reserve 3, ordinary slots 37을 유지합니다. 기본 metadata **8** + quota **4** = 앱 직접 연결 **12**; runtime check **1**, migrator **1**, exporter **2**, nightly **2**, transient health **1**까지 총 **19**, 일반 여유 **18**입니다. helper는 실제 `bot.env`의 두 정수(기본 8/4, 각각 2~28)를 읽어, app 외 7개와 일반 정비 여유 최소 1개를 보존하도록 합계가 29 이하일 때만 허용합니다. `--installed-app-only`도 같은 검사를 먼저 거치고, 봇 설정 검증도 합계 29 초과를 거절하므로 systemd 재시작으로 바뀐 `bot.env`가 풀을 열지 못합니다. 앱의 두 control 예약은 그대로이며 자동 증설은 없습니다. 원격 관측치나 운영 적용 결과가 아닌 소스 용량 정책입니다.

Measured before the change (Prometheus): over 7 days including the kt032 period, total connections peaked at 12 with at most 1 active; over the last day, pool `empty_acquires` stayed at or below 0.14% of acquires with no canceled acquires. Pool sizes stay at 8/4 because the metadata pool reached its cap during bursts. Worker count is not a valid pool-size equation.

Container memory is 512m with shared_buffers 128MB: the database was 48MiB and the working set peaked at 128MiB. The memory limit counts shared buffers, backends and page cache together. Do not treat work_mem as a per-connection cap; review per-operation sort/hash/parallel-worker memory plus backend and maintenance overhead before raising work_mem or connections.

### Valkey 메모리 정책과 과거 HA 관측

아래는 구 상태 그룹의 측정과 HA 시험 기록입니다. 현재 전환의 수용 조건은 위의 CBGK 전용 primary 확인·상태 승계·영수증 확인입니다. 측정 기록만으로 AOF를 끄거나 복구 볼륨을 폐기할 수 없습니다.

Before rollout, retain dated evidence covering representative peaks and TTL/retry cycles: used_memory/peak/dataset/overhead, used_memory_rss and fragmentation, client/output buffers, key count and expiration rates, evicted_keys, rejected/OOM commands, container memory peak/OOM/restarts, workload/concurrency and collection coverage. Demonstrate that these fit both caps with a reviewed reserve; do not blindly raise either cap. Prove existing-stack alert coverage for memory-to-maxmemory **and** container/RSS headroom, absent/stale exporter data and OOM/write errors, with owner, labels, thresholds, pending duration, delivery route and a delivered test alert recorded. Alert deployment/coverage evidence is a rollout prerequisite, not claimed by this repository.

**Activation blocked — 2026-10-18 supplied parent inspection:** Prometheus queries for `redis_memory_used_bytes`, max-memory and RSS metrics, and the 30-day `evicted_keys` window returned empty vectors. A bounded existing-rule search found `HostOOMKilled` but no Redis/Valkey memory/noeviction alert owner. Empty vectors do not prove low memory usage or zero eviction; a host OOM alert does not prove advance warning or write-failure coverage. Establish actual target coverage and the memory/alert evidence above before activation. This evidence was supplied by the coordinating inspection; no production probe was run by this source change.

Local preparation now includes the bounded in-process numeric sampler and existing-stack Prometheus/Grafana rules. A real 4MiB Valkey smoke verified OOM write rejection without losing the existing coordination lease, RESP3 INFO handling, HTTP metric omission on a 2s query timeout, recovery, and sampler-before-client shutdown. The 17 source and generated-query PromQL timelines cover thresholds, initial positive counters, resets, observation outages and recovery; generated healthy samples are explicit zeroes. This is not production peak/RSS headroom evidence, a live Grafana evaluation, or a delivered alert. Those activation prerequisites remain.

한도에서는 조정 상태를 퇴거시키지 않고 새 쓰기가 실패할 수 있습니다. 격리 native Valkey에서 OOM과 기존 marker 보존, AOF rewrite 오류·공간 부족 쓰기 오류의 `1 0` 관측, 공간 회복 후 같은 프로세스의 `1 1`·쓰기 재개를 확인했습니다. HA fixture는 replica 부족의 `NOREPLICAS`, 실제 failover·알림 유실 후 재조회, AOF cold start의 값·TTL·역할 보존을 검증했습니다. 운영 peak/알림 전달 수용은 별개이며 PING만으로 쓰기 가능성을 판정하지 않습니다. eviction fallback이나 결과 불명 쓰기의 재시도는 추가하지 않습니다.

### Historical pricing and index retirement (D-24)

Analytics SQL bounds each model's price at the next `since` (inclusive start, exclusive end); the Go estimator selects the latest effective price without sorting/copying the table per observation. Persisted cost/version remain immutable; only eligible unpriced historical rows are estimated. Tests cover version boundaries, reversed price order, other models, unchanged saved receipts, overflow/search-partial cases and equal observation counts across summary/series/groups.

Migration **0047_drop_mention_digest_active_return.sql** is a standalone `DROP INDEX CONCURRENTLY IF EXISTS public.idx_mention_digest_claims_active_return`; applied migration history remains unchanged. Guarded audit evidence supplied to this work identifies it as nonunique, valid and zero-scan over a long statistics window. The new migration is local preparation only, not a live drop authorization. Reconfirm dependencies/workload window and retain a reviewed recreation definition before any later approved operational drop.

Historical spill evidence uses `$1::jsonb`; current owner SQL uses `$4::jsonb`. Their source/build attribution remains unresolved. Measure corrected current SQL with synthetic representative binds using EXPLAIN (ANALYZE, BUFFERS, SETTINGS) before considering transaction-local work_mem; no speculative memory setting is included.

### Verification handoff

Local integration exercised the affected and full Go race suites with owned PostgreSQL, real runtime/migrator/exporter verify-full authentication, rejected plaintext/other-role/replication connections, admin/nightly socket access, and owner-applied migration 0046 with a fresh runtime session reporting 5min. Actual runtime pools exposed distinct application names and acquired/released transitions over HTTP. Synthetic Compose/deploy fixtures, current profile CLI, capped Valkey recovery and alert-expression timelines also passed. These results do not authorize production cutover or replace the production memory, alert-delivery and release/pin prerequisites above.
