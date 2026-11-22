#!/usr/bin/env bash
GOLANGCI_LINT_VERSION="v2.15.0"
GOVULNCHECK_VERSION="v1.10.0"
if [[ "${BASH_SOURCE[0]}" != "$0" ]]; then
  return 0
fi

set -euo pipefail
unset CDPATH

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
DEFAULT_DB_TEST_IMAGE="docker.io/library/postgres:19.0-alpine@sha256:8b0ff4cdf221f0c53d7fcda681d3b461be725c492cd881c5ec9c0ad25023f188"
DEFAULT_VALKEY_TEST_IMAGE="docker.io/valkey/valkey:9.1.3-alpine3.24@sha256:bf09d58e96d6b4524a15396b65b242bbe18beebbcc15a04d8ee75ddac62fae0b"
cd "${ROOT_DIR}"
export GOWORK=off
source scripts/lib/go-tooling.sh

run_govulncheck() {
  local binary
  binary="$(resolve_go_tool govulncheck "$GOVULNCHECK_VERSION")" || return
  echo "[pre-push] govulncheck ./..."
  "$binary" ./...
}

if (( $# )); then
  case "$*" in
    --lint)
      binary="$(resolve_go_tool golangci-lint "$GOLANGCI_LINT_VERSION")"
      run_go_lint_matrix "$binary" "$GOLANGCI_LINT_VERSION"
      exit
      ;;
    --govulncheck) run_govulncheck; exit ;;
    *) echo "usage: $0 [--lint|--govulncheck]" >&2; exit 2 ;;
  esac
fi

unset GIT_DIR GIT_WORK_TREE GIT_INDEX_FILE GIT_PREFIX

source scripts/ci/lib/nilaway.sh
source scripts/ci/lib/ephemeral-postgres.sh
source scripts/ci/lib/ephemeral-valkey.sh
# shellcheck disable=SC2034 # ephemeral-postgres.sh의 cleanup_ephemeral_postgres가 읽는다.
EPHEMERAL_POSTGRES_EXTRA_CLEANUP=cleanup_ephemeral_valkey

RUN_DB_TESTS="${RUN_DB_TESTS:-true}"
DB_TEST_IMAGE="${DB_TEST_IMAGE:-${DEFAULT_DB_TEST_IMAGE}}"
DB_TEST_READY_TIMEOUT="${DB_TEST_READY_TIMEOUT:-60}"
VALKEY_TEST_IMAGE="${VALKEY_TEST_IMAGE:-${DEFAULT_VALKEY_TEST_IMAGE}}"

provision_db_for_tests() {
  if [[ "${RUN_DB_TESTS}" != "true" ]]; then
    if [[ -n "${TEST_DATABASE_URL:-}" ]]; then
      echo "[pre-push] RUN_DB_TESTS=false with TEST_DATABASE_URL set; unset the URL before using the emergency opt-out" >&2
      exit 1
    fi
    echo "[pre-push] RUN_DB_TESTS=${RUN_DB_TESTS}; skipping ephemeral postgres — DB-backed integration tests will self-skip (emergency opt-out)" >&2
    return 0
  fi
  if [[ -n "${TEST_DATABASE_URL:-}" ]]; then
    if [[ "${ALLOW_EXTERNAL_TEST_DB:-}" != "true" ]]; then
      echo "[pre-push] inherited TEST_DATABASE_URL rejected; set ALLOW_EXTERNAL_TEST_DB=true only for a dedicated disposable server" >&2
      exit 1
    fi
    echo "[pre-push] ALLOW_EXTERNAL_TEST_DB=true; using external database (no ephemeral container)"
    return 0
  fi
  start_ephemeral_postgres "${DB_TEST_IMAGE}" "chatbotgo-dbtest" "chatbot" "${DB_TEST_READY_TIMEOUT}"
  export CHATBOTGO_DB_TEST_CONTAINER="${DB_TEST_CONTAINER}"
}

