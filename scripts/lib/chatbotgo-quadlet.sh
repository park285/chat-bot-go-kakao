#!/usr/bin/env bash

CHATBOTGO_QUADLET_SOURCE_DIR="${ROOT_DIR}/deploy/quadlet/chat-bot-go-kakao"
CHATBOTGO_QUADLET_DIR="${CHATBOTGO_QUADLET_DIR:-/etc/containers/systemd/chat-bot-go-kakao}"
CHATBOTGO_STATE_DIR="${CHATBOTGO_STATE_DIR:-/var/lib/chat-bot-go-kakao}"
CHATBOTGO_STATE_FILE="${CHATBOTGO_STATE_DIR}/quadlet.env"
CHATBOTGO_FRESH_INSTALL_FILE="${CHATBOTGO_STATE_DIR}/.fresh-install.pending"
CHATBOTGO_ACTIVATION_PENDING_FILE="${CHATBOTGO_STATE_DIR}/.activation.pending"
CHATBOTGO_BOT_INTERPOLATED_ENV_FILE="${CHATBOTGO_STATE_DIR}/bot-interpolated.env"
CHATBOTGO_QUADLET_GENERATOR="${CHATBOTGO_QUADLET_GENERATOR:-/usr/libexec/podman/quadlet}"
CHATBOTGO_INSTALL_PENDING=0
CHATBOTGO_QUADLET_UNITS=(
  chatbotgo-postgres.service
  chatbotgo-db-transport-preflight.service
  chatbotgo-db-migrate-preflight.service
  chatbotgo-bot-preflight.service
  chatbotgo-db-runtime-check.service
  chatbotgo-db-migrate.service
  chatbotgo-bot.service
)
CHATBOTGO_POSTGRES_SECRETS=(
  "chatbotgo-postgres-password:POSTGRES_PASSWORD"
  "chatbotgo-db-password:CHATBOT_DB_PASSWORD"
  "chatbotgo-db-migrator-password:CHATBOT_DB_MIGRATOR_PASSWORD"
  "chatbotgo-postgres-exporter-password:POSTGRES_EXPORTER_PASSWORD"
)
# shellcheck disable=SC2034 # scripts/chatbotgo-redeploy.sh가 migration URL secret 이름으로 읽는다.
CHATBOTGO_MIGRATION_URL_SECRET=chatbotgo-migration-url
CHATBOTGO_BOT_INTERPOLATED_KEYS=(
  "LOG_MAX_SIZE_MB|LOG_MAX_SIZE_MB|5|"
  "LOG_MAX_BACKUPS|LOG_MAX_BACKUPS|5|"
  "LOG_MAX_AGE_DAYS|LOG_MAX_AGE_DAYS|30|"
  "LOG_COMPRESS|LOG_COMPRESS|true|"
  "LOG_LEVEL|LOG_LEVEL||"
  "MESSAGES_PATH|MESSAGES_PATH||"
  "PROMPTS_PATH|PROMPTS_PATH||"
  "HTTP_READ_HEADER_TIMEOUT|HTTP_READ_HEADER_TIMEOUT||"
  "HTTP_IDLE_TIMEOUT|HTTP_IDLE_TIMEOUT||"
  "HTTP_SHUTDOWN_TIMEOUT|HTTP_SHUTDOWN_TIMEOUT||"
  "READY_RUNTIME_PUBLIC|READY_RUNTIME_PUBLIC||"
  "HEALTHCHECK_SERVER_NAME|CHATBOTGO_H3_SERVER_NAME|chatbotgo.kapu.ts.net|"
  "CHATBOTGO_METRICS_ADDR|CHATBOTGO_METRICS_ADDR|0.0.0.0:31091|"
  "CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK|CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK|true|"
  "CHATBOTGO_METRICS_AUTH_TOKEN_FILE|CHATBOTGO_METRICS_AUTH_TOKEN_FILE|/run/chatbotgo/certs/metrics-auth-token|"
  "CHATBOTGO_PPROF_ADDR|CHATBOTGO_PPROF_ADDR||"
  "SESSION_TTL|SESSION_TTL||"
  "VALKEY_DISABLE_CACHE|VALKEY_DISABLE_CACHE||"
  "GUARD_ENABLED|GUARD_ENABLED||"
  "GUARD_CACHE_SIZE|GUARD_CACHE_SIZE||"
  "GUARD_CACHE_TTL|GUARD_CACHE_TTL||"
  "GUARD_RULEPACKS_DIR|GUARD_RULEPACKS_DIR||"
  "IRIS_HTTP_TIMEOUT_SECONDS|IRIS_HTTP_TIMEOUT_SECONDS||"
  "IMAGE_QUOTA_DAILY|IMAGE_QUOTA_DAILY||required"
  "IMAGE_VISION_MIN_BUDGET|IMAGE_VISION_MIN_BUDGET||"
  "IMAGE_VISION_TIMEOUT|IMAGE_VISION_TIMEOUT||"
  "OPENAI_API_KEY|OPENAI_API_KEY||"
  "OPENAI_API_KEY_FILE|OPENAI_API_KEY_FILE||"
  "DEEPSEEK_API_KEY|DEEPSEEK_API_KEY||"
  "DEEPSEEK_API_KEY_FILE|DEEPSEEK_API_KEY_FILE||"
  "AI_MODEL_CONTEXT_WINDOW_FALLBACK|AI_MODEL_CONTEXT_WINDOW_FALLBACK||"
  "CHAT_PROVIDER|CHATBOTGO_CHAT_PROVIDER|vertex|"
  "CHAT_MODEL|CHATBOTGO_CHAT_MODEL|gemini-4-argon|"
  "VERTEX_THINKING_LEVEL|VERTEX_THINKING_LEVEL|low|"
  "GEMINI_API_KEY_FILE|GEMINI_API_KEY_FILE||"
  "GEMINI_THINKING_LEVEL|GEMINI_THINKING_LEVEL|low|"
  "ANTHROPIC_API_KEY_FILE|ANTHROPIC_API_KEY_FILE||"
  "ANTHROPIC_WORKSPACE_ID|ANTHROPIC_WORKSPACE_ID||"
  "ANTHROPIC_EFFORT|ANTHROPIC_EFFORT||"
  "WEB_SEARCH_MODE|WEB_SEARCH_MODE|native|"
  "GOOGLE_CLOUD_PROJECT|GOOGLE_CLOUD_PROJECT||"
)

