#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
COMPOSE_FILE="$ROOT_DIR/deploy/compose/chatbotgo.yml"
INFRA_COMPOSE_FILE="$ROOT_DIR/deploy/compose/infra.yml"
BOT_INTERNAL_HEALTH_URL="https://127.0.0.1:31001/health"
TIMEOUT_SECONDS=90
BUILD_FLAG="--build"
BUILD_NO_CACHE=0
FOLLOW_LOGS=0
SKIP_HEALTH=0
export CHATBOTGO_COMMON_ENV_FILE="${CHATBOTGO_COMMON_ENV_FILE:-/run/chatbotgo/common.env}"
export CHATBOTGO_BOT_ENV_FILE="${CHATBOTGO_BOT_ENV_FILE:-/run/chatbotgo/bot.env}"
CHATBOTGO_COMMON_REQUIRED_KEYS=(DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN VALKEY_URL)
CHATBOTGO_BOT_REQUIRED_KEYS=(DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN SERVER_PORT VALKEY_URL)

usage() {
  cat <<'EOF'
Usage: scripts/chatbotgo-redeploy.sh [options]

Options:
  --no-build       Reuse existing images and only restart the stack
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

read_env_assignment() {
  local file="$1"
  local key="$2"
  local line

  line="$(grep -E "^${key}=" "$file" | tail -n 1 || true)"
  if [[ -z "$line" ]]; then
    return 1
  fi

  printf '%s\n' "${line#*=}"
}

require_direct_infra_endpoints() {
  local file
  local valkey_url database_url

  for file in "$@"; do
  if [[ ! -f "$file" ]]; then
    echo "[chatbotgo-redeploy] required env file not found: $file" >&2
    exit 1
  fi

  valkey_url="$(read_env_assignment "$file" "VALKEY_URL" || true)"
  database_url="$(read_env_assignment "$file" "DATABASE_URL" || true)"

  if [[ -z "$valkey_url" ]]; then
    echo "[chatbotgo-redeploy] ${file##*/} VALKEY_URL is required" >&2
    exit 1
  fi

  if [[ -z "$database_url" ]]; then
    echo "[chatbotgo-redeploy] ${file##*/} DATABASE_URL is required" >&2
    exit 1
  fi

  if [[ "$valkey_url" == *"host.docker.internal"* ]]; then
    echo "[chatbotgo-redeploy] ${file##*/} uses host.docker.internal for VALKEY_URL; use redis://valkey:6379/... instead" >&2
    exit 1
  fi

  if [[ "$database_url" == *"host.docker.internal"* ]]; then
    echo "[chatbotgo-redeploy] ${file##*/} uses host.docker.internal for DATABASE_URL; use postgres://...@postgres:5432/... instead" >&2
    exit 1
  fi

  if [[ "$valkey_url" != *"://valkey:"* ]]; then
    echo "[chatbotgo-redeploy] ${file##*/} VALKEY_URL must target the valkey service" >&2
    exit 1
  fi

  if [[ "$database_url" != *"@postgres:"* ]]; then
    echo "[chatbotgo-redeploy] ${file##*/} DATABASE_URL must target the postgres service" >&2
    exit 1
  fi
  done
}

validate_rendered_env_file() {
  local file="$1"
  shift || true
  local required_key

  if [[ ! -r "$file" ]]; then
    echo "[chatbotgo-redeploy] rendered env file not readable: $file" >&2
    exit 1
  fi

  if ! awk '
    /^[[:space:]]*(#|$)/ { next }
    index($0, "=") == 0 { exit 1 }
    {
      key = substr($0, 1, index($0, "=") - 1)
      sub(/^[[:space:]]+/, "", key)
      sub(/[[:space:]]+$/, "", key)
      if (key !~ /^[A-Za-z_][A-Za-z0-9_]*$/) { exit 1 }
    }
  ' "$file"; then
    echo "[chatbotgo-redeploy] rendered env file has invalid KEY=VALUE format: $file" >&2
    exit 1
  fi

  for required_key in "$@"; do
    if ! grep -Eq "^${required_key}=" "$file"; then
      echo "[chatbotgo-redeploy] ${file##*/} missing required env key: ${required_key}" >&2
      exit 1
    fi
  done
}

ensure_runtime_user_env() {
  export CHATBOTGO_UID="${CHATBOTGO_UID:-$(runtime_user_id)}"
  export CHATBOTGO_GID="${CHATBOTGO_GID:-$(runtime_group_id)}"

  mkdir -p "$ROOT_DIR/logs"
  touch "$ROOT_DIR/logs/bot-chatbotgo.log"
}

runtime_user_id() {
  if [[ -n "${SUDO_UID:-}" && "${SUDO_UID:-0}" != "0" ]]; then
    printf '%s\n' "$SUDO_UID"
    return
  fi

  id -u
}

runtime_group_id() {
  local group_entry

  group_entry="$(getent group chatbotgo-runtime 2>/dev/null || true)"
  if [[ -n "$group_entry" ]]; then
    printf '%s\n' "$group_entry" | awk -F: '{print $3}'
    return
  fi

  id -g
}

compose() {
  docker compose -f "$COMPOSE_FILE" "$@"
}

infra_compose() {
  docker compose -f "$INFRA_COMPOSE_FILE" "$@"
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

guard_postgres_image_transition() {
  local container_id current desired

  container_id="$(infra_compose ps -q postgres 2>/dev/null || true)"
  if [[ -z "$container_id" ]]; then
    return 0
  fi

  current="$(docker inspect --format '{{.Config.Image}}' "$container_id" 2>/dev/null || true)"
  desired="$(infra_compose config --images postgres 2>/dev/null | head -n1)"
  if [[ -z "$current" || -z "$desired" || "$current" == "$desired" ]]; then
    return 0
  fi

  if [[ "${ALLOW_PG_IMAGE_SWAP:-0}" == "1" ]]; then
    echo "[chatbotgo-redeploy] postgres image transition approved via ALLOW_PG_IMAGE_SWAP=1 (${current} -> ${desired})"
    return 0
  fi

  echo "[chatbotgo-redeploy] postgres image transition pending: running=${current}, compose=${desired}" >&2
  echo "[chatbotgo-redeploy] refusing to recreate postgres; verify the data volume matches the target version (major upgrades need dump->restore), then re-run with ALLOW_PG_IMAGE_SWAP=1" >&2
  exit 1
}

verify_container_binary_matches_host() {
  local name="$1"
  local container_id="$2"
  local host_path="$3"
  local container_path="$4"
  local host_hash container_hash tmp_copy

  tmp_copy="$(mktemp)"
  # shellcheck disable=SC2064
  trap "rm -f '$tmp_copy'" RETURN

  host_hash="$(sha256sum "$host_path" | awk '{print $1}')"
  if ! docker cp "$container_id:$container_path" "$tmp_copy" >/dev/null 2>&1; then
    echo "[chatbotgo-redeploy] ${name} could not copy ${container_path} from container for hash check" >&2
    return 1
  fi
  container_hash="$(sha256sum "$tmp_copy" | awk '{print $1}')"

  if [[ "$host_hash" != "$container_hash" ]]; then
    echo "[chatbotgo-redeploy] ${name} binary hash differs (host vs container build environment): host=${host_hash} container=${container_hash}" >&2
    return 1
  fi

  echo "[chatbotgo-redeploy] ${name} binary hash verified: ${host_hash}"
}

while (($# > 0)); do
  case "$1" in
    --no-build)
      BUILD_FLAG=""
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

require_command docker
require_command curl

cd "$ROOT_DIR"
ensure_runtime_user_env
validate_rendered_env_file "$CHATBOTGO_COMMON_ENV_FILE" "${CHATBOTGO_COMMON_REQUIRED_KEYS[@]}"
validate_rendered_env_file "$CHATBOTGO_BOT_ENV_FILE" "${CHATBOTGO_BOT_REQUIRED_KEYS[@]}"
require_direct_infra_endpoints "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE"

log_step "redeploying chatbotgo stack"
log_step "runtime uid/gid: ${CHATBOTGO_UID}:${CHATBOTGO_GID}"
if [[ -n "$BUILD_FLAG" ]]; then
  log_step "building go binaries on host"
  scripts/build-go-binaries.sh
  log_step "building chatbotgo images"
  if (( BUILD_NO_CACHE == 1 )); then
    compose build --no-cache bot-chatbotgo
  else
    compose build bot-chatbotgo
  fi
fi

log_step "starting shared infra services"
guard_postgres_image_transition
infra_compose up -d valkey postgres
wait_for_infra_service_healthy valkey
wait_for_infra_service_healthy postgres

log_step "running schema migration"
compose run --rm --no-deps --entrypoint /app/db-migrate bot-chatbotgo

log_step "starting chatbotgo services"
compose up -d --force-recreate bot-chatbotgo

log_step "current compose status"
compose ps

BOT_CONTAINER_ID="$(compose ps -q bot-chatbotgo)"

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

verify_container_binary_matches_host "bot" "$BOT_CONTAINER_ID" "$ROOT_DIR/bin/bot" "/app/chat-bot" || {
  dump_failure_context
  exit 1
}

log_step "redeploy completed successfully"

if (( FOLLOW_LOGS == 1 )); then
  log_step "following logs"
  compose logs -f --tail 40 bot-chatbotgo
fi
