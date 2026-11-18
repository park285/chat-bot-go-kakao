#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
BUILD_IMAGE=1
BUILD_NO_CACHE=0
FOLLOW_LOGS=0
APP_ONLY=0
INFRA_ONLY=0
export CHATBOTGO_COMMON_ENV_FILE="${CHATBOTGO_COMMON_ENV_FILE:-/etc/stack-secrets/chatbotgo/common.env}"
export CHATBOTGO_IMAGE_REF="${CHATBOTGO_IMAGE_REF:-localhost/chat-bot-go-kakao-chatbotgo-bot:local}"
CHATBOTGO_EFFECTIVE_REQUIRED_KEYS=(DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN)

. "$ROOT_DIR/scripts/lib/chatbotgo-runtime-env.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-build-metadata.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-image-candidate.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-quadlet.sh"

usage() {
  cat <<'USAGE'
Usage: sudo scripts/chatbotgo-redeploy.sh [options]

rootful Podman + Quadlet(/etc/containers/systemd/chat-bot-go-kakao) 배포다.
순서: candidate provenance·platform 검증 → Quadlet 설치 → DB transport·AI 사전 검사 → bot 정지
→ postgres healthy·롤 정합·PG18 계약 → migration → bot 재생성·이미지 확인.

Options:
  --no-build       기존 이미지(localhost/chat-bot-go-kakao-chatbotgo-bot:local)를 재사용
  --app-only       검증된 기존 postgres/schema를 유지하고 bot만 교체(--no-build 필수)
  --infra-only     Quadlet 설치와 postgres 기동·롤 정합·PG18 계약까지만 하고 bot은 건드리지 않음
                   (새 호스트에서 restore 전에 빈 DB를 준비할 때 사용)
  --no-cache       layer cache 없이 이미지 재빌드
  --follow-logs    배포 성공 후 bot journal follow
  -h, --help       도움말

기동 대기는 각 unit의 TimeoutStartSec과 Notify=healthy가 정한다.
USAGE
}

require_command() {
  local cmd="$1"
  if ! command -v "$cmd" >/dev/null 2>&1; then
    echo "[chatbotgo-redeploy] required command not found: $cmd" >&2
    exit 1
  fi
}

# rootful podman·systemd·/etc/stack-secrets 읽기가 모두 root를 요구한다. 권한 상승 대체 경로는 두지 않는다.
require_root() {
  if [[ "$(id -u)" != 0 ]]; then
    echo "[chatbotgo-redeploy] run as root (sudo); rootful Podman and system units require it" >&2
    exit 1
  fi
}

ensure_runtime_user_env() {
  CHATBOTGO_UID="${CHATBOTGO_UID:-$(chatbotgo_runtime_user_id)}"
  CHATBOTGO_GID="${CHATBOTGO_GID:-$(chatbotgo_runtime_group_id)}"

  if [[ ! "$CHATBOTGO_UID" =~ ^[1-9][0-9]*$ || ! "$CHATBOTGO_GID" =~ ^[1-9][0-9]*$ ]]; then
    echo "[chatbotgo-redeploy] refusing to run containers as root; set CHATBOTGO_UID/GID to a non-root runtime identity" >&2
    exit 1
  fi

  # 기존 로그 디렉터리·파일의 소유는 바꾸지 않고, 없을 때만 runtime identity 소유로 만든다.
  # -Z: 새로 만든 항목은 부모 label(usr_t)을 이어받아 container_t가 쓰지 못하므로, 정책의 기본 label
  # (hololive-seoul.conf CONTAINER_RW_PATHS의 container_file_t)로 만든다. SELinux가 꺼진 호스트에서는 무시된다.
  [[ -d "$ROOT_DIR/logs" ]] || install -Z -d -o "$CHATBOTGO_UID" -g "$CHATBOTGO_GID" -- "$ROOT_DIR/logs"
  [[ -e "$ROOT_DIR/logs/bot-chatbotgo.log" ]] ||
    install -Z -m 0644 -o "$CHATBOTGO_UID" -g "$CHATBOTGO_GID" /dev/null "$ROOT_DIR/logs/bot-chatbotgo.log"
}