chatbotgo_host_platform() {
  podman info --format '{{.Host.OS}}/{{.Host.Arch}}'
}

chatbotgo_common_env_value() {
  local key="$1" raw

  if [[ -v "$key" ]]; then
    printf '%s' "${!key}"
    return 0
  fi
  raw="$(read_env_assignment "$CHATBOTGO_COMMON_ENV_FILE" "$key" 2>/dev/null)" || return 0
  strip_env_value_quotes "$raw" | tr -d '\n'
}

render_chatbotgo_bot_interpolated_env() {
  local spec target source default required value

  CHATBOTGO_BOT_INTERPOLATED_LINES=()
  for spec in "${CHATBOTGO_BOT_INTERPOLATED_KEYS[@]}"; do
    IFS='|' read -r target source default required <<<"$spec"
    value="$(chatbotgo_common_env_value "$source")" || return 1
    [[ -n "$value" ]] || value="$default"
    if [[ -z "$value" && "$required" == required ]]; then
      echo "[chatbotgo-redeploy] ${source} must be set in common.env" >&2
      return 1
    fi
    if [[ "$value" == *$'\n'* || "$value" == *$'\r'* ]]; then
      echo "[chatbotgo-redeploy] ${source} must be a single-line value" >&2
      return 1
    fi
    CHATBOTGO_BOT_INTERPOLATED_LINES+=("${target}=${value}")
  done
}

activate_chatbotgo_bot_interpolated_env() {
  local out="$1"

  mv -f -- "${out}.candidate" "$out"
}

write_chatbotgo_bot_interpolated_env() {
  local out="$1" tmp

  install -d -m 0700 -- "$(dirname -- "$out")"
  tmp="$(mktemp "$(dirname -- "$out")/.bot-interpolated.env.XXXXXX")"
  chmod 0600 -- "$tmp"
  printf '%s\n' "${CHATBOTGO_BOT_INTERPOLATED_LINES[@]}" >"$tmp"
  mv -f -- "$tmp" "$out"
}

chatbotgo_state_value_is_plain() {
  [[ "$1" =~ ^[A-Za-z0-9_./:@+=-]+$ ]]
}

