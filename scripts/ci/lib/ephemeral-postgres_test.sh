#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
# shellcheck source=ephemeral-postgres.sh
source "${SCRIPT_DIR}/ephemeral-postgres.sh"

export DB_TEST_CONTAINER="ephemeral-postgres-test"
host_probe_attempts=0

docker() {
  case "${1:-}" in
    exec)
      return 0
      ;;
    inspect)
      printf 'true\n'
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
