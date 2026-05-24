#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="${1:-.}"
cd "$ROOT_DIR"

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ALLOWLIST="${MODERNIZATION_GATE_ALLOWLIST:-$SCRIPT_DIR/check-go-modernization-gates.allowlist}"

EXCLUDES=(
  ':(exclude).git/**'
  ':(exclude)vendor/**'
  ':(exclude)node_modules/**'
  ':(exclude)go-modernization-workdocs-v4/**'
  ':(exclude)docs/history/settlement/**'
)

fail=0
RULES_OUTPUT="$(go run ./tools/modern-go-grep-rules)"

check_absent() {
  local desc="$1"
  shift

  local raw
  raw="$(mktemp)"
  local filtered
  filtered="$(mktemp)"

  if git grep --untracked -n -F "$@" "${EXCLUDES[@]}" >"$raw" 2>/dev/null; then
    if [[ -f "$ALLOWLIST" ]]; then
      grep -F -v -f "$ALLOWLIST" "$raw" >"$filtered" || true
    else
      cp "$raw" "$filtered"
    fi

    if [[ -s "$filtered" ]]; then
      echo "[FAIL] $desc" >&2
      cat "$filtered" >&2
      fail=1
    else
      echo "[OK] $desc"
    fi
  else
    echo "[OK] $desc"
  fi

  rm -f "$raw" "$filtered"
}

while IFS=$'\t' read -r desc patterns globs; do
  [[ -n "$desc" ]] || continue

  grep_args=()
  IFS=$'\x1f' read -r -a pattern_list <<< "$patterns"
  for pattern in "${pattern_list[@]}"; do
    grep_args+=(-e "$pattern")
  done
  grep_args+=(--)

  IFS=$'\x1f' read -r -a glob_list <<< "$globs"
  for glob in "${glob_list[@]}"; do
    grep_args+=("$glob")
  done

  check_absent "$desc" "${grep_args[@]}"
done <<< "$RULES_OUTPUT"

exit "$fail"