write_chatbotgo_state_file() {
  local tmp line key value

  for line in "$@"; do
    key="${line%%=*}"
    value="${line#*=}"
    if [[ ! "$key" =~ ^[A-Z][A-Z0-9_]*$ ]] || ! chatbotgo_state_value_is_plain "$value"; then
      echo "[chatbotgo-redeploy] refusing to write unsafe Quadlet state value for ${key}" >&2
      return 1
    fi
  done
  install -d -m 0700 -- "$CHATBOTGO_STATE_DIR"
  tmp="$(mktemp "${CHATBOTGO_STATE_DIR}/.quadlet.env.XXXXXX")"
  printf '%s\n' '# scripts/chatbotgo-redeploy.sh가 관리한다. 직접 고치지 않는다.' "$@" >"$tmp"
  chmod 0600 -- "$tmp"
  mv -f -- "$tmp" "$CHATBOTGO_STATE_FILE"
}

chatbotgo_postgres_config_digest() {
  local file
  {
    for file in chatbotgo-postgres.container chatbotgo.network chatbotgo-pgdata19.volume; do
      printf '%s\0' "$file"
      cat -- "${CHATBOTGO_QUADLET_SOURCE_DIR}/${file}"
    done
    while IFS= read -r -d '' file; do
      printf '%s\0' "${file#"$ROOT_DIR/"}"
      cat -- "$file"
    done < <(find "$ROOT_DIR/deploy/postgres" "$ROOT_DIR/scripts/init-db" -type f -print0 | sort -z)
    printf '%s\0' \
      "POSTGRES_IMAGE=${POSTGRES_IMAGE_ID}" \
      "TAILSCALE_BIND_IP=${TAILSCALE_BIND_IP}" \
      "CHATBOTGO_ROOT=${ROOT_DIR}"
  } | sha256sum | awk '{ print $1 }'
}

chatbotgo_previous_quadlet_dir() {
  printf '%s/.chatbotgo-quadlet.previous\n' "$(dirname -- "$(dirname -- "$CHATBOTGO_QUADLET_DIR")")"
}

install_chatbotgo_quadlet_units() {
  local parent staging previous temporary

  parent="$(dirname -- "$CHATBOTGO_QUADLET_DIR")"
  previous="$(chatbotgo_previous_quadlet_dir)"
  install -d -m 0755 -- "$parent"
  staging="$(mktemp -d "$(dirname -- "$parent")/.chatbotgo-quadlet.XXXXXX")"
  if ! cp -RL -- "${CHATBOTGO_QUADLET_SOURCE_DIR}/." "$staging/" ||
    ! chmod -R u=rwX,go=rX -- "$staging"; then
    rm -rf -- "$staging"
    echo "[chatbotgo-redeploy] failed to stage Quadlet units" >&2
    return 1
  fi
  if ! QUADLET_UNIT_DIRS="$staging" "$CHATBOTGO_QUADLET_GENERATOR" -dryrun >/dev/null; then
    rm -rf -- "$staging"
    echo "[chatbotgo-redeploy] Quadlet dry-run rejected the staged units; nothing was installed" >&2
    return 1
  fi
  if [[ "${1:-}" == --mask-bot ]]; then
    temporary="$(mktemp "${CHATBOTGO_FRESH_INSTALL_FILE}.XXXXXX")" || return
    if ! printf '%s\n' "$CHATBOTGO_CANDIDATE_IMAGE_ID" >"$temporary" ||
      ! chmod 0600 -- "$temporary" || ! mv -- "$temporary" "$CHATBOTGO_FRESH_INSTALL_FILE"; then
      rm -f -- "$temporary"
      rm -rf -- "$staging"
      return 1
    fi
    if ! systemctl mask chatbotgo-bot.service; then
      rm -rf -- "$staging"
      return 1
    fi
  fi
  CHATBOTGO_INSTALL_PENDING=1
  if [[ -e "$previous" ]]; then
    rm -rf -- "$CHATBOTGO_QUADLET_DIR"
  elif [[ -e "$CHATBOTGO_QUADLET_DIR" ]]; then
    mv -- "$CHATBOTGO_QUADLET_DIR" "$previous"
  fi
  mv -- "$staging" "$CHATBOTGO_QUADLET_DIR"
}

keep_previous_chatbotgo_host_files() {
  local temporary

  if [[ ! -e "${CHATBOTGO_STATE_FILE}.previous" && -e "$CHATBOTGO_STATE_FILE" ]]; then
    temporary="$(mktemp "${CHATBOTGO_STATE_FILE}.previous.XXXXXX")" || return
    if ! cp -p -- "$CHATBOTGO_STATE_FILE" "$temporary" || ! mv -- "$temporary" "${CHATBOTGO_STATE_FILE}.previous"; then
      rm -f -- "$temporary"
      return 1
    fi
  fi
  if [[ ! -e "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.previous" && -e "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" ]]; then
    cp -p -- "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.previous"
  fi
}

