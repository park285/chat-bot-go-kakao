#!/usr/bin/env bash
set -euo pipefail

root_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
compose="$root_dir/deploy/compose/chatbotgo.yml"

fail() {
  echo "chatbotgo topology contract failed: $*" >&2
  exit 1
}

write_common_env_fixture() {
  local target="$1" tailscale_bind_ip="$2"

  printf 'TAILSCALE_BIND_IP=%s\n' "$tailscale_bind_ip" >"$target"
  printf 'IRIS_PEER_IPV4=192.0.2.20\nIMAGE_QUOTA_DAILY=10\nCLIPROXY_BASE_URL=http://example.invalid/v1\nGOOGLE_CLOUD_PROJECT=test-project\n' >>"$target"
  for key in POSTGRES_PASSWORD CHATBOT_DB_PASSWORD CHATBOT_DB_MIGRATOR_PASSWORD POSTGRES_EXPORTER_PASSWORD; do
    printf '%s=%s\n' "$key" 'contract-fixture-not-a-secret' >>"$target"
  done
}

tmpdir="$(mktemp -d)"
trap 'rm -rf "$tmpdir"' EXIT
write_common_env_fixture "$tmpdir/common.env" 192.0.2.10
printf '' >"$tmpdir/bot.env"
printf '' >"$tmpdir/migrator.env"
export CHATBOTGO_BOT_ENV_FILE="$tmpdir/bot.env"
export CHATBOTGO_MIGRATOR_ENV_FILE="$tmpdir/migrator.env"
printf '#!/usr/bin/env bash\nprintf "1: tailscale0    inet 192.0.2.10/32 scope global tailscale0\\n"\n' >"$tmpdir/ip"
chmod +x "$tmpdir/ip"
CHATBOTGO_COMMON_ENV_FILE="$tmpdir/common.env" CHATBOTGO_IP_BIN="$tmpdir/ip" CHATBOTGO_READY_MAX_ATTEMPTS=1 \
  "$root_dir/scripts/chatbotgo-host-ready.sh"

printf 'TAILSCALE_BIND_IP=not-an-ip\n' >"$tmpdir/common.env"
if CHATBOTGO_COMMON_ENV_FILE="$tmpdir/common.env" CHATBOTGO_IP_BIN="$tmpdir/ip" CHATBOTGO_READY_MAX_ATTEMPTS=1 \
  "$root_dir/scripts/chatbotgo-host-ready.sh" >/dev/null 2>&1; then
  fail "invalid inventory address was accepted"
fi

write_common_env_fixture "$tmpdir/common.env" 192.0.2.10
rendered="$(CHATBOTGO_COMMON_ENV_FILE="$tmpdir/common.env" CHATBOTGO_UID=1234 CHATBOTGO_GID=2345 \
  "$root_dir/scripts/chatbotgo-compose.sh" config)"
[[ "$(grep -Fc 'vnic-kapu-iris-seoul-fk=192.0.2.20' <<<"$rendered")" -eq 1 ]] ||
  fail "short Iris alias did not render from the inventory override"
[[ "$(grep -Fc 'vnic-kapu-iris-seoul-fk.tail742dd8.ts.net=192.0.2.20' <<<"$rendered")" -eq 1 ]] ||
  fail "FQDN Iris alias did not render from the inventory override"

if env -u CHATBOTGO_RUNTIME_IDENTITY CHATBOTGO_UID=0 CHATBOTGO_GID=0 TAILSCALE_BIND_IP=192.0.2.10 IRIS_PEER_IPV4=192.0.2.20 \
  IMAGE_QUOTA_DAILY=10 CLIPROXY_BASE_URL=http://example.invalid/v1 GOOGLE_CLOUD_PROJECT=test-project \
  docker compose --env-file "$tmpdir/common.env" -f "$compose" config >/dev/null 2>&1; then
  fail "legacy UID/GID variables bypassed the wrapper and rendered a root identity"
fi
if CHATBOTGO_COMMON_ENV_FILE="$tmpdir/common.env" CHATBOTGO_UID=0 CHATBOTGO_GID=0 \
  "$root_dir/scripts/chatbotgo-compose.sh" config >/dev/null 2>&1; then
  fail "compose wrapper accepted a root identity"
fi

write_common_env_fixture "$tmpdir/missing-bind.env" ""
if env -u TAILSCALE_BIND_IP CHATBOTGO_COMMON_ENV_FILE="$tmpdir/missing-bind.env" CHATBOTGO_UID=1234 CHATBOTGO_GID=2345 \
  "$root_dir/scripts/chatbotgo-compose.sh" --infra config >/dev/null 2>&1; then
  fail "infra rendered without an inventory bind address"
fi
if POSTGRES_PASSWORD='' CHATBOTGO_COMMON_ENV_FILE="$tmpdir/common.env" CHATBOTGO_UID=1234 CHATBOTGO_GID=2345 \
  "$root_dir/scripts/chatbotgo-compose.sh" --infra config >/dev/null 2>&1; then
  fail "infra rendered without a PostgreSQL password"
fi

printf 'TAILSCALE_BIND_IP=192.0.2.10\nIRIS_PEER_IPV4=999.0.0.1\n' >"$tmpdir/invalid.env"
if CHATBOTGO_COMMON_ENV_FILE="$tmpdir/invalid.env" CHATBOTGO_UID=1234 CHATBOTGO_GID=2345 \
  "$root_dir/scripts/chatbotgo-compose.sh" config >/dev/null 2>&1; then
  fail "invalid peer inventory was accepted"
fi

if CHATBOTGO_COMMON_ENV_FILE="$tmpdir/common.env" CHATBOTGO_UID=1234 CHATBOTGO_GID=2345 \
  TAILSCALE_BIND_IP=192.0.2.11 IRIS_PEER_IPV4=192.0.2.20 \
  "$root_dir/scripts/chatbotgo-compose.sh" config >/dev/null 2>&1; then
  fail "ambient bind mismatch overrode canonical inventory"
fi

mapfile -t infra_services < <(CHATBOTGO_COMMON_ENV_FILE="$tmpdir/common.env" CHATBOTGO_UID=1234 CHATBOTGO_GID=2345 \
  "$root_dir/scripts/chatbotgo-compose.sh" --infra config --services | LC_ALL=C sort)
[[ "${infra_services[*]}" == 'postgres valkey' ]] || fail "infra compose owns an application service"

if CHATBOTGO_COMMON_ENV_FILE="$tmpdir/common.env" CHATBOTGO_UID=1234 CHATBOTGO_GID=2345 \
  TAILSCALE_BIND_IP=192.0.2.10 IRIS_PEER_IPV4=192.0.2.21 \
  "$root_dir/scripts/chatbotgo-compose.sh" config >/dev/null 2>&1; then
  fail "ambient peer mismatch overrode canonical inventory"
fi

echo "chatbotgo topology contract passed"
