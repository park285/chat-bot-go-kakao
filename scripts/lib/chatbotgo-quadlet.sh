#!/usr/bin/env bash
# rootful Podman + Quadlet 배포 helper. scripts/chatbotgo-redeploy.sh가 source한다.
# unit 원본은 deploy/quadlet/chat-bot-go-kakao/, 설치 위치는 /etc/containers/systemd/chat-bot-go-kakao/이다.
# 호스트 값과 이미지 ID는 /var/lib/chat-bot-go-kakao/quadlet.env에 쓰고 unit의 [Service] EnvironmentFile이 읽는다.

CHATBOTGO_QUADLET_SOURCE_DIR="${ROOT_DIR}/deploy/quadlet/chat-bot-go-kakao"
CHATBOTGO_QUADLET_DIR="${CHATBOTGO_QUADLET_DIR:-/etc/containers/systemd/chat-bot-go-kakao}"
CHATBOTGO_STATE_DIR="${CHATBOTGO_STATE_DIR:-/var/lib/chat-bot-go-kakao}"
CHATBOTGO_STATE_FILE="${CHATBOTGO_STATE_DIR}/quadlet.env"
CHATBOTGO_FRESH_INSTALL_FILE="${CHATBOTGO_STATE_DIR}/.fresh-install.pending"
CHATBOTGO_BOT_INTERPOLATED_ENV_FILE="${CHATBOTGO_STATE_DIR}/bot-interpolated.env"
CHATBOTGO_QUADLET_GENERATOR="${CHATBOTGO_QUADLET_GENERATOR:-/usr/libexec/podman/quadlet}"
CHATBOTGO_INSTALL_PENDING=0
# helper가 설치 뒤 load 여부를 확인하는 generated unit 목록이다.
CHATBOTGO_QUADLET_UNITS=(
  chatbotgo-postgres.service
  chatbotgo-pgbouncer.service
  chatbotgo-db-transport-preflight.service
  chatbotgo-db-migrate-preflight.service
  chatbotgo-bot-preflight.service
  chatbotgo-db-migrate.service
  chatbotgo-bot.service
)
# postgres 컨테이너 env로 들어가는 podman secret 이름과 common.env 키다.
CHATBOTGO_POSTGRES_SECRETS=(
  "chatbotgo-postgres-password:POSTGRES_PASSWORD"
  "chatbotgo-db-password:CHATBOT_DB_PASSWORD"
  "chatbotgo-db-migrator-password:CHATBOT_DB_MIGRATOR_PASSWORD"
  "chatbotgo-postgres-exporter-password:POSTGRES_EXPORTER_PASSWORD"
)
# shellcheck disable=SC2034 # scripts/chatbotgo-redeploy.sh가 migration URL secret 이름으로 읽는다.
CHATBOTGO_MIGRATION_URL_SECRET=chatbotgo-migration-url
# compose bot environment의 보간 항목이다. 형식: 컨테이너 키|입력 키|기본값|필수 여부.
# 입력은 shell env -> common.env -> 기본값 순으로 정하고(compose 보간과 같음), 빈 값도 KEY= 로 써서
# compose처럼 bot.env의 같은 키를 덮는다.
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
  # 답변 provider 조합은 배포 계약이다. 입력을 CHAT_*가 아니라 CHATBOTGO_CHAT_*로 둬서 이전 실험이 남긴
  # CHAT_MODEL 한 줄이 새지 않게 하고, 전환은 두 키를 명시적으로 넣는 행위로만 일어나게 한다.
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

# common.env 값은 따옴표만 벗겨 읽는다. 값은 출력하지 않는다.
chatbotgo_common_env_value() {
  local key="$1" raw

  # compose처럼 셸 환경에 있는 값은 빈 값이어도 common.env보다 우선한다(설정 여부로 판단).
  if [[ -v "$key" ]]; then
    printf '%s' "${!key}"
    return 0
  fi
  raw="$(read_env_assignment "$CHATBOTGO_COMMON_ENV_FILE" "$key" 2>/dev/null)" || return 0
  strip_env_value_quotes "$raw" | tr -d '\n'
}

# compose bot environment 보간 결과를 podman --env-file 형식 줄로 CHATBOTGO_BOT_INTERPOLATED_LINES에 만든다.
# common.env 전체는 bot에 넘기지 않는다. 실행 중 bot도 다음 재시작 때 같은 파일을 읽으므로, 입력 오류는 여기서
# 어떤 변경보다 먼저 거부하고 파일은 Quadlet dry-run이 통과한 뒤 write_chatbotgo_bot_interpolated_env가 쓴다.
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

# 사전 검사 unit은 "<out>.candidate"를 읽고, bot unit이 읽는 <out>은 writer를 멈춘 뒤 activate가 바꾼다.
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

# quadlet.env에는 systemd가 그대로 치환할 단순 값만 쓴다(공백·따옴표·$ 없음).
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

