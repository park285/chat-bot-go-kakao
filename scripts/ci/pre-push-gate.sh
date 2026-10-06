#!/usr/bin/env bash
# pre-push-gate: push 전 로컬 전용 풀 품질 게이트.
# 위임 체인: .githooks/pre-push → ~/.git-hooks/pre-push → (이 스크립트).
# GitHub Actions의 ci/security workflow는 수동 dispatch 전용 검증이다.
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
. "${SCRIPT_DIR}/python-runtime.sh"
repo_python_init
GOVULNCHECK_VERSION="v1.8.0"
DEFAULT_DB_TEST_IMAGE="postgres:18.6-alpine@sha256:77f585114c32fbca283dc835b0596f4e52b51b4c6662d7810b2f4084f60a1873"
source "${ROOT_DIR}/scripts/ci/lib/nilaway.sh"

cd "${ROOT_DIR}"
export GOWORK=off

# pre-push가 주입한 Git 환경이 임시 fixture의 저장소 탐색에 섞이지 않도록 격리한다.
unset GIT_DIR GIT_WORK_TREE GIT_INDEX_FILE GIT_PREFIX

source scripts/ci/lib/ephemeral-postgres.sh

RUN_DB_TESTS="${RUN_DB_TESTS:-true}"
DB_TEST_IMAGE="${DB_TEST_IMAGE:-${DEFAULT_DB_TEST_IMAGE}}"
DB_TEST_READY_TIMEOUT="${DB_TEST_READY_TIMEOUT:-60}"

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

bash scripts/check-release-version.sh
# tracked Markdown 검사라 docs-only push에서도 건너뛰지 않는다.
"${CI_PYTHON_BIN}" scripts/ci/check-document-identifiers.py

if [[ "${DB_TESTS_ONLY:-false}" == "true" ]]; then
  provision_db_for_tests
  read -r -a db_test_pkgs <<< "${DB_TEST_PKGS:-./...}"
  # 모든 패키지가 하나의 disposable DB를 공유하므로 패키지별 migration을 직렬화한다.
  echo "[pre-push] DB_TESTS_ONLY: go test -count=1 -p=1 ${db_test_pkgs[*]}"
  go test -count=1 -p=1 "${db_test_pkgs[@]}"
  cleanup_ephemeral_postgres
  exit 0
fi

# 정확한 push 범위에서 문서만 바뀌었으면 Go 검증을 건너뛴다. docs/ 아래 코드(.go/.sh/.sql)는 문서로 보지 않는다.
# 범위를 모르거나 full이면 전부 실행한다.
if [[ "${FULL_PRE_PUSH:-false}" != "true" && -n "${BASE_SHA:-}" && -n "${HEAD_SHA:-}" ]]; then
  changed_files="$(git diff --name-only "${BASE_SHA}..${HEAD_SHA}")"
  non_doc_files="$(grep -vE '^docs/|\.md$' <<<"${changed_files}" || true)"
  docs_code_files="$(grep -E '^docs/.*\.(go|sh|sql)$' <<<"${changed_files}" || true)"
  if [[ -n "${changed_files}" && -z "${non_doc_files}" && -z "${docs_code_files}" ]]; then
    echo "[pre-push] docs-only change detected; skipping Go gate"
    exit 0
  fi
fi

DB_TEST_PARTITION=()
NON_DB_TEST_PARTITION=()
RACE_DB_PARTITION=()
RACE_NON_DB_PARTITION=()

