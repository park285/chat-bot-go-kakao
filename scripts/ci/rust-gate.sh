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
echo "[rust] clippy gate"
python3 -I scripts/ci/cargo-clippy-gate.py .
source scripts/ci/lib/ephemeral-valkey.sh
trap ephemeral_valkey_trap_exit EXIT
trap ephemeral_valkey_trap_int INT
trap ephemeral_valkey_trap_term TERM
start_ephemeral_valkey "${VALKEY_TEST_IMAGE:-}" "chatbotgo-rusttest" "${VALKEY_TEST_READY_TIMEOUT:-60}"
echo "[rust] cargo test"
cargo test --workspace --locked
