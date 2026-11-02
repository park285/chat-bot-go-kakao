#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
TIMEOUT_SECONDS=90
MIGRATION_TIMEOUT_SECONDS=300
BUILD_FLAG="--build"
BUILD_NO_CACHE=0
FOLLOW_LOGS=0
SKIP_HEALTH=0
APP_ONLY=0
export CHATBOTGO_COMMON_ENV_FILE="${CHATBOTGO_COMMON_ENV_FILE:-/etc/stack-secrets/chatbotgo/common.env}"
export CHATBOTGO_BOT_ENV_FILE="${CHATBOTGO_BOT_ENV_FILE:-/etc/stack-secrets/chatbotgo/bot.env}"
export CHATBOTGO_MIGRATOR_ENV_FILE="${CHATBOTGO_MIGRATOR_ENV_FILE:-/etc/stack-secrets/chatbotgo/migrator.env}"
export CHATBOTGO_IMAGE_REF="${CHATBOTGO_IMAGE_REF:-chat-bot-go-kakao-chatbotgo-bot:local}"
CHATBOTGO_EFFECTIVE_REQUIRED_KEYS=(DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN SERVER_PORT)

. "$ROOT_DIR/scripts/lib/chatbotgo-runtime-env.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-build-metadata.sh"
. "$ROOT_DIR/scripts/lib/chatbotgo-image-candidate.sh"

usage() {
  cat <<'EOF'
Usage: scripts/chatbotgo-redeploy.sh [options]

Options:
  --no-build       Reuse existing images and only restart the stack
  --app-only       검증된 기존 infra/schema를 유지하고 bot만 교체(--no-build 필수)
  --no-cache       Rebuild chatbotgo images without Docker layer cache
  --follow-logs    Follow bot logs after a successful deploy
  --skip-health    Skip HTTP health/ready verification
  --timeout SEC    Health check timeout in seconds (default: 90)
  -h, --help       Show this help
EOF
}

require_command() {
  local cmd="$1"
  if ! command -v "$cmd" >/dev/null 2>&1; then
    echo "[chatbotgo-redeploy] required command not found: $cmd" >&2
    exit 1
  fi
}

ensure_runtime_user_env() {
  export CHATBOTGO_UID="${CHATBOTGO_UID:-$(chatbotgo_runtime_user_id)}"
  export CHATBOTGO_GID="${CHATBOTGO_GID:-$(chatbotgo_runtime_group_id)}"

  if [[ "$CHATBOTGO_UID" == "0" || "$CHATBOTGO_GID" == "0" ]]; then
    echo "[chatbotgo-redeploy] refusing to run containers as root; set CHATBOTGO_UID/GID to a non-root runtime identity" >&2
    exit 1
  fi

  mkdir -p "$ROOT_DIR/logs"
  touch "$ROOT_DIR/logs/bot-chatbotgo.log"
}

compose() {
  "$ROOT_DIR/scripts/chatbotgo-compose.sh" "$@"
}

infra_compose() {
  "$ROOT_DIR/scripts/chatbotgo-compose.sh" --infra "$@"
}

log_step() {
  printf '\n[chatbotgo-redeploy] %s\n' "$1"
}

dump_failure_context() {
  echo >&2
  echo "[chatbotgo-redeploy] deployment verification failed; dumping compose status and recent logs" >&2
  compose ps >&2 || true
  compose logs --tail 60 bot-chatbotgo >&2 || true
}

wait_for_http_ok() {
  local name="$1"
  local url="$2"
  local deadline now body

  deadline=$(( $(date +%s) + TIMEOUT_SECONDS ))

  while true; do
    if body="$(curl -fsS "$url" 2>/dev/null)"; then
      echo "[chatbotgo-redeploy] ${name}: ${body}"
      return 0
    fi

    now="$(date +%s)"
    if (( now >= deadline )); then
      echo "[chatbotgo-redeploy] timed out waiting for ${name}: ${url}" >&2
      return 1
    fi

    sleep 2
  done
}

wait_for_infra_service_healthy() {
  local service="$1"
  local deadline now container_id status

  deadline=$(( $(date +%s) + TIMEOUT_SECONDS ))

  while true; do
    container_id="$(infra_compose ps -q "$service" 2>/dev/null || true)"
    if [[ -n "$container_id" ]]; then
      status="$(docker inspect -f '{{if .State.Health}}{{.State.Health.Status}}{{else}}{{.State.Status}}{{end}}' "$container_id" 2>/dev/null || true)"
      if [[ "$status" == "healthy" || "$status" == "running" ]]; then
        echo "[chatbotgo-redeploy] ${service} infra status: ${status}"
        return 0
      fi
    fi

    now="$(date +%s)"
    if (( now >= deadline )); then
      echo "[chatbotgo-redeploy] timed out waiting for infra service ${service}" >&2
      return 1
    fi

    sleep 2
  done
}

