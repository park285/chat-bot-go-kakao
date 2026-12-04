#!/usr/bin/env bash
set -euo pipefail
unset CDPATH

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
cd "${ROOT_DIR}"

if (( $# )); then
  [[ $# == 1 && $1 == --audit ]] || { echo "usage: $0 [--audit]" >&2; exit 2; }
  exec bash scripts/ci/rust-gate.sh --audit
fi

unset GIT_DIR GIT_WORK_TREE GIT_INDEX_FILE GIT_PREFIX

if [[ -n "${TEST_VALKEY_ADDR:-}" ]]; then
  echo "[pre-push] inherited TEST_VALKEY_ADDR rejected; the Rust gate provisions its own disposable Valkey" >&2
  exit 1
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

echo "[pre-push] stack lint rules and comment ban (ast-grep, SQL, TLA+, Lean)"
bash scripts/ci/verify-tools.sh scan
echo "[pre-push] formal verification (TLC, Lean)"
bash scripts/ci/verify-tools.sh formal
echo "[pre-push] SQL contract check"
cargo run -q -p chatbot-tools --locked -- check-sql
bash scripts/ci/rust-gate.sh
bash scripts/ci/rust-gate.sh --audit

echo "[pre-push] chatbotgo gate passed"
