#!/usr/bin/env bash
set -euo pipefail

set +x +a
export -n CHATBOTGO_VALIDATED_MIGRATION_URL
ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
readonly CHATBOTGO_SOURCE_ROOT=$ROOT_DIR
PROTECTED_ROOT=$ROOT_DIR
BUILD_IMAGE=1
BUILD_NO_CACHE=0
FOLLOW_LOGS=0
APP_ONLY=0
INSTALLED_APP_ONLY=0
INFRA_ONLY=0
PG_MAJOR_UPGRADE=0
RESUME_ACTIVATION=""
CUTOVER_SOURCE=""
CUTOVER_SECRET_ID=""
CUTOVER_TARGET=""
CUTOVER_RECEIPT=""
export CHATBOTGO_COMMON_ENV_FILE="${CHATBOTGO_COMMON_ENV_FILE:-/etc/stack-secrets/chatbotgo/common.env}"
export CHATBOTGO_IMAGE_REF="${CHATBOTGO_IMAGE_REF:-localhost/chat-bot-go-kakao-chatbotgo-bot:local}"
CHATBOTGO_EFFECTIVE_REQUIRED_KEYS=(DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN)

chatbotgo_release_git() {
  env -i PATH="$PATH" LC_ALL=C GIT_CONFIG_GLOBAL=/dev/null GIT_CONFIG_NOSYSTEM=1 GIT_ATTR_NOSYSTEM=1 \
    GIT_OPTIONAL_LOCKS=0 GIT_NO_REPLACE_OBJECTS=1 GIT_NO_LAZY_FETCH=1 GIT_ALLOW_PROTOCOL= \
    git -C "$CHATBOTGO_SOURCE_ROOT" --git-dir="$CHATBOTGO_SOURCE_ROOT/.git" --work-tree="$CHATBOTGO_SOURCE_ROOT" \
      -c core.hooksPath=/dev/null -c core.fsmonitor=false "$@"
}

