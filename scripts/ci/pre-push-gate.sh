#!/usr/bin/env bash
# pre-push-gate: push 전 로컬 전용 풀 품질 게이트.
# 위임 체인: .githooks/pre-push → ~/.git-hooks/pre-push → (이 스크립트).
# GitHub Actions의 ci/security workflow는 수동 dispatch 전용 검증이다.
# 실제 push 차단용 race 테스트·canonical build(바이너리)·responsibility/go-fix-drift 게이트 등 풀검증은 여기서 실행한다.
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
. "${SCRIPT_DIR}/python-runtime.sh"
repo_python_init
PROFILE_ID="chat-bot-go-kakao-v1"
GOVULNCHECK_VERSION="v1.8.0"
DEFAULT_DB_TEST_IMAGE="postgres:18.6-alpine@sha256:77f585114c32fbca283dc835b0596f4e52b51b4c6662d7810b2f4084f60a1873"
source "${ROOT_DIR}/scripts/ci/lib/nilaway.sh"

requested_phase=""
release_checked=false
route_resolved=false
route_exact=false
case "$#" in
  0)
    ;;
  1)
    case "$1" in
      --phase=fingerprint|--phase=reusable|--phase=freshness|--phase=ambient)
        requested_phase="${1#--phase=}"
        ;;
      *)
        echo "unsupported argument: $1" >&2
        exit 2
        ;;
    esac
    ;;
  *)
    echo "expected no arguments or exactly one --phase=<fingerprint|reusable|freshness|ambient> argument" >&2
    exit 2
    ;;
esac

cd "${ROOT_DIR}"
export GOWORK=off

# pre-push가 주입한 Git 환경이 임시 fixture의 저장소 탐색에 섞이지 않도록 격리한다.
unset GIT_DIR GIT_WORK_TREE GIT_INDEX_FILE GIT_PREFIX

normalize_mode() {
  if [[ "${FULL_PRE_PUSH:-false}" == "true" ]]; then
    PRE_PUSH_MODE="${PRE_PUSH_MODE:-full}"
  else
    PRE_PUSH_MODE="${PRE_PUSH_MODE:-fast}"
  fi

  case "${PRE_PUSH_MODE}" in
    fast|full)
      ;;
    *)
      echo "unsupported PRE_PUSH_MODE=${PRE_PUSH_MODE}; expected fast or full" >&2
      exit 1
      ;;
  esac
}

run_release_check() {
  if [[ "${release_checked}" == "false" ]]; then
    bash "${ROOT_DIR}/scripts/check-release-version.sh"
    release_checked=true
  fi
}

sanitize_sha() {
  local name="$1"
  local value="$2"
  if [[ -n "${value}" && ! "${value}" =~ ^[0-9a-f]{40,64}$ ]]; then
    echo "invalid ${name}" >&2
    exit 1
  fi
  printf '%s' "${value}"
}

sanitize_route_environment() {
  BASE_SHA="$(sanitize_sha BASE_SHA "${BASE_SHA:-}")"
  HEAD_SHA="$(sanitize_sha HEAD_SHA "${HEAD_SHA:-}")"
  export BASE_SHA HEAD_SHA PRE_PUSH_MODE
}

# 변경 집합은 정확한 push 범위(BASE_SHA..HEAD_SHA)에서만 계산한다. 범위가 없으면(새 branch·
# 삭제·수동 실행) 집합을 비워 docs-only skip과 자기 테스트 생략을 모두 닫는다.
# 계약: iris-stack docs/contracts/pre-push-gate-phases-v1.md
determine_changed_files() {
  if [[ "${route_resolved}" == "true" ]]; then
    return 0
  fi
  if [[ -n "${BASE_SHA}" && -n "${HEAD_SHA}" ]]; then
    if ! changed_files="$(git diff --name-only "${BASE_SHA}..${HEAD_SHA}")"; then
      echo "failed to resolve exact pushed range ${BASE_SHA}..${HEAD_SHA}" >&2
      exit 1
    fi
    route_exact=true
  else
    changed_files=""
    route_exact=false
  fi
  route_resolved=true
}

# docs/markdown 만 바뀐 push 는 Go 검증을 건너뛴다. full 모드는 이 최적화를 우회한다.
# grep -qv 회피: ugrep 는 quiet+invert 조합 exit 코드가 GNU grep 과 달라(혼합 push 를 docs-only 로
# 오판해 게이트를 통째로 스킵) 필터 결과가 비었는지로 판정한다.
is_docs_only_route() {
  local non_doc_changes docs_code_changes
  determine_changed_files
  non_doc_changes="$(grep -vE '^(docs/|.*\.md$)' <<<"${changed_files}" || true)"
  docs_code_changes="$(grep -E '^docs/.*\.(go|sh|sql)$' <<<"${changed_files}" || true)"
  [[ "${PRE_PUSH_MODE}" != "full" ]] && [[ -n "${changed_files}" ]] \
    && [[ -z "${non_doc_changes}" ]] && [[ -z "${docs_code_changes}" ]]
}

