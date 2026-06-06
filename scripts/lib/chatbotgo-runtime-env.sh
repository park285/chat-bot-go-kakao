#!/usr/bin/env bash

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
