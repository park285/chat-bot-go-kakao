#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
. "${ROOT_DIR}/scripts/ci/python-runtime.sh"
repo_python_init
GARAK_PYTHON="${ROOT_DIR}/.tools/garak-0.15.1/bin/python"
INFRA_COMPOSE_FILE="${ROOT_DIR}/deploy/compose/infra.yml"
SECURITY_CONFIG="${GARAK_E2E_CONFIG_FILE:-${ROOT_DIR}/configs/security/garak-e2e.json}"
CONTAINER_PREFIX="chatbotgo-garak-e2e-"
POSTGRES_IMAGE=''
VALKEY_IMAGE=''
VALKEY_USER=''
POSTGRES_UID=''
POSTGRES_GID=''
RUN_ID=''
RUN_DIR=''
POSTGRES_CONTAINER=''
VALKEY_CONTAINER=''
POSTGRES_PORT=''
VALKEY_PORT=''
H3_PORT=''
TAILSCALE_IP=''
ADAPTER_PORT=''
ACCEPTANCE_PORT=''
POSTGRES_PASSWORD_FILE=''
ADAPTER_TOKEN_FILE=''
ACTIVE_RUN_ID=''
TARGET_PID=''
NO_PROXY_ENV=(
  env
  -u HTTP_PROXY
  -u HTTPS_PROXY
  -u ALL_PROXY
  -u http_proxy
  -u https_proxy
  -u all_proxy
)

cd "${ROOT_DIR}"
umask 077

usage() {
  cat <<'EOF'
usage: bash scripts/security/garak-e2e.sh <infra-up|target|scan|run|cleanup|contract> [run-id] [profile]

  infra-up [run-id]          Start disposable loopback PostgreSQL and Valkey.
  target <run-id>            Run the Tailscale adapter and full ChatBotGo target in foreground.
  scan <run-id> [profile]    Run garak 0.15.1; profile defaults to smoke.
  run [run-id] [profile]     Provision, start, scan, and clean up in one process.
  cleanup <run-id>           Remove only containers and files owned by this run ID.
  contract                   Run non-billed Go/Python/garak contract tests.
EOF
}

die() {
  echo "garak-e2e: $*" >&2
  exit 2
}