run_postgres18_runtime_contract() {
  local contract_sql="$ROOT_DIR/scripts/db/maintenance/pg18-runtime-contract.sql"

  if [[ ! -f "$contract_sql" || -L "$contract_sql" ]]; then
    echo "[chatbotgo-redeploy] PostgreSQL 18 runtime contract must be a checked-in regular file: $contract_sql" >&2
    return 1
  fi

  # dbname을 컨테이너의 POSTGRES_DB에서 읽는다. 계약의 pg_extension 검사는 DB 스코프라
  # 기본 postgres DB로 접속하면 통과 여부가 뒤집힌다.
  if ! infra_compose exec -T postgres sh -c \
    'exec psql --username postgres --dbname "$POSTGRES_DB" --no-psqlrc --set=ON_ERROR_STOP=1' \
    < "$contract_sql"; then
    echo "[chatbotgo-redeploy] PostgreSQL 18 runtime contract failed; refusing redeploy" >&2
    return 1
  fi
}

# h3-only 컨테이너는 host TCP로 검증할 수 없어 컨테이너 내부 healthcheck(H3)에 위임한다.
wait_for_bot_container_healthy() {
  local deadline now container_id status

  deadline=$(( $(date +%s) + TIMEOUT_SECONDS ))

  while true; do
    container_id="$(compose ps -q bot-chatbotgo 2>/dev/null || true)"
    if [[ -n "$container_id" ]]; then
      status="$(docker inspect -f '{{if .State.Health}}{{.State.Health.Status}}{{else}}{{.State.Status}}{{end}}' "$container_id" 2>/dev/null || true)"
      if [[ "$status" == "healthy" ]]; then
        echo "[chatbotgo-redeploy] bot container health: ${status}"
        return 0
      fi
    fi

    now="$(date +%s)"
    if (( now >= deadline )); then
      echo "[chatbotgo-redeploy] timed out waiting for bot container health (last: ${status:-unknown})" >&2
      return 1
    fi

    sleep 2
  done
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

  if ! docker cp "$container_id:$container_path" "$tmp_copy" >/dev/null 2>&1; then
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

  docker inspect --format "{{ index .Config.Labels \"${label}\" }}" "$container_id"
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
    --no-build)
      BUILD_FLAG=""
      shift
      ;;
    --app-only)
      APP_ONLY=1
      shift
      ;;
    --no-cache)
      BUILD_NO_CACHE=1
      shift
      ;;
    --follow-logs)
      FOLLOW_LOGS=1
      shift
      ;;
    --skip-health)
      SKIP_HEALTH=1
      shift
      ;;
    --timeout)
      TIMEOUT_SECONDS="${2:-}"
      if [[ -z "$TIMEOUT_SECONDS" ]]; then
        echo "[chatbotgo-redeploy] --timeout requires a value" >&2
        exit 1
      fi
      if [[ ! "$TIMEOUT_SECONDS" =~ ^[0-9]+$ || "$TIMEOUT_SECONDS" -lt 1 ]]; then
        echo "[chatbotgo-redeploy] --timeout must be a positive integer" >&2
        exit 1
      fi
      shift 2
      ;;
    -h|--help)
      usage
      exit 0
      ;;
    *)
      echo "[chatbotgo-redeploy] unknown option: $1" >&2
      usage >&2
      exit 1
      ;;
  esac
done

if (( APP_ONLY == 1 )) && { [[ -n "$BUILD_FLAG" ]] || (( BUILD_NO_CACHE == 1 || SKIP_HEALTH == 1 )); }; then
  echo "[chatbotgo-redeploy] --app-only requires --no-build and full health verification" >&2
  exit 1
fi

require_command docker
require_command curl
require_command go
require_command timeout

cd "$ROOT_DIR"
ensure_runtime_user_env
validate_effective_env_keys "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE" -- "${CHATBOTGO_EFFECTIVE_REQUIRED_KEYS[@]}"
validate_rendered_env_file "$CHATBOTGO_MIGRATOR_ENV_FILE"
require_migration_database_endpoint "$CHATBOTGO_MIGRATOR_ENV_FILE"
require_direct_infra_endpoints "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE"
require_runtime_secret_files "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE"
BOT_INTERNAL_HEALTH_URL="$(chatbotgo_h3_probe_url /health)"
configure_chatbotgo_build_metadata "$ROOT_DIR"

