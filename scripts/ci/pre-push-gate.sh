#!/usr/bin/env bash
# pre-push-gate: push 전 로컬 전용 풀 품질 게이트.
# 위임 체인: .githooks/pre-push → ~/.git-hooks/pre-push → (이 스크립트).
# GitHub CI 는 fast gate(lint + build + test, race 제외)만 담당하고,
# race 테스트·canonical build(바이너리)·responsibility/go-fix-drift 게이트 등 풀검증은 여기서 실행한다.
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
cd "${ROOT_DIR}"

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

RUN_DB_TESTS="${RUN_DB_TESTS:-true}"
DB_TEST_IMAGE="${DB_TEST_IMAGE:-postgres:18.4}"
DB_TEST_READY_TIMEOUT="${DB_TEST_READY_TIMEOUT:-60}"

DB_TEST_CONTAINER=""

cleanup_ephemeral_postgres() {
  if [[ -n "${DB_TEST_CONTAINER}" ]]; then
    docker rm -f "${DB_TEST_CONTAINER}" >/dev/null 2>&1 || true
    DB_TEST_CONTAINER=""
  fi
}

start_ephemeral_postgres() {
  if ! command -v docker >/dev/null 2>&1; then
    echo "[pre-push] docker not found; DB-backed migration tests would silently skip. Set RUN_DB_TESTS=false to bypass (emergency only)." >&2
    exit 1
  fi
  if ! docker info >/dev/null 2>&1; then
    echo "[pre-push] docker daemon unreachable; cannot provision ephemeral postgres. Set RUN_DB_TESTS=false to bypass (emergency only)." >&2
    exit 1
  fi

  local password
  password="$(openssl rand -hex 16)"
  DB_TEST_CONTAINER="chatbotgo-dbtest-$$-${RANDOM}"

  trap cleanup_ephemeral_postgres EXIT
  trap 'cleanup_ephemeral_postgres; exit 130' INT
  trap 'cleanup_ephemeral_postgres; exit 143' TERM

  echo "[pre-push] starting ephemeral postgres image=${DB_TEST_IMAGE} container=${DB_TEST_CONTAINER}"
  # superuser(postgres) DSN이 필수: dbmigrate/pg_trgm 테스트가 CREATE DATABASE·CREATE EXTENSION을 직접 실행한다.
  docker run -d --name "${DB_TEST_CONTAINER}" \
    -e POSTGRES_USER=postgres \
    -e POSTGRES_PASSWORD="${password}" \
    -e POSTGRES_DB=chatbot \
    -p 127.0.0.1::5432 \
    "${DB_TEST_IMAGE}" >/dev/null

  local port_line host_port
  port_line="$(docker port "${DB_TEST_CONTAINER}" 5432/tcp 2>/dev/null | head -n1 || true)"
  host_port="${port_line##*:}"
  if [[ -z "${host_port}" || "${host_port}" == "${port_line}" ]]; then
    echo "[pre-push] failed to resolve mapped host port for ${DB_TEST_CONTAINER}" >&2
    docker logs --tail 30 "${DB_TEST_CONTAINER}" >&2 2>&1 || true
    exit 1
  fi

  echo "[pre-push] waiting for postgres readiness on 127.0.0.1:${host_port} (timeout ${DB_TEST_READY_TIMEOUT}s)"
  local deadline=$((SECONDS + DB_TEST_READY_TIMEOUT))
  until docker exec "${DB_TEST_CONTAINER}" pg_isready -q -h 127.0.0.1 -p 5432 -U postgres >/dev/null 2>&1; do
    if (( SECONDS >= deadline )); then
      echo "[pre-push] postgres not ready after ${DB_TEST_READY_TIMEOUT}s" >&2
      docker logs --tail 30 "${DB_TEST_CONTAINER}" >&2 2>&1 || true
      exit 1
    fi
    sleep 1
  done

  # DSN에 password가 들어가므로 절대 그대로 출력하지 않는다(로그 유출 방지).
  export TEST_DATABASE_URL="postgres://postgres:${password}@127.0.0.1:${host_port}/chatbot?sslmode=disable"
  echo "[pre-push] postgres ready; TEST_DATABASE_URL exported (127.0.0.1:${host_port}/chatbot, user=postgres)"
}

