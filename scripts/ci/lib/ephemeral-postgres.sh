#!/usr/bin/env bash
set -euo pipefail

DB_TEST_CONTAINER=""

cleanup_ephemeral_postgres() {
  if [[ -n "${DB_TEST_CONTAINER}" ]]; then
    docker rm -f "${DB_TEST_CONTAINER}" >/dev/null 2>&1 || true
    DB_TEST_CONTAINER=""
    unset TEST_DATABASE_URL TEST_DATABASE_OWNER_TOKEN
  fi
  if [[ -n "${EPHEMERAL_POSTGRES_EXTRA_CLEANUP:-}" ]]; then
    "${EPHEMERAL_POSTGRES_EXTRA_CLEANUP}"
  fi
}

ephemeral_postgres_trap_exit() {
  cleanup_ephemeral_postgres
}

ephemeral_postgres_trap_int() {
  cleanup_ephemeral_postgres
  exit 130
}

ephemeral_postgres_trap_term() {
  cleanup_ephemeral_postgres
  exit 143
}

start_ephemeral_postgres() {
  local image="$1"
  local container_prefix="$2"
  local database="$3"
  local ready_timeout="$4"

  if ! command -v docker >/dev/null 2>&1; then
    echo "[pre-push] docker not found; cannot provision ephemeral postgres" >&2
    exit 1
  fi
  if ! docker info >/dev/null 2>&1; then
    echo "[pre-push] docker daemon unreachable; cannot provision ephemeral postgres" >&2
    exit 1
  fi

  local password
  password="$(openssl rand -hex 16)"
  DB_TEST_CONTAINER="${container_prefix}-$$-${RANDOM}"

  trap ephemeral_postgres_trap_exit EXIT
  trap ephemeral_postgres_trap_int INT
  trap ephemeral_postgres_trap_term TERM

  docker rm -f "${DB_TEST_CONTAINER}" >/dev/null 2>&1 || true
  echo "[pre-push] starting ephemeral postgres image=${image} container=${DB_TEST_CONTAINER}"
  docker run -d --name "${DB_TEST_CONTAINER}" \
    -e POSTGRES_USER=postgres \
    -e POSTGRES_PASSWORD="${password}" \
    -e POSTGRES_DB="${database}" \
    -e PGDATA=/var/lib/postgresql/data/pgdata \
    --tmpfs /var/lib/postgresql/data \
    -p 127.0.0.1::5432 \
    "${image}" >/dev/null

  local port_line host_port
  port_line="$(docker port "${DB_TEST_CONTAINER}" 5432/tcp 2>/dev/null | head -n1 || true)"
  host_port="${port_line##*:}"
  if [[ -z "${host_port}" || "${host_port}" == "${port_line}" ]]; then
    echo "[pre-push] failed to resolve mapped host port for ${DB_TEST_CONTAINER}" >&2
    docker logs --tail 30 "${DB_TEST_CONTAINER}" >&2 2>&1 || true
    exit 1
  fi

  echo "[pre-push] waiting for postgres readiness on 127.0.0.1:${host_port} (timeout ${ready_timeout}s)"
  wait_for_ephemeral_postgres_ready "127.0.0.1" "${host_port}" "${ready_timeout}"

  local owner_token
  owner_token="$(openssl rand -hex 16)"
  docker exec "${DB_TEST_CONTAINER}" psql -q -v ON_ERROR_STOP=1 -U postgres -d "${database}" \
    -c "CREATE TABLE ci_ephemeral_sentinel(token text NOT NULL)" \
    -c "INSERT INTO ci_ephemeral_sentinel(token) VALUES ('${owner_token}')"

  export TEST_DATABASE_URL="postgres://postgres:${password}@127.0.0.1:${host_port}/${database}?sslmode=disable"
  export TEST_DATABASE_OWNER_TOKEN="${owner_token}"
  echo "[pre-push] postgres ready; TEST_DATABASE_URL exported (127.0.0.1:${host_port}/${database}, user=postgres)"
}

ephemeral_postgres_host_port_ready() {
  local host="$1"
  local port="$2"

  bash -c 'exec 3<>"/dev/tcp/${1}/${2}"' _ "${host}" "${port}" 2>/dev/null
}

wait_for_ephemeral_postgres_ready() {
  local host="$1"
  local host_port="$2"
  local ready_timeout="$3"
  local deadline=$((SECONDS + ready_timeout))

  until docker exec "${DB_TEST_CONTAINER}" pg_isready -q -h 127.0.0.1 -p 5432 -U postgres >/dev/null 2>&1 \
    && ephemeral_postgres_host_port_ready "${host}" "${host_port}"; do
    if [[ "$(docker inspect -f '{{.State.Running}}' "${DB_TEST_CONTAINER}" 2>/dev/null)" != "true" ]]; then
      echo "[pre-push] postgres container exited before becoming ready" >&2
      docker logs --tail 30 "${DB_TEST_CONTAINER}" >&2 2>&1 || true
      exit 1
    fi
    if (( SECONDS >= deadline )); then
      echo "[pre-push] postgres not ready after ${ready_timeout}s" >&2
      docker logs --tail 30 "${DB_TEST_CONTAINER}" >&2 2>&1 || true
      exit 1
    fi
    sleep 0.2
  done
}
