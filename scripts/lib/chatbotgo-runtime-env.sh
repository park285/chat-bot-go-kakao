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

chatbotgo_runtime_user_id() {
  if [[ -n "${SUDO_UID:-}" && "${SUDO_UID:-0}" != "0" ]]; then
    printf '%s\n' "$SUDO_UID"
    return
  fi
  id -u
}

chatbotgo_runtime_group_id() {
  local group_entry

  group_entry="$(getent group chatbotgo-runtime 2>/dev/null || true)"
  if [[ -n "$group_entry" ]]; then
    printf '%s\n' "$group_entry" | awk -F: '{print $3}'
    return
  fi
  id -g
}

chatbotgo_validate_ipv4() {
  local address="$1" octet
  local -a octets

  [[ "$address" =~ ^([0-9]{1,3}\.){3}[0-9]{1,3}$ ]] || return 1
  IFS=. read -r -a octets <<<"$address"
  for octet in "${octets[@]}"; do
    (( 10#$octet <= 255 )) || return 1
  done
}

chatbotgo_select_inventory_ipv4() {
  local ambient="$1" canonical="$2"

  chatbotgo_validate_ipv4 "$canonical" || return 1
  [[ -z "$ambient" || "$ambient" == "$canonical" ]] || return 1
  printf '%s' "$canonical"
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

service_url_query_preserves_authority() {
  local url="$1" query pair key

  [[ "$url" != *"#"* ]] || return 1
  [[ "$url" == *"?"* ]] || return 0
  query="${url#*\?}"
  while true; do
    pair="${query%%&*}"
    key="${pair%%=*}"
    [[ "$key" =~ ^[A-Za-z_][A-Za-z0-9_]*$ ]] || return 1
    case "${key,,}" in
      host|hostaddr|port|user|username|password|passfile|service|servicefile|database|dbname)
        return 1
        ;;
    esac
    [[ "$query" == *"&"* ]] || break
    query="${query#*&}"
  done
}

service_url_targets() {
  local url="$1" expected_host="$2" expected_port="$3" require_userinfo="$4" scheme candidate allowed=0 rest authority userinfo hostport
  shift 4

  [[ "$url" == *"://"* && ! "$url" =~ [[:space:]] ]] || return 1
  scheme="${url%%://*}"
  for candidate in "$@"; do
    if [[ "$scheme" == "$candidate" ]]; then
      allowed=1
      break
    fi
  done
  (( allowed == 1 )) || return 1

  rest="${url#*://}"
  authority="${rest%%[/?#]*}"
  [[ -n "$authority" ]] || return 1
  if [[ "$authority" == *"@"* ]]; then
    userinfo="${authority%@*}"
    [[ -n "$userinfo" && "$userinfo" != *"@"* ]] || return 1
  elif [[ "$require_userinfo" == "true" ]]; then
    return 1
  fi

  hostport="${authority##*@}"
  [[ "$hostport" == "${expected_host}:${expected_port}" ]] || return 1
  service_url_query_preserves_authority "$url"
}

require_direct_infra_endpoints() {
  local valkey_url database_url
  valkey_url="$(read_env_assignment_from_files VALKEY_URL "$@" || true)"
  database_url="$(read_env_assignment_from_files DATABASE_URL "$@" || true)"
  [[ -n "$valkey_url" ]] || { echo "[chatbotgo-redeploy] effective env VALKEY_URL is required" >&2; exit 1; }
  [[ -n "$database_url" ]] || { echo "[chatbotgo-redeploy] effective env DATABASE_URL is required" >&2; exit 1; }
  service_url_targets "$valkey_url" valkey 6379 false redis || { echo "[chatbotgo-redeploy] effective env VALKEY_URL must use redis and target valkey:6379 directly" >&2; exit 1; }
  service_url_targets "$database_url" postgres 5432 true postgres postgresql || { echo "[chatbotgo-redeploy] effective env DATABASE_URL must use postgres/postgresql and target postgres:5432 directly" >&2; exit 1; }
}

require_migration_database_endpoint() {
  local migration_url migration_file relative_path host_path
  migration_url="$(read_env_assignment_from_files DATABASE_MIGRATION_URL "$@" || true)"
  migration_file="$(read_env_assignment_from_files DATABASE_MIGRATION_URL_FILE "$@" || true)"
  migration_url="$(trim_env_whitespace "$migration_url")"
  migration_file="$(trim_env_whitespace "$migration_file")"

  if [[ -n "$migration_url" && -n "$migration_file" ]]; then
    echo "[chatbotgo-redeploy] migrator env must set exactly one of DATABASE_MIGRATION_URL or DATABASE_MIGRATION_URL_FILE" >&2
    exit 1
  fi
  if [[ -z "$migration_url" && -z "$migration_file" ]]; then
    echo "[chatbotgo-redeploy] migrator env DATABASE_MIGRATION_URL or DATABASE_MIGRATION_URL_FILE is required" >&2
    exit 1
  fi

  if [[ -n "$migration_file" ]]; then
    case "$migration_file" in
      "$CHATBOTGO_CONTAINER_MIGRATOR_SECRETS_DIR"/*) ;;
      *)
        echo "[chatbotgo-redeploy] DATABASE_MIGRATION_URL_FILE must be inside the migrator-only ${CHATBOTGO_CONTAINER_MIGRATOR_SECRETS_DIR}/ directory" >&2
        exit 1
        ;;
    esac
    relative_path="${migration_file#"$CHATBOTGO_CONTAINER_MIGRATOR_SECRETS_DIR"/}"
    if [[ -z "$relative_path" || "$relative_path" == */* || "$relative_path" == "." || "$relative_path" == ".." ]]; then
      echo "[chatbotgo-redeploy] DATABASE_MIGRATION_URL_FILE must name one file in ${CHATBOTGO_CONTAINER_MIGRATOR_SECRETS_DIR}/" >&2
      exit 1
    fi
    host_path="$(resolve_host_migrator_secret_file_path "$migration_file")"
    if ! migration_url="$(read_validated_secret_file DATABASE_MIGRATION_URL "$host_path")"; then
      exit 1
    fi
  fi

  service_url_targets "$migration_url" postgres 5432 true postgres postgresql || { echo "[chatbotgo-redeploy] migrator env must use postgres/postgresql and target the postgres service directly on port 5432" >&2; exit 1; }
  CHATBOTGO_VALIDATED_MIGRATION_URL="$migration_url"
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
CHATBOTGO_CONTAINER_MIGRATOR_SECRETS_DIR="/run/chatbotgo/migrator"
CHATBOTGO_HOST_MIGRATOR_SECRETS_DIR="/etc/stack-secrets/chatbotgo/migrator"
# 이 값은 source 이후 chatbotgo-redeploy.sh가 마이그레이션 컨테이너에 명시적으로 전달한다.
# shellcheck disable=SC2034
CHATBOTGO_VALIDATED_MIGRATION_URL=""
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
CHATBOTGO_COMPOSE_H3_BOOT_FILES=(
  "CHATBOTGO_H3_CERT_FILE:chatbotgo-h3.crt"
  "CHATBOTGO_H3_KEY_FILE:chatbotgo-h3.key"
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

  if [[ -L "$path" ]]; then
    echo "[chatbotgo-redeploy] ${key} must not be a symlink: ${path}" >&2
    return 1
  fi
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

resolve_host_migrator_secret_file_path() {
  local path="$1"

  case "$path" in
    "$CHATBOTGO_CONTAINER_MIGRATOR_SECRETS_DIR"/*)
      printf '%s/%s\n' "$CHATBOTGO_HOST_MIGRATOR_SECRETS_DIR" "${path#"$CHATBOTGO_CONTAINER_MIGRATOR_SECRETS_DIR"/}"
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
  local common_env_file="$1" key path spec filename bot_visible_migration_path failures=0

  # bot에 migration 권한이 노출되지 않도록 DSN은 migrator 전용 mount로만 전달한다.
  bot_visible_migration_path="${CHATBOTGO_HOST_CERTS_DIR}/database-migration-url"
  if [[ -e "$bot_visible_migration_path" || -L "$bot_visible_migration_path" ]]; then
    echo "[chatbotgo-redeploy] migration credential must not be present in the bot-visible cert directory: ${bot_visible_migration_path}" >&2
    failures=$((failures + 1))
  fi

  path="$(resolve_metrics_auth_token_file "$common_env_file")"
  path="$(resolve_host_secret_file_path "$path")"
  require_secret_file_ready CHATBOTGO_METRICS_AUTH_TOKEN "$path" || failures=$((failures + 1))

  for key in "${CHATBOTGO_OPTIONAL_SECRET_FILE_KEYS[@]}"; do
    path="$(read_env_assignment_from_files "${key}_FILE" "$@" || true)"
    [[ -n "$path" ]] || continue
    path="$(resolve_host_secret_file_path "$path")"
    require_secret_file_ready "$key" "$path" || failures=$((failures + 1))
  done

  for spec in "${CHATBOTGO_COMPOSE_H3_BOOT_FILES[@]}"; do
    key="${spec%%:*}"
    filename="${spec#*:}"
    path="${CHATBOTGO_HOST_CERTS_DIR}/${filename}"
    require_boot_file_ready "$key" "$path" || failures=$((failures + 1))
  done

  # healthcheck CA는 bot이 mount한 cert directory의 고정 파일만 허용한다.
  path="${CHATBOTGO_H3_CA_CERT_FILE:-}"
  if [[ -z "$path" ]]; then
    path="$(read_env_assignment_from_files CHATBOTGO_H3_CA_CERT_FILE "$common_env_file" || true)"
  fi
  if [[ -n "$path" && "$path" != "$CHATBOTGO_CONTAINER_CERTS_DIR/iris-ca.pem" ]]; then
    echo "[chatbotgo-redeploy] HEALTHCHECK_CA_CERT_FILE must use the Compose-owned ${CHATBOTGO_CONTAINER_CERTS_DIR}/iris-ca.pem" >&2
    failures=$((failures + 1))
  fi
  path="$CHATBOTGO_CONTAINER_CERTS_DIR/iris-ca.pem"
  path="$(resolve_host_secret_file_path "$path")"
  require_boot_file_ready HEALTHCHECK_CA_CERT_FILE "$path" || failures=$((failures + 1))

  if (( failures > 0 )); then
    echo "[chatbotgo-redeploy] refusing to mutate the running stack: ${failures} runtime secret file(s) failed preflight; check /etc/stack-secrets and re-run" >&2
    exit 1
  fi

  echo "[chatbotgo-redeploy] runtime secret files preflight ok"
}

chatbotgo_h3_probe_url() {
  local path="$1"
  [[ "$path" == /* ]] || { echo "[chatbotgo-redeploy] internal H3 probe path must be absolute" >&2; exit 1; }
  printf 'https://127.0.0.1:31001%s\n' "$path"
}

bind_verified_valkey_candidate() {
  local -a image_refs=()
  local image_id platform

  mapfile -t image_refs < <(infra_compose config --images valkey | awk 'NF && !seen[$0]++')
  if [[ "${#image_refs[@]}" -ne 1 ]]; then
    echo "[chatbotgo-redeploy] Valkey must resolve to one image" >&2
    return 1
  fi

  image_id="$(docker image inspect --format '{{.Id}}' "${image_refs[0]}" 2>/dev/null || true)"
  if [[ ! "$image_id" =~ ^sha256:[0-9a-f]{64}$ ]]; then
    echo "[chatbotgo-redeploy] Valkey candidate image is unavailable locally; refusing redeploy" >&2
    return 1
  fi
  platform="$(docker image inspect --format '{{.Os}}/{{.Architecture}}' "$image_id" 2>/dev/null || true)"
  if [[ "$platform" != linux/amd64 ]]; then
    echo "[chatbotgo-redeploy] Valkey candidate image must use linux/amd64; refusing redeploy" >&2
    return 1
  fi

  VALKEY_IMAGE="$image_id"
  export VALKEY_IMAGE
  mapfile -t image_refs < <(infra_compose config --images valkey | awk 'NF && !seen[$0]++')
  if [[ "${#image_refs[@]}" -ne 1 || "${image_refs[0]}" != "$image_id" ]]; then
    echo "[chatbotgo-redeploy] Valkey image ID binding failed" >&2
    return 1
  fi
}

bind_verified_postgres_candidate() {
  local -a image_refs=()
  local image_id platform revision toolchain source
  local owned_ref='iris-stack-postgres:18.6-gosu-abfbf36aa6e8db5967697d0a8bca82d3c2c9c2b8'

  mapfile -t image_refs < <(infra_compose config --images postgres | awk 'NF && !seen[$0]++')
  if [[ "${#image_refs[@]}" -ne 1 ]]; then
    echo "[chatbotgo-redeploy] PostgreSQL must resolve to one image" >&2
    return 1
  fi
  if [[ "${image_refs[0]}" == "$owned_ref" ]]; then
    image_id="$(docker image inspect --format '{{.Id}}' "$owned_ref" 2>/dev/null || true)"
    platform="$(docker image inspect --format '{{.Os}}/{{.Architecture}}' "$owned_ref" 2>/dev/null || true)"
    revision="$(docker image inspect --format '{{index .Config.Labels "org.opencontainers.image.revision"}}' "$owned_ref" 2>/dev/null || true)"
    toolchain="$(docker image inspect --format '{{index .Config.Labels "io.hololive.gosu.toolchain"}}' "$owned_ref" 2>/dev/null || true)"
    source="$(docker image inspect --format '{{index .Config.Labels "org.opencontainers.image.source"}}' "$owned_ref" 2>/dev/null || true)"
    if [[ ! "$image_id" =~ ^sha256:[0-9a-f]{64}$ || "$platform" != linux/amd64 ||
          "$revision" != abfbf36aa6e8db5967697d0a8bca82d3c2c9c2b8 ||
          "$toolchain" != go1.27.2 || "$source" != https://github.com/park285/hololive-bot ]]; then
      echo "[chatbotgo-redeploy] source-built PostgreSQL image provenance mismatch" >&2
      return 1
    fi
    POSTGRES_IMAGE="$image_id"
    export POSTGRES_IMAGE
    mapfile -t image_refs < <(infra_compose config --images postgres | awk 'NF && !seen[$0]++')
    if [[ "${#image_refs[@]}" -ne 1 || "${image_refs[0]}" != "$image_id" ]]; then
      echo "[chatbotgo-redeploy] PostgreSQL image ID binding failed" >&2
      return 1
    fi
  elif [[ ! "${image_refs[0]}" =~ ^[^[:space:]@]+@sha256:[0-9a-f]{64}$ ]]; then
    echo "[chatbotgo-redeploy] PostgreSQL image must be the reviewed local build or one name@sha256 digest" >&2
    return 1
  fi
}

guard_postgres_image_transition() {
  local container_id current current_id data_volume desired desired_id volume_name

  desired="$(infra_compose config --images postgres 2>/dev/null | head -n1)"
  if [[ -z "$desired" ]]; then
    echo "[chatbotgo-redeploy] postgres target image is unavailable; refusing redeploy" >&2
    exit 1
  fi

  container_id="$(infra_compose ps --all -q postgres 2>/dev/null || true)"
  if [[ -z "$container_id" ]]; then
    for volume_name in pgdata18 pgdata; do
      data_volume="$(docker volume ls -q \
        --filter label=com.docker.compose.project=chat-bot-go-kakao \
        --filter "label=com.docker.compose.volume=${volume_name}" 2>/dev/null | head -n1)"
      if [[ -n "$data_volume" ]]; then
        current="absent-container-with-${volume_name}"
        break
      fi
    done
    if [[ -z "${current:-}" ]]; then
      return 0
    fi
  else
    current="$(docker inspect --format '{{.Config.Image}}' "$container_id" 2>/dev/null || true)"
    if [[ -z "$current" ]]; then
      echo "[chatbotgo-redeploy] postgres container image is unavailable; refusing redeploy" >&2
      exit 1
    fi
    current_id="$(docker inspect --format '{{.Image}}' "$container_id" 2>/dev/null || true)"
    desired_id="$(docker image inspect --format '{{.Id}}' "$desired" 2>/dev/null || true)"
    if [[ -n "$current_id" && "$current_id" == "$desired_id" ]]; then
      return 0
    fi
  fi

  if [[ "$current" == "$desired" ]]; then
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