compute_test_partition() {
  local module dbtest_pkg all_list testdep_list envfile_list pkg files grep_status
  local -a all_pkgs dbdep_pkgs envdep_pkgs union_pkgs missing_pkgs

  module="$(go list -m)"
  if [[ -z "${module}" ]]; then
    echo "[pre-push] test partition: cannot resolve module path" >&2
    exit 1
  fi
  dbtest_pkg="${module}/internal/testsupport/dbtest"

  # go list 실패는 process substitution 안에서는 전파되지 않아 부분 출력이 오분류를 만든다.
  # 목록화는 먼저 실패를 확정한 뒤에만 진행한다.
  if ! all_list="$(go list ./...)"; then
    echo "[pre-push] test partition: go list ./... failed" >&2
    exit 1
  fi
  mapfile -t all_pkgs < <(printf '%s\n' "${all_list}" | sort -u)
  if ((${#all_pkgs[@]} == 0)); then
    echo "[pre-push] test partition: go list ./... produced no packages" >&2
    exit 1
  fi

  # (a) 테스트 바이너리의 전이 의존에 dbtest 하니스가 들어간 패키지.
  if ! testdep_list="$(go list -test -f '{{.ImportPath}}|{{join .Deps " "}}' ./...)"; then
    echo "[pre-push] test partition: go list -test failed; the DB set cannot be derived" >&2
    exit 1
  fi
  mapfile -t dbdep_pkgs < <(
    printf '%s\n' "${testdep_list}" |
      awk -F'|' -v harness="${dbtest_pkg}" '
        $1 ~ /\.test$/ {
          n = split($2, deps, " ")
          for (i = 1; i <= n; i++) {
            if (deps[i] == harness) { sub(/\.test$/, "", $1); print $1; break }
          }
        }' | sort -u
  )

  # (b) 하니스를 거치지 않고 TEST_DATABASE_URL을 직접 읽는 테스트 패키지.
  if ! envfile_list="$(go list -f '{{$d := .Dir}}{{.ImportPath}}{{range .TestGoFiles}} {{$d}}/{{.}}{{end}}{{range .XTestGoFiles}} {{$d}}/{{.}}{{end}}' ./...)"; then
    echo "[pre-push] test partition: go list test-file enumeration failed" >&2
    exit 1
  fi
  envdep_pkgs=()
  while read -r pkg files; do
    [[ -n "${files}" ]] || continue
    grep_status=0
    # shellcheck disable=SC2086 # go list가 만든 공백 구분 목록을 인자로 펼친다.
    grep -q -- 'TEST_DATABASE_URL' ${files} || grep_status=$?
    if (( grep_status == 0 )); then
      envdep_pkgs+=("${pkg}")
    elif (( grep_status > 1 )); then
      echo "[pre-push] test partition: grep failed scanning ${pkg} test files (exit ${grep_status})" >&2
      exit 1
    fi
  done <<<"${envfile_list}"

  mapfile -t union_pkgs < <(printf '%s\n' "${dbdep_pkgs[@]}" "${envdep_pkgs[@]}" | sed '/^$/d' | sort -u)
  if ((${#union_pkgs[@]} == 0)); then
    echo "[pre-push] test partition: DB set is empty; the derivation is broken" >&2
    exit 1
  fi

  mapfile -t missing_pkgs < <(comm -23 <(printf '%s\n' "${union_pkgs[@]}") <(printf '%s\n' "${all_pkgs[@]}"))
  if ((${#missing_pkgs[@]} > 0)); then
    printf '[pre-push] test partition: DB set has packages absent from go list ./...: %s\n' "${missing_pkgs[*]}" >&2
    exit 1
  fi

  DB_TEST_PARTITION=("${union_pkgs[@]}")
  mapfile -t NON_DB_TEST_PARTITION < <(comm -23 <(printf '%s\n' "${all_pkgs[@]}") <(printf '%s\n' "${union_pkgs[@]}"))

  if ((${#DB_TEST_PARTITION[@]} + ${#NON_DB_TEST_PARTITION[@]} != ${#all_pkgs[@]})); then
    echo "[pre-push] test partition: ${#DB_TEST_PARTITION[@]} + ${#NON_DB_TEST_PARTITION[@]} != ${#all_pkgs[@]}" >&2
    exit 1
  fi

  printf '[pre-push] test partition: %d DB-serialized, %d parallel, %d total\n' \
    "${#DB_TEST_PARTITION[@]}" "${#NON_DB_TEST_PARTITION[@]}" "${#all_pkgs[@]}"
}

partition_race_scope() {
  local scope_list
  local -a scope_pkgs

  if ((${#DB_TEST_PARTITION[@]} == 0)); then
    echo "[pre-push] race partition: compute_test_partition must run first" >&2
    exit 1
  fi

  if ! scope_list="$(go list "$@")"; then
    printf '[pre-push] race partition: go list failed for scope %s\n' "$*" >&2
    exit 1
  fi
  mapfile -t scope_pkgs < <(printf '%s\n' "${scope_list}" | sort -u)
  if ((${#scope_pkgs[@]} == 0)); then
    printf '[pre-push] race partition: no packages matched %s\n' "$*" >&2
    exit 1
  fi

  mapfile -t RACE_DB_PARTITION < <(comm -12 <(printf '%s\n' "${scope_pkgs[@]}") <(printf '%s\n' "${DB_TEST_PARTITION[@]}"))
  mapfile -t RACE_NON_DB_PARTITION < <(comm -23 <(printf '%s\n' "${scope_pkgs[@]}") <(printf '%s\n' "${DB_TEST_PARTITION[@]}"))

  if ((${#RACE_DB_PARTITION[@]} + ${#RACE_NON_DB_PARTITION[@]} != ${#scope_pkgs[@]})); then
    echo "[pre-push] race partition: ${#RACE_DB_PARTITION[@]} + ${#RACE_NON_DB_PARTITION[@]} != ${#scope_pkgs[@]}" >&2
    exit 1
  fi
  if ((${#RACE_DB_PARTITION[@]} == 0)); then
    echo "[pre-push] race partition: DB-backed race packages disappeared from the scope" >&2
    exit 1
  fi
}

while IFS= read -r script; do
  bash -n "$script"
done < <(find scripts -type f -name '*.sh' | sort)
bash scripts/check-sql-ownership.sh
"${CI_PYTHON_BIN}" scripts/check-migrations.py
bash scripts/database_role_separation_contract_test.sh
bash scripts/chatbotgo_topology_contract_test.sh

# NilAway는 전체 저장소와 test files를 포함해 blocking으로 실행한다.
run_nilaway

provision_db_for_tests

# session race도 DB 통합 테스트를 실행하도록 disposable DB 준비 후 빌드한다.
./scripts/build-go-binaries.sh

compute_test_partition

# execution partition·timeout 회귀는 실제 claim SQL과 worker 경합을 포함하므로
# 동일한 disposable DB에서 관련 패키지의 race suite까지 강제한다.
partition_race_scope \
  ./internal/bot/... \
  ./internal/config/... \
  ./internal/cliproxy/... \
  ./internal/storage/webhookinbox/...

# 빌드의 session race와 아래 race suite가 실행하는 패키지를 일반 실행에서는 뺀다.
if ! session_pkgs="$(go list ./internal/session/...)"; then
  echo "[pre-push] session test scope: go list failed" >&2
  exit 1
fi
mapfile -t raced_pkgs < <(printf '%s\n' "${RACE_DB_PARTITION[@]}" "${RACE_NON_DB_PARTITION[@]}" "${session_pkgs}" | sort -u)
mapfile -t DB_TEST_PARTITION < <(comm -23 <(printf '%s\n' "${DB_TEST_PARTITION[@]}") <(printf '%s\n' "${raced_pkgs[@]}"))
mapfile -t NON_DB_TEST_PARTITION < <(comm -23 <(printf '%s\n' "${NON_DB_TEST_PARTITION[@]}") <(printf '%s\n' "${raced_pkgs[@]}"))

# DB 패키지는 하나의 disposable DB를 공유하므로 직렬화하고, 나머지는 기본 병렬도로 돈다.
echo "[pre-push] go test -count=1 -p=1 (DB set, ${#DB_TEST_PARTITION[@]} pkgs)"
if ((${#DB_TEST_PARTITION[@]} > 0)); then
  go test -count=1 -p=1 "${DB_TEST_PARTITION[@]}"
fi
echo "[pre-push] go test -count=1 (non-DB set, ${#NON_DB_TEST_PARTITION[@]} pkgs)"
if ((${#NON_DB_TEST_PARTITION[@]} > 0)); then
  go test -count=1 "${NON_DB_TEST_PARTITION[@]}"
fi
echo "[pre-push] go test -race -count=1 -p=1 (DB set, ${#RACE_DB_PARTITION[@]} pkgs)"
go test -race -count=1 -p=1 "${RACE_DB_PARTITION[@]}"
echo "[pre-push] go test -race -count=1 (non-DB set, ${#RACE_NON_DB_PARTITION[@]} pkgs)"
if ((${#RACE_NON_DB_PARTITION[@]} > 0)); then
  go test -race -count=1 "${RACE_NON_DB_PARTITION[@]}"
fi
cleanup_ephemeral_postgres

echo "[pre-push] go mod tidy -diff"
go mod tidy -diff

# 의존성 취약점 스캔. dispatch-only GitHub workflow에는 두지 않고 로컬 풀게이트가 책임진다.
gobin="$(go env GOBIN)"
go_tool_dir="${gobin:-$(go env GOPATH)/bin}"
govulncheck_bin="$(command -v govulncheck || true)"
if [[ -z "${govulncheck_bin}" && -x "${go_tool_dir}/govulncheck" ]]; then
  govulncheck_bin="${go_tool_dir}/govulncheck"
fi
if [[ -z "${govulncheck_bin}" ]] || [[ "$("${govulncheck_bin}" -version 2>/dev/null || true)" != *"govulncheck@${GOVULNCHECK_VERSION}"* ]]; then
  echo "[pre-push] installing govulncheck ${GOVULNCHECK_VERSION}"
  go install "golang.org/x/vuln/cmd/govulncheck@${GOVULNCHECK_VERSION}"
  govulncheck_bin="${go_tool_dir}/govulncheck"
fi
echo "[pre-push] govulncheck ./..."
"${govulncheck_bin}" ./...

if [[ -f "${ROOT_DIR}/../go.work" ]]; then
  echo "[pre-push] workspace compatibility smoke (sibling HEAD)"
  GOWORK="${ROOT_DIR}/../go.work" go build ./...
fi

echo "[pre-push] chatbotgo gate passed"