# common.env inventory와 다른 주소를 shell에서 주면 거부한다(compose wrapper가 하던 검사).
resolve_inventory_addresses() {
  local canonical_bind canonical_peer

  canonical_bind="$(read_env_assignment_from_files TAILSCALE_BIND_IP "$CHATBOTGO_COMMON_ENV_FILE" || true)"
  canonical_peer="$(read_env_assignment_from_files IRIS_PEER_IPV4 "$CHATBOTGO_COMMON_ENV_FILE" || true)"
  if ! TAILSCALE_BIND_IP="$(chatbotgo_select_inventory_ipv4 "${TAILSCALE_BIND_IP:-}" "$canonical_bind")"; then
    echo "[chatbotgo-redeploy] TAILSCALE_BIND_IP must equal the common.env inventory" >&2
    exit 1
  fi
  if ! IRIS_PEER_IPV4="$(chatbotgo_select_inventory_ipv4 "${IRIS_PEER_IPV4:-}" "$canonical_peer")"; then
    echo "[chatbotgo-redeploy] IRIS_PEER_IPV4 must equal the common.env inventory" >&2
    exit 1
  fi
}

log_step() {
  printf '\n[chatbotgo-redeploy] %s\n' "$1"
}

run_postgres18_runtime_contract() {
  local contract_sql="$ROOT_DIR/scripts/db/maintenance/pg18-runtime-contract.sql"

  if [[ ! -f "$contract_sql" || -L "$contract_sql" ]]; then
    echo "[chatbotgo-redeploy] PostgreSQL 18 runtime contract must be a checked-in regular file: $contract_sql" >&2
    return 1
  fi

  # dbname을 컨테이너의 POSTGRES_DB에서 읽는다. 계약의 pg_extension 검사는 DB 스코프라
  # 기본 postgres DB로 접속하면 통과 여부가 뒤집힌다.
  if ! podman exec -i chatbotgo-postgres sh -c \
    'exec psql --username postgres --dbname "$POSTGRES_DB" --no-psqlrc --set=ON_ERROR_STOP=1' \
    < "$contract_sql"; then
    echo "[chatbotgo-redeploy] PostgreSQL 18 runtime contract failed; refusing redeploy" >&2
    return 1
  fi
}

# postgres healthcheck는 생존만 본다. runtime role의 루프백 TLS(scram) 인증과 확장은 여기서 확인한다.
# exec는 podman secret을 매번 새로 읽으므로 방금 맞춘 role 비밀번호와 같은 값으로 검사한다.
verify_postgres_runtime_role() {
  if ! podman exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh; then
    echo "[chatbotgo-redeploy] PostgreSQL runtime role check failed (loopback TLS authentication or pg_stat_statements); refusing redeploy" >&2
    return 1
  fi
}

reconcile_postgres_roles() {
  log_step "reconciling PostgreSQL runtime and migration roles"
  podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh
  verify_postgres_runtime_role
  log_step "PostgreSQL 18 runtime contract preflight"
  run_postgres18_runtime_contract
}

# writer 정지 전 단계가 실패하면 이전 unit·state·bot env로 되돌린다(EXIT trap). 종료 코드는 그대로 둔다.
restore_chatbotgo_install_on_failure() {
  local status=$?

  (( status != 0 )) || return 0
  (( CHATBOTGO_INSTALL_PENDING == 1 )) || exit "$status"
  echo "[chatbotgo-redeploy] a step before the writer stop failed; restoring the previous Quadlet units and host values" >&2
  if ! restore_previous_chatbotgo_install; then
    echo "[chatbotgo-redeploy] restoring the previous installation failed; check ${CHATBOTGO_QUADLET_DIR} and $(chatbotgo_previous_quadlet_dir) before chatbotgo restarts" >&2
  fi
  exit "$status"
}

# writer 정지 전 단계를 모두 통과했다. 이후 실패는 bot을 mask한 채 운영자 복구로 넘기므로 되돌리지 않는다.
commit_chatbotgo_install() {
  trap - EXIT
  discard_previous_chatbotgo_install
}

build_chatbotgo_candidate_image() {
  local -a args=(build --platform "$CHATBOTGO_TARGET_PLATFORM" -f "$ROOT_DIR/deploy/docker/Dockerfile" --target bot
    --build-arg "VERSION=${VERSION}" --build-arg "REVISION=${REVISION}" --build-arg "CREATED=${CREATED}"
    -t "$CHATBOTGO_IMAGE_REF")

  (( BUILD_NO_CACHE == 0 )) || args+=(--no-cache)
  podman "${args[@]}" "$ROOT_DIR"
}