restore_previous_chatbotgo_install() {
  local previous

  (( CHATBOTGO_INSTALL_PENDING == 1 )) || return 0
  CHATBOTGO_INSTALL_PENDING=0
  previous="$(chatbotgo_previous_quadlet_dir)"
  if [[ -d "$previous" ]]; then
    rm -rf -- "$CHATBOTGO_QUADLET_DIR" || return 1
    mv -- "$previous" "$CHATBOTGO_QUADLET_DIR" || return 1
  fi
  rm -f -- "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.candidate" || return 1
  if [[ -e "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.previous" ]]; then
    mv -f -- "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.previous" "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" || return 1
  fi
  if [[ -e "${CHATBOTGO_STATE_FILE}.previous" ]]; then
    mv -f -- "${CHATBOTGO_STATE_FILE}.previous" "$CHATBOTGO_STATE_FILE" || return 1
  fi
  systemctl daemon-reload
}

preserve_previous_chatbotgo_install() {
  local previous item
  previous="$(chatbotgo_previous_quadlet_dir)"
  if [[ -d "$previous" ]]; then
    if [[ "${CHATBOTGO_RETAIN_ROLLBACK:-0}" == 1 && -d "${previous}.rollback" ]]; then
      rm -rf -- "$previous"
    else
      rm -rf -- "${previous}.rollback"
      mv -- "$previous" "${previous}.rollback"
    fi
  fi
  for item in "$CHATBOTGO_STATE_FILE" "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE"; do
    if [[ -e "${item}.previous" ]]; then
      if [[ "${CHATBOTGO_RETAIN_ROLLBACK:-0}" == 1 && -e "${item}.rollback" ]]; then
        rm -rf -- "${item}.previous"
      else
        rm -rf -- "${item}.rollback"
        mv -- "${item}.previous" "${item}.rollback"
      fi
    fi
  done
}

reload_chatbotgo_quadlet_units() {
  local unit load_state

  systemctl daemon-reload
  for unit in "${CHATBOTGO_QUADLET_UNITS[@]}"; do
    load_state="$(systemctl show -p LoadState --value "$unit" 2>/dev/null || true)"
    [[ "$load_state" != loaded ]] || continue
    if [[ "$unit" == chatbotgo-bot.service && "$load_state" == masked &&
      -f "${CHATBOTGO_QUADLET_DIR}/chatbotgo-bot.container" ]]; then
      continue
    fi
    echo "[chatbotgo-redeploy] Quadlet generator did not produce ${unit} (LoadState=${load_state:-unknown})" >&2
    return 1
  done
}

store_chatbotgo_podman_secret() {
  local name="$1" value="$2"
  printf '%s' "$value" | podman secret create --replace "$name" - >/dev/null
}

check_chatbotgo_postgres_secrets() {
  local spec key value

  for spec in "${CHATBOTGO_POSTGRES_SECRETS[@]}"; do
    key="${spec#*:}"
    value="$(chatbotgo_common_env_value "$key")" || return 1
    if [[ -z "$value" ]]; then
      echo "[chatbotgo-redeploy] ${key} must be set in common.env" >&2
      return 1
    fi
  done
}

store_chatbotgo_postgres_secrets() {
  local spec name key value

  for spec in "${CHATBOTGO_POSTGRES_SECRETS[@]}"; do
    name="${spec%%:*}"
    key="${spec#*:}"
    value="$(chatbotgo_common_env_value "$key")" || return 1
    if [[ -z "$value" ]]; then
      echo "[chatbotgo-redeploy] ${key} must be set in common.env" >&2
      return 1
    fi
    store_chatbotgo_podman_secret "$name" "$value"
  done
}

run_chatbotgo_oneshot() {
  local unit="$1" since status=0

  since="$(date +%s)"
  systemctl start "$unit" || status=$?
  journalctl --no-pager -o cat -u "$unit" --since "@${since}" || true
  return "$status"
}

chatbotgo_container_health() {
  podman inspect --format '{{if .State.Health}}{{.State.Health.Status}}{{else}}{{.State.Status}}{{end}}' "$1" 2>/dev/null || true
}

