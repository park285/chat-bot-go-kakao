#!/usr/bin/env bash
# pre-push-gate: push 전 로컬 전용 풀 품질 게이트.
# 위임 체인: .githooks/pre-push → ~/.git-hooks/pre-push → (이 스크립트).
# GitHub Actions의 ci/security workflow는 수동 dispatch 전용 검증이다.
# 실제 push 차단용 race 테스트·canonical build(바이너리)·responsibility/go-fix-drift 게이트 등 풀검증은 여기서 실행한다.
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
cd "${ROOT_DIR}"
export GOWORK=off

# pre-push가 주입한 Git 환경이 임시 fixture의 저장소 탐색에 섞이지 않도록 격리한다.
unset GIT_DIR GIT_WORK_TREE GIT_INDEX_FILE GIT_PREFIX

bash "${ROOT_DIR}/scripts/check-release-version.sh"

source scripts/ci/lib/ephemeral-postgres.sh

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
DB_TEST_IMAGE="${DB_TEST_IMAGE:-postgres:18.4@sha256:22c89fe0d0f507606260237fd55e51f6137f58b2d5bcf6152242b96d9fe8f9a4}"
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
}

run_perf_budget_gate() {
  local collect_args=(--policy scripts/perf/perf-budget.yaml --candidate artifacts/perf/pr --gate pr --gate-id chatbotgo-pre-push-perf-gate)
  if [[ -n "${PERF_GATE_COUNT:-}" ]]; then
    collect_args+=(--count "${PERF_GATE_COUNT}")
  fi
  collect_args+=(--benchtime "${PERF_GATE_BENCHTIME:-100ms}")

  echo "[pre-push] perf budget gate (mode=scripts/perf/perf-budget.yaml, baseline 부재·도구 실패 시 차단)"
  ./scripts/perf/check-bench-regression_test.sh
  ./scripts/perf/check-bench-regression.sh collect "${collect_args[@]}"
  ./scripts/perf/check-bench-regression.sh \
    --policy scripts/perf/perf-budget.yaml \
    --baseline artifacts/perf/baseline/main \
    --candidate artifacts/perf/pr \
    --gate pr \
    --gate-id chatbotgo-pre-push-perf-gate
}

if [[ "${PERF_GATE_ONLY:-false}" == "true" ]]; then
  run_perf_budget_gate
  exit 0
fi

if [[ "${DB_TESTS_ONLY:-false}" == "true" ]]; then
  provision_db_for_tests
  read -r -a db_test_pkgs <<< "${DB_TEST_PKGS:-./...}"
  # 모든 패키지가 하나의 disposable DB를 공유하므로 패키지별 migration을 직렬화한다.
  echo "[pre-push] DB_TESTS_ONLY: go test -count=1 -p=1 ${db_test_pkgs[*]}"
  go test -count=1 -p=1 "${db_test_pkgs[@]}"
  cleanup_ephemeral_postgres
  exit 0
fi

if [[ -n "${BASE_SHA:-}" && -n "${HEAD_SHA:-}" ]]; then
  if ! changed_files="$(git diff --name-only "${BASE_SHA}..${HEAD_SHA}")"; then
    echo "failed to resolve exact pushed range ${BASE_SHA}..${HEAD_SHA}" >&2
    exit 1
  fi
elif git rev-parse --verify origin/main >/dev/null 2>&1; then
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

# dispatch-only ci.yml의 secret-free fast-gate 계약을 로컬 push 게이트에서도 검증한다.
bash scripts/ci/check-workflow-secrets.sh
bash scripts/ci/check-workflow-secrets_test.sh
while IFS= read -r script; do
  bash -n "$script"
done < <(find scripts -type f -name '*.sh' | sort)
bash scripts/ci/lib/ephemeral-postgres_test.sh
bash scripts/check-sql-ownership.sh
bash scripts/check-db-access-policy.sh
bash scripts/check-db-access-policy_test.sh

# 벤치는 게이트 맨 앞에서 측정한다 — lint/race/전체 테스트 뒤로 옮기면 달궈진 CPU 탓에
# mean 기반 비교가 노이즈 위반을 오탐한다(2026-07-05 +16.42% 오탐 사례).
run_perf_budget_gate

# canonical build gate: responsibility/go-fix-drift/vet/modern-go/fmt/race(bot,session,simstate)/golangci-lint + 바이너리 빌드.
# build-go-binaries.sh runs the cross-cutting boundary guardrail (check-crosscutting-boundaries.sh).
./scripts/build-go-binaries.sh

provision_db_for_tests
# 모든 패키지가 하나의 disposable DB를 공유하므로 패키지별 migration을 직렬화한다.
echo "[pre-push] go test -count=1 -p=1 ./..."
go test -count=1 -p=1 ./...

# execution partition·timeout 회귀는 실제 claim SQL과 worker 경합을 포함하므로
# 동일한 disposable DB에서 관련 패키지의 race suite까지 강제한다.
echo "[pre-push] go test -race -count=1 -p=1 execution partition packages"
go test -race -count=1 -p=1 \
  ./internal/bot/... \
  ./internal/config/... \
  ./internal/cliproxy/... \
  ./internal/webhookinbox/...
cleanup_ephemeral_postgres

# 의존성 취약점 스캔. dispatch-only GitHub workflow에는 두지 않고 로컬 풀게이트가 책임진다.
GOVULNCHECK_VERSION="v1.4.0"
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

echo "════════════════════════════════════════"
echo "  chatbotgo pre-push full gate passed"
echo "════════════════════════════════════════"
