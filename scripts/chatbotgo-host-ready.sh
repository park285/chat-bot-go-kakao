#!/usr/bin/env bash
set -euo pipefail

root_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
common_env_file="${CHATBOTGO_COMMON_ENV_FILE:-/etc/stack-secrets/chatbotgo/common.env}"
ip_bin="${CHATBOTGO_IP_BIN:-ip}"
max_attempts="${CHATBOTGO_READY_MAX_ATTEMPTS:-90}"

. "$root_dir/scripts/lib/chatbotgo-runtime-env.sh"

bind_ip="$(read_env_assignment "$common_env_file" TAILSCALE_BIND_IP 2>/dev/null || true)"
bind_ip="$(strip_env_value_quotes "$bind_ip")"

if ! chatbotgo_validate_ipv4 "$bind_ip"; then
  echo "[chatbotgo-host-ready] common.env must provide an IPv4 TAILSCALE_BIND_IP" >&2
  exit 1
fi
if [[ ! "$max_attempts" =~ ^[1-9][0-9]*$ ]]; then
  echo "[chatbotgo-host-ready] CHATBOTGO_READY_MAX_ATTEMPTS must be a positive integer" >&2
  exit 1
fi

for (( attempt = 1; attempt <= max_attempts; attempt++ )); do
  if "$ip_bin" -4 addr show tailscale0 2>/dev/null | grep -Fq "inet ${bind_ip}/32"; then
    exit 0
  fi
  if (( attempt < max_attempts )); then
    sleep 1
  fi
done

echo "[chatbotgo-host-ready] tailscale0 is missing the configured TAILSCALE_BIND_IP after ${max_attempts} attempts" >&2
exit 1
