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
DEFAULT_VALKEY_TEST_IMAGE="docker.io/valkey/valkey:9.2.1-alpine3.24@sha256:3ad5a213cb1bc2fd4a113c89b6248a88655a6bf1dda69519d04e03cd3e3d2742"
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
source scripts/ci/lib/ephemeral-valkey.sh

VALKEY_TEST_IMAGE="${VALKEY_TEST_IMAGE:-${DEFAULT_VALKEY_TEST_IMAGE}}"
VALKEY_TEST_READY_TIMEOUT="${VALKEY_TEST_READY_TIMEOUT:-60}"

provision_valkey_for_tests() {
  if [[ -n "${TEST_VALKEY_ADDR:-}" ]]; then
    if [[ "${ALLOW_EXTERNAL_TEST_VALKEY:-}" != "true" ]]; then
      echo "[pre-push] inherited TEST_VALKEY_ADDR rejected; set ALLOW_EXTERNAL_TEST_VALKEY=true only for a dedicated disposable server" >&2
      exit 1
    fi
    echo "[pre-push] ALLOW_EXTERNAL_TEST_VALKEY=true; using external valkey (no ephemeral container)"
    return 0
  fi
  trap ephemeral_valkey_trap_exit EXIT
  trap ephemeral_valkey_trap_int INT
  trap ephemeral_valkey_trap_term TERM
  start_ephemeral_valkey "${VALKEY_TEST_IMAGE}" "chatbotgo-valkeytest" "${VALKEY_TEST_READY_TIMEOUT}"
}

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
      internal/session | internal/session/* | internal/bot | internal/bot/* | internal/config | internal/config/* | internal/openaicompat | internal/openaicompat/* \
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

echo "[pre-push] stack lint rules and comment ban (ast-grep, SQL, TLA+, Lean)"
bash scripts/ci/verify-tools.sh scan
echo "[pre-push] formal verification (TLC, Lean)"
bash scripts/ci/verify-tools.sh formal
echo "[pre-push] go mod tidy -diff"
go mod tidy -diff

go run ./scripts/check-sql.go

run_nilaway

./scripts/build-go-binaries.sh --build-only

compute_test_partition

provision_valkey_for_tests

echo "[pre-push] go test -count=1 (${#TEST_PARTITION[@]} pkgs)"
go test -count=1 "${TEST_PARTITION[@]}"
echo "[pre-push] go test -race -count=1 (${#RACE_TEST_PARTITION[@]} pkgs)"
go test -race -count=1 "${RACE_TEST_PARTITION[@]}"
bash scripts/ci/rust-gate.sh
cleanup_ephemeral_valkey

run_govulncheck

bash scripts/ci/rust-gate.sh --audit

if [[ -f "${ROOT_DIR}/../go.work" ]]; then
  echo "[pre-push] workspace compatibility smoke (sibling HEAD)"
  GOWORK="${ROOT_DIR}/../go.work" go build ./...
fi

echo "[pre-push] chatbotgo gate passed"