require_installed_app_source_trust() {
  local path=$ROOT_DIR mode owner invalid target config key version
  [[ $(realpath -e -- "$path") == "$path" && -d $path/.git && ! -L $path/.git ]]
  while :; do
    read -r mode owner < <(stat -c '%a %u' "$path")
    [[ $owner == 0 || $owner == "$EUID" ]]
    (( (8#$mode & 022) == 0 || (8#$mode & 01000 && owner == 0) ))
    [[ $path != / ]] || break
    path=$(dirname -- "$path")
  done
  invalid=$(find "$ROOT_DIR" \( ! -uid "$EUID" -o \( ! -type l -perm /022 \) -o \( ! -type l ! -type f ! -type d \) \) -print -quit)
  [[ -z $invalid ]]
  invalid=$(find "$ROOT_DIR/.git" -type l -print -quit)
  [[ -z $invalid && ! -e $ROOT_DIR/.git/commondir && ! -e $ROOT_DIR/.git/objects/info/alternates && ! -e $ROOT_DIR/.git/objects/info/http-alternates && ! -e $ROOT_DIR/.git/info/grafts ]]
  while IFS= read -r -d '' path; do
    target=$(realpath -e -- "$path")
    [[ $target == "$ROOT_DIR/"* ]]
  done < <(find "$ROOT_DIR" -type l -print0)
  config=$(chatbotgo_release_git config --no-includes --file "$ROOT_DIR/.git/config" --name-only --list)
  while IFS= read -r key; do
    case "$key" in
      core.repositoryformatversion|core.filemode|core.bare|core.logallrefupdates|remote.*.url|remote.*.fetch|branch.*.remote|branch.*.merge|user.name|user.email) ;;
      *) echo '[chatbotgo-redeploy] installed-app requires a standalone trusted release clone without external Git configuration' >&2; return 1 ;;
    esac
  done <<<"$config"
  version=$(<"$ROOT_DIR/VERSION")
  [[ $version =~ ^[0-9]+\.[0-9]+\.[0-9]+$ && $(chatbotgo_release_git cat-file -t "refs/tags/r$version") == tag ]]
  [[ $(chatbotgo_release_git rev-parse "refs/tags/r$version^{commit}") == "$(chatbotgo_release_git rev-parse HEAD)" ]]
  for path in VERSION scripts/chatbotgo-redeploy.sh scripts/lib/chatbotgo-{runtime-env,build-metadata,image-candidate,quadlet,installed-app,installed-writer,installed-probe,resume-activation,valkey-cutover}.sh; do
    chatbotgo_release_git cat-file blob "HEAD:$path" | cmp -s - "$ROOT_DIR/$path"
  done
}

usage() {
  cat <<'USAGE'
Usage: sudo scripts/chatbotgo-redeploy.sh [options]

rootful Podman + Quadlet(/etc/containers/systemd/chat-bot-go-kakao) 배포다.
순서: candidate provenance·platform 검증 → Quadlet 설치 → DB transport·AI 사전 검사 → bot 정지
→ postgres healthy·롤 정합·PG19 계약 → runtime 인증 → migration → 상태 이관·DB 영수증 확인 → bot 재생성.

Options:
  --no-build       기존 이미지(localhost/chat-bot-go-kakao-chatbotgo-bot:local)를 재사용
  --app-only       검증된 기존 postgres/schema를 유지하고 bot만 교체(--no-build 필수)
  --installed-app-only  기존 설치를 유지하며 앱을 교체(--no-build, 별도 후보 checkout)
  --source-run-id=ID    차단한 구 Valkey primary의 40자리 소문자 hex run_id로 최초 상태 이관 승인
  --fresh-install      선행 상태가 없는 신규 DB에서만 최초 빈 설치 승인
  --infra-only     writer가 없는 호스트에서 postgres·인증까지만 준비(bot은 mask 유지)
  --resume-activation ID  현재 boot의 성공한 migration invocation으로 차단된 bot만 기동(--no-build 필수)
  --pg-major-upgrade  PostgreSQL 18 클러스터를 새 볼륨의 19 클러스터로 dump/restore하고 지문이 같을 때만 설치를 확정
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
  if [[ -n "$RESUME_ACTIVATION" || "$INSTALLED_APP_ONLY" == 1 ]]; then
    local logs="$PROTECTED_ROOT/logs"
    if [[ ! -d "$logs" || -L "$logs" || ! -f "$logs/bot-chatbotgo.log" || -L "$logs/bot-chatbotgo.log" ]]; then
      echo "[chatbotgo-redeploy] activation requires the existing bot log directory and file" >&2
      return 1
    fi
    return 0
  fi

  [[ -d "$ROOT_DIR/logs" ]] || install -Z -d -o "$CHATBOTGO_UID" -g "$CHATBOTGO_GID" -- "$ROOT_DIR/logs"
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

run_postgres19_runtime_contract() {
  local contract_sql="$ROOT_DIR/scripts/db/maintenance/pg19-runtime-contract.sql"

  if [[ ! -f "$contract_sql" || -L "$contract_sql" ]]; then
    echo "[chatbotgo-redeploy] PostgreSQL 19 runtime contract must be a checked-in regular file: $contract_sql" >&2
    return 1
  fi

  if ! podman exec -i chatbotgo-postgres sh -c \
    'exec psql --username postgres --dbname "$POSTGRES_DB" --no-psqlrc --set=ON_ERROR_STOP=1' \
    < "$contract_sql"; then
    echo "[chatbotgo-redeploy] PostgreSQL 19 runtime contract failed; refusing redeploy" >&2
    return 1
  fi
}

verify_postgres_runtime_role() {
  local -a args=(exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh)
  if (( INSTALLED_APP_ONLY )); then args=(exec -i chatbotgo-postgres /bin/sh -s); fi
  if ! podman "${args[@]}"; then
    echo "[chatbotgo-redeploy] PostgreSQL runtime role check failed (TLS authentication or pg_stat_statements); refusing redeploy" >&2
    return 1
  fi
}

hold_postgres_runtime_logins() {
  local idle

  if ! idle="$(podman exec -i chatbotgo-postgres sh -c \
    'exec psql --username postgres --dbname "$POSTGRES_DB" --no-psqlrc --set=ON_ERROR_STOP=1 -Atq' \
    <"$ROOT_DIR/scripts/db/maintenance/hold-runtime-logins.sql")"; then
    echo "[chatbotgo-redeploy] could not hold chatbot_runtime logins; refusing the role reset" >&2
    return 1
  fi
  if [[ "$idle" != t ]]; then
    echo "[chatbotgo-redeploy] chatbot_runtime sessions remain after the writer stop; the role stays NOLOGIN until a redeploy reconciles roles, inspect pg_stat_activity first" >&2
    return 1
  fi
}

reconcile_postgres_roles() {
  log_step "holding chatbot_runtime logins and checking for remaining sessions"
  hold_postgres_runtime_logins
  log_step "reconciling PostgreSQL runtime and migration roles"
  podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh
  log_step "PostgreSQL 19 runtime contract preflight"
  run_postgres19_runtime_contract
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
    "POSTGRES_IMAGE=${POSTGRES_IMAGE_ID}"
    "CHATBOTGO_POSTGRES_CONFIG_DIGEST=${CHATBOTGO_POSTGRES_CONFIG_DIGEST}"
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
  if (( INSTALLED_APP_ONLY )); then
    local toolchain
    toolchain=$(awk '$1=="go" {print $2}' go.mod)
    if [[ ! $toolchain =~ ^[0-9]+\.[0-9]+\.[0-9]+$ || ${metadata%%$'\n'*} != *": go$toolchain" ]] || ! metadata_has_normalized_prefix "$metadata" $'build\t-pgo='; then
      echo "[chatbotgo-redeploy] installed-app candidate lacks the reviewed production toolchain or PGO" >&2
      return 1
    fi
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
  POSTGRES_IMAGE_ID="$(read_env_assignment "$CHATBOTGO_STATE_FILE" POSTGRES_IMAGE || true)"
  CHATBOTGO_POSTGRES_CONFIG_DIGEST="$(chatbotgo_postgres_config_digest)"
  if [[ "$(chatbotgo_running_postgres_config_digest)" != "$CHATBOTGO_POSTGRES_CONFIG_DIGEST" ]]; then
    echo "[chatbotgo-redeploy] app-only cannot change the PostgreSQL configuration (unit sources or host values); run a full redeploy" >&2
    return 1
  fi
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

verify_chatbotgo_candidate_container() {
  verify_container_binary_build_metadata "bot" chatbotgo-bot "/app/chat-bot" "github.com/kapu/chat-bot-go-kakao/cmd/bot"
  verify_running_chatbotgo_candidate_image chatbotgo-bot
  verify_container_image_provenance chatbotgo-bot
}

activate_chatbotgo_candidate() {
  require_chatbotgo_writer_absent
  require_chatbotgo_cutover_receipt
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
    --app-only) APP_ONLY=1 ;;
    --installed-app-only) INSTALLED_APP_ONLY=1 ;;
    --infra-only) INFRA_ONLY=1 ;;
    --pg-major-upgrade) PG_MAJOR_UPGRADE=1 ;;
    --fresh-install)
      [[ -z $CUTOVER_SOURCE ]] || exit 1
      CUTOVER_SOURCE=fresh ;;
    --source-run-id=*)
      [[ -z $CUTOVER_SOURCE && ${1#*=} =~ ^[0-9a-f]{40}$ ]] || exit 1
      CUTOVER_SOURCE=${1#*=} ;;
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

if (( INSTALLED_APP_ONLY )) && { (( BUILD_IMAGE || BUILD_NO_CACHE || APP_ONLY || INFRA_ONLY || FOLLOW_LOGS )) || [[ -n "$RESUME_ACTIVATION" ]]; }; then
  echo "[chatbotgo-redeploy] --installed-app-only can only be used with --no-build" >&2
  exit 1
fi
if (( APP_ONLY == 1 )) && (( BUILD_IMAGE == 1 || BUILD_NO_CACHE == 1 || INFRA_ONLY == 1 )); then
  echo "[chatbotgo-redeploy] --app-only requires --no-build and cannot be combined with --infra-only" >&2
  exit 1
fi
if (( PG_MAJOR_UPGRADE )) && { (( APP_ONLY || INSTALLED_APP_ONLY || INFRA_ONLY )) || [[ -n "$RESUME_ACTIVATION" ]]; }; then
  echo "[chatbotgo-redeploy] --pg-major-upgrade cannot be combined with app-only, installed-app, infra-only or resume modes" >&2
  exit 1
fi
if [[ -n "$RESUME_ACTIVATION" ]] && (( BUILD_IMAGE || BUILD_NO_CACHE || APP_ONLY || INFRA_ONLY || FOLLOW_LOGS )); then
  echo "[chatbotgo-redeploy] --resume-activation can only be used with --no-build" >&2
  exit 1
fi
if [[ -n $CUTOVER_SOURCE ]] && { (( APP_ONLY || INFRA_ONLY )) || [[ -n $RESUME_ACTIVATION || ( $INSTALLED_APP_ONLY == 1 && $CUTOVER_SOURCE == fresh ) ]]; }; then
  echo '[chatbotgo-redeploy] 이 모드에서는 Valkey 원본을 지정할 수 없습니다.' >&2
  exit 1
fi

require_root
if (( INSTALLED_APP_ONLY )); then require_installed_app_source_trust; fi
. "$ROOT_DIR/scripts/lib/chatbotgo-runtime-env.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-build-metadata.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-image-candidate.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-quadlet.sh"
CHATBOTGO_ACTIVATION_PENDING_FILE="${CHATBOTGO_STATE_DIR}/.activation.pending"
. "$ROOT_DIR/scripts/lib/chatbotgo-installed-probe.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-resume-activation.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-valkey-cutover.sh"
for command_name in podman systemctl journalctl go sha256sum flock; do
  require_command "$command_name"
done

if (( INSTALLED_APP_ONLY )); then
  [[ -d "$CHATBOTGO_STATE_DIR" && ! -L "$CHATBOTGO_STATE_DIR" && -f "$CHATBOTGO_STATE_DIR/.redeploy.lock" ]]
  [[ ! -L "$CHATBOTGO_STATE_DIR/.redeploy.lock" && $(stat -c '%u:%a' "$CHATBOTGO_STATE_DIR") == "$EUID:700" ]]
else
  install -d -m 0700 -- "$CHATBOTGO_STATE_DIR"
fi
exec {CHATBOTGO_DEPLOY_LOCK_FD}>>"${CHATBOTGO_STATE_DIR}/.redeploy.lock"
if ! flock -n "$CHATBOTGO_DEPLOY_LOCK_FD"; then
  echo "[chatbotgo-redeploy] another redeploy owns the deployment state" >&2
  exit 1
fi
if [[ -e "$CHATBOTGO_STATE_DIR/installed-app.pending" || -L "$CHATBOTGO_STATE_DIR/installed-app.pending" ||
      -e "$CHATBOTGO_STATE_DIR/installed-app.transition" || -L "$CHATBOTGO_STATE_DIR/installed-app.transition" ]]; then
  echo "[chatbotgo-redeploy] unresolved installed-app attempt; keep the hold and inspect its receipt" >&2
  exit 1
fi
if [[ -e "$CHATBOTGO_STATE_DIR/valkey-import.pending" || -L "$CHATBOTGO_STATE_DIR/valkey-import.pending" ]]; then
  echo '[chatbotgo-redeploy] 미해결 이관입니다. 원본·영수증·writer 차단 상태를 확인하기 전에는 재시도하지 마십시오.' >&2
  exit 1
fi
if [[ -e "$CHATBOTGO_STATE_DIR/.pg-major.pending" || -L "$CHATBOTGO_STATE_DIR/.pg-major.pending" ]]; then
  echo "[chatbotgo-redeploy] unresolved PostgreSQL major upgrade recorded in $CHATBOTGO_STATE_DIR/.pg-major.pending; inspect it before any deployment" >&2
  exit 1
fi
if [[ $CUTOVER_SOURCE =~ ^[0-9a-f]{40}$ ]] && ! require_chatbotgo_valkey_stage_tool; then
  exit 1
fi

cd "$ROOT_DIR"
if (( INSTALLED_APP_ONLY )); then
  . "$ROOT_DIR/scripts/lib/chatbotgo-installed-app.sh"
  load_chatbotgo_protected_root
fi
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

require_runtime_pool_budget
if (( INSTALLED_APP_ONLY )); then
  resolve_and_bind_chatbotgo_candidate_image
  deploy_chatbotgo_installed_app
  exit 0
fi

resolve_and_bind_chatbotgo_candidate_image
render_chatbotgo_bot_interpolated_env
if (( APP_ONLY == 0 )) && [[ -z "$RESUME_ACTIVATION" ]]; then
  check_chatbotgo_postgres_secrets
fi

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
if [[ $CUTOVER_SOURCE == fresh && -n $CURRENT_BOT_IMAGE_ID ]]; then
  if [[ $CURRENT_BOT_IMAGE_ID != "$CHATBOTGO_CANDIDATE_IMAGE_ID" ]] ||
     ! initial_install_matches_candidate || ! require_chatbotgo_writer_absent; then
    echo '[chatbotgo-redeploy] 기존 설치에는 신규 상태를 승인할 수 없습니다.' >&2
    exit 1
  fi
fi
if [[ -n "$RESUME_ACTIVATION" ]]; then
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
if [[ -e "$CHATBOTGO_ACTIVATION_PENDING_FILE" ]]; then
  CHATBOTGO_RETAIN_ROLLBACK=1
fi
if (( INFRA_ONLY == 1 )) && [[ -n "$CURRENT_BOT_IMAGE_ID" ]] &&
  [[ "$(systemctl show -p LoadState --value chatbotgo-bot.service 2>/dev/null || true)" != masked ]]; then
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
  require_chatbotgo_cutover_receipt
else
  require_chatbotgo_writer_stopped_while_pooler_serves
  log_step "checking PostgreSQL image transition"
  bind_verified_postgres_candidate
  if (( PG_MAJOR_UPGRADE )); then
    . "$ROOT_DIR/scripts/lib/chatbotgo-pg-major.sh"
    chatbotgo_pg_major_preflight
  else
    require_chatbotgo_postgres_volume
    guard_postgres_image_transition
  fi
  CHATBOTGO_POSTGRES_CONFIG_DIGEST="$(chatbotgo_postgres_config_digest)"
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
  (
    POSTGRES_IMAGE_ID="$(read_env_assignment "$CHATBOTGO_STATE_FILE" POSTGRES_IMAGE)"
    CHATBOTGO_POSTGRES_CONFIG_DIGEST="$(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_POSTGRES_CONFIG_DIGEST)"
    write_chatbotgo_state "$CURRENT_BOT_IMAGE_ID"
  )
else
  write_chatbotgo_state "$CHATBOTGO_CANDIDATE_IMAGE_ID"
fi
write_chatbotgo_bot_interpolated_env "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.candidate"
store_chatbotgo_podman_secret "$CHATBOTGO_MIGRATION_URL_SECRET" "$CHATBOTGO_VALIDATED_MIGRATION_URL"
reload_chatbotgo_quadlet_units

run_chatbotgo_candidate_preflights

if (( PG_MAJOR_UPGRADE )); then
  chatbotgo_pg_major_begin
else
  commit_chatbotgo_install
fi
log_step "stopping chatbotgo before application replacement"
touch -- "$CHATBOTGO_ACTIVATION_PENDING_FILE"
stop_chatbotgo_writer
require_chatbotgo_writer_absent
write_chatbotgo_state "${CURRENT_BOT_IMAGE_ID:-$CHATBOTGO_CANDIDATE_IMAGE_ID}"
if (( INFRA_ONLY == 0 )); then
  activate_chatbotgo_bot_interpolated_env "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE"
fi

if (( APP_ONLY == 0 )); then
  retire_chatbotgo_pgbouncer
  if (( PG_MAJOR_UPGRADE )); then chatbotgo_pg_major_export; fi
  log_step "applying PostgreSQL configuration"
  store_chatbotgo_postgres_secrets
  ensure_chatbotgo_postgres
  reconcile_postgres_roles
  if (( PG_MAJOR_UPGRADE )); then
    chatbotgo_pg_major_restore
    reconcile_postgres_roles
    commit_chatbotgo_install
    chatbotgo_pg_major_finish
  fi
  preserve_previous_chatbotgo_install
fi
verify_postgres_runtime_role

if (( INFRA_ONLY == 1 )); then
  log_step "--infra-only: PostgreSQL is ready; bot remains masked"
  exit 0
fi

log_step "verifying runtime database authentication with the bot environment"
if ! run_chatbotgo_oneshot chatbotgo-db-runtime-check.service; then
  echo "[chatbotgo-redeploy] runtime database authentication with bot.env failed; bot remains stopped, fix DATABASE_URL and redeploy" >&2
  exit 1
fi

if (( APP_ONLY == 0 )); then
  log_step "running schema migration"
  require_chatbotgo_writer_absent
  if ! run_chatbotgo_oneshot chatbotgo-db-migrate.service; then
    echo "[chatbotgo-redeploy] migration failed or its outcome is unknown; bot remains stopped for operator recovery, do not rerun blindly" >&2
    exit 1
  fi
  if ! complete_chatbotgo_valkey_cutover; then
    echo '[chatbotgo-redeploy] 상태 이관을 수용하지 않았습니다. writer를 열지 말고 차단 상태·대상 영수증을 확인하십시오. 원본과 AOF는 보존합니다.' >&2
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
