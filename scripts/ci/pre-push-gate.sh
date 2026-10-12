#!/usr/bin/env bash
# pre-push-gate: push 전 로컬 전용 풀 품질 게이트.
# 위임 체인: .githooks/pre-push → ~/.git-hooks/pre-push → (이 스크립트).
# GitHub Actions의 ci/security workflow는 수동 dispatch 전용 검증이다.
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
. "${SCRIPT_DIR}/python-runtime.sh"
repo_python_init
GOVULNCHECK_VERSION="v1.9.0"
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
  local partitions kind package
  # 한 번의 test graph에서 DB 의존과 테스트 파일을 함께 읽는다. 목록/분류 실패는 전파한다.
  if ! partitions="$(go list -test -json=ImportPath,ForTest,Module,Dir,TestGoFiles,XTestGoFiles,Deps ./... | "${CI_PYTHON_BIN}" -c '
import json
import sys
from pathlib import Path

source = sys.stdin.read()
decoder = json.JSONDecoder()
packages = []
position = 0
while position < len(source):
    if source[position].isspace():
        position += 1
        continue
    package, position = decoder.raw_decode(source, position)
    packages.append(package)

regular = {
    package["ImportPath"]: package
    for package in packages
    if not package.get("ForTest") and not package["ImportPath"].endswith(".test")
}
modules = {package["Module"]["Path"] for package in regular.values()}
if not regular or len(modules) != 1:
    raise SystemExit("test partition: expected packages from one module")
module = modules.pop()
harness = module + "/internal/testsupport/dbtest"
database = {
    package["ImportPath"].removesuffix(".test")
    for package in packages
    if package["ImportPath"].endswith(".test")
    and any(dependency.split(" [", 1)[0] == harness for dependency in package.get("Deps", []))
}
for name, package in regular.items():
    test_files = package.get("TestGoFiles", []) + package.get("XTestGoFiles", [])
    if any(b"TEST_DATABASE_URL" in (Path(package["Dir"]) / filename).read_bytes() for filename in test_files):
        database.add(name)
if not database or database - regular.keys():
    raise SystemExit("test partition: DB packages are empty or outside the module inventory")

def within(name, relative):
    prefix = module + "/" + relative
    return name == prefix or name.startswith(prefix + "/")

session = {name for name in regular if within(name, "internal/session")}
race = {
    name for name in regular
    if any(within(name, root) for root in (
        "internal/bot", "internal/config", "internal/cliproxy", "internal/storage/webhookinbox"
    ))
}
if not session or not database & race:
    raise SystemExit("test partition: session or DB-backed race scope is empty")
for name in sorted(regular):
    if name in session:
        continue
    if name in race:
        kind = "RACE_DB_PARTITION" if name in database else "RACE_NON_DB_PARTITION"
    else:
        kind = "DB_TEST_PARTITION" if name in database else "NON_DB_TEST_PARTITION"
    print(kind, name)
print(f"[pre-push] test partition: {len(database)} DB-serialized, "
      f"{len(regular) - len(database)} parallel, {len(regular)} total; "
      f"{len(session)} session packages run by build-go-binaries.sh", file=sys.stderr)
')"; then
    echo "[pre-push] test package enumeration or partition failed" >&2
    return 1
  fi

  while read -r kind package; do
    case "$kind" in
      DB_TEST_PARTITION) DB_TEST_PARTITION+=("$package") ;;
      NON_DB_TEST_PARTITION) NON_DB_TEST_PARTITION+=("$package") ;;
      RACE_DB_PARTITION) RACE_DB_PARTITION+=("$package") ;;
      RACE_NON_DB_PARTITION) RACE_NON_DB_PARTITION+=("$package") ;;
      *) echo "[pre-push] unknown test partition: $kind" >&2; return 1 ;;
    esac
  done <<<"${partitions}"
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