log_step "redeploying chatbotgo stack"
log_step "runtime uid/gid: ${CHATBOTGO_UID}:${CHATBOTGO_GID}"
if [[ -n "$BUILD_FLAG" ]]; then
  log_step "build provenance: version=${VERSION}, revision=${REVISION}; dependency versions and sums come from reviewed go.mod/go.sum"
  log_step "building go binaries on host"
  build_host_binaries_in_temp_dir
  log_step "building chatbotgo images"
  if (( BUILD_NO_CACHE == 1 )); then
    compose build --no-cache bot-chatbotgo
  else
    compose build bot-chatbotgo
  fi
fi

resolve_and_bind_chatbotgo_candidate_image

if (( APP_ONLY == 1 )); then
  log_step "checking unchanged schema inputs and existing infra"
  CURRENT_BOT_ID="$(compose ps -a -q bot-chatbotgo)"
  if [[ ! "$CURRENT_BOT_ID" =~ ^[0-9a-f]{12,64}$ ]]; then
    echo "[chatbotgo-redeploy] app-only requires exactly one existing bot container" >&2
    exit 1
  fi
  CURRENT_BOT_REVISION="$(docker inspect --format '{{index .Config.Labels "org.opencontainers.image.revision"}}' "$CURRENT_BOT_ID")"
  verify_chatbotgo_app_only_revision "$CURRENT_BOT_REVISION"
  wait_for_infra_service_healthy valkey
  wait_for_infra_service_healthy postgres
else
  log_step "checking shared infra transition"
  bind_verified_postgres_candidate
  guard_postgres_image_transition
  bind_verified_valkey_candidate
fi

log_step "validating database TLS in runtime and migrator mounts"
compose run --rm --no-deps --entrypoint /app/db-migrate bot-chatbotgo --check-database-transport runtime
DATABASE_MIGRATION_URL="$CHATBOTGO_VALIDATED_MIGRATION_URL" \
DATABASE_MIGRATION_URL_FILE='' \
  "$ROOT_DIR/scripts/chatbotgo-compose.sh" --profile tools run --rm --no-deps \
    -e DATABASE_MIGRATION_URL -e DATABASE_MIGRATION_URL_FILE \
    db-migrate-chatbotgo --check-database-transport migration

log_step "validating runtime configuration and AI provider readiness"
compose run --rm --no-deps --entrypoint /app/chat-bot bot-chatbotgo --check-ai-providers

log_step "stopping chatbotgo before application replacement"
compose stop bot-chatbotgo

if (( APP_ONLY == 0 )); then
  log_step "starting shared infra services"
  infra_compose up -d valkey postgres
  wait_for_infra_service_healthy valkey
  wait_for_infra_service_healthy postgres

  log_step "reconciling PostgreSQL runtime and migration roles"
  infra_compose exec -T postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh

  log_step "PostgreSQL 18 runtime contract preflight"
  run_postgres18_runtime_contract

  log_step "running schema migration"
  DATABASE_MIGRATION_URL="$CHATBOTGO_VALIDATED_MIGRATION_URL" \
  DATABASE_MIGRATION_URL_FILE='' \
    timeout --foreground --signal=TERM --kill-after=10s "${MIGRATION_TIMEOUT_SECONDS}s" \
      "$ROOT_DIR/scripts/chatbotgo-compose.sh" --profile tools run --rm --no-deps \
        -e DATABASE_MIGRATION_URL -e DATABASE_MIGRATION_URL_FILE db-migrate-chatbotgo
fi

log_step "starting chatbotgo services"
compose up -d --no-build --no-deps --force-recreate bot-chatbotgo

log_step "current compose status"
compose ps

BOT_CONTAINER_ID="$(compose ps -q bot-chatbotgo 2>/dev/null || true)"
if [[ -z "$BOT_CONTAINER_ID" ]]; then
  echo "[chatbotgo-redeploy] bot-chatbotgo container id not found after compose up" >&2
  dump_failure_context
  exit 1
fi

if (( SKIP_HEALTH == 0 )); then
  wait_for_bot_container_healthy || {
    dump_failure_context
    exit 1
  }
  docker exec "$BOT_CONTAINER_ID" /app/healthcheck "$BOT_INTERNAL_HEALTH_URL" || {
    dump_failure_context
    exit 1
  }
  echo "[chatbotgo-redeploy] bot /health (H3): ok"
fi

verify_container_binary_build_metadata "bot" "$BOT_CONTAINER_ID" "/app/chat-bot" "github.com/kapu/chat-bot-go-kakao/cmd/bot" || {
  dump_failure_context
  exit 1
}
verify_running_chatbotgo_candidate_image "$BOT_CONTAINER_ID" || {
  dump_failure_context
  exit 1
}
verify_container_image_provenance "$BOT_CONTAINER_ID" || {
  dump_failure_context
  exit 1
}

log_step "redeploy completed successfully"

if (( FOLLOW_LOGS == 1 )); then
  log_step "following logs"
  compose logs -f --tail 40 bot-chatbotgo
fi
