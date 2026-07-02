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
echo "[pre-push] go test -count=1 ./..."
go test -count=1 ./...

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
