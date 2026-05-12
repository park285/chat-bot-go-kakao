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

check_absent 'io/ioutil must not be used' -e 'io/ioutil' -- '*.go'
check_absent 'GOEXPERIMENT=greenteagc must be removed on Go 1.26' \
  -e 'GOEXPERIMENT=greenteagc' \
  -e 'greenteagc' \
  -- '*.go' '*.sh' '*.yml' '*.yaml' '.env*' 'Dockerfile*' '**/Dockerfile*' 'docker-compose*.yml'
check_absent 'hostport fmt.Sprintf pattern must be removed' -e 'fmt.Sprintf("%s:%d"' -- '*.go'
check_absent 'addr colon detection must be removed' -e 'strings.Contains(addr, ":")' -- '*.go'

exit "$fail"
