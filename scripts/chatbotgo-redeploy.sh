#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
COMPOSE_FILE="$ROOT_DIR/docker-compose.chatbotgo.yml"
INFRA_COMPOSE_FILE="$ROOT_DIR/docker-compose.yml"
BOT_URL="http://127.0.0.1:31001"
TIMEOUT_SECONDS=90
BUILD_FLAG="--build"
BUILD_NO_CACHE=0
FOLLOW_LOGS=0
SKIP_HEALTH=0

usage() {
  cat <<'EOF'
Usage: scripts/chatbotgo-redeploy.sh [options]

Options:
  --no-build       Reuse existing images and only restart the stack
  --no-cache       Rebuild chatbotgo images without Docker layer cache
  --follow-logs    Follow bot/memory-service logs after a successful deploy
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
  local file="$1"
  local valkey_url database_url

  if [[ ! -f "$file" ]]; then
    echo "[chatbotgo-redeploy] required env file not found: $file" >&2
    exit 1
  fi

  valkey_url="$(read_env_assignment "$file" "VALKEY_URL" || true)"
  database_url="$(read_env_assignment "$file" "DATABASE_URL" || true)"

  if [[ "$valkey_url" == *"host.docker.internal"* ]]; then
    echo "[chatbotgo-redeploy] ${file##*/} uses host.docker.internal for VALKEY_URL; use redis://valkey:6379/... instead" >&2
    exit 1
  fi

  if [[ "$database_url" == *"host.docker.internal"* ]]; then
    echo "[chatbotgo-redeploy] ${file##*/} uses host.docker.internal for DATABASE_URL; use postgres://...@postgres:5432/... instead" >&2
    exit 1
  fi

  if [[ -n "$valkey_url" && "$valkey_url" != *"://valkey:"* ]]; then
    echo "[chatbotgo-redeploy] ${file##*/} VALKEY_URL must target the valkey service, got: $valkey_url" >&2
    exit 1
  fi

  if [[ -n "$database_url" && "$database_url" != *"@postgres:"* ]]; then
    echo "[chatbotgo-redeploy] ${file##*/} DATABASE_URL must target the postgres service, got: $database_url" >&2
    exit 1
  fi
}

ensure_runtime_user_env() {
  export CHATBOTGO_UID="${CHATBOTGO_UID:-$(runtime_user_id)}"
  export CHATBOTGO_GID="${CHATBOTGO_GID:-$(runtime_group_id)}"

  mkdir -p "$ROOT_DIR/logs"
  touch "$ROOT_DIR/logs/bot-chatbotgo.log" "$ROOT_DIR/logs/memory-service-chatbotgo.log"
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
  compose logs --tail 60 bot-chatbotgo memory-service >&2 || true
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

wait_for_container_http_ok() {
  local name="$1"
  local container_id="$2"
  local url="$3"
  local deadline now body

  deadline=$(( $(date +%s) + TIMEOUT_SECONDS ))

  while true; do
    if body="$(docker exec "$container_id" wget -qO- "$url" 2>/dev/null)"; then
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

verify_container_binary_matches_host() {
  local name="$1"
  local container_id="$2"
  local host_path="$3"
  local container_path="$4"
  local host_hash container_hash

  host_hash="$(sha256sum "$host_path" | awk '{print $1}')"
  container_hash="$(docker exec "$container_id" sha256sum "$container_path" | awk '{print $1}')"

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
require_direct_infra_endpoints "$ROOT_DIR/.env.chatbotgo"
require_direct_infra_endpoints "$ROOT_DIR/.env.chatbotgo.memory"

log_step "redeploying chatbotgo stack"
log_step "runtime uid/gid: ${CHATBOTGO_UID}:${CHATBOTGO_GID}"
if [[ -n "$BUILD_FLAG" ]]; then
  log_step "building go binaries on host"
  scripts/build-go-binaries.sh
  log_step "building chatbotgo images"
  if (( BUILD_NO_CACHE == 1 )); then
    compose build --no-cache bot-chatbotgo memory-service
  else
    compose build bot-chatbotgo memory-service
  fi
fi

log_step "starting shared infra services"
infra_compose up -d valkey postgres
wait_for_infra_service_healthy valkey
wait_for_infra_service_healthy postgres

log_step "running memory schema migration"
compose run --rm --no-deps --entrypoint /app/memory-migrate memory-service

log_step "starting chatbotgo services"
compose up -d --force-recreate bot-chatbotgo memory-service

log_step "current compose status"
compose ps

if (( SKIP_HEALTH == 0 )); then
  wait_for_http_ok "bot /health" "$BOT_URL/health" || {
    dump_failure_context
    exit 1
  }
  wait_for_http_ok "bot /ready" "$BOT_URL/ready" || {
    dump_failure_context
    exit 1
  }

  MEMORY_CONTAINER_ID="$(compose ps -q memory-service)"
  if [[ -z "$MEMORY_CONTAINER_ID" ]]; then
    dump_failure_context
    exit 1
  fi

  wait_for_container_http_ok "memory-service /health" "$MEMORY_CONTAINER_ID" "http://127.0.0.1:30002/health" || {
    dump_failure_context
    exit 1
  }
  wait_for_container_http_ok "memory-service /ready" "$MEMORY_CONTAINER_ID" "http://127.0.0.1:30002/ready" || {
    dump_failure_context
    exit 1
  }
fi

BOT_CONTAINER_ID="$(compose ps -q bot-chatbotgo)"
MEMORY_CONTAINER_ID="${MEMORY_CONTAINER_ID:-$(compose ps -q memory-service)}"

verify_container_binary_matches_host "bot" "$BOT_CONTAINER_ID" "$ROOT_DIR/bin/bot" "/app/chat-bot" || {
  dump_failure_context
  exit 1
}

verify_container_binary_matches_host "memory-service" "$MEMORY_CONTAINER_ID" "$ROOT_DIR/bin/memory-service" "/app/memory-service" || {
  dump_failure_context
  exit 1
}

log_step "redeploy completed successfully"

if (( FOLLOW_LOGS == 1 )); then
  log_step "following logs"
  compose logs -f --tail 40 bot-chatbotgo memory-service
fi