self_test_inputs_changed() {
  local input file
  for input in "$@"; do
    while IFS= read -r file; do
      [[ -n "${file}" ]] || continue
      case "${file}" in
        "${input}"|"${input}"/*) return 0 ;;
      esac
    done <<<"${changed_files}"
  done
  return 1
}

# 자기 테스트는 테스트 자신·검사기·fixture·공용 lib 이 push 범위에서 바뀔 때만 실행한다.
# 범위를 못 얻었거나 PRE_PUSH_MODE=full 이면 전량 실행한다(fail-closed).
run_self_test() {
  local test="$1"
  shift
  determine_changed_files
  if [[ "${PRE_PUSH_MODE}" != "full" && "${route_exact}" == "true" ]] \
    && ! self_test_inputs_changed "${test}" "$@"; then
    echo "[pre-push] self-test skipped (inputs unchanged): ${test}"
    return 0
  fi
  echo "[pre-push] self-test: ${test}"
  case "${test}" in
    *.py) "${CI_PYTHON_BIN}" "${test}" ;;
    *) bash "${test}" ;;
  esac
}

sha256_text() {
  command -v sha256sum >/dev/null 2>&1 || {
    echo "sha256sum is required for the gate fingerprint" >&2
    return 1
  }
  sha256sum | awk '{print $1}'
}

validate_profile_phase_environment() {
  local db_image="${DB_TEST_IMAGE:-${DEFAULT_DB_TEST_IMAGE}}"
  local db_timeout="${DB_TEST_READY_TIMEOUT:-60}"
  if [[ "${RUN_DB_TESTS:-true}" != "true" ]] || [[ -n "${TEST_DATABASE_URL:-}" ]]; then
    echo "phased gate requires the standard disposable PostgreSQL path" >&2
    return 1
  fi
  if [[ ! "${db_image}" =~ @sha256:[0-9a-f]{64}$ ]] || [[ ! "${db_timeout}" =~ ^[0-9]+$ ]]; then
    echo "phased gate requires a digest-pinned DB_TEST_IMAGE and numeric DB_TEST_READY_TIMEOUT" >&2
    return 1
  fi
}

emit_fingerprint() {
  local head_sha head_tree route_fingerprint toolchain_fingerprint profile_inputs_fingerprint
  local go_fingerprint docker_fingerprint profile_tree status_output

  command -v git >/dev/null 2>&1 || return 1
  command -v go >/dev/null 2>&1 || return 1
  command -v docker >/dev/null 2>&1 || return 1
  command -v awk >/dev/null 2>&1 || return 1

  if ! status_output="$(git status --porcelain=v1 --untracked-files=all)"; then
    echo "pre-push fingerprint unavailable: cannot inspect repository status" >&2
    return 1
  fi
  if [[ -n "$status_output" ]]; then
    echo "pre-push fingerprint unavailable: repository is not clean" >&2
    return 1
  fi

  head_sha="$(git rev-parse HEAD)"
  head_tree="$(git rev-parse 'HEAD^{tree}')"
  [[ "${head_sha}" =~ ^[0-9a-f]{40,64}$ && "${head_tree}" =~ ^[0-9a-f]{40,64}$ ]] || return 1
  determine_changed_files

  route_fingerprint="$(printf '%s\n' \
    "head_sha=${head_sha}" \
    "head_tree=${head_tree}" \
    "base_sha=${BASE_SHA}" \
    "requested_head_sha=${HEAD_SHA}" \
    "mode=${PRE_PUSH_MODE}" \
    "changed_files" \
    "${changed_files}" | sha256_text)"

  go_fingerprint="$(go version && go env GOOS GOARCH GOVERSION GOTOOLCHAIN CGO_ENABLED)"
  docker_fingerprint="$(docker version --format '{{.Client.Version}}|{{.Server.Version}}')"
  toolchain_fingerprint="$(printf '%s\n' \
    "${go_fingerprint}" \
    "uv=$(uv --version)" \
    "python=$("${CI_PYTHON_BIN}" -I -S -c 'import platform; print(platform.python_version())')" \
    "govulncheck=${GOVULNCHECK_VERSION}" \
    "nilaway=${NILAWAY_VERSION}" \
    "nilaway_gomemlimit=${NILAWAY_GOMEMLIMIT}" \
    "db_image=${DB_TEST_IMAGE:-${DEFAULT_DB_TEST_IMAGE}}" \
    "db_ready_timeout=${DB_TEST_READY_TIMEOUT:-60}" \
    "docker=${docker_fingerprint}" | sha256_text)"

  profile_tree="$(git ls-tree -r HEAD -- \
    .python-version go.mod go.sum .golangci.yml \
    scripts/build-go-binaries.sh scripts/pre-commit-go-checks.sh \
    scripts/check-responsibility-gate.sh scripts/structure \
    scripts/check-crosscutting-boundaries.sh scripts/check-db-access-policy.sh \
    scripts/check-db-access-policy_test.sh scripts/check-release-version.sh \
    scripts/check-modern-go.sh scripts/check-sql-ownership.sh scripts/ci \
    scripts/lib/go-tooling.sh internal/testsupport/moderncheck tools/modern-go-check)"
  [[ -n "${profile_tree}" ]] || return 1
  profile_inputs_fingerprint="$(printf '%s\n' "${profile_tree}" | sha256_text)"

  printf '{"schema_version":1,"profile_id":"%s","effective_base_sha":"%s","route_fingerprint":"%s","toolchain_fingerprint":"%s","profile_inputs_fingerprint":"%s"}\n' \
    "${PROFILE_ID}" "${BASE_SHA}" "${route_fingerprint}" "${toolchain_fingerprint}" "${profile_inputs_fingerprint}"
}

if [[ "${requested_phase}" == "fingerprint" ]]; then
  if [[ "${DB_TESTS_ONLY:-false}" == "true" ]]; then
    echo "DB_TESTS_ONLY is supported only by the no-argument compatibility path" >&2
    exit 2
  fi
  normalize_mode
  sanitize_route_environment
  validate_profile_phase_environment
  emit_fingerprint
  exit 0
fi

source scripts/ci/lib/ephemeral-postgres.sh
normalize_mode
sanitize_route_environment

RUN_DB_TESTS="${RUN_DB_TESTS:-true}"
DB_TEST_IMAGE="${DB_TEST_IMAGE:-${DEFAULT_DB_TEST_IMAGE}}"
DB_TEST_READY_TIMEOUT="${DB_TEST_READY_TIMEOUT:-60}"

if [[ -n "${requested_phase}" ]]; then
  validate_profile_phase_environment
fi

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

if [[ "${DB_TESTS_ONLY:-false}" == "true" ]]; then
  if [[ -n "${requested_phase}" ]]; then
    echo "DB_TESTS_ONLY is supported only by the no-argument compatibility path" >&2
    exit 2
  fi
  run_release_check
  provision_db_for_tests
  read -r -a db_test_pkgs <<< "${DB_TEST_PKGS:-./...}"
  # 모든 패키지가 하나의 disposable DB를 공유하므로 패키지별 migration을 직렬화한다.
  echo "[pre-push] DB_TESTS_ONLY: go test -count=1 -p=1 ${db_test_pkgs[*]}"
  go test -count=1 -p=1 "${db_test_pkgs[@]}"
  cleanup_ephemeral_postgres
  exit 0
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

run_reusable_phase() {
  run_release_check
  if is_docs_only_route; then
    echo "[pre-push] docs-only change detected; skipping reusable Go gate"
    return 0
  fi

  # dispatch-only ci.yml의 secret-free fast-gate 계약을 로컬 push 게이트에서도 검증한다.
  bash scripts/ci/check-workflow-secrets.sh
  run_self_test scripts/ci/check-workflow-secrets_test.sh \
    scripts/ci/check-workflow-secrets.sh scripts/ci/python-runtime.sh
  "${CI_PYTHON_BIN}" scripts/ci/check-workflow-ci-owner.py
  run_self_test scripts/ci/check-workflow-ci-owner_test.py scripts/ci/check-workflow-ci-owner.py
  run_self_test scripts/ci/lib/nilaway_test.sh \
    scripts/ci/lib/nilaway.sh
  run_self_test scripts/ci/lib/nilaway-driver_test.sh \
    scripts/ci/lib/nilaway.sh go.mod go.sum
  run_self_test scripts/lib/go-tooling_test.sh scripts/lib/go-tooling.sh
  while IFS= read -r script; do
    bash -n "$script"
  done < <(find scripts -type f -name '*.sh' | sort)
  run_self_test scripts/ci/lib/ephemeral-postgres_test.sh scripts/ci/lib/ephemeral-postgres.sh
  bash scripts/check-sql-ownership.sh
  bash scripts/check-db-access-policy.sh
  run_self_test scripts/check-db-access-policy_test.sh \
    scripts/check-db-access-policy.sh scripts/ci/python-runtime.sh
  run_self_test scripts/database_role_separation_contract_test.sh \
    scripts/init-db/01-init-chatbot-roles.sh internal/config/load_database.go cmd/db-migrate/main.go \
    deploy/compose/chatbotgo.yml scripts/chatbotgo-redeploy.sh
  run_self_test scripts/chatbotgo_topology_contract_test.sh \
    deploy/compose/chatbotgo.yml deploy/compose/infra.yml \
    scripts/systemd/chatbotgo-compose.service scripts/systemd/chatbot-infra-compose.service \
    scripts/chatbotgo-host-ready.sh scripts/chatbotgo-compose.sh scripts/lib/chatbotgo-runtime-env.sh \
    README.md deploy/README.md docs/current scripts/db/maintenance/README.md
  run_self_test scripts/docs_tree_contract_test.sh \
    docs/tracked-local-docs.allowlist .gitignore docs/agent-workflows docs/superpowers \
    docs/archive/MENTION_INBOX_IMPLEMENTATION_STATUS_20260716.md
  run_self_test scripts/ci/check-document-identifiers_test.py \
    scripts/ci/check-document-identifiers.py scripts/ci/document-identifier-hashes.json
  "${CI_PYTHON_BIN}" scripts/ci/check-document-identifiers.py

  # canonical build gate: responsibility/go-fix-drift/modern-go/fmt/race(session,simstate)/golangci-lint + 바이너리 빌드.
  # go vet 은 golangci-lint(govet enable-all)가, bot race 는 아래 partition_race_scope 가 소유한다.
  # build-go-binaries.sh runs the cross-cutting boundary guardrail (check-crosscutting-boundaries.sh).
  ./scripts/build-go-binaries.sh

  # NilAway는 전체 저장소와 test files를 포함해 blocking으로 실행한다.
  run_nilaway

  provision_db_for_tests

  compute_test_partition

  # DB 패키지는 하나의 disposable DB를 공유하므로 직렬화하고, 나머지는 기본 병렬도로 돈다.
  echo "[pre-push] go test -count=1 -p=1 (DB set, ${#DB_TEST_PARTITION[@]} pkgs)"
  go test -count=1 -p=1 "${DB_TEST_PARTITION[@]}"
  echo "[pre-push] go test -count=1 (non-DB set, ${#NON_DB_TEST_PARTITION[@]} pkgs)"
  if ((${#NON_DB_TEST_PARTITION[@]} > 0)); then
    go test -count=1 "${NON_DB_TEST_PARTITION[@]}"
  fi

  # execution partition·timeout 회귀는 실제 claim SQL과 worker 경합을 포함하므로
  # 동일한 disposable DB에서 관련 패키지의 race suite까지 강제한다.
  partition_race_scope \
    ./internal/bot/... \
    ./internal/config/... \
    ./internal/cliproxy/... \
    ./internal/storage/webhookinbox/...
  echo "[pre-push] go test -race -count=1 -p=1 (DB set, ${#RACE_DB_PARTITION[@]} pkgs)"
  go test -race -count=1 -p=1 "${RACE_DB_PARTITION[@]}"
  echo "[pre-push] go test -race -count=1 (non-DB set, ${#RACE_NON_DB_PARTITION[@]} pkgs)"
  if ((${#RACE_NON_DB_PARTITION[@]} > 0)); then
    go test -race -count=1 "${RACE_NON_DB_PARTITION[@]}"
  fi
  cleanup_ephemeral_postgres
}

run_freshness_phase() {
  local gobin go_tool_dir govulncheck_bin
  if is_docs_only_route; then
    echo "[pre-push] docs-only change detected; skipping freshness Go gate"
    return 0
  fi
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
}

run_ambient_phase() {
  if is_docs_only_route; then
    echo "[pre-push] docs-only change detected; skipping ambient Go gate"
    return 0
  fi
  if [[ -f "${ROOT_DIR}/../go.work" ]]; then
    echo "[pre-push] workspace compatibility smoke (sibling HEAD)"
    GOWORK="${ROOT_DIR}/../go.work" go build ./...
  fi
}

if [[ -z "${requested_phase}" ]]; then
  echo "════════════════════════════════════════"
  echo "  chatbotgo pre-push full gate"
  echo "════════════════════════════════════════"
  run_reusable_phase
  run_freshness_phase
  run_ambient_phase
  echo "════════════════════════════════════════"
  echo "  chatbotgo pre-push full gate passed"
  echo "════════════════════════════════════════"
  exit 0
fi

case "${requested_phase}" in
  reusable)
    run_reusable_phase
    ;;
  freshness)
    run_freshness_phase
    ;;
  ambient)
    run_ambient_phase
    ;;
esac
