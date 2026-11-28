#!/usr/bin/env bash
set -euo pipefail

set +x +a
ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
readonly CHATBOTGO_SOURCE_ROOT=$ROOT_DIR
BUILD_IMAGE=1
BUILD_NO_CACHE=0
FOLLOW_LOGS=0
FRESH_INSTALL=0
export CHATBOTGO_COMMON_ENV_FILE="${CHATBOTGO_COMMON_ENV_FILE:-/etc/stack-secrets/chatbotgo/common.env}"
export CHATBOTGO_IMAGE_REF="${CHATBOTGO_IMAGE_REF:-localhost/chat-bot-go-kakao-chatbotgo-bot:local}"
CHATBOTGO_EFFECTIVE_REQUIRED_KEYS=(IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN)

chatbotgo_release_git() {
  env -i PATH="$PATH" LC_ALL=C GIT_CONFIG_GLOBAL=/dev/null GIT_CONFIG_NOSYSTEM=1 GIT_ATTR_NOSYSTEM=1 \
    GIT_OPTIONAL_LOCKS=0 GIT_NO_REPLACE_OBJECTS=1 GIT_NO_LAZY_FETCH=1 GIT_ALLOW_PROTOCOL= \
    git -C "$CHATBOTGO_SOURCE_ROOT" --git-dir="$CHATBOTGO_SOURCE_ROOT/.git" --work-tree="$CHATBOTGO_SOURCE_ROOT" \
      -c core.hooksPath=/dev/null -c core.fsmonitor=false "$@"
}

usage() {
  cat <<'USAGE'
Usage: sudo scripts/chatbotgo-redeploy.sh [options]

rootful Podman + Quadlet(/etc/containers/systemd/chat-bot-go-kakao) 배포다.
순서: candidate provenance·platform 검증 → Quadlet 설치 → AI 사전 검사 → 상태 DB 확인 → bot 정지
→ (선택) SQLite 상태 초기화 → bot 재생성.
SQLite 상태 DB(/var/lib/chat-bot-go-kakao/state/chatbotgo-state.db)가 없으면 --fresh-install 없이는 bot을 멈추기 전에 거절한다.

Options:
  --no-build       기존 이미지(localhost/chat-bot-go-kakao-chatbotgo-bot:local)를 재사용
  --fresh-install  상태 DB가 없는 호스트에서만 빈 SQLite 상태를 만든다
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

  install -Z -d -m 0750 -o "$CHATBOTGO_UID" -g "$CHATBOTGO_GID" -- "$ROOT_DIR/logs"
  install -Z -d -m 0700 -o "$CHATBOTGO_UID" -g "$CHATBOTGO_GID" -- "$CHATBOTGO_STATE_DIR/state"
  [[ -e "$ROOT_DIR/logs/bot-chatbotgo.log" ]] ||
    install -Z -m 0644 -o "$CHATBOTGO_UID" -g "$CHATBOTGO_GID" /dev/null "$ROOT_DIR/logs/bot-chatbotgo.log"
}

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

commit_chatbotgo_install() {
  trap - EXIT
  preserve_previous_chatbotgo_install
}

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

