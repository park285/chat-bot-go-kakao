#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
. "${ROOT_DIR}/scripts/ci/python-runtime.sh"
repo_python_init
SCAN_ROOT="${ROOT_DIR}"

while (( $# > 0 )); do
  case "$1" in
    --root)
      if (( $# < 2 )); then
        echo "usage: $0 [--root DIR]" >&2
        exit 2
      fi
      SCAN_ROOT="$(cd "$2" && pwd)"
      shift 2
      ;;
    *)
      echo "usage: $0 [--root DIR]" >&2
      exit 2
      ;;
  esac
done

cd "${SCAN_ROOT}"

fail=0

banned_patterns=(
  'gorm\.io'
  'gorm\.DB'
  'gorm\.Open'
  'GetGormDB'
  'github\.com/go-gorm'
  'github\.com/uptrace/bun'
  'entgo\.io/ent'
  '\bAutoMigrate\('
  'github\.com/pressly/goose'
  'github\.com/golang-migrate/migrate'
  'ariga\.io/atlas'
  'github\.com/ariga/atlas'
  'github\.com/jackc/tern'
  '"database/sql'
  'jackc/pgx/v5/stdlib'
  'shared-go(/v[0-9]+)?/pkg/db/sqldb'
)

for pattern in "${banned_patterns[@]}"; do
  set +e
  matches="$(rg -n "${pattern}" --glob '*.go' --glob 'go.mod' --glob '!docs/**' .)"
  status=$?
  set -e
  case "${status}" in
    0)
      echo "ERROR: banned DB framework / migration-tool dependency or import detected: ${pattern}" >&2
      printf '%s\n' "${matches}" >&2
      fail=1
      ;;
    1)
      ;;
    *)
      echo "ERROR: rg failed while scanning pattern ${pattern}" >&2
      fail=1
      ;;
  esac
done

if ! "${CI_PYTHON_BIN}" "${ROOT_DIR}/scripts/check-migrations.py" --root "${SCAN_ROOT}"; then
  fail=1
fi

if [[ "${fail}" -ne 0 ]]; then
  echo "FAIL: DB access policy guard" >&2
  exit 1
fi

echo "ok: DB access policy guard passed"