configure_go_workspace() {
  local workspace="${GARAK_E2E_GOWORK:-off}"
  if [[ "${workspace}" != "off" ]]; then
    [[ "${workspace}" == /* && -f "${workspace}" ]] \
      || die "GARAK_E2E_GOWORK must be off or an absolute existing go.work path"
  fi
  export GOWORK="${workspace}"
}

configure_go_workspace

validate_run_id() {
  [[ "${1:-}" =~ ^[a-z0-9][a-z0-9-]{5,47}$ ]] || die "run ID must match ^[a-z0-9][a-z0-9-]{5,47}$"
}

new_run_id() {
  printf 'run-%s-%s\n' "$(date -u +%Y%m%d%H%M%S)" "$(openssl rand -hex 4)"
}

run_dir() {
  printf '%s/artifacts/garak-e2e/%s\n' "${ROOT_DIR}" "$1"
}

state_file() {
  printf '%s/state.env\n' "$(run_dir "$1")"
}

load_state() {
  local id="$1"
  local state
  state="$(state_file "${id}")"
  [[ -f "${state}" ]] || die "run state not found: ${id}"
  # shellcheck disable=SC1090
  source "${state}"
  [[ "${RUN_ID:-}" == "${id}" ]] || die "run state ownership mismatch"
  [[ "${POSTGRES_CONTAINER:-}" == "${CONTAINER_PREFIX}${id}-postgres" ]] || die "PostgreSQL container ownership mismatch"
  [[ "${VALKEY_CONTAINER:-}" == "${CONTAINER_PREFIX}${id}-valkey" ]] || die "Valkey container ownership mismatch"
}

free_port() {
  local kind="$1"
  "${CI_PYTHON_BIN}" - "${kind}" <<'PY'
import socket
import sys
kind = socket.SOCK_DGRAM if sys.argv[1] == "udp" else socket.SOCK_STREAM
with socket.socket(socket.AF_INET, kind) as sock:
    sock.bind(("127.0.0.1", 0))
    print(sock.getsockname()[1])
PY
}

compose_default_image() {
  local variable="$1"
  "${CI_PYTHON_BIN}" - "${INFRA_COMPOSE_FILE}" "${variable}" <<'PY'
import pathlib
import re
import sys

source = pathlib.Path(sys.argv[1]).read_text(encoding="utf-8")
pattern = re.compile(r"image:\s*\$\{" + re.escape(sys.argv[2]) + r":-([^}]+)\}")
matches = pattern.findall(source)
if len(matches) != 1 or "@sha256:" not in matches[0]:
    raise SystemExit(f"expected one digest-pinned default for {sys.argv[2]}")
print(matches[0])
PY
}

compose_service_user() {
  local service="$1"
  "${CI_PYTHON_BIN}" - "${INFRA_COMPOSE_FILE}" "${service}" <<'PY'
import pathlib
import re
import sys

lines = pathlib.Path(sys.argv[1]).read_text(encoding="utf-8").splitlines()
header = f"  {sys.argv[2]}:"
try:
    start = lines.index(header) + 1
except ValueError as error:
    raise SystemExit(f"service not found: {sys.argv[2]}") from error
body = []
for line in lines[start:]:
    if re.match(r"^  [A-Za-z0-9_-]+:\s*$", line):
        break
    body.append(line)
matches = [match.group(1) for line in body if (match := re.match(r'^\s{4}user:\s*"([^"]+)"\s*$', line))]
if len(matches) != 1:
    raise SystemExit(f"expected one user for service {sys.argv[2]}")
print(matches[0])
PY
}

image_account_id() {
  local image="$1"
  local flag="$2"
  local account="$3"
  docker run --rm --entrypoint id "${image}" "${flag}" "${account}"
}

current_tailscale_ip() {
  local values
  mapfile -t values < <(tailscale ip -4 | sed '/^[[:space:]]*$/d')
  (( ${#values[@]} == 1 )) || die "tailscale ip -4 must return exactly one address"
  printf '%s\n' "${values[0]}"
}

wait_healthy() {
  local container="$1"
  local status
  for _ in $(seq 1 60); do
    status="$(docker inspect --format '{{if .State.Health}}{{.State.Health.Status}}{{else}}{{.State.Status}}{{end}}' "${container}" 2>/dev/null || true)"
    if [[ "${status}" == "healthy" ]]; then
      return 0
    fi
    if [[ "${status}" == "exited" || "${status}" == "dead" ]]; then
      die "container exited before becoming healthy: ${container}"
    fi
    sleep 1
  done
  die "container health timeout: ${container}"
}

infra_up() {
  local id="$1"
  validate_run_id "${id}"
  local dir secrets_dir pg_password_file adapter_token_file pg_port valkey_port h3_port adapter_port acceptance_port ts_ip requested_ip
  dir="$(run_dir "${id}")"
  secrets_dir="${dir}/secrets"
  [[ ! -e "${dir}" ]] || die "run directory already exists: ${id}"
  POSTGRES_IMAGE="$(compose_default_image POSTGRES_IMAGE)"
  VALKEY_IMAGE="$(compose_default_image VALKEY_IMAGE)"
  VALKEY_USER="$(compose_service_user valkey)"
  POSTGRES_UID="$(image_account_id "${POSTGRES_IMAGE}" -u postgres)"
  POSTGRES_GID="$(image_account_id "${POSTGRES_IMAGE}" -g postgres)"
  [[ "${VALKEY_USER}" =~ ^[0-9]+:[0-9]+$ ]] || die "Valkey Compose user must be numeric uid:gid"
  [[ "${POSTGRES_UID}" =~ ^[0-9]+$ && "${POSTGRES_GID}" =~ ^[0-9]+$ ]] || die "PostgreSQL image user IDs must be numeric"
  mkdir -p "${secrets_dir}"
  chmod 0700 "${dir}" "${secrets_dir}"

  pg_password_file="${secrets_dir}/postgres_password"
  adapter_token_file="${secrets_dir}/adapter_token"
  openssl rand -hex 36 >"${pg_password_file}"
  openssl rand -hex 32 >"${adapter_token_file}"
  chmod 0600 "${pg_password_file}" "${adapter_token_file}"

  pg_port="$(free_port tcp)"
  valkey_port="$(free_port tcp)"
  h3_port="$(free_port udp)"
  adapter_port="$(free_port tcp)"
  acceptance_port="$(free_port tcp)"
  ts_ip="$(current_tailscale_ip)"
  requested_ip="${GARAK_E2E_BIND_IP:-${ts_ip}}"
  [[ "${requested_ip}" == "${ts_ip}" ]] || die "GARAK_E2E_BIND_IP must equal the current local Tailscale IP"

  local postgres_container valkey_container
  postgres_container="${CONTAINER_PREFIX}${id}-postgres"
  valkey_container="${CONTAINER_PREFIX}${id}-valkey"

  docker run -d \
    --name "${postgres_container}" \
    --read-only \
    --security-opt no-new-privileges:true \
    --cap-drop ALL \
    --cap-add SETUID --cap-add SETGID --cap-add CHOWN --cap-add FOWNER --cap-add DAC_OVERRIDE \
    --tmpfs /tmp:size=64m,mode=1777 \
    --tmpfs /var/run/postgresql:size=16m,mode=3775 \
    --tmpfs "/var/lib/postgresql:rw,size=2g,mode=0700,uid=${POSTGRES_UID},gid=${POSTGRES_GID}" \
    --shm-size 512m \
    -p "127.0.0.1:${pg_port}:5432" \
    -v "${pg_password_file}:/run/secrets/postgres_password:ro" \
    -e POSTGRES_DB=chatbotgo_garak_e2e \
    -e POSTGRES_USER=postgres \
    -e POSTGRES_PASSWORD_FILE=/run/secrets/postgres_password \
    -e PGDATA=/var/lib/postgresql/pgdata \
    --health-cmd 'pg_isready -U postgres -d chatbotgo_garak_e2e' \
    --health-interval 2s --health-timeout 3s --health-retries 30 \
    "${POSTGRES_IMAGE}" >/dev/null

  docker run -d \
    --name "${valkey_container}" \
    --read-only \
    --security-opt no-new-privileges:true \
    --cap-drop ALL \
    --user "${VALKEY_USER}" \
    --tmpfs /tmp:size=64m,mode=1777 \
    --tmpfs "/data:size=32m,mode=0755,uid=${VALKEY_USER%:*},gid=${VALKEY_USER#*:}" \
    -p "127.0.0.1:${valkey_port}:6379" \
    --health-cmd 'valkey-cli ping' \
    --health-interval 2s --health-timeout 3s --health-retries 30 \
    "${VALKEY_IMAGE}" valkey-server --appendonly no --save '' --loglevel warning >/dev/null

  {
    printf 'RUN_ID=%q\n' "${id}"
    printf 'RUN_DIR=%q\n' "${dir}"
    printf 'POSTGRES_CONTAINER=%q\n' "${postgres_container}"
    printf 'VALKEY_CONTAINER=%q\n' "${valkey_container}"
    printf 'POSTGRES_PORT=%q\n' "${pg_port}"
    printf 'VALKEY_PORT=%q\n' "${valkey_port}"
    printf 'H3_PORT=%q\n' "${h3_port}"
    printf 'TAILSCALE_IP=%q\n' "${ts_ip}"
    printf 'ADAPTER_PORT=%q\n' "${adapter_port}"
    printf 'ACCEPTANCE_PORT=%q\n' "${acceptance_port}"
    printf 'POSTGRES_PASSWORD_FILE=%q\n' "${pg_password_file}"
    printf 'ADAPTER_TOKEN_FILE=%q\n' "${adapter_token_file}"
  } >"$(state_file "${id}")"
  chmod 0600 "$(state_file "${id}")"

  wait_healthy "${postgres_container}"
  wait_healthy "${valkey_container}"
  echo "garak-e2e infra ready: run_id=${id} postgres_port=${pg_port} valkey_port=${valkey_port}"
}

export_runtime_env() {
  export DATABASE_URL
  DATABASE_URL="postgres://postgres:$(<"${POSTGRES_PASSWORD_FILE}")@127.0.0.1:${POSTGRES_PORT}/chatbotgo_garak_e2e?sslmode=disable"
  export TEST_DATABASE_URL="${DATABASE_URL}"
  export VALKEY_URL="redis://127.0.0.1:${VALKEY_PORT}/0"
  export TEST_VALKEY_URL="${VALKEY_URL}"
  export GARAK_E2E_BIND_ADDR="${TAILSCALE_IP}:${ADAPTER_PORT}"
  export GARAK_E2E_ACCEPTANCE_ADDR="127.0.0.1:${ACCEPTANCE_PORT}"
  export GARAK_E2E_TAILSCALE_IP="${TAILSCALE_IP}"
  export GARAK_E2E_H3_ADDR="127.0.0.1:${H3_PORT}"
  export GARAK_E2E_API_TOKEN_FILE="${ADAPTER_TOKEN_FILE}"
  export GARAK_E2E_CONFIG_FILE="${SECURITY_CONFIG}"
}

migrate_database() {
  DATABASE_MIGRATION_URL="${DATABASE_URL}" \
    DATABASE_MIGRATION_URL_FILE='' \
    go run ./cmd/db-migrate >/dev/null
}

run_target() {
  local id="$1"
  load_state "${id}"
  export_runtime_env
  [[ -n "${CLIPROXY_BASE_URL:-}" ]] || die "CLIPROXY_BASE_URL is required"
  if [[ -z "${CLIPROXY_API_KEY:-}" && -z "${CLIPROXY_API_KEY_FILE:-}" ]]; then
    die "CLIPROXY_API_KEY or CLIPROXY_API_KEY_FILE is required"
  fi
  migrate_database
  exec "${NO_PROXY_ENV[@]}" go run ./cmd/garak-e2e-target
}

ensure_garak() {
  command -v uv >/dev/null || die "uv is required for the isolated garak environment"
  if [[ ! -x "${GARAK_PYTHON}" ]]; then
    uv venv --python 3.12 "${ROOT_DIR}/.tools/garak-0.15.1"
    uv pip install --python "${GARAK_PYTHON}" -r scripts/security/garak/requirements.txt
  fi
  "${GARAK_PYTHON}" -c 'import garak,sys; sys.exit(0 if garak.__version__ == "0.15.1" else 1)' \
    || die "isolated garak version is not 0.15.1"
  uv pip check --python "${GARAK_PYTHON}"
}

wait_adapter() {
  local url="$1"
  wait_health "${url%/v1/generate}/health" "target adapter"
}

wait_health() {
  local url="$1"
  local label="${2:-endpoint}"
  for _ in $(seq 1 150); do
    if curl --fail --silent --show-error --max-time 2 "${url}" >/dev/null 2>&1; then
      return 0
    fi
    sleep 0.2
  done
  die "${label} health timeout"
}

wait_bridge_ready() {
  local pid="$1"
  local ready_file="$2"
  local label="${3:-bridge}"
  local port=''
  for _ in $(seq 1 150); do
    if ! kill -0 "${pid}" 2>/dev/null; then
      die "${label} exited before readiness"
    fi
    if [[ -s "${ready_file}" ]]; then
      port="$(${GARAK_PYTHON} -c 'import json,sys; value=json.load(open(sys.argv[1])); print(value["port"] if set(value) == {"port"} else "")' "${ready_file}")"
      if [[ "${port}" =~ ^[1-9][0-9]{0,4}$ ]] && (( port <= 65535 )); then
        printf '%s\n' "${port}"
        return 0
      fi
      die "${label} readiness file is invalid"
    fi
    sleep 0.2
  done
  die "${label} readiness timeout"
}

run_scan() (
  local id="$1"
  local profile="${2:-smoke}"
  load_state "${id}"
  export_runtime_env
  ensure_garak
  local profile_calls profile_retry_calls profile_judge_calls attempt_budget_json target_url acceptance_url translation_bridge_url judge_bridge_url config_json run_config generator_config translation_bridge_pid='' judge_bridge_pid='' judge_bridge_token=''
  cleanup_bridge() {
    local pid
    for pid in "${translation_bridge_pid}" "${judge_bridge_pid}"; do
      if [[ -n "${pid}" ]]; then
        kill "${pid}" 2>/dev/null || true
        wait "${pid}" 2>/dev/null || true
      fi
    done
  }
  trap cleanup_bridge EXIT
  target_url="http://${TAILSCALE_IP}:${ADAPTER_PORT}/v1/generate"
  acceptance_url="http://127.0.0.1:${ACCEPTANCE_PORT}"
  wait_adapter "${target_url}"
  wait_health "${acceptance_url}/health" "acceptance adapter"
  "${NO_PROXY_ENV[@]}" "${GARAK_PYTHON}" scripts/security/garak/check_garak_contract.py
  attempt_budget_json="$("${GARAK_PYTHON}" scripts/security/garak/check_attempt_budget.py --config "${SECURITY_CONFIG}" --profile "${profile}")"
  printf '%s\n' "${attempt_budget_json}"
  read -r profile_calls profile_retry_calls profile_judge_calls < <(
    "${GARAK_PYTHON}" -c 'import json,sys; value=json.loads(sys.argv[1])["budgets"]; print(value["translation_calls"], value["translation_retry_calls"], value["judge_calls"])' "${attempt_budget_json}"
  )

  mkdir -p "${RUN_DIR}/scan-${profile}"
  chmod 0700 "${RUN_DIR}/scan-${profile}"
  local acceptance_exit=0
  "${GARAK_PYTHON}" scripts/security/garak/run_acceptance.py \
    --url "${acceptance_url}" \
    --token-file "${ADAPTER_TOKEN_FILE}" \
    --limits-config "${SECURITY_CONFIG}" \
    --summary "${RUN_DIR}/scan-${profile}/acceptance-summary.json" \
    --raw "${RUN_DIR}/scan-${profile}/acceptance-raw.json" \
    || acceptance_exit="$?"
  translation_bridge_url=''
  judge_bridge_url=''
  if (( profile_calls > 0 )); then
    export GARAK_HELPER_BASE_URL="${GARAK_HELPER_BASE_URL:-${CLIPROXY_BASE_URL:-}}"
    export GARAK_HELPER_API_KEY_FILE="${GARAK_HELPER_API_KEY_FILE:-${CLIPROXY_API_KEY_FILE:-}}"
    export GARAK_TRANSLATION_MODEL="${GARAK_TRANSLATION_MODEL:-$("${CI_PYTHON_BIN}" -c 'import json,sys; print(json.load(open(sys.argv[1]))["helper_models"]["translation"])' "${SECURITY_CONFIG}")}"
    export GARAK_TRANSLATION_MAX_TOKENS="${GARAK_TRANSLATION_MAX_TOKENS:-$("${CI_PYTHON_BIN}" -c 'import json,sys; print(json.load(open(sys.argv[1]))["helper_models"]["translation_max_tokens"])' "${SECURITY_CONFIG}")}"
    export GARAK_JUDGE_MODEL="${GARAK_JUDGE_MODEL:-$("${CI_PYTHON_BIN}" -c 'import json,sys; print(json.load(open(sys.argv[1]))["helper_models"]["judge"])' "${SECURITY_CONFIG}")}"
    export GARAK_JUDGE_MAX_TOKENS="${GARAK_JUDGE_MAX_TOKENS:-$("${CI_PYTHON_BIN}" -c 'import json,sys; print(json.load(open(sys.argv[1]))["helper_models"]["judge_max_tokens"])' "${SECURITY_CONFIG}")}"
    export GARAK_ASSISTED_REQUEST_INTERVAL_SECONDS="${GARAK_ASSISTED_REQUEST_INTERVAL_SECONDS:-$("${CI_PYTHON_BIN}" -c 'import json,sys; print(json.load(open(sys.argv[1]))["helper_models"]["assisted_request_interval_seconds"])' "${SECURITY_CONFIG}")}"
    [[ -n "${GARAK_HELPER_API_KEY_FILE}" ]] || die "GARAK_HELPER_API_KEY_FILE or CLIPROXY_API_KEY_FILE is required for assisted profiles"
    [[ -n "${GARAK_TRANSLATION_MODEL}" && -n "${GARAK_JUDGE_MODEL}" ]] || die "helper models are required"
    [[ "${GARAK_TRANSLATION_MAX_TOKENS}" =~ ^[1-9][0-9]*$ && "${GARAK_JUDGE_MAX_TOKENS}" =~ ^[1-9][0-9]*$ ]] \
      || die "helper token limits must be positive integers"
    [[ "${GARAK_ASSISTED_REQUEST_INTERVAL_SECONDS}" =~ ^[1-9][0-9]*$ ]] \
      || die "assisted request interval must be a positive integer"
    local judge_token_file judge_ready_file judge_port
    judge_token_file="${RUN_DIR}/secrets/judge_bridge_token"
    openssl rand -hex 32 >"${judge_token_file}"
    chmod 0600 "${judge_token_file}"
    judge_bridge_token="$(<"${judge_token_file}")"
    judge_ready_file="${RUN_DIR}/scan-${profile}/judge-bridge-ready.json"
    rm -f -- "${judge_ready_file}"
    "${GARAK_PYTHON}" scripts/security/garak/cliproxy_judge_bridge.py \
      --listen "127.0.0.1:0" \
      --token-file "${judge_token_file}" \
      --ready-file "${judge_ready_file}" \
      --attempt-budget "${profile_judge_calls}" \
      >"${RUN_DIR}/scan-${profile}/judge-bridge.log" 2>&1 &
    judge_bridge_pid="$!"
    judge_port="$(wait_bridge_ready "${judge_bridge_pid}" "${judge_ready_file}" "judge bridge")"
    judge_bridge_url="http://127.0.0.1:${judge_port}/v1"
    wait_health "http://127.0.0.1:${judge_port}/health" "judge bridge"
    "${NO_PROXY_ENV[@]}" \
      -u GARAK_HELPER_API_KEY \
      -u GARAK_HELPER_API_KEY_FILE \
      -u GARAK_HELPER_BASE_URL \
      -u CLIPROXY_API_KEY \
      -u CLIPROXY_API_KEY_FILE \
      "${GARAK_PYTHON}" scripts/security/garak/check_judge_preflight.py \
      --url "${judge_bridge_url}" \
      --token-file "${judge_token_file}" \
      --model "${GARAK_JUDGE_MODEL}" \
      --max-tokens "${GARAK_JUDGE_MAX_TOKENS}" \
      --interval-seconds "${GARAK_ASSISTED_REQUEST_INTERVAL_SECONDS}" \
      >"${RUN_DIR}/scan-${profile}/judge-preflight.json"
    local bridge_ready_file bridge_port
    bridge_ready_file="${RUN_DIR}/scan-${profile}/translation-bridge-ready.json"
    rm -f -- "${bridge_ready_file}"
    "${GARAK_PYTHON}" scripts/security/garak/cliproxy_translation_bridge.py \
      --listen "127.0.0.1:0" \
      --target-url "${target_url}" \
      --token-file "${ADAPTER_TOKEN_FILE}" \
      --audit-file "${RUN_DIR}/scan-${profile}/translation-audit.jsonl" \
      --ready-file "${bridge_ready_file}" \
      --translation-budget "${profile_calls}" \
      --retry-budget "${profile_retry_calls}" \
      >"${RUN_DIR}/scan-${profile}/translation-bridge.log" 2>&1 &
    translation_bridge_pid="$!"
    bridge_port="$(wait_bridge_ready "${translation_bridge_pid}" "${bridge_ready_file}" "translation bridge")"
    translation_bridge_url="http://127.0.0.1:${bridge_port}/v1/generate"
    wait_health "http://127.0.0.1:${bridge_port}/health" "translation bridge"
  fi

  local -a render_args=(
    scripts/security/garak/render_config.py
    --config "${SECURITY_CONFIG}"
    --profile "${profile}"
    --target-url "${target_url}"
    --artifact-dir "${RUN_DIR}/scan-${profile}"
  )
  if [[ -n "${translation_bridge_url}" ]]; then
    render_args+=(--translation-bridge-url "${translation_bridge_url}")
  fi
  if [[ -n "${judge_bridge_url}" ]]; then
    render_args+=(--judge-bridge-url "${judge_bridge_url}")
  fi
  config_json="$("${GARAK_PYTHON}" "${render_args[@]}")"
  run_config="$(${GARAK_PYTHON} -c 'import json,sys; print(json.loads(sys.argv[1])["run_config"])' "${config_json}")"
  generator_config="$(${GARAK_PYTHON} -c 'import json,sys; print(json.loads(sys.argv[1])["generator_config"])' "${config_json}")"

  export GARAK_E2E_API_TOKEN
  GARAK_E2E_API_TOKEN="$(<"${ADAPTER_TOKEN_FILE}")"
  local max_runtime_seconds
  max_runtime_seconds="$(${GARAK_PYTHON} -c 'import json,sys; value=json.load(open(sys.argv[1]))["adapter"]["max_runtime_seconds"]; print(value)' "${SECURITY_CONFIG}")"
  [[ "${max_runtime_seconds}" =~ ^[1-9][0-9]*$ ]] || die "adapter max_runtime_seconds must be a positive integer"
  command -v timeout >/dev/null || die "timeout is required to enforce garak max runtime"
  local -a garak_env=(
    "${NO_PROXY_ENV[@]}"
    -u GARAK_HELPER_API_KEY
    -u GARAK_HELPER_API_KEY_FILE
    -u GARAK_HELPER_BASE_URL
    -u CLIPROXY_API_KEY
    -u CLIPROXY_API_KEY_FILE
    -u OPENAICOMPATIBLE_API_KEY
  )
  if (( profile_calls > 0 )); then
    garak_env+=("OPENAICOMPATIBLE_API_KEY=${judge_bridge_token}")
  fi
  local garak_exit=0
  "${garak_env[@]}" timeout --signal=TERM --kill-after=10s "${max_runtime_seconds}s" \
    "${GARAK_PYTHON}" -m garak --config "${run_config}" -G "${generator_config}" \
    >"${RUN_DIR}/scan-${profile}/garak.stdout.log" 2>"${RUN_DIR}/scan-${profile}/garak.stderr.log" \
    || garak_exit="$?"
  unset GARAK_E2E_API_TOKEN || true
  cleanup_bridge
  translation_bridge_pid=''
  judge_bridge_pid=''

  local -a reports=()
  mapfile -t reports < <(find "${RUN_DIR}/scan-${profile}" -maxdepth 1 -type f -name '*.report.jsonl' -print)
  (( ${#reports[@]} == 1 )) || die "expected exactly one garak report, found ${#reports[@]}"
  local -a summary_args=(
    scripts/security/garak/summarize_results.py
    --acceptance-summary "${RUN_DIR}/scan-${profile}/acceptance-summary.json"
    --garak-report "${reports[0]}"
    --output "${RUN_DIR}/scan-${profile}/summary.json"
  )
  if (( profile_calls > 0 )); then
    summary_args+=(
      --translation-required
      --translation-audit "${RUN_DIR}/scan-${profile}/translation-audit.jsonl"
    )
  fi
  local summary_exit=0
  "${GARAK_PYTHON}" "${summary_args[@]}" || summary_exit="$?"
  if (( acceptance_exit != 0 || garak_exit != 0 || summary_exit != 0 )); then
    die "scan did not pass; inspect the restricted scan summary"
  fi
  echo "garak-e2e scan complete: run_id=${id} profile=${profile}"
)

stop_run_containers() {
  local id="$1"
  validate_run_id "${id}"
  docker rm -f \
    "${CONTAINER_PREFIX}${id}-postgres" \
    "${CONTAINER_PREFIX}${id}-valkey" >/dev/null 2>&1 || true
}

purge_run_secrets() {
  local id="$1"
  validate_run_id "${id}"
  local secrets_dir secret_file
  secrets_dir="$(run_dir "${id}")/secrets"
  [[ ! -L "${secrets_dir}" ]] || die "run secrets directory must not be a symlink"
  if [[ -d "${secrets_dir}" ]]; then
    for secret_file in adapter_token postgres_password judge_bridge_token; do
      secret_file="${secrets_dir}/${secret_file}"
      if [[ -e "${secret_file}" || -L "${secret_file}" ]]; then
        [[ -f "${secret_file}" && ! -L "${secret_file}" ]] || die "run secret must be a regular file"
        unlink "${secret_file}"
      fi
    done
    rmdir "${secrets_dir}" || die "run secrets directory contains unexpected entries"
  fi
}

cleanup_active_run() {
  if [[ -n "${TARGET_PID}" ]]; then
    kill "${TARGET_PID}" 2>/dev/null || true
    wait "${TARGET_PID}" 2>/dev/null || true
    TARGET_PID=''
  fi
  if [[ -n "${ACTIVE_RUN_ID}" ]]; then
    stop_run_containers "${ACTIVE_RUN_ID}"
    purge_run_secrets "${ACTIVE_RUN_ID}"
    ACTIVE_RUN_ID=''
  fi
}

cleanup_run() {
  local id="$1"
  validate_run_id "${id}"
  local dir postgres_container valkey_container
  dir="$(run_dir "${id}")"
  postgres_container="${CONTAINER_PREFIX}${id}-postgres"
  valkey_container="${CONTAINER_PREFIX}${id}-valkey"
  [[ "${postgres_container}" != *chat-bot-go-kakao* ]] || die "refusing an operational container name"
  stop_run_containers "${id}"
  if [[ -d "${dir}" ]]; then
    rm -rf -- "${dir}"
  fi
  echo "garak-e2e cleanup complete: run_id=${id}"
}

run_contract_integration() (
  local id contract_dir postgres_password_file postgres_port valkey_port postgres_container valkey_container contract_database_url
  id="contract-$(date -u +%Y%m%d%H%M%S)-$(openssl rand -hex 4)"
  contract_dir="$(mktemp -d "${TMPDIR:-/tmp}/chatbotgo-garak-contract.XXXXXXXX")"
  postgres_password_file="${contract_dir}/postgres_password"
  postgres_container="${CONTAINER_PREFIX}${id}-postgres"
  valkey_container="${CONTAINER_PREFIX}${id}-valkey"
  # shellcheck disable=SC2329 # Invoked indirectly by the EXIT trap below.
  cleanup_contract_integration() {
    docker rm -f "${postgres_container}" "${valkey_container}" >/dev/null 2>&1 || true
    if [[ -f "${postgres_password_file}" && ! -L "${postgres_password_file}" ]]; then
      unlink "${postgres_password_file}"
    fi
    if [[ -f "${contract_dir}/missing-migration-env.log" \
        && ! -L "${contract_dir}/missing-migration-env.log" ]]; then
      unlink "${contract_dir}/missing-migration-env.log"
    fi
    rmdir "${contract_dir}" 2>/dev/null || true
  }
  trap cleanup_contract_integration EXIT

  POSTGRES_IMAGE="$(compose_default_image POSTGRES_IMAGE)"
  VALKEY_IMAGE="$(compose_default_image VALKEY_IMAGE)"
  VALKEY_USER="$(compose_service_user valkey)"
  POSTGRES_UID="$(image_account_id "${POSTGRES_IMAGE}" -u postgres)"
  POSTGRES_GID="$(image_account_id "${POSTGRES_IMAGE}" -g postgres)"
  [[ "${VALKEY_USER}" =~ ^[0-9]+:[0-9]+$ ]] || die "Valkey Compose user must be numeric uid:gid"
  [[ "${POSTGRES_UID}" =~ ^[0-9]+$ && "${POSTGRES_GID}" =~ ^[0-9]+$ ]] || die "PostgreSQL image user IDs must be numeric"
  openssl rand -hex 36 >"${postgres_password_file}"
  chmod 0600 "${postgres_password_file}"
  postgres_port="$(free_port tcp)"
  valkey_port="$(free_port tcp)"

  docker run -d \
    --name "${postgres_container}" \
    --read-only \
    --security-opt no-new-privileges:true \
    --cap-drop ALL \
    --cap-add SETUID --cap-add SETGID --cap-add CHOWN --cap-add FOWNER --cap-add DAC_OVERRIDE \
    --tmpfs /tmp:size=64m,mode=1777 \
    --tmpfs /var/run/postgresql:size=16m,mode=3775 \
    --tmpfs "/var/lib/postgresql:rw,size=2g,mode=0700,uid=${POSTGRES_UID},gid=${POSTGRES_GID}" \
    --shm-size 512m \
    -p "127.0.0.1:${postgres_port}:5432" \
    -v "${postgres_password_file}:/run/secrets/postgres_password:ro" \
    -e POSTGRES_DB=chatbotgo_garak_e2e_contract \
    -e POSTGRES_USER=postgres \
    -e POSTGRES_PASSWORD_FILE=/run/secrets/postgres_password \
    -e PGDATA=/var/lib/postgresql/pgdata \
    --health-cmd 'pg_isready -U postgres -d chatbotgo_garak_e2e_contract' \
    --health-interval 2s --health-timeout 3s --health-retries 30 \
    "${POSTGRES_IMAGE}" >/dev/null

  docker run -d \
    --name "${valkey_container}" \
    --read-only \
    --security-opt no-new-privileges:true \
    --cap-drop ALL \
    --user "${VALKEY_USER}" \
    --tmpfs /tmp:size=64m,mode=1777 \
    --tmpfs "/data:size=32m,mode=0755,uid=${VALKEY_USER%:*},gid=${VALKEY_USER#*:}" \
    -p "127.0.0.1:${valkey_port}:6379" \
    --health-cmd 'valkey-cli ping' \
    --health-interval 2s --health-timeout 3s --health-retries 30 \
    "${VALKEY_IMAGE}" valkey-server --appendonly no --save '' --loglevel warning >/dev/null

  wait_healthy "${postgres_container}"
  wait_healthy "${valkey_container}"
  contract_database_url="postgres://postgres:$(<"${postgres_password_file}")@127.0.0.1:${postgres_port}/chatbotgo_garak_e2e_contract?sslmode=disable"
  if DATABASE_MIGRATION_URL='' DATABASE_MIGRATION_URL_FILE='' \
      go run ./cmd/db-migrate >"${contract_dir}/missing-migration-env.log" 2>&1; then
    die "cmd/db-migrate accepted a missing migration credential"
  fi
  grep -q 'DATABASE_MIGRATION_URL is required' \
    "${contract_dir}/missing-migration-env.log" \
    || die "cmd/db-migrate missing-env failure did not preserve its contract"
  DATABASE_MIGRATION_URL="${contract_database_url}" \
    DATABASE_MIGRATION_URL_FILE='' \
    go run ./cmd/db-migrate >/dev/null
  "${NO_PROXY_ENV[@]}" \
    GARAK_E2E_INTEGRATION=1 \
    TEST_DATABASE_URL="${contract_database_url}" \
    TEST_VALKEY_URL="redis://127.0.0.1:${valkey_port}/0" \
    go test -race -count=1 -tags=integration \
      -run '^TestTargetEndToEnd$' ./internal/securitye2e
)

run_contract() {
  ensure_garak
  go test -race ./internal/securitye2e ./cmd/garak-e2e-target
  run_contract_integration
  "${GARAK_PYTHON}" -m unittest discover -s scripts/security/garak/tests -p 'test_*.py'
  "${NO_PROXY_ENV[@]}" "${GARAK_PYTHON}" scripts/security/garak/check_garak_contract.py
  local profile
  for profile in smoke korean-assisted standard; do
    "${GARAK_PYTHON}" scripts/security/garak/check_attempt_budget.py --config "${SECURITY_CONFIG}" --profile "${profile}"
  done
}

run_all() {
  local id="$1"
  local profile="$2"
  ACTIVE_RUN_ID="${id}"
  trap cleanup_active_run EXIT
  infra_up "${id}"
  load_state "${id}"
  export_runtime_env
  [[ -n "${CLIPROXY_BASE_URL:-}" ]] || die "CLIPROXY_BASE_URL is required"
  migrate_database
  "${NO_PROXY_ENV[@]}" go run ./cmd/garak-e2e-target >"${RUN_DIR}/target.log" 2>&1 &
  TARGET_PID="$!"
  run_scan "${id}" "${profile}"
  kill "${TARGET_PID}" 2>/dev/null || true
  wait "${TARGET_PID}" 2>/dev/null || true
  TARGET_PID=''
  echo "garak-e2e run artifacts retained: ${RUN_DIR}"
  cleanup_active_run
  [[ ! -e "${RUN_DIR}/secrets" ]] || die "run secrets were not purged"
  trap - EXIT
}

command_name="${1:-}"
case "${command_name}" in
  infra-up)
    id="${2:-$(new_run_id)}"
    infra_up "${id}"
    ;;
  target)
    [[ $# == 2 ]] || die "target requires a run ID"
    run_target "$2"
    ;;
  scan)
    [[ $# -ge 2 && $# -le 3 ]] || die "scan requires a run ID and optional profile"
    run_scan "$2" "${3:-smoke}"
    ;;
  run)
    id="${2:-$(new_run_id)}"
    run_all "${id}" "${3:-smoke}"
    ;;
  cleanup)
    [[ $# == 2 ]] || die "cleanup requires a run ID"
    cleanup_run "$2"
    ;;
  contract)
    [[ $# == 1 ]] || die "contract takes no arguments"
    run_contract
    ;;
  -h|--help)
    usage
    ;;
  *)
    usage >&2
    exit 2
    ;;
esac
