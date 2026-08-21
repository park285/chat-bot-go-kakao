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

require_cliproxy_ready() {
  local api_key base_url models_url provider

  base_url="$(read_env_assignment_from_files CLIPROXY_BASE_URL "$@" || true)"
  base_url="$(trim_env_whitespace "$base_url")"
  [[ -n "$base_url" ]] || { echo "[chatbotgo-redeploy] effective env CLIPROXY_BASE_URL is required" >&2; exit 1; }
  api_key="$(read_effective_secret_from_files CLIPROXY_API_KEY "$@" || true)"
  [[ -n "$api_key" ]] || { echo "[chatbotgo-redeploy] effective env CLIPROXY_API_KEY or CLIPROXY_API_KEY_FILE is required" >&2; exit 1; }
  provider="$(read_env_assignment_from_files CLIPROXY_PROVIDER "$@" || true)"
  provider="$(trim_env_whitespace "$provider")"
  provider="${provider,,}"

  case "$base_url" in
    http://*|https://*) ;;
    *) echo "[chatbotgo-redeploy] effective env CLIPROXY_BASE_URL must use http or https" >&2; exit 1 ;;
  esac

  models_url="${base_url%/}"
  case "$provider" in
    google_chat_completions)
      models_url="${models_url}/models"
      ;;
    ""|auto|openai_responses|moonshot_chat_completions|deepseek_chat_completions)
      [[ "$models_url" == */v1 ]] || models_url="${models_url}/v1"
      models_url="${models_url}/models"
      ;;
    *)
      echo "[chatbotgo-redeploy] effective env CLIPROXY_PROVIDER is unsupported: ${provider}" >&2
      exit 1
      ;;
  esac

  if ! printf 'Authorization: Bearer %s\n' "$api_key" | curl --proto '=http,https' --header @- --fail --silent --connect-timeout 2 --max-time 5 --output /dev/null "$models_url"; then
    echo "[chatbotgo-redeploy] CLIProxy authenticated readiness probe failed; refusing to mutate the running stack" >&2
    exit 1
  fi

  echo "[chatbotgo-redeploy] CLIProxy authenticated readiness preflight ok"
}

# 호스트에서 파일 존재를 검사하는 preflight 경로다. 컨테이너 안에서 같은 파일을 가리키는
# deploy/compose/chatbotgo.yml의 CHATBOTGO_METRICS_AUTH_TOKEN_FILE 기본값(/run/chatbotgo/...)과 값이 다르다.
CHATBOTGO_METRICS_AUTH_TOKEN_FILE_DEFAULT="/etc/stack-secrets/chatbotgo/certs/metrics-auth-token"
CHATBOTGO_CONTAINER_CERTS_DIR="/run/chatbotgo/certs"
CHATBOTGO_HOST_CERTS_DIR="/etc/stack-secrets/chatbotgo/certs"
# ADMIN_TOKEN 뒤는 internal/config listOrSecretFile/mapOrSecretFile 경유 키: *_FILE 설정 시
# shared-go envutil secretFile 강한 분기를 타므로 같은 기준으로 검사한다.
CHATBOTGO_OPTIONAL_SECRET_FILE_KEYS=(
  ADMIN_TOKEN
  ADMIN_ROOM_IDS
  ADMIN_USER_IDS
  ADMIN_USER_ROLES
  BANNED_ROOM_IDS
  BANNED_USER_IDS
  CHATBOTGO_HTTP_TRANSPORTS
  DESIGNATED_USER_NAMES
  IMAGE_QUOTA_EXEMPT_ROOM_IDS
  IMAGE_QUOTA_EXEMPT_USER_IDS
  NICKNAME_HISTORY_DISPLAY_LIMITS
)
# envutil.String 경로라 부팅(tls 로딩)은 권한 마스크를 검사하지 않는다.
# 부팅과 동치 기준(존재·regular·판독 가능·비어있지 않음)만 검사한다.
CHATBOTGO_H3_BOOT_FILE_KEYS=(
  CHATBOTGO_H3_CERT_FILE
  CHATBOTGO_H3_KEY_FILE
  CHATBOTGO_H3_CLIENT_CA_FILE
)

