#!/usr/bin/env bash
set -euo pipefail

DB_TEST_CONTAINER=""
DB_TEST_HOST_PORT=""
DB_TEST_PASSWORD=""
DB_TEST_DATABASE=""
DB_TEST_OWNER_TOKEN=""
DB_TEST_SENSITIVE_DIR=""
DB_TEST_ENV_FILE=""
DB_TEST_LABEL_FILE=""
EPHEMERAL_POSTGRES_TWENTYQ_OWNERSHIP="${EPHEMERAL_POSTGRES_TWENTYQ_OWNERSHIP:-false}"

cleanup_ephemeral_postgres() {
  if [[ -n "${DB_TEST_CONTAINER}" ]]; then
    podman rm -f -v "${DB_TEST_CONTAINER}" >/dev/null 2>&1 || true
    DB_TEST_CONTAINER=""
    DB_TEST_HOST_PORT=""
    DB_TEST_PASSWORD=""
    DB_TEST_DATABASE=""
    DB_TEST_OWNER_TOKEN=""
  fi
  if [[ -n "${DB_TEST_ENV_FILE}" ]]; then
    rm -f -- "${DB_TEST_ENV_FILE}"
    DB_TEST_ENV_FILE=""
  fi
  if [[ -n "${DB_TEST_LABEL_FILE}" ]]; then
    rm -f -- "${DB_TEST_LABEL_FILE}"
    DB_TEST_LABEL_FILE=""
  fi
  if [[ -n "${DB_TEST_SENSITIVE_DIR}" ]]; then
    rmdir -- "${DB_TEST_SENSITIVE_DIR}" 2>/dev/null || true
    DB_TEST_SENSITIVE_DIR=""
  fi
  unset TEST_DATABASE_URL TEST_DATABASE_OWNER_TOKEN TWENTYQ_TEST_PG TWENTYQ_E2E_TARGET_VERIFIED TWENTYQ_E2E_DATABASE_NAME
  if [[ -n "${EPHEMERAL_POSTGRES_EXTRA_CLEANUP:-}" ]]; then
    "${EPHEMERAL_POSTGRES_EXTRA_CLEANUP}"
  fi
}