provision_valkey_for_tests() {
  if [[ -n "${TEST_VALKEY_ADDR:-}" ]]; then
    if [[ "${ALLOW_EXTERNAL_TEST_VALKEY:-}" != "true" ]]; then
      echo "[pre-push] inherited TEST_VALKEY_ADDR rejected; set ALLOW_EXTERNAL_TEST_VALKEY=true only for a dedicated disposable server" >&2
      exit 1
    fi
    echo "[pre-push] ALLOW_EXTERNAL_TEST_VALKEY=true; using external valkey (no ephemeral container)"
    return 0
  fi
  trap ephemeral_postgres_trap_exit EXIT
  trap ephemeral_postgres_trap_int INT
  trap ephemeral_postgres_trap_term TERM
  start_ephemeral_valkey "${VALKEY_TEST_IMAGE}" "chatbotgo-valkeytest" "${DB_TEST_READY_TIMEOUT}"
}

if [[ "${DB_TESTS_ONLY:-false}" == "true" ]]; then
  provision_db_for_tests
  read -r -a db_test_pkgs <<< "${DB_TEST_PKGS:-./...}"
  echo "[pre-push] DB_TESTS_ONLY: go test -count=1 ${db_test_pkgs[*]}"
  go test -count=1 "${db_test_pkgs[@]}"
  cleanup_ephemeral_postgres
  exit 0
fi

if [[ "${FULL_PRE_PUSH:-false}" != "true" && -n "${BASE_SHA:-}" && -n "${HEAD_SHA:-}" ]]; then
  if git diff --quiet --no-ext-diff "${BASE_SHA}" "${HEAD_SHA}" -- . \
    ':(exclude)VERSION' ':(exclude)*.md'; then
    echo "[pre-push] documentation/version-only change; skipping full gate"
    exit 0
  else
    diff_status=$?
    [[ "${diff_status}" == 1 ]] || exit "${diff_status}"
  fi
fi

TEST_PARTITION=()
RACE_TEST_PARTITION=()

compute_test_partition() {
  local module packages package
  module="$(go list -m)"
  packages="$(go list ./...)"
  while IFS= read -r package; do
    case "${package#"${module}"/}" in
      internal/session | internal/session/*) ;;
      internal/bot | internal/bot/* | internal/config | internal/config/* | internal/openaicompat | internal/openaicompat/* \
        | internal/ai | internal/ai/* \
        | internal/storage/webhookinbox | internal/storage/webhookinbox/*)
        RACE_TEST_PARTITION+=("${package}")
        ;;
      *) TEST_PARTITION+=("${package}") ;;
    esac
  done <<<"${packages}"
  if ((${#TEST_PARTITION[@]} == 0 || ${#RACE_TEST_PARTITION[@]} == 0)); then
    echo "[pre-push] test partition is empty: ${#TEST_PARTITION[@]} regular, ${#RACE_TEST_PARTITION[@]} race" >&2
    return 1
  fi
}

find scripts -type f -name '*.sh' -print0 | xargs -0 -r -n 1 bash -n
echo "[pre-push] stack lint rules and comment ban (ast-grep, SQL, TLA+, Lean)"
bash scripts/ci/verify-tools.sh scan
echo "[pre-push] formal verification (TLC, Lean)"
bash scripts/ci/verify-tools.sh formal
echo "[pre-push] go mod tidy -diff"
go mod tidy -diff

go run ./scripts/check-sql.go

run_nilaway

provision_db_for_tests
provision_valkey_for_tests

./scripts/build-go-binaries.sh

compute_test_partition

echo "[pre-push] go test -count=1 (${#TEST_PARTITION[@]} pkgs)"
go test -count=1 "${TEST_PARTITION[@]}"
echo "[pre-push] go test -race -count=1 (${#RACE_TEST_PARTITION[@]} pkgs)"
go test -race -count=1 "${RACE_TEST_PARTITION[@]}"
cleanup_ephemeral_postgres

run_govulncheck

if [[ -f "${ROOT_DIR}/../go.work" ]]; then
  echo "[pre-push] workspace compatibility smoke (sibling HEAD)"
  GOWORK="${ROOT_DIR}/../go.work" go build ./...
fi

echo "[pre-push] chatbotgo gate passed"