require_secret_file_ready() {
  local key="$1" path="$2" mode size

  if [[ -L "$path" ]]; then
    echo "[chatbotgo-redeploy] ${key}_FILE must not be a symlink: ${path}" >&2
    return 1
  fi
  if [[ ! -e "$path" ]]; then
    echo "[chatbotgo-redeploy] ${key}_FILE is missing: ${path}" >&2
    return 1
  fi
  if [[ ! -f "$path" ]]; then
    echo "[chatbotgo-redeploy] ${key}_FILE must be a regular file: ${path}" >&2
    return 1
  fi

  if ! mode="$(stat -c '%a' "$path" 2>/dev/null)" || ! size="$(stat -c '%s' "$path" 2>/dev/null)"; then
    echo "[chatbotgo-redeploy] ${key}_FILE cannot be inspected: ${path}" >&2
    return 1
  fi
  if [[ ! "$mode" =~ ^[0-7]+$ || ! "$size" =~ ^[0-9]+$ ]]; then
    echo "[chatbotgo-redeploy] ${key}_FILE metadata is unusable: ${path}" >&2
    return 1
  fi
  if (( size == 0 )); then
    echo "[chatbotgo-redeploy] ${key}_FILE is empty: ${path}" >&2
    return 1
  fi

  # shared-go envutil secretFile와 같은 기준: owner read 필수, 0o137(실행·group write·other 전체) 금지.
  if (( (8#$mode & 8#400) == 0 || (8#$mode & 8#137) != 0 )); then
    echo "[chatbotgo-redeploy] ${key}_FILE has insecure permissions ${mode}: ${path}" >&2
    return 1
  fi

  if ! grep -q '[^[:space:]]' "$path" 2>/dev/null; then
    echo "[chatbotgo-redeploy] ${key}_FILE is whitespace-only: ${path}" >&2
    return 1
  fi
}

require_boot_file_ready() {
  local key="$1" path="$2"

  if [[ ! -e "$path" ]]; then
    echo "[chatbotgo-redeploy] ${key} is missing: ${path}" >&2
    return 1
  fi
  if [[ ! -f "$path" ]]; then
    echo "[chatbotgo-redeploy] ${key} must be a regular file: ${path}" >&2
    return 1
  fi
  if [[ ! -r "$path" ]]; then
    echo "[chatbotgo-redeploy] ${key} is not readable: ${path}" >&2
    return 1
  fi
  if [[ ! -s "$path" ]]; then
    echo "[chatbotgo-redeploy] ${key} is empty: ${path}" >&2
    return 1
  fi
}

# compose environment: 블록은 shell env -> --env-file(common) -> 기본값 순으로 보간한다.
resolve_metrics_auth_token_file() {
  local common_env_file="$1" value

  value="${CHATBOTGO_METRICS_AUTH_TOKEN_FILE:-}"
  if [[ -z "$value" ]]; then
    value="$(read_env_assignment_from_files CHATBOTGO_METRICS_AUTH_TOKEN_FILE "$common_env_file" || true)"
  fi

  printf '%s\n' "${value:-$CHATBOTGO_METRICS_AUTH_TOKEN_FILE_DEFAULT}"
}

resolve_host_secret_file_path() {
  local path="$1"

  case "$path" in
    "$CHATBOTGO_CONTAINER_CERTS_DIR")
      printf '%s\n' "$CHATBOTGO_HOST_CERTS_DIR"
      ;;
    "$CHATBOTGO_CONTAINER_CERTS_DIR"/*)
      printf '%s/%s\n' "$CHATBOTGO_HOST_CERTS_DIR" "${path#"$CHATBOTGO_CONTAINER_CERTS_DIR"/}"
      ;;
    *)
      printf '%s\n' "$path"
      ;;
  esac
}

trim_env_whitespace() {
  local value="$1"

  value="${value#"${value%%[![:space:]]*}"}"
  value="${value%"${value##*[![:space:]]}"}"
  printf '%s\n' "$value"
}

read_effective_secret_from_files() {
  local key="$1" path
  shift

  local value
  value="$(read_env_assignment_from_files "$key" "$@" || true)"
  value="$(trim_env_whitespace "$value")"
  if [[ -n "$value" ]]; then
    printf '%s\n' "$value"
    return
  fi

  path="$(read_env_assignment_from_files "${key}_FILE" "$@" || true)"
  [[ -n "$path" ]] || return 1
  path="$(resolve_host_secret_file_path "$path")"
  read_validated_secret_file "$key" "$path"
}

read_validated_secret_file() {
  local key="$1" path="$2" file_identity fd opened_identity value

  require_secret_file_ready "$key" "$path" || return 1
  file_identity="$(find "$path" -maxdepth 0 -type f -printf '%D:%i' 2>/dev/null)"
  if [[ -z "$file_identity" ]]; then
    echo "[chatbotgo-redeploy] ${key}_FILE identity is unavailable: ${path}" >&2
    return 1
  fi
  if ! exec {fd}<"$path"; then
    echo "[chatbotgo-redeploy] ${key}_FILE cannot be opened: ${path}" >&2
    return 1
  fi
  opened_identity="$(stat -Lc '%d:%i' "/proc/self/fd/${fd}" 2>/dev/null || true)"
  if [[ "$opened_identity" != "$file_identity" ]]; then
    exec {fd}<&-
    echo "[chatbotgo-redeploy] ${key}_FILE changed while opening: ${path}" >&2
    return 1
  fi

  value="$(cat <&"$fd")"
  exec {fd}<&-
  value="$(trim_env_whitespace "$value")"
  [[ -n "$value" ]] || return 1
  printf '%s\n' "$value"
}

require_runtime_secret_files() {
  local common_env_file="$1" key path failures=0

  path="$(resolve_metrics_auth_token_file "$common_env_file")"
  path="$(resolve_host_secret_file_path "$path")"
  require_secret_file_ready CHATBOTGO_METRICS_AUTH_TOKEN "$path" || failures=$((failures + 1))

  for key in "${CHATBOTGO_OPTIONAL_SECRET_FILE_KEYS[@]}"; do
    path="$(read_env_assignment_from_files "${key}_FILE" "$@" || true)"
    [[ -n "$path" ]] || continue
    path="$(resolve_host_secret_file_path "$path")"
    require_secret_file_ready "$key" "$path" || failures=$((failures + 1))
  done

  for key in "${CHATBOTGO_H3_BOOT_FILE_KEYS[@]}"; do
    path="$(read_env_assignment_from_files "$key" "$@" || true)"
    [[ -n "$path" ]] || continue
    path="$(resolve_host_secret_file_path "$path")"
    require_boot_file_ready "$key" "$path" || failures=$((failures + 1))
  done

  # healthcheck CA는 compose environment: 보간 대상이라 env_file이 아닌 shell -> common 순으로 읽는다.
  path="${CHATBOTGO_H3_CA_CERT_FILE:-}"
  if [[ -z "$path" ]]; then
    path="$(read_env_assignment_from_files CHATBOTGO_H3_CA_CERT_FILE "$common_env_file" || true)"
  fi
  if [[ -n "$path" ]]; then
    path="$(resolve_host_secret_file_path "$path")"
    require_boot_file_ready CHATBOTGO_H3_CA_CERT_FILE "$path" || failures=$((failures + 1))
  fi

  if (( failures > 0 )); then
    echo "[chatbotgo-redeploy] refusing to mutate the running stack: ${failures} runtime secret file(s) failed preflight; check /etc/stack-secrets and re-run" >&2
    exit 1
  fi

  echo "[chatbotgo-redeploy] runtime secret files preflight ok"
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