start_chatbotgo_service_healthy() {
  local unit="$1" container="$2" verb="${3:-start}" status

  if ! systemctl "$verb" "$unit"; then
    echo "[chatbotgo-redeploy] ${unit} did not become healthy" >&2
    journalctl --no-pager -o cat -u "$unit" -n 60 || true
    return 1
  fi
  status="$(chatbotgo_container_health "$container")"
  if [[ "$status" != healthy ]]; then
    echo "[chatbotgo-redeploy] ${container} health after start: ${status:-unknown}" >&2
    return 1
  fi
  echo "[chatbotgo-redeploy] ${container} healthy"
}

chatbotgo_running_postgres_config_digest() {
  podman inspect --format '{{index .Config.Labels "io.iris.config-digest"}}' chatbotgo-postgres 2>/dev/null || true
}

ensure_chatbotgo_postgres() {
  local current=""

  if systemctl is-active --quiet chatbotgo-postgres.service; then
    current="$(chatbotgo_running_postgres_config_digest)"
    if [[ "$current" != "$CHATBOTGO_POSTGRES_CONFIG_DIGEST" ]]; then
      echo "[chatbotgo-redeploy] PostgreSQL configuration changed; restarting chatbotgo-postgres"
      start_chatbotgo_service_healthy chatbotgo-postgres.service chatbotgo-postgres restart
      return
    fi
  fi
  start_chatbotgo_service_healthy chatbotgo-postgres.service chatbotgo-postgres start
}

require_chatbotgo_writer_stopped_while_pooler_serves() {
  local status=0

  podman container exists chatbotgo-pgbouncer || status=$?
  case "$status" in
    0) ;;
    1)
      if ! systemctl is-active --quiet chatbotgo-pgbouncer.service &&
        [[ ! -e "${CHATBOTGO_QUADLET_DIR}/chatbotgo-pgbouncer.container" ]]; then
        return 0
      fi ;;
    *) echo "[chatbotgo-redeploy] cannot confirm whether the internal PgBouncer is still serving" >&2; return 1 ;;
  esac
  status=0
  podman container exists chatbotgo-bot || status=$?
  if (( status > 1 )); then
    echo "[chatbotgo-redeploy] cannot confirm chatbotgo-bot absence (podman exit ${status})" >&2
    return 1
  fi
  if ! require_chatbotgo_writer_absent; then
    echo "[chatbotgo-redeploy] the internal PgBouncer generation is still installed and its bot is not held; run systemctl mask --now chatbotgo-bot.service before switching bot.env to postgres:5432 (a persistent mask, not --runtime, with no chatbotgo-bot container left) so neither a restart nor a reboot can meet the pooler-era HBA" >&2
    return 1
  fi
}

retire_chatbotgo_pgbouncer() {
  if systemctl is-active --quiet chatbotgo-pgbouncer.service; then
    systemctl stop chatbotgo-pgbouncer.service
  fi
  if ! require_chatbotgo_container_stopped chatbotgo-pgbouncer; then
    echo "[chatbotgo-redeploy] retired PgBouncer stop is unconfirmed; refusing to reset SCRAM credentials" >&2
    return 1
  fi
}

require_chatbotgo_container_stopped() {
  local container="$1" status

  if podman container exists "$container"; then
    if ! status="$(podman inspect --format '{{.State.Status}}' "$container")"; then
      echo "[chatbotgo-redeploy] cannot confirm ${container} state" >&2
      return 1
    fi
    case "$status" in
      created|exited|stopped) return 0 ;;
      *)
        echo "[chatbotgo-redeploy] ${container} is not stopped (state: ${status:-unknown})" >&2
        return 1
        ;;
    esac
  else
    status=$?
    (( status == 1 )) && return 0
    echo "[chatbotgo-redeploy] cannot confirm ${container} absence (podman exit ${status})" >&2
    return 1
  fi
}

require_chatbotgo_writer_absent() {
  local mask active exists=0
  mask="$(systemctl show -p UnitFileState --value chatbotgo-bot.service)" || return 1
  active="$(systemctl show -p ActiveState --value chatbotgo-bot.service)" || return 1
  podman container exists chatbotgo-bot || exists=$?
  [[ "$mask" == masked && ( "$active" == failed || "$active" == inactive ) && "$exists" == 1 ]]
}

stop_chatbotgo_writer() {
  systemctl mask --now chatbotgo-bot.service || return 1
  require_chatbotgo_container_stopped chatbotgo-bot || return 1
  echo "[chatbotgo-redeploy] chatbotgo-bot writer stopped"
}