# 실행 중 bot이 재시작돼도 migration 전 schema에 맞는 이미지를 쓰도록, bot의 CHATBOTGO_IMAGE는
# migration이 끝난 뒤에만 후보로 바꾼다. 사전 검사·migration unit은 CHATBOTGO_CANDIDATE_IMAGE를 쓴다.
write_chatbotgo_state() {
  write_chatbotgo_state_file \
    "CHATBOTGO_ROOT=${ROOT_DIR}" \
    "CHATBOTGO_UID=${CHATBOTGO_UID}" \
    "CHATBOTGO_GID=${CHATBOTGO_GID}" \
    "TAILSCALE_BIND_IP=${TAILSCALE_BIND_IP}" \
    "IRIS_PEER_IPV4=${IRIS_PEER_IPV4}" \
    "POSTGRES_IMAGE=${POSTGRES_IMAGE_ID}" \
    "CHATBOTGO_POSTGRES_CONFIG_DIGEST=${CHATBOTGO_POSTGRES_CONFIG_DIGEST}" \
    "CHATBOTGO_IMAGE=$1" \
    "CHATBOTGO_CANDIDATE_IMAGE=${CHATBOTGO_CANDIDATE_IMAGE_ID}"
}

verify_container_binary_build_metadata() {
  local name="$1"
  local container_id="$2"
  local container_path="$3"
  local want_path="$4"
  local metadata tmp_copy

  tmp_copy="$(mktemp)"
  # shellcheck disable=SC2064
  trap "rm -f '$tmp_copy'" RETURN

  if ! podman cp "$container_id:$container_path" "$tmp_copy" >/dev/null 2>&1; then
    echo "[chatbotgo-redeploy] ${name} could not copy ${container_path} from container for build metadata check" >&2
    return 1
  fi

  if ! metadata="$(GOTOOLCHAIN=local go version -m "$tmp_copy" 2>&1)"; then
    echo "[chatbotgo-redeploy] ${name} binary metadata could not be read" >&2
    return 1
  fi

  if ! verify_go_build_metadata_entries "$name" "$metadata" "$want_path"; then
    return 1
  fi

  if ! verify_production_module_metadata "$name" "$metadata"; then
    return 1
  fi

  echo "[chatbotgo-redeploy] ${name} binary build metadata verified"
}

build_host_binaries_in_temp_dir() {
  local build_output_dir

  build_output_dir="$(mktemp -d)"
  if ! BUILD_OUTPUT_DIR="$build_output_dir" scripts/build-go-binaries.sh; then
    rm -rf "$build_output_dir"
    return 1
  fi
  rm -rf "$build_output_dir"
}

container_image_label() {
  local container_id="$1"
  local label="$2"

  podman inspect --format "{{ index .Config.Labels \"${label}\" }}" "$container_id"
}

verify_container_image_provenance() {
  local container_id="$1"
  local version revision created

  version="$(container_image_label "$container_id" "org.opencontainers.image.version")"
  revision="$(container_image_label "$container_id" "org.opencontainers.image.revision")"
  created="$(container_image_label "$container_id" "org.opencontainers.image.created")"

  if [[ -z "$version" || "$version" == "<no value>" || "$version" == "dev" || "$version" == "unknown" ]]; then
    echo "[chatbotgo-redeploy] container image has no exact version provenance" >&2
    return 1
  fi
  if [[ ! "$revision" =~ ^[0-9a-f]{40}$ ]]; then
    echo "[chatbotgo-redeploy] container image has incomplete source revision provenance" >&2
    return 1
  fi
  if [[ ! "$created" =~ ^[0-9]{4}-[0-9]{2}-[0-9]{2}T[0-9]{2}:[0-9]{2}:[0-9]{2}Z$ ]]; then
    echo "[chatbotgo-redeploy] container image has no creation timestamp provenance" >&2
    return 1
  fi

  if [[ -n "${VERSION:-}" && "$version" != "$VERSION" ]]; then
    echo "[chatbotgo-redeploy] image VERSION does not match requested build: configured=${VERSION}, actual=${version}" >&2
    return 1
  fi
  if [[ -n "${CREATED:-}" && "$created" != "$CREATED" ]]; then
    echo "[chatbotgo-redeploy] image CREATED does not match requested build: configured=${CREATED}, actual=${created}" >&2
    return 1
  fi

  require_matching_revision "image REVISION" "${REVISION:-}" "$revision" || return 1

  echo "[chatbotgo-redeploy] image provenance verified: version=${version}, revision=${revision}"
}