render_chatbotgo_state() {
  CHATBOTGO_STATE_LINES=(
    "CHATBOTGO_ROOT=${ROOT_DIR}"
    "CHATBOTGO_UID=${CHATBOTGO_UID}"
    "CHATBOTGO_GID=${CHATBOTGO_GID}"
    "TAILSCALE_BIND_IP=${TAILSCALE_BIND_IP}"
    "IRIS_PEER_IPV4=${IRIS_PEER_IPV4}"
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

  if ! metadata="$(GOWORK=off GOTOOLCHAIN=local go version -m "$tmp_copy" 2>&1)"; then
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

run_chatbotgo_candidate_preflights() {
  log_step "validating runtime configuration and AI provider readiness"
  run_chatbotgo_oneshot chatbotgo-bot-preflight.service
}

verify_chatbotgo_candidate_container() {
  verify_container_binary_build_metadata "bot" chatbotgo-bot "/app/chat-bot" "github.com/kapu/chat-bot-go-kakao/cmd/bot"
  verify_running_chatbotgo_candidate_image chatbotgo-bot
  verify_container_image_provenance chatbotgo-bot
}

activate_chatbotgo_candidate() {
  require_chatbotgo_writer_absent
  require_chatbotgo_state_db
  rm -f -- "$CHATBOTGO_FRESH_INSTALL_FILE"
  sync -f "$CHATBOTGO_STATE_DIR"
  write_chatbotgo_state "$CHATBOTGO_CANDIDATE_IMAGE_ID"
  trap stop_chatbotgo_on_activation_failure EXIT
  log_step "starting chatbotgo bot"
  systemctl unmask chatbotgo-bot.service
  start_chatbotgo_service_healthy chatbotgo-bot.service chatbotgo-bot start
  verify_chatbotgo_candidate_container
  rm -f -- "$CHATBOTGO_ACTIVATION_PENDING_FILE"
  trap - EXIT
}

while (($# > 0)); do
  case "$1" in
    --no-build) BUILD_IMAGE=0 ;;
    --fresh-install) FRESH_INSTALL=1 ;;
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

require_root
. "$ROOT_DIR/scripts/lib/chatbotgo-runtime-env.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-build-metadata.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-image-candidate.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-quadlet.sh"
CHATBOTGO_ACTIVATION_PENDING_FILE="${CHATBOTGO_STATE_DIR}/.activation.pending"
. "$ROOT_DIR/scripts/lib/chatbotgo-state-origin.sh"
for command_name in podman systemctl journalctl go sha256sum flock; do
  require_command "$command_name"
done

install -d -m 0700 -- "$CHATBOTGO_STATE_DIR"
exec {CHATBOTGO_DEPLOY_LOCK_FD}>>"${CHATBOTGO_STATE_DIR}/.redeploy.lock"
if ! flock -n "$CHATBOTGO_DEPLOY_LOCK_FD"; then
  echo "[chatbotgo-redeploy] another redeploy owns the deployment state" >&2
  exit 1
fi
if [[ -e "$CHATBOTGO_STATE_DIR/state-cutover.pending" || -L "$CHATBOTGO_STATE_DIR/state-cutover.pending" ]]; then
  echo '[chatbotgo-redeploy] 미해결 상태 초기화입니다. 상태 DB와 writer 차단 상태를 확인하기 전에는 재시도하지 마십시오.' >&2
  exit 1
fi

cd "$ROOT_DIR"
ensure_runtime_user_env
resolve_inventory_addresses
validate_effective_env_keys "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE" -- "${CHATBOTGO_EFFECTIVE_REQUIRED_KEYS[@]}"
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

initial_install_matches_candidate() {
  [[ -f "$CHATBOTGO_FRESH_INSTALL_FILE" && ! -L "$CHATBOTGO_FRESH_INSTALL_FILE" &&
     $(stat -c '%a:%u:%s' -- "$CHATBOTGO_FRESH_INSTALL_FILE") == "600:$EUID:72" &&
     $(cat -- "$CHATBOTGO_FRESH_INSTALL_FILE") == "$CHATBOTGO_CANDIDATE_IMAGE_ID" ]]
}

CURRENT_BOT_IMAGE_ID=""
if [[ -e "$CHATBOTGO_STATE_FILE" || -L "$CHATBOTGO_STATE_FILE" ]]; then
  if [[ ! -f "$CHATBOTGO_STATE_FILE" ]] ||
    ! CURRENT_BOT_IMAGE_ID="$(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_IMAGE)" ||
    ! chatbotgo_state_value_is_plain "$CURRENT_BOT_IMAGE_ID"; then
    echo "[chatbotgo-redeploy] $CHATBOTGO_STATE_FILE exists but CHATBOTGO_IMAGE is unreadable or not a plain state value; restore a verified previous state before redeploying" >&2
    exit 1
  fi
else
  initial_install_recorded=0
  if [[ -e "$CHATBOTGO_FRESH_INSTALL_FILE" || -L "$CHATBOTGO_FRESH_INSTALL_FILE" ]]; then
    if ! initial_install_matches_candidate; then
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
if (( FRESH_INSTALL )) && [[ -n $CURRENT_BOT_IMAGE_ID ]]; then
  if [[ $CURRENT_BOT_IMAGE_ID != "$CHATBOTGO_CANDIDATE_IMAGE_ID" ]] ||
     ! initial_install_matches_candidate || ! require_chatbotgo_writer_absent; then
    echo '[chatbotgo-redeploy] 기존 설치에는 신규 상태를 승인할 수 없습니다.' >&2
    exit 1
  fi
fi
if (( FRESH_INSTALL )); then
  require_chatbotgo_state_db_absent
fi
if [[ -z "$CURRENT_BOT_IMAGE_ID" ]] && podman container exists chatbotgo-bot; then
  echo "[chatbotgo-redeploy] existing bot without deployment state is not a first installation; restore verified state" >&2
  exit 1
fi
CHATBOTGO_RETAIN_ROLLBACK=0
if [[ -e "$CHATBOTGO_ACTIVATION_PENDING_FILE" ]]; then
  CHATBOTGO_RETAIN_ROLLBACK=1
fi

require_chatbotgo_mcs_policies
log_step "installing Quadlet units and host values"
trap restore_chatbotgo_install_on_failure EXIT
if [[ -z "$CURRENT_BOT_IMAGE_ID" ]]; then
  install_chatbotgo_quadlet_units --mask-bot
else
  install_chatbotgo_quadlet_units
fi
keep_previous_chatbotgo_host_files
if [[ -n "$CURRENT_BOT_IMAGE_ID" ]]; then
  write_chatbotgo_state "$CURRENT_BOT_IMAGE_ID"
else
  write_chatbotgo_state "$CHATBOTGO_CANDIDATE_IMAGE_ID"
fi
write_chatbotgo_bot_interpolated_env "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.candidate"
reload_chatbotgo_quadlet_units

run_chatbotgo_candidate_preflights
if (( FRESH_INSTALL == 0 )); then
  require_chatbotgo_state_db
fi

commit_chatbotgo_install
log_step "stopping chatbotgo before application replacement"
touch -- "$CHATBOTGO_ACTIVATION_PENDING_FILE"
stop_chatbotgo_writer
require_chatbotgo_writer_absent
write_chatbotgo_state "${CURRENT_BOT_IMAGE_ID:-$CHATBOTGO_CANDIDATE_IMAGE_ID}"
activate_chatbotgo_bot_interpolated_env "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE"

if (( FRESH_INSTALL )) && ! complete_chatbotgo_state_cutover; then
  echo '[chatbotgo-redeploy] SQLite 상태 초기화를 수용하지 않았습니다. writer를 열지 말고 차단 상태와 상태 DB를 확인하십시오.' >&2
  exit 1
fi

activate_chatbotgo_candidate

log_step "redeploy completed successfully"
exec {CHATBOTGO_DEPLOY_LOCK_FD}>&-

if (( FOLLOW_LOGS == 1 )); then
  log_step "following logs"
  journalctl -o cat -f -u chatbotgo-bot.service
fi
