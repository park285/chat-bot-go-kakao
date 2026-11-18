#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
BUILD_IMAGE=1
BUILD_NO_CACHE=0
FOLLOW_LOGS=0
APP_ONLY=0
INFRA_ONLY=0
RESUME_ACTIVATION=""
export CHATBOTGO_COMMON_ENV_FILE="${CHATBOTGO_COMMON_ENV_FILE:-/etc/stack-secrets/chatbotgo/common.env}"
export CHATBOTGO_IMAGE_REF="${CHATBOTGO_IMAGE_REF:-localhost/chat-bot-go-kakao-chatbotgo-bot:local}"
CHATBOTGO_EFFECTIVE_REQUIRED_KEYS=(DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN)

. "$ROOT_DIR/scripts/lib/chatbotgo-runtime-env.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-build-metadata.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-image-candidate.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-quadlet.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-pgbouncer.sh"

usage() {
  cat <<'USAGE'
Usage: sudo scripts/chatbotgo-redeploy.sh [options]

rootful Podman + Quadlet(/etc/containers/systemd/chat-bot-go-kakao) 배포다.
순서: candidate provenance·platform 검증 → Quadlet 설치 → DB transport·AI 사전 검사 → bot 정지
→ postgres healthy·롤 정합·PG18 계약 → pooler healthy·runtime 인증 → 직접 migration → bot 재생성·이미지 확인.

Options:
  --no-build       기존 이미지(localhost/chat-bot-go-kakao-chatbotgo-bot:local)를 재사용
  --app-only       검증된 기존 postgres·pooler/schema를 유지하고 bot만 교체(--no-build 필수)
  --infra-only     writer가 없는 호스트에서 postgres·pooler·인증까지만 준비(bot은 mask 유지)
  --resume-activation ID  현재 boot의 성공한 migration invocation으로 차단된 bot만 기동(--no-build 필수)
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
  if [[ -n "$RESUME_ACTIVATION" ]]; then
    if [[ ! -d "$ROOT_DIR/logs" || -L "$ROOT_DIR/logs" || ! -f "$ROOT_DIR/logs/bot-chatbotgo.log" || -L "$ROOT_DIR/logs/bot-chatbotgo.log" ]]; then
      echo "[chatbotgo-redeploy] resume requires the existing bot log directory and file" >&2
      return 1
    fi
    return 0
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

# 기존 PostgreSQL secret을 exec 안에서 읽고 pooler frontend의 현재 TLS/SCRAM 인증을 확인한다.
verify_postgres_runtime_role() {
  if ! podman exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh; then
    echo "[chatbotgo-redeploy] PostgreSQL runtime role check failed (pooled TLS authentication or pg_stat_statements); refusing redeploy" >&2
    return 1
  fi
}

reconcile_postgres_roles() {
  log_step "reconciling PostgreSQL runtime and migration roles"
  podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh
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
  preserve_previous_chatbotgo_install
}

# migration 이후에는 이전 이미지로 복원하지 않고 실패한 후보 writer만 정지한다.
stop_chatbotgo_on_activation_failure() {
  local status=$?

  (( status != 0 )) || return 0
  trap - EXIT
  echo "[chatbotgo-redeploy] candidate activation failed; stopping and masking the writer" >&2
  if ! stop_chatbotgo_writer; then
    echo "[chatbotgo-redeploy] writer hold is unconfirmed; inspect the unit and container before recovery" >&2
  fi
  exit "$status"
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
render_chatbotgo_state() {
  CHATBOTGO_STATE_LINES=(
    "CHATBOTGO_ROOT=${ROOT_DIR}"
    "CHATBOTGO_UID=${CHATBOTGO_UID}"
    "CHATBOTGO_GID=${CHATBOTGO_GID}"
    "TAILSCALE_BIND_IP=${TAILSCALE_BIND_IP}"
    "IRIS_PEER_IPV4=${IRIS_PEER_IPV4}"
    "POSTGRES_IMAGE=${POSTGRES_IMAGE_ID}"
    "CHATBOTGO_POSTGRES_CONFIG_DIGEST=${CHATBOTGO_POSTGRES_CONFIG_DIGEST}"
    "PGBOUNCER_IMAGE=${PGBOUNCER_IMAGE_ID}"
    "CHATBOTGO_PGBOUNCER_CONFIG_DIGEST=${CHATBOTGO_PGBOUNCER_CONFIG_DIGEST}"
    "CHATBOTGO_IMAGE=$1"
    "CHATBOTGO_CANDIDATE_IMAGE=$2"
  )
}

write_chatbotgo_state() {
  render_chatbotgo_state "$1" "$CHATBOTGO_CANDIDATE_IMAGE_ID"
  write_chatbotgo_state_file "${CHATBOTGO_STATE_LINES[@]}"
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

require_unchanged_chatbotgo_infra() {
  if [[ "$(chatbotgo_container_health chatbotgo-postgres)" != healthy ]]; then
    echo "[chatbotgo-redeploy] app-only requires a healthy chatbotgo-postgres" >&2
    return 1
  fi
  # 다음 postgres 재시작도 같은 이미지·설정이어야 한다.
  POSTGRES_IMAGE_ID="$(read_env_assignment "$CHATBOTGO_STATE_FILE" POSTGRES_IMAGE || true)"
  CHATBOTGO_POSTGRES_CONFIG_DIGEST="$(chatbotgo_postgres_config_digest)"
  if [[ "$(chatbotgo_running_postgres_config_digest)" != "$CHATBOTGO_POSTGRES_CONFIG_DIGEST" ]]; then
    echo "[chatbotgo-redeploy] app-only cannot change the PostgreSQL configuration (unit sources or host values); run a full redeploy" >&2
    return 1
  fi
  require_unchanged_chatbotgo_pgbouncer
}

run_chatbotgo_candidate_preflights() {
  log_step "validating database TLS in runtime and migrator mounts"
  run_chatbotgo_oneshot chatbotgo-db-transport-preflight.service
  run_chatbotgo_oneshot chatbotgo-db-migrate-preflight.service
  if (( INFRA_ONLY == 0 )); then
    log_step "validating runtime configuration and AI provider readiness"
    run_chatbotgo_oneshot chatbotgo-bot-preflight.service
  fi
}

activate_chatbotgo_candidate() {
  log_step "starting chatbotgo bot"
  write_chatbotgo_state "$CHATBOTGO_CANDIDATE_IMAGE_ID"
  trap stop_chatbotgo_on_activation_failure EXIT
  systemctl unmask chatbotgo-bot.service
  start_chatbotgo_service_healthy chatbotgo-bot.service chatbotgo-bot start
  verify_container_binary_build_metadata "bot" chatbotgo-bot "/app/chat-bot" "github.com/kapu/chat-bot-go-kakao/cmd/bot"
  verify_running_chatbotgo_candidate_image chatbotgo-bot
  verify_container_image_provenance chatbotgo-bot
  trap - EXIT
}

while (($# > 0)); do
  case "$1" in
    --no-build) BUILD_IMAGE=0 ;;
    --app-only) APP_ONLY=1 ;;
    --infra-only) INFRA_ONLY=1 ;;
    --resume-activation)
      if [[ -n "$RESUME_ACTIVATION" || ! "${2:-}" =~ ^[0-9a-f]{32}$ ]]; then
        echo "[chatbotgo-redeploy] --resume-activation requires one lowercase hex32 migration invocation ID" >&2
        exit 1
      fi
      RESUME_ACTIVATION="$2"
      shift ;;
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
if [[ -n "$RESUME_ACTIVATION" ]] && (( BUILD_IMAGE || BUILD_NO_CACHE || APP_ONLY || INFRA_ONLY || FOLLOW_LOGS )); then
  echo "[chatbotgo-redeploy] --resume-activation can only be used with --no-build" >&2
  exit 1
fi

require_root
for command_name in podman systemctl journalctl go sha256sum flock; do
  require_command "$command_name"
done

install -d -m 0700 -- "$CHATBOTGO_STATE_DIR"
exec {CHATBOTGO_DEPLOY_LOCK_FD}>>"${CHATBOTGO_STATE_DIR}/.redeploy.lock"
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
require_runtime_infra_endpoints "$CHATBOTGO_BOT_ENV_FILE"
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
bind_verified_pgbouncer_candidate
render_chatbotgo_pgbouncer_config
require_chatbotgo_pgbouncer_tls
CHATBOTGO_PGBOUNCER_CONFIG_DIGEST="$(chatbotgo_pgbouncer_config_digest)"
if (( APP_ONLY == 0 )) && [[ -z "$RESUME_ACTIVATION" ]]; then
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
if [[ -n "$RESUME_ACTIVATION" ]]; then
  . "$ROOT_DIR/scripts/lib/chatbotgo-resume-activation.sh"
  prepare_chatbotgo_activation_resume
  run_chatbotgo_candidate_preflights >/dev/null
  verify_postgres_runtime_role
  rm -f -- "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.candidate"
  activate_chatbotgo_candidate >/dev/null
  log_step "activation resume completed successfully"
  exit 0
fi
if [[ -z "$CURRENT_BOT_IMAGE_ID" ]] && podman container exists chatbotgo-bot; then
  echo "[chatbotgo-redeploy] existing bot without deployment state is not a first installation; restore verified state" >&2
  exit 1
fi
CHATBOTGO_RETAIN_ROLLBACK=0
if [[ "$(systemctl show -p LoadState --value chatbotgo-bot.service 2>/dev/null || true)" == masked ]]; then
  CHATBOTGO_RETAIN_ROLLBACK=1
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
  require_unchanged_chatbotgo_infra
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
# 기존 infra의 자동 재시작은 아직 후보 image·설정을 읽으면 안 된다.
if [[ -n "$CURRENT_BOT_IMAGE_ID" ]]; then
  (
    POSTGRES_IMAGE_ID="$(read_env_assignment "$CHATBOTGO_STATE_FILE" POSTGRES_IMAGE)"
    CHATBOTGO_POSTGRES_CONFIG_DIGEST="$(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_POSTGRES_CONFIG_DIGEST)"
    PGBOUNCER_IMAGE_ID="$(read_env_assignment "$CHATBOTGO_STATE_FILE" PGBOUNCER_IMAGE || printf '%s' "$PGBOUNCER_IMAGE_ID")"
    CHATBOTGO_PGBOUNCER_CONFIG_DIGEST="$(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_PGBOUNCER_CONFIG_DIGEST || printf '%s' "$CHATBOTGO_PGBOUNCER_CONFIG_DIGEST")"
    write_chatbotgo_state "$CURRENT_BOT_IMAGE_ID"
  )
else
  write_chatbotgo_state "$CHATBOTGO_CANDIDATE_IMAGE_ID"
fi
rm -f -- "$CHATBOTGO_FRESH_INSTALL_FILE"
# 실행 중 bot이 읽는 파일은 writer 정지 뒤에 바꾼다. 사전 검사는 후보 파일을 읽는다.
write_chatbotgo_bot_interpolated_env "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.candidate"
if (( APP_ONLY == 0 )); then
  stage_chatbotgo_pgbouncer_config
fi
store_chatbotgo_podman_secret "$CHATBOTGO_MIGRATION_URL_SECRET" "$CHATBOTGO_VALIDATED_MIGRATION_URL"
reload_chatbotgo_quadlet_units

run_chatbotgo_candidate_preflights

commit_chatbotgo_install
log_step "stopping chatbotgo before application replacement"
stop_chatbotgo_writer
write_chatbotgo_state "${CURRENT_BOT_IMAGE_ID:-$CHATBOTGO_CANDIDATE_IMAGE_ID}"
if (( INFRA_ONLY == 0 )); then
  activate_chatbotgo_bot_interpolated_env "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE"
fi

if (( APP_ONLY == 0 )); then
  # 같은 비밀번호 bootstrap도 SCRAM salt를 바꾼다. 기존 frontend proof를 남긴 채 backend만 재연결하면 안 된다.
  systemctl stop chatbotgo-pgbouncer.service
  if ! require_chatbotgo_container_stopped chatbotgo-pgbouncer; then
    echo "[chatbotgo-redeploy] PgBouncer stop is unconfirmed; refusing to reset SCRAM credentials" >&2
    exit 1
  fi
  log_step "applying PostgreSQL configuration"
  store_chatbotgo_postgres_secrets
  ensure_chatbotgo_postgres
  reconcile_postgres_roles
  activate_chatbotgo_pgbouncer_config
  preserve_previous_chatbotgo_install
  start_chatbotgo_service_healthy chatbotgo-pgbouncer.service chatbotgo-pgbouncer start
  if [[ "$(podman inspect --format '{{.Image}}' chatbotgo-pgbouncer)" != "${PGBOUNCER_IMAGE_ID#sha256:}" ]]; then
    echo "[chatbotgo-redeploy] running PgBouncer differs from the bound immutable image" >&2
    exit 1
  fi
fi
verify_postgres_runtime_role

if (( INFRA_ONLY == 1 )); then
  log_step "--infra-only: PostgreSQL and PgBouncer are ready; bot remains masked"
  exit 0
fi

if (( APP_ONLY == 0 )); then
  log_step "running schema migration"
  if ! run_chatbotgo_oneshot chatbotgo-db-migrate.service; then
    echo "[chatbotgo-redeploy] migration failed or its outcome is unknown; bot remains stopped for operator recovery, do not rerun blindly" >&2
    exit 1
  fi
fi

activate_chatbotgo_candidate

log_step "redeploy completed successfully"
exec {CHATBOTGO_DEPLOY_LOCK_FD}>&-

if (( FOLLOW_LOGS == 1 )); then
  log_step "following logs"
  journalctl -o cat -f -u chatbotgo-bot.service
fi
