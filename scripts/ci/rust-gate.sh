#!/usr/bin/env bash
set -euo pipefail
unset CDPATH

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
cd "${ROOT_DIR}"

usage() {
  echo "usage: $0 [--audit]" >&2
  exit 2
}

if (( $# )); then
  [[ $# == 1 && $1 == --audit ]] || usage
  echo "[rust] cargo audit"
  cargo audit -D warnings
  echo "[rust] cargo deny"
  cargo deny --locked check -D warnings
  exit
fi

echo "[rust] cargo fmt --check"
cargo fmt --all -- --check

packages=()
if [[ -n "${RUST_GATE_PACKAGES:-}" && "${RUST_GATE_PACKAGES}" != "all" ]]; then
  read -r -a packages <<<"${RUST_GATE_PACKAGES}"
fi

clippy_args=()
test_args=(--locked)
needs_valkey=true
if (( ${#packages[@]} > 0 )); then
  needs_valkey=false
  for pkg in "${packages[@]}"; do
    clippy_args+=(--package "${pkg}")
    test_args+=(-p "${pkg}")
    case "${pkg}" in
      chatbot-tools) ;;
      *) needs_valkey=true ;;
    esac
  done
else
  test_args+=(--workspace)
fi

echo "[rust] clippy gate"
python3 -I scripts/ci/cargo-clippy-gate.py . "${clippy_args[@]}"

if [[ "${needs_valkey}" == true ]]; then
  source scripts/ci/lib/ephemeral-valkey.sh
  trap ephemeral_valkey_trap_exit EXIT
  trap ephemeral_valkey_trap_int INT
  trap ephemeral_valkey_trap_term TERM
  start_ephemeral_valkey "${VALKEY_TEST_IMAGE:-}" "chatbotgo-rusttest" "${VALKEY_TEST_READY_TIMEOUT:-60}"
fi
echo "[rust] cargo test ${test_args[*]}"
cargo test "${test_args[@]}"