while (($# > 0)); do
  case "$1" in
    --no-build) BUILD_IMAGE=0 ;;
    --app-only) APP_ONLY=1 ;;
    --infra-only) INFRA_ONLY=1 ;;
    --no-cache) BUILD_NO_CACHE=1 ;;
    --follow-logs) FOLLOW_LOGS=1 ;;
    -h|--help) usage; exit 0 ;;
    *)
      echo "[chatbotgo-redeploy] unknown option: $1" >&2
      usage >&2
      exit 1
      ;;
  esac
  shift
done

if (( APP_ONLY == 1 )) && (( BUILD_IMAGE == 1 || BUILD_NO_CACHE == 1 || INFRA_ONLY == 1 )); then
  echo "[chatbotgo-redeploy] --app-only requires --no-build and cannot be combined with --infra-only" >&2
  exit 1
fi

require_root
for command_name in podman systemctl journalctl go sha256sum flock; do
  require_command "$command_name"
done

install -d -m 0700 -- "$CHATBOTGO_STATE_DIR"
exec {CHATBOTGO_DEPLOY_LOCK_FD}>"${CHATBOTGO_STATE_DIR}/.redeploy.lock"
if ! flock -n "$CHATBOTGO_DEPLOY_LOCK_FD"; then
  echo "[chatbotgo-redeploy] another redeploy owns the deployment state" >&2
  exit 1
fi

cd "$ROOT_DIR"
ensure_runtime_user_env
resolve_inventory_addresses
validate_effective_env_keys "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE" -- "${CHATBOTGO_EFFECTIVE_REQUIRED_KEYS[@]}"
validate_rendered_env_file "$CHATBOTGO_MIGRATOR_ENV_FILE"
require_migration_database_endpoint "$CHATBOTGO_MIGRATOR_ENV_FILE"
require_direct_infra_endpoints "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE"
require_runtime_secret_files "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE"
configure_chatbotgo_build_metadata "$ROOT_DIR"
CHATBOTGO_TARGET_PLATFORM="$(chatbotgo_host_platform)"

log_step "redeploying chatbotgo (target platform ${CHATBOTGO_TARGET_PLATFORM}, runtime uid/gid ${CHATBOTGO_UID}:${CHATBOTGO_GID})"
if (( BUILD_IMAGE == 1 )); then
  log_step "build provenance: version=${VERSION}, revision=${REVISION}; dependency versions and sums come from reviewed go.mod/go.sum"
  log_step "building go binaries on host"
  build_host_binaries_in_temp_dir
  log_step "building chatbotgo image"
  build_chatbotgo_candidate_image
fi

resolve_and_bind_chatbotgo_candidate_image
render_chatbotgo_bot_interpolated_env
if (( APP_ONLY == 0 )); then
  check_chatbotgo_postgres_secrets
fi

CURRENT_BOT_IMAGE_ID=""
if [[ -e "$CHATBOTGO_STATE_FILE" || -L "$CHATBOTGO_STATE_FILE" ]]; then
  # state가 있는데 배포 이미지를 읽지 못하면 첫 설치로 보지 않는다. 첫 설치 분기는 아래 --infra-only 거절을 건너뛰고 bot을 mask한다.
  if [[ ! -f "$CHATBOTGO_STATE_FILE" ]] ||
    ! CURRENT_BOT_IMAGE_ID="$(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_IMAGE)" ||
    ! chatbotgo_state_value_is_plain "$CURRENT_BOT_IMAGE_ID"; then
    echo "[chatbotgo-redeploy] $CHATBOTGO_STATE_FILE exists but CHATBOTGO_IMAGE is unreadable or not a plain state value; restore a verified previous state before redeploying" >&2
    exit 1
  fi
