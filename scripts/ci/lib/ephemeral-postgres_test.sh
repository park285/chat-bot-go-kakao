#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
# shellcheck source=ephemeral-postgres.sh
source "${SCRIPT_DIR}/ephemeral-postgres.sh"

export DB_TEST_CONTAINER="ephemeral-postgres-test"
host_probe_attempts=0
captured_sentinel_sql=""
captured_docker_run_args=()
captured_env_file=""
captured_label_file=""
captured_env_mode=""
captured_label_mode=""

docker() {
  case "${1:-}" in
    exec)
      if [[ " $* " == *" psql "* ]]; then
        captured_sentinel_sql+="$(</dev/stdin)"
      fi
      return 0
      ;;
    inspect)
      printf 'true\n'
      return 0
      ;;
    port)
      printf '127.0.0.1:55432\n'
      return 0
      ;;
    run)
      captured_docker_run_args=("$@")
      while (( $# > 0 )); do
        case "$1" in
          --env-file)
            shift
            captured_env_mode="$(stat -c '%a' "$1")"
            captured_env_file="$(<"$1")"
            ;;
          --label-file)
            shift
            captured_label_mode="$(stat -c '%a' "$1")"
            captured_label_file="$(<"$1")"
            ;;
        esac
        shift
      done
      return 0
      ;;
    *)
      return 0
      ;;
  esac
}

ephemeral_postgres_host_port_ready() {
  host_probe_attempts=$((host_probe_attempts + 1))
  ((host_probe_attempts >= 3))
}

sleep() {
  return 0
}

wait_for_ephemeral_postgres_ready 127.0.0.1 5432 5

if ((host_probe_attempts != 3)); then
  echo "expected host port readiness to retry twice, attempts=${host_probe_attempts}" >&2
  exit 1
fi

echo "ephemeral postgres host readiness test passed"

host_probe_attempts=0
unset TEST_DATABASE_URL TEST_DATABASE_OWNER_TOKEN TWENTYQ_TEST_PG
export EPHEMERAL_POSTGRES_TWENTYQ_OWNERSHIP=true
trace_file="$(mktemp)"
exec 9>"${trace_file}"
export BASH_XTRACEFD=9
set -x
start_ephemeral_postgres "postgres:test" "ephemeral-postgres-test" "dbtest" 5
set +x
exec 9>&-
unset BASH_XTRACEFD

if [[ ! "${TEST_DATABASE_OWNER_TOKEN:-}" =~ ^[0-9a-f]{32}$ ]]; then
  echo "expected a 32-character hex TEST_DATABASE_OWNER_TOKEN" >&2
  exit 1
fi
if [[ "${TEST_DATABASE_URL:-}" != *"127.0.0.1:55432/dbtest"* ]]; then
  echo "expected TEST_DATABASE_URL to target the ephemeral database" >&2
  exit 1
fi
if [[ "${captured_sentinel_sql}" != *"CREATE TABLE ci_ephemeral_sentinel"* ]]; then
  echo "expected sentinel table creation" >&2
  exit 1
fi
if [[ "${captured_sentinel_sql}" != *"CREATE TABLE twentyq_e2e_sentinel"* ||
      "${captured_sentinel_sql}" != *"owned-test-target"* ]]; then
  echo "expected canonical TwentyQ ownership sentinel creation" >&2
  exit 1
fi
if [[ "${TWENTYQ_TEST_PG:-}" != "${DB_TEST_CONTAINER}" ]]; then
  echo "expected provisioner to export the explicit TwentyQ test container" >&2
  exit 1
fi
if [[ "${captured_sentinel_sql}" != *"${TEST_DATABASE_OWNER_TOKEN}"* ]]; then
  echo "expected sentinel token to match TEST_DATABASE_OWNER_TOKEN" >&2
  exit 1
fi
if grep -Fq "${TEST_DATABASE_OWNER_TOKEN}" "${trace_file}" || grep -Fq "${DB_TEST_PASSWORD}" "${trace_file}"; then
  echo "expected owner token and password to stay out of xtrace" >&2
  exit 1
fi
rm -f -- "${trace_file}"
for argument in "${captured_docker_run_args[@]}"; do
  if [[ "${argument}" == *"${TEST_DATABASE_OWNER_TOKEN}"* || "${argument}" == *"${DB_TEST_PASSWORD}"* ]]; then
    echo "expected owner token and password to stay out of docker argv" >&2
    exit 1
  fi
done
if [[ "${captured_env_mode}" != "600" || "${captured_label_mode}" != "600" ]]; then
  echo "expected docker env and label files to use mode 0600" >&2
  exit 1
fi
expected_initdb_args='POSTGRES_INITDB_ARGS=--data-checksums --locale-provider=builtin --builtin-locale=C.UTF-8 --encoding=UTF8'
if [[ "${captured_env_file}" != *"${expected_initdb_args}"* ]]; then
  echo "expected docker run to preserve checksum-enabled POSTGRES_INITDB_ARGS" >&2
  exit 1
fi
if [[ "${captured_label_file}" != *"com.park285.ci.ephemeral-postgres-owned=true"* ||
      "${captured_label_file}" != *"com.park285.ci.ephemeral-postgres-owner-token=${TEST_DATABASE_OWNER_TOKEN}"* ||
      "${captured_label_file}" != *"com.park285.twentyq.e2e-owned=true"* ||
      "${captured_label_file}" != *"com.park285.twentyq.e2e-owner-token=${TEST_DATABASE_OWNER_TOKEN}"* ]]; then
  echo "expected canonical shared and TwentyQ ownership labels" >&2
  exit 1
fi
if [[ "${captured_env_file}" != *"POSTGRES_PASSWORD=${DB_TEST_PASSWORD}"* ]]; then
  echo "expected docker env file to carry the generated password" >&2
  exit 1
fi
if [[ -n "${DB_TEST_ENV_FILE}" || -n "${DB_TEST_LABEL_FILE}" || -n "${DB_TEST_SENSITIVE_DIR}" ]]; then
  echo "expected sensitive docker input files to be cleaned after launch" >&2
  exit 1
fi

echo "ephemeral postgres ownership sentinel test passed"
