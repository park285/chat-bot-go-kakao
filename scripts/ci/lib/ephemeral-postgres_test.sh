#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
# shellcheck source=ephemeral-postgres.sh
source "${SCRIPT_DIR}/ephemeral-postgres.sh"

export DB_TEST_CONTAINER="ephemeral-postgres-test"
host_probe_attempts=0
captured_sentinel_sql=""
captured_docker_run_args=()

docker() {
  case "${1:-}" in
    exec)
      if [[ " $* " == *" psql "* ]]; then
        captured_sentinel_sql="$*"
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
unset TEST_DATABASE_URL TEST_DATABASE_OWNER_TOKEN
start_ephemeral_postgres "postgres:test" "ephemeral-postgres-test" "dbtest" 5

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
if [[ "${captured_sentinel_sql}" != *"${TEST_DATABASE_OWNER_TOKEN}"* ]]; then
  echo "expected sentinel token to match TEST_DATABASE_OWNER_TOKEN" >&2
  exit 1
fi
expected_initdb_args='POSTGRES_INITDB_ARGS=--data-checksums --locale-provider=builtin --builtin-locale=C.UTF-8 --encoding=UTF8'
initdb_args_found=0
for argument in "${captured_docker_run_args[@]}"; do
  if [[ "${argument}" == "${expected_initdb_args}" ]]; then
    initdb_args_found=1
    break
  fi
done
if ((initdb_args_found != 1)); then
  echo "expected docker run to preserve checksum-enabled POSTGRES_INITDB_ARGS" >&2
  exit 1
fi

echo "ephemeral postgres ownership sentinel test passed"