# 설정 digest는 postgres unit·network·volume 원본과 postgres가 쓰는 호스트 값으로 만든다.
# 실행 중 컨테이너 label과 다를 때만 helper가 postgres를 재시작한다.
chatbotgo_postgres_config_digest() {
  local file
  {
    for file in chatbotgo-postgres.container chatbotgo.network chatbotgo-pgdata18.volume; do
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

# 이전 설치본은 Quadlet 검색 경로 밖에 둔다. writer 정지 전 단계가 끝날 때까지 남겨 실패하면 되돌린다.
chatbotgo_previous_quadlet_dir() {
  printf '%s/.chatbotgo-quadlet.previous\n' "$(dirname -- "$(dirname -- "$CHATBOTGO_QUADLET_DIR")")"
}

# 원본을 Quadlet 검색 경로 밖에서 먼저 dry-run한 뒤 설치 디렉터리를 통째로 바꾼다.
# 대상 디렉터리는 이 저장소 unit 전용이므로 원본과 같은 집합으로 맞춘다.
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
  # 원본 집합만으로 생성되어야 한다. 다른 저장소가 설치한 unit에 기대지 않는다.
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
    # 앞선 실행이 writer 정지 전에 끊겨 이전본을 정리하지 못했다. 지금 설치본은 검증을 끝내지 못한 것이므로
    # 마지막으로 끝까지 검증된 이전본을 그대로 둔다.
    rm -rf -- "$CHATBOTGO_QUADLET_DIR"
  elif [[ -e "$CHATBOTGO_QUADLET_DIR" ]]; then
    mv -- "$CHATBOTGO_QUADLET_DIR" "$previous"
  fi
  mv -- "$staging" "$CHATBOTGO_QUADLET_DIR"
}

# 설치가 덮어쓸 state를 .previous로 남긴다. 이미 있으면 앞선 실행이 정리하지 못한 이전본이라 유지한다.
# bot env는 writer 정지 전에 바꾸지 않으므로(사전 검사는 .candidate를 읽음) 이전본이 필요 없다.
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
  if [[ ! -e "${CHATBOTGO_STATE_DIR}/pgbouncer.previous" && -d "${CHATBOTGO_STATE_DIR}/pgbouncer" ]]; then
    cp -a -- "${CHATBOTGO_STATE_DIR}/pgbouncer" "${CHATBOTGO_STATE_DIR}/pgbouncer.previous"
  fi
}

# writer 정지 전 단계가 실패하면 실행 중 bot이 다음 재시작·재부팅 때 거부된 설정으로 뜨지 않도록 이전 unit·state로
# 되돌리고 systemd가 다시 읽게 한다. 거부된 후보 bot env도 지운다. 이전본이 없는 첫 설치는 새 파일을 두며, 그때 bot은 mask되어 있다.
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
  rm -rf -- "${CHATBOTGO_STATE_DIR}/pgbouncer.candidate" || return 1
  if [[ -e "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.previous" ]]; then
    mv -f -- "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.previous" "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" || return 1
  fi
  if [[ -e "${CHATBOTGO_STATE_FILE}.previous" ]]; then
    mv -f -- "${CHATBOTGO_STATE_FILE}.previous" "$CHATBOTGO_STATE_FILE" || return 1
  fi
  systemctl daemon-reload
}

# writer 정지 뒤에는 자동 복원하지 않고 직전 설치본을 운영자 복구용으로 보존한다.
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
  for item in "$CHATBOTGO_STATE_FILE" "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" "${CHATBOTGO_STATE_DIR}/pgbouncer"; do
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
    # 실패한 배포·첫 설치가 mask한 bot은 생성 여부를 systemd로 볼 수 없다. 설치된 원본은 설치 직전 dry-run을
    # 통과한 것이므로 그것을 근거로 둔다. bot 외 unit은 loaded여야 한다.
    if [[ "$unit" == chatbotgo-bot.service && "$load_state" == masked &&
      -f "${CHATBOTGO_QUADLET_DIR}/chatbotgo-bot.container" ]]; then
      continue
    fi
    echo "[chatbotgo-redeploy] Quadlet generator did not produce ${unit} (LoadState=${load_state:-unknown})" >&2
    return 1
  done
}

# 값은 stdin으로만 넘긴다. 실행 중 postgres의 exec·healthcheck는 바뀐 값을 바로 읽는다.
store_chatbotgo_podman_secret() {
  local name="$1" value="$2"
  printf '%s' "$value" | podman secret create --replace "$name" - >/dev/null
}

# 정상 재배포는 writer를 멈춘 뒤에 postgres 비밀을 저장한다. 입력 오류로 bot이 mask된 채 남지 않도록
# 같은 해석과 거부 규칙을 어떤 변경보다 먼저 적용한다. 값은 출력하지 않는다.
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

# one-shot unit은 systemctl start가 종료까지 기다리고 종료 코드를 돌려준다. 이번 실행 로그만 보여준다.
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

# Notify=healthy라 systemctl start는 healthy가 되거나 TimeoutStartSec이 지나야 돌아온다.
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

# writer가 정지한 뒤에만 PostgreSQL 설정을 적용한다.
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

# podman exists의 1만 부재이며 조회 오류를 정지 증거로 삼지 않는다.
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

# ExecStop가 컨테이너를 지운다. 실패한 writer가 재부팅 뒤 재개되지 않도록 mask도 유지한다.
stop_chatbotgo_writer() {
  systemctl mask --now chatbotgo-bot.service || return 1
  require_chatbotgo_container_stopped chatbotgo-bot || return 1
  echo "[chatbotgo-redeploy] chatbotgo-bot writer stopped"
}