else
  initial_install_recorded=0
  if [[ -e "$CHATBOTGO_FRESH_INSTALL_FILE" || -L "$CHATBOTGO_FRESH_INSTALL_FILE" ]]; then
    if [[ ! -f "$CHATBOTGO_FRESH_INSTALL_FILE" || -L "$CHATBOTGO_FRESH_INSTALL_FILE" ]] ||
      [[ "$(stat -c '%a:%u:%s' -- "$CHATBOTGO_FRESH_INSTALL_FILE")" != "600:$EUID:72" ]] ||
      [[ "$(cat -- "$CHATBOTGO_FRESH_INSTALL_FILE")" != "$CHATBOTGO_CANDIDATE_IMAGE_ID" ]]; then
      echo "[chatbotgo-redeploy] incomplete initial installation does not match this candidate; refusing fresh-install classification" >&2
      exit 1
    fi
    initial_install_recorded=1
  fi
  if ! initial_load_state="$(systemctl show -p LoadState --value chatbotgo-bot.service)"; then
    echo "[chatbotgo-redeploy] cannot confirm the bot unit state; refusing fresh-install classification" >&2
    exit 1
  fi
  initial_container_status=0
  podman container exists chatbotgo-bot || initial_container_status=$?
  if [[ "$initial_container_status" != 1 ]] ||
    [[ "$initial_load_state" != not-found && ( "$initial_load_state" != masked || "$initial_install_recorded" != 1 ) ]]; then
    echo "[chatbotgo-redeploy] existing or unconfirmed bot has no Quadlet image state; refusing fresh-install classification" >&2
    exit 1
  fi
  if [[ "$initial_install_recorded" == 1 ]]; then
    echo "[chatbotgo-redeploy] resuming the recorded initial installation for the same candidate"
  fi
fi
if (( INFRA_ONLY == 1 )) && [[ -n "$CURRENT_BOT_IMAGE_ID" ]] &&
  [[ "$(systemctl show -p LoadState --value chatbotgo-bot.service 2>/dev/null || true)" != masked ]]; then
  # --infra-only는 bot-preflight 없이 bot unit까지 확정한다. 배포된 bot이 다음 재시작에 검증되지 않은 unit으로 뜨지 않도록
  # bot이 없는 새 host(restore 준비)에서만 허용한다. 정상 배포만 bot mask를 풀므로, mask된 bot은 state에 이전
  # --infra-only의 후보 image가 남아 있어도 배포된 적이 없거나 기동하지 않는다.
  echo "[chatbotgo-redeploy] --infra-only is only for a host without a deployed bot; run a normal redeploy instead" >&2
  exit 1
fi

if (( APP_ONLY == 1 )); then
  log_step "checking unchanged schema inputs and existing infra"
  if ! podman container exists chatbotgo-bot; then
    echo "[chatbotgo-redeploy] app-only requires an existing chatbotgo-bot container" >&2
    exit 1
  fi
  verify_chatbotgo_app_only_revision "$(container_image_label chatbotgo-bot org.opencontainers.image.revision)"
  if [[ "$(chatbotgo_container_health chatbotgo-postgres)" != healthy ]]; then
    echo "[chatbotgo-redeploy] app-only requires a healthy chatbotgo-postgres" >&2
    exit 1
  fi
  verify_postgres_runtime_role
  # app-only도 postgres unit과 host 값을 설치한다. 실행 중 postgres와 설정이 다르면 다음 postgres 재시작(kill·재부팅)이
  # 검증 없이 그 변경을 적용하므로, 실행 중 이미지 그대로 계산한 digest가 실행 중 label과 같을 때만 진행한다.
  POSTGRES_IMAGE_ID="$(read_env_assignment "$CHATBOTGO_STATE_FILE" POSTGRES_IMAGE || true)"
  CHATBOTGO_POSTGRES_CONFIG_DIGEST="$(chatbotgo_postgres_config_digest)"
  if [[ "$(chatbotgo_running_postgres_config_digest)" != "$CHATBOTGO_POSTGRES_CONFIG_DIGEST" ]]; then
    echo "[chatbotgo-redeploy] app-only cannot change the PostgreSQL configuration (unit sources or host values); run a full redeploy" >&2
    exit 1
  fi