provision_db_for_tests() {
  if [[ "${RUN_DB_TESTS}" != "true" ]]; then
    echo "[pre-push] RUN_DB_TESTS=${RUN_DB_TESTS}; skipping ephemeral postgres — DB-backed integration tests will self-skip (emergency opt-out)" >&2
    return 0
  fi
  if [[ -n "${TEST_DATABASE_URL:-}" ]]; then
    echo "[pre-push] TEST_DATABASE_URL already set; using external database (no ephemeral container)"
    return 0
  fi
  start_ephemeral_postgres
}

run_perf_budget_gate() {
  local collect_args=(--policy perf-budget.yaml --candidate artifacts/perf/pr --gate pr)
  if [[ -n "${PERF_GATE_COUNT:-}" ]]; then
    collect_args+=(--count "${PERF_GATE_COUNT}")
  fi
  collect_args+=(--benchtime "${PERF_GATE_BENCHTIME:-100ms}")

  echo "[pre-push] perf budget gate (mode=perf-budget.yaml, baseline 부재·도구 실패 시 차단)"
  ./scripts/perf/check-bench-regression_test.sh
  ./scripts/perf/check-bench-regression.sh collect "${collect_args[@]}"
  ./scripts/perf/check-bench-regression.sh \
    --policy perf-budget.yaml \
    --baseline artifacts/perf/baseline/main \
    --candidate artifacts/perf/pr \
    --gate pr
}

if [[ "${PERF_GATE_ONLY:-false}" == "true" ]]; then
  run_perf_budget_gate
  exit 0
fi

if [[ "${DB_TESTS_ONLY:-false}" == "true" ]]; then
  provision_db_for_tests
  read -r -a db_test_pkgs <<< "${DB_TEST_PKGS:-./...}"
  echo "[pre-push] DB_TESTS_ONLY: go test -count=1 ${db_test_pkgs[*]}"
  go test -count=1 "${db_test_pkgs[@]}"
  cleanup_ephemeral_postgres
  exit 0
fi

if git rev-parse --verify origin/main >/dev/null 2>&1; then
  changed_files="$(git diff --name-only origin/main...HEAD 2>/dev/null || true)"
else
  changed_files="$(git diff --name-only HEAD~1..HEAD 2>/dev/null || true)"
fi

# docs/markdown 만 바뀐 push 는 Go 풀검증을 건너뛴다. full 모드는 이 최적화를 우회한다.
# grep -qv 회피: ugrep 는 quiet+invert 조합 exit 코드가 GNU grep 과 달라(혼합 push 를 docs-only 로
# 오판해 게이트를 통째로 스킵) 필터 결과가 비었는지로 판정한다.
non_doc_changes="$(grep -vE '^(docs/|.*\.md$)' <<<"${changed_files}" || true)"
if [[ "${PRE_PUSH_MODE}" != "full" ]] && [[ -n "${changed_files}" ]] && [[ -z "${non_doc_changes}" ]]; then
  echo "[pre-push] docs-only change detected; skipping Go full gate"
  exit 0
fi

echo "════════════════════════════════════════"
echo "  chatbotgo pre-push full gate"
echo "════════════════════════════════════════"

# 구 GitHub ci.yml fast-gate 를 로컬로 이전: 워크플로우 경계·게이트 ownership + shell 문법.
bash scripts/ci/check-workflow-secrets.sh
bash scripts/ci/check-workflow-secrets_test.sh
while IFS= read -r script; do
  bash -n "$script"
done < <(find scripts -type f -name '*.sh' | sort)

# canonical build gate: responsibility/go-fix-drift/vet/modern-go/fmt/race(bot,session,simstate)/golangci-lint + 바이너리 빌드.
# build-go-binaries.sh runs the cross-cutting boundary guardrail (check-crosscutting-boundaries.sh).
./scripts/build-go-binaries.sh

# 전체 유닛 테스트 (race 비포함 본 스위트).
provision_db_for_tests
echo "[pre-push] go test -count=1 ./..."
go test -count=1 ./...
cleanup_ephemeral_postgres

run_perf_budget_gate

# 의존성 취약점 스캔. GitHub CI(fast gate)에는 두지 않고 로컬 풀게이트가 책임진다.
GOVULNCHECK_VERSION="v1.3.0"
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

echo "════════════════════════════════════════"
echo "  chatbotgo pre-push full gate passed"
echo "════════════════════════════════════════"