ephemeral_postgres_trap_exit() {
  if (( ${BASH_SUBSHELL:-0} > 0 )); then
    return
  fi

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

# 반드시 메인 셸에서 호출해야 한다 — 정리 trap 과 DB_TEST_* 상태가 이 셸에만 등록된다.
launch_ephemeral_postgres() {
  local image="$1"
  local container_prefix="$2"
  local database="$3"

  [[ "${container_prefix}" =~ ^[A-Za-z0-9][A-Za-z0-9_.-]*$ ]] || {
    echo "[pre-push] invalid ephemeral postgres container prefix" >&2
    exit 1
  }
  [[ "${database}" =~ ^[A-Za-z_][A-Za-z0-9_-]*$ ]] || {
    echo "[pre-push] invalid ephemeral postgres database identifier" >&2
    exit 1
  }

  if ! command -v podman >/dev/null 2>&1; then
    echo "[pre-push] podman not found; cannot provision ephemeral postgres" >&2
    exit 1
  fi
  if ! podman info >/dev/null 2>&1; then
    echo "[pre-push] podman is unusable for this user; cannot provision ephemeral postgres" >&2
    exit 1
  fi

  trap ephemeral_postgres_trap_exit EXIT
  trap ephemeral_postgres_trap_int INT
  trap ephemeral_postgres_trap_term TERM

  local restore_xtrace=false
  if [[ $- == *x* ]]; then
    set +x
    restore_xtrace=true
  fi

  DB_TEST_PASSWORD="$(openssl rand -hex 16)"
  DB_TEST_OWNER_TOKEN="$(openssl rand -hex 16)"
  [[ "${DB_TEST_PASSWORD}" =~ ^[0-9a-f]{32}$ && "${DB_TEST_OWNER_TOKEN}" =~ ^[0-9a-f]{32}$ ]] || {
    echo "[pre-push] failed to generate bounded hexadecimal postgres credentials" >&2
    exit 1
  }
  DB_TEST_DATABASE="${database}"
  DB_TEST_CONTAINER="${container_prefix}-$$-${RANDOM}"

  DB_TEST_SENSITIVE_DIR="$(mktemp -d "${TMPDIR:-/tmp}/ephemeral-postgres.XXXXXX")"
  DB_TEST_ENV_FILE="${DB_TEST_SENSITIVE_DIR}/container.env"
  DB_TEST_LABEL_FILE="${DB_TEST_SENSITIVE_DIR}/container.labels"
  (
    umask 077
    printf '%s\n' \
      'POSTGRES_USER=postgres' \
      "POSTGRES_PASSWORD=${DB_TEST_PASSWORD}" \
      "POSTGRES_DB=${DB_TEST_DATABASE}" \
      'POSTGRES_INITDB_ARGS=--data-checksums --locale-provider=builtin --builtin-locale=C.UTF-8 --encoding=UTF8' \
      'PGDATA=/var/lib/postgresql/data/pgdata' >"${DB_TEST_ENV_FILE}"
    printf '%s\n' \
      'com.park285.ci.ephemeral-postgres-owned=true' \
      'io.iris.observability.logs=exclude' \
      "com.park285.ci.ephemeral-postgres-owner-token=${DB_TEST_OWNER_TOKEN}" >"${DB_TEST_LABEL_FILE}"
    if [[ "${EPHEMERAL_POSTGRES_TWENTYQ_OWNERSHIP}" == true ]]; then
      printf '%s\n' \
        'com.park285.twentyq.e2e-owned=true' \
        "com.park285.twentyq.e2e-owner-token=${DB_TEST_OWNER_TOKEN}" >>"${DB_TEST_LABEL_FILE}"
    fi
  )
  chmod 600 "${DB_TEST_ENV_FILE}" "${DB_TEST_LABEL_FILE}"

  podman rm -f -v "${DB_TEST_CONTAINER}" >/dev/null 2>&1 || true
  echo "[pre-push] starting ephemeral postgres image=${image} container=${DB_TEST_CONTAINER}"
  # PostgreSQL 18 이미지의 PGDATA는 /var/lib/postgresql/18/docker이므로 상위 디렉터리를 tmpfs로 둔다.
  # rootless podman으로 띄우고, 로그는 journald 수집 대상이 아닌 k8s-file에 둔다(podman logs는 그대로 쓴다).
  # 같은 index digest의 다른 플랫폼 이미지(교차 빌드가 받은 것)가 로컬에 있으면 podman은 경고만 내고
  # 에뮬레이션으로 실행해 시간 의존 시험이 깨진다. 호스트 플랫폼을 명시하면 맞는 이미지를 쓰거나 받는다.
  local platform
  platform="$(podman info --format '{{.Host.OS}}/{{.Host.Arch}}')"
  podman run -d --name "${DB_TEST_CONTAINER}" \
    --platform "${platform}" \
    --log-driver k8s-file \
    --env-file "${DB_TEST_ENV_FILE}" \
    --label-file "${DB_TEST_LABEL_FILE}" \
    --tmpfs /var/lib/postgresql \
    -p 127.0.0.1::5432 \
    "${image}" >/dev/null

  rm -f -- "${DB_TEST_ENV_FILE}" "${DB_TEST_LABEL_FILE}"
  DB_TEST_ENV_FILE=""
  DB_TEST_LABEL_FILE=""
  rmdir -- "${DB_TEST_SENSITIVE_DIR}"
  DB_TEST_SENSITIVE_DIR=""

  if [[ "${restore_xtrace}" == true ]]; then
    set -x
  fi

  local port_line
  port_line="$(podman port "${DB_TEST_CONTAINER}" 5432/tcp 2>/dev/null | head -n1 || true)"
  DB_TEST_HOST_PORT="${port_line##*:}"
  if [[ -z "${DB_TEST_HOST_PORT}" || "${DB_TEST_HOST_PORT}" == "${port_line}" ]]; then
    echo "[pre-push] failed to resolve mapped host port for ${DB_TEST_CONTAINER}" >&2
    podman logs --tail 30 "${DB_TEST_CONTAINER}" >&2 2>&1 || true
    exit 1
  fi
  echo "[pre-push] ephemeral postgres launched on 127.0.0.1:${DB_TEST_HOST_PORT}; initializing in background"
}

await_ephemeral_postgres_ready() {
  local ready_timeout="$1"

  if [[ -z "${DB_TEST_CONTAINER}" || -z "${DB_TEST_HOST_PORT}" ]]; then
    echo "[pre-push] await_ephemeral_postgres_ready called without a launched container" >&2
    exit 1
  fi

  echo "[pre-push] waiting for postgres readiness on 127.0.0.1:${DB_TEST_HOST_PORT} (timeout ${ready_timeout}s)"
  wait_for_ephemeral_postgres_ready "127.0.0.1" "${DB_TEST_HOST_PORT}" "${ready_timeout}"

  local restore_xtrace=false
  if [[ $- == *x* ]]; then
    set +x
    restore_xtrace=true
  fi

  [[ "${DB_TEST_OWNER_TOKEN}" =~ ^[0-9a-f]{32}$ ]] || {
    echo "[pre-push] invalid ephemeral postgres ownership token" >&2
    exit 1
  }

  podman exec -i "${DB_TEST_CONTAINER}" psql -q -v ON_ERROR_STOP=1 -U postgres -d "${DB_TEST_DATABASE}" <<SQL
BEGIN;
CREATE TABLE ci_ephemeral_sentinel(token text NOT NULL);
COPY ci_ephemeral_sentinel(token) FROM STDIN;
${DB_TEST_OWNER_TOKEN}
\.
COMMIT;
SQL

  if [[ "${EPHEMERAL_POSTGRES_TWENTYQ_OWNERSHIP}" == true ]]; then
    podman exec -i "${DB_TEST_CONTAINER}" psql -q -v ON_ERROR_STOP=1 -U postgres -d "${DB_TEST_DATABASE}" <<SQL
BEGIN;
CREATE TABLE twentyq_e2e_sentinel(name text PRIMARY KEY, identity text NOT NULL);
COPY twentyq_e2e_sentinel(name, identity) FROM STDIN;
owned-test-target	${DB_TEST_OWNER_TOKEN}
\.
COMMIT;
SQL
  fi

  export TEST_DATABASE_URL="postgres://postgres:${DB_TEST_PASSWORD}@127.0.0.1:${DB_TEST_HOST_PORT}/${DB_TEST_DATABASE}?sslmode=disable"
  export TEST_DATABASE_OWNER_TOKEN="${DB_TEST_OWNER_TOKEN}"
  if [[ "${EPHEMERAL_POSTGRES_TWENTYQ_OWNERSHIP}" == true ]]; then
    export TWENTYQ_TEST_PG="${DB_TEST_CONTAINER}"
    export TWENTYQ_E2E_TARGET_VERIFIED="${DB_TEST_OWNER_TOKEN}"
    export TWENTYQ_E2E_DATABASE_NAME="${DB_TEST_DATABASE}"
  fi

  if [[ "${restore_xtrace}" == true ]]; then
    set -x
  fi
  echo "[pre-push] postgres ready; TEST_DATABASE_URL exported (127.0.0.1:${DB_TEST_HOST_PORT}/${DB_TEST_DATABASE}, user=postgres)"
}

start_ephemeral_postgres() {
  launch_ephemeral_postgres "$1" "$2" "$3"
  await_ephemeral_postgres_ready "$4"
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

  until podman exec "${DB_TEST_CONTAINER}" pg_isready -q -h 127.0.0.1 -p 5432 -U postgres >/dev/null 2>&1 \
    && ephemeral_postgres_host_port_ready "${host}" "${host_port}"; do
    if [[ "$(podman inspect -f '{{.State.Running}}' "${DB_TEST_CONTAINER}" 2>/dev/null)" != "true" ]]; then
      echo "[pre-push] postgres container exited before becoming ready" >&2
      podman logs --tail 30 "${DB_TEST_CONTAINER}" >&2 2>&1 || true
      exit 1
    fi
    if (( SECONDS >= deadline )); then
      echo "[pre-push] postgres not ready after ${ready_timeout}s" >&2
      podman logs --tail 30 "${DB_TEST_CONTAINER}" >&2 2>&1 || true
      exit 1
    fi
    sleep 0.2
  done
}