else
  log_step "checking PostgreSQL image transition"
  bind_verified_postgres_candidate
  guard_postgres_image_transition
  CHATBOTGO_POSTGRES_CONFIG_DIGEST="$(chatbotgo_postgres_config_digest)"
fi

log_step "installing Quadlet units and host values"
# dry-run이 거부하면 호스트 값·bot env·podman secret도 그대로 두도록 unit 설치를 먼저 한다.
# 새 unit은 아래 daemon-reload 전까지 systemd에 반영되지 않는다. 여기부터 writer 정지 전까지 실패하면 이전본으로 되돌린다.
trap restore_chatbotgo_install_on_failure EXIT
if [[ -z "$CURRENT_BOT_IMAGE_ID" ]]; then
  # 첫 설치는 dry-run을 통과한 뒤 unit 게시 전에 mask해 migration 전 재부팅 기동을 막는다.
  install_chatbotgo_quadlet_units --mask-bot
else
  install_chatbotgo_quadlet_units
fi
keep_previous_chatbotgo_host_files
write_chatbotgo_state "${CURRENT_BOT_IMAGE_ID:-$CHATBOTGO_CANDIDATE_IMAGE_ID}"
rm -f -- "$CHATBOTGO_FRESH_INSTALL_FILE"
# 실행 중 bot이 읽는 파일은 writer 정지 뒤에 바꾼다. 사전 검사는 후보 파일을 읽는다.
write_chatbotgo_bot_interpolated_env "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.candidate"
store_chatbotgo_podman_secret "$CHATBOTGO_MIGRATION_URL_SECRET" "$CHATBOTGO_VALIDATED_MIGRATION_URL"
reload_chatbotgo_quadlet_units

POSTGRES_PREPARED=0
if (( APP_ONLY == 0 )) && { (( INFRA_ONLY == 1 )) || ! systemctl is-active --quiet chatbotgo-postgres.service; }; then
  # 첫 배포나 restore 준비에서는 사전 검사가 접속할 DB가 먼저 있어야 한다. bot writer는 아직 없다.
  log_step "starting PostgreSQL before preflight"
  store_chatbotgo_postgres_secrets
  ensure_chatbotgo_postgres
  reconcile_postgres_roles
  POSTGRES_PREPARED=1
fi

if (( INFRA_ONLY == 1 )); then
  commit_chatbotgo_install
  log_step "--infra-only: PostgreSQL is ready; bot was not touched"
  exit 0
fi

log_step "validating database TLS in runtime and migrator mounts"
run_chatbotgo_oneshot chatbotgo-db-transport-preflight.service
run_chatbotgo_oneshot chatbotgo-db-migrate-preflight.service

log_step "validating runtime configuration and AI provider readiness"
run_chatbotgo_oneshot chatbotgo-bot-preflight.service

commit_chatbotgo_install
log_step "stopping chatbotgo before application replacement"
stop_chatbotgo_writer
activate_chatbotgo_bot_interpolated_env "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE"

if (( APP_ONLY == 0 )); then
  if (( POSTGRES_PREPARED == 0 )); then
    log_step "applying PostgreSQL configuration"
    store_chatbotgo_postgres_secrets
    ensure_chatbotgo_postgres
    reconcile_postgres_roles
  fi

  log_step "running schema migration"
  if ! run_chatbotgo_oneshot chatbotgo-db-migrate.service; then
    echo "[chatbotgo-redeploy] migration failed or its outcome is unknown; bot remains stopped for operator recovery, do not rerun blindly" >&2
    exit 1
  fi
fi

log_step "starting chatbotgo bot"
write_chatbotgo_state "$CHATBOTGO_CANDIDATE_IMAGE_ID"
systemctl unmask chatbotgo-bot.service
start_chatbotgo_service_healthy chatbotgo-bot.service chatbotgo-bot start

verify_container_binary_build_metadata "bot" chatbotgo-bot "/app/chat-bot" "github.com/kapu/chat-bot-go-kakao/cmd/bot"
verify_running_chatbotgo_candidate_image chatbotgo-bot
verify_container_image_provenance chatbotgo-bot

log_step "redeploy completed successfully"
exec {CHATBOTGO_DEPLOY_LOCK_FD}>&-

if (( FOLLOW_LOGS == 1 )); then
  log_step "following logs"
  journalctl -o cat -f -u chatbotgo-bot.service
fi
