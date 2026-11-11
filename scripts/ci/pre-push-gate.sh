#!/usr/bin/env bash
# pre-push-gate: 코드·설정 변경의 제품 결함을 검증한다.
# 활성 Git hook이 BASE_SHA와 HEAD_SHA를 전달하며, 범위가 없으면 전체를 실행한다.
# GitHub Actions의 ci workflow는 main PR required check인 secret-free smoke이고, security workflow는 수동 dispatch 전용이다.
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
GOVULNCHECK_VERSION="v1.9.0"
DEFAULT_DB_TEST_IMAGE="docker.io/library/postgres:18.6-alpine@sha256:77f585114c32fbca283dc835b0596f4e52b51b4c6662d7810b2f4084f60a1873"
# hololive-bot local-ci-integration.sh와 같은 공식 이미지다. DELIFEQ(9.0+)와 SET IFEQ(8.1+)를 지원한다.
DEFAULT_VALKEY_TEST_IMAGE="docker.io/valkey/valkey:9.1.3-alpine3.24@sha256:bf09d58e96d6b4524a15396b65b242bbe18beebbcc15a04d8ee75ddac62fae0b"
source "${ROOT_DIR}/scripts/ci/lib/nilaway.sh"

cd "${ROOT_DIR}"
export GOWORK=off

# pre-push가 주입한 Git 환경이 임시 fixture의 저장소 탐색에 섞이지 않도록 격리한다.
unset GIT_DIR GIT_WORK_TREE GIT_INDEX_FILE GIT_PREFIX

source scripts/ci/lib/ephemeral-postgres.sh
source scripts/ci/lib/ephemeral-valkey.sh
# postgres 정리 trap이 Valkey 컨테이너도 함께 지운다.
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
  # RUN_DB_TESTS=false이면 postgres trap이 없으므로 같은 정리 trap을 여기서도 건다.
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

# 문서·버전만 바뀐 범위에서는 전체 Go 검증을 반복하지 않는다.
# docs/ 안의 실행 파일·설정도 전체 검증 대상이며, 의존성 버전 변경은 제외하지 않는다.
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

# DB 테스트는 dbtest.NewTempDB로 테스트마다 데이터베이스를 따로 만들므로 DB 의존 여부로 나누지 않는다.
# session은 build-go-binaries.sh가 race로 실행하고, 아래 race 범위는 일반 테스트에서 다시 돌리지 않는다.
compute_test_partition() {
  local module packages package
  module="$(go list -m)"
  # 목록 실패를 전파하도록 분류 전에 먼저 받는다.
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
echo "[pre-push] go mod tidy -diff"
go mod tidy -diff

go run ./scripts/check-sql.go

# NilAway는 전체 저장소와 test files를 포함해 blocking으로 실행한다.
run_nilaway

provision_db_for_tests
provision_valkey_for_tests

# session race도 DB·Valkey 통합 테스트를 실행하도록 disposable DB·Valkey 준비 후 빌드한다.
./scripts/build-go-binaries.sh

compute_test_partition

echo "[pre-push] go test -count=1 (${#TEST_PARTITION[@]} pkgs)"
go test -count=1 "${TEST_PARTITION[@]}"
echo "[pre-push] go test -race -count=1 (${#RACE_TEST_PARTITION[@]} pkgs)"
go test -race -count=1 "${RACE_TEST_PARTITION[@]}"
cleanup_ephemeral_postgres

# 의존성 취약점 스캔은 로컬 전체 게이트와 수동 security workflow에서 실행한다.
source scripts/lib/go-tooling.sh
govulncheck_bin="$(go_bin_tool govulncheck "${GOVULNCHECK_VERSION}")"
if [[ -z "${govulncheck_bin}" ]]; then
  echo "[pre-push] installing govulncheck ${GOVULNCHECK_VERSION}"
  go install "golang.org/x/vuln/cmd/govulncheck@${GOVULNCHECK_VERSION}"
  govulncheck_bin="$(go_bin_tool govulncheck "${GOVULNCHECK_VERSION}")"
fi
[[ -n "${govulncheck_bin}" ]] || {
  echo "[pre-push] govulncheck >= ${GOVULNCHECK_VERSION} is required" >&2
  exit 1
}
echo "[pre-push] govulncheck ./..."
"${govulncheck_bin}" ./...

if [[ -f "${ROOT_DIR}/../go.work" ]]; then
  echo "[pre-push] workspace compatibility smoke (sibling HEAD)"
  GOWORK="${ROOT_DIR}/../go.work" go build ./...
fi

echo "[pre-push] chatbotgo gate passed"
