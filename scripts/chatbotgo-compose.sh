#!/usr/bin/env bash
set -euo pipefail

root_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
compose_file="$root_dir/deploy/compose/chatbotgo.yml"
if [[ "${1:-}" == --infra ]]; then
  compose_file="$root_dir/deploy/compose/infra.yml"
  shift
fi
if (( $# == 0 )); then
  echo 'usage: scripts/chatbotgo-compose.sh [--infra] <docker compose arguments...>' >&2
  exit 2
fi

export CHATBOTGO_COMMON_ENV_FILE="${CHATBOTGO_COMMON_ENV_FILE:-/etc/stack-secrets/chatbotgo/common.env}"
export CHATBOTGO_BOT_ENV_FILE="${CHATBOTGO_BOT_ENV_FILE:-/etc/stack-secrets/chatbotgo/bot.env}"
export CHATBOTGO_MIGRATOR_ENV_FILE="${CHATBOTGO_MIGRATOR_ENV_FILE:-/etc/stack-secrets/chatbotgo/migrator.env}"

. "$root_dir/scripts/lib/chatbotgo-runtime-env.sh"

export CHATBOTGO_UID="${CHATBOTGO_UID:-$(chatbotgo_runtime_user_id)}"
export CHATBOTGO_GID="${CHATBOTGO_GID:-$(chatbotgo_runtime_group_id)}"
if [[ ! "$CHATBOTGO_UID" =~ ^[1-9][0-9]*$ || ! "$CHATBOTGO_GID" =~ ^[1-9][0-9]*$ ]]; then
  echo 'chatbotgo compose requires a non-root runtime identity' >&2
  exit 1
fi
export CHATBOTGO_RUNTIME_IDENTITY="${CHATBOTGO_UID}:${CHATBOTGO_GID}"

canonical_bind_ip="$(read_env_assignment "$CHATBOTGO_COMMON_ENV_FILE" TAILSCALE_BIND_IP 2>/dev/null || true)"
canonical_peer_ip="$(read_env_assignment "$CHATBOTGO_COMMON_ENV_FILE" IRIS_PEER_IPV4 2>/dev/null || true)"
canonical_bind_ip="$(strip_env_value_quotes "$canonical_bind_ip")"
canonical_peer_ip="$(strip_env_value_quotes "$canonical_peer_ip")"
if ! TAILSCALE_BIND_IP="$(chatbotgo_select_inventory_ipv4 "${TAILSCALE_BIND_IP:-}" "$canonical_bind_ip")"; then
  echo 'chatbotgo compose TAILSCALE_BIND_IP must equal the common.env inventory' >&2
  exit 1
fi
if ! IRIS_PEER_IPV4="$(chatbotgo_select_inventory_ipv4 "${IRIS_PEER_IPV4:-}" "$canonical_peer_ip")"; then
  echo 'chatbotgo compose IRIS_PEER_IPV4 must equal the common.env inventory' >&2
  exit 1
fi
export TAILSCALE_BIND_IP IRIS_PEER_IPV4

exec docker compose --env-file "$CHATBOTGO_COMMON_ENV_FILE" -f "$compose_file" "$@"
