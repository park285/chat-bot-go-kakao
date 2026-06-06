#!/usr/bin/env bash

read_env_assignment() {
  local file="$1"
  local key="$2"
  awk -v want="$key" '
    /^[[:space:]]*(#|$)/ { next }
    {
      line = $0
      sub(/^[[:space:]]*export[[:space:]]+/, "", line)
      eq = index(line, "=")
      if (eq == 0) { next }
      key = substr(line, 1, eq - 1)
      sub(/^[[:space:]]+/, "", key)
      sub(/[[:space:]]+$/, "", key)
      if (key == want) { print substr(line, eq + 1); found = 1 }
    }
    END { if (!found) exit 1 }
  ' "$file" | tail -n 1
}

strip_env_value_quotes() {
  local value="$1"
  if [[ "$value" == \"*\" && "$value" == *\" ]]; then printf '%s\n' "${value:1:${#value}-2}"; return; fi
  if [[ "$value" == \'*\' && "$value" == *\' ]]; then printf '%s\n' "${value:1:${#value}-2}"; return; fi
  printf '%s\n' "$value"
}

read_env_assignment_from_files() {
  local key="$1" file candidate value found=0
  shift
  for file in "$@"; do
    if candidate="$(read_env_assignment "$file" "$key" 2>/dev/null)"; then
      found=1
      value="$candidate"
    fi
  done
  (( found == 1 )) || return 1
  strip_env_value_quotes "$value"
}

validate_rendered_env_file() {
  local file="$1" required_key
  shift || true
  if [[ ! -r "$file" ]]; then echo "[chatbotgo-redeploy] rendered env file not readable: $file" >&2; exit 1; fi
  if ! awk '
    /^[[:space:]]*(#|$)/ { next }
    {
      line = $0
      sub(/^[[:space:]]*export[[:space:]]+/, "", line)
      eq = index(line, "=")
      if (eq == 0) { exit 1 }
      key = substr(line, 1, eq - 1)
      sub(/^[[:space:]]+/, "", key)
      sub(/[[:space:]]+$/, "", key)
      if (key !~ /^[A-Za-z_][A-Za-z0-9_]*$/) { exit 1 }
    }
  ' "$file"; then
    echo "[chatbotgo-redeploy] rendered env file has invalid KEY=VALUE format: $file" >&2
    exit 1
  fi
  for required_key in "$@"; do
    if ! read_env_assignment "$file" "$required_key" >/dev/null; then
      echo "[chatbotgo-redeploy] ${file##*/} missing required env key: ${required_key}" >&2
      exit 1
    fi
  done
}

validate_effective_env_keys() {
  local files=() required_key file
  while (($# > 0)); do
    if [[ "$1" == "--" ]]; then shift; break; fi
    files+=("$1"); shift
  done
  for file in "${files[@]}"; do validate_rendered_env_file "$file"; done
  for required_key in "$@"; do
    if ! read_env_assignment_from_files "$required_key" "${files[@]}" >/dev/null; then
      echo "[chatbotgo-redeploy] effective env missing required key: ${required_key}" >&2
      exit 1
    fi
  done
}

require_direct_infra_endpoints() {
  local valkey_url database_url
  valkey_url="$(read_env_assignment_from_files VALKEY_URL "$@" || true)"
  database_url="$(read_env_assignment_from_files DATABASE_URL "$@" || true)"
  [[ -n "$valkey_url" ]] || { echo "[chatbotgo-redeploy] effective env VALKEY_URL is required" >&2; exit 1; }
  [[ -n "$database_url" ]] || { echo "[chatbotgo-redeploy] effective env DATABASE_URL is required" >&2; exit 1; }
  [[ "$valkey_url" != *"host.docker.internal"* ]] || { echo "[chatbotgo-redeploy] effective env uses host.docker.internal for VALKEY_URL; use redis://valkey:6379/... instead" >&2; exit 1; }
  [[ "$database_url" != *"host.docker.internal"* ]] || { echo "[chatbotgo-redeploy] effective env uses host.docker.internal for DATABASE_URL; use postgres://...@postgres:5432/... instead" >&2; exit 1; }
  [[ "$valkey_url" == *"://valkey:"* ]] || { echo "[chatbotgo-redeploy] effective env VALKEY_URL must target the valkey service" >&2; exit 1; }
  [[ "$database_url" == *"@postgres:"* ]] || { echo "[chatbotgo-redeploy] effective env DATABASE_URL must target the postgres service" >&2; exit 1; }
}

chatbotgo_h3_probe_url() {
  local path="$1" h3_addr port
  shift
  h3_addr="$(read_env_assignment_from_files CHATBOTGO_H3_ADDR "$@" || true)"
  h3_addr="${h3_addr:-:31001}"
  if [[ "$h3_addr" =~ :([0-9]+)$ ]]; then port="${BASH_REMATCH[1]}"; else
    echo "[chatbotgo-redeploy] CHATBOTGO_H3_ADDR must end with :port for internal probe" >&2; exit 1
  fi
  printf 'https://127.0.0.1:%s%s\n' "$port" "$path"
}
