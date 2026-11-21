#!/usr/bin/env bash
if [ -z "${BASH_VERSION:-}" ]; then
  echo "[pre-commit] scripts/pre-commit-go-checks.sh must be run with bash" >&2
  if (return 0 2>/dev/null); then return 2; fi
  exit 2
fi

set -euo pipefail

ROOT_DIR="$(
  unset CDPATH
  cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd
)"
LINT_MODE="${CHATBOTGO_HOOK_LINT_MODE:-patch}"

require_command() {
  local cmd="$1"
  if ! command -v "$cmd" >/dev/null 2>&1; then
    echo "[pre-commit] required command not found: $cmd" >&2
    exit 1
  fi
}

log_step() {
  printf '\n[pre-commit] %s\n' "$1"
}

validate_root_dir() {
  if [[ -z "${ROOT_DIR:-}" || "$ROOT_DIR" == "/" || ! -f "$ROOT_DIR/go.mod" ]]; then
    echo "[pre-commit] invalid ROOT_DIR for pre-commit Go checks: ${ROOT_DIR:-<unset>}" >&2
    return 1
  fi
}

run_lint_entry() (
  local asset version binary
  for asset in scripts/ci/pre-push-gate.sh scripts/lib/go-tooling.sh scripts/ci/go-lint-matrix.py scripts/ci/resolve-go-tool.py; do
    if [[ ! -f "$asset" || -L "$asset" ]]; then
      echo "[pre-commit] checked tree lacks the Go lint entry: $asset" >&2
      return 1
    fi
  done
  version="$(sed -n 's/^GOLANGCI_LINT_VERSION="\(v[0-9][0-9.]*\)"$/\1/p' scripts/ci/pre-push-gate.sh)"
  if [[ ! "$version" =~ ^v[0-9]+\.[0-9]+\.[0-9]+$ ]]; then
    echo "[pre-commit] checked tree lacks a pinned GOLANGCI_LINT_VERSION" >&2
    return 1
  fi
  export GOWORK=off
  source scripts/lib/go-tooling.sh
  binary="$(resolve_go_tool golangci-lint "$version")"
  run_go_lint_matrix "$binary" "$version"
)

main() (
  unset CDPATH
  require_command git
  validate_root_dir
  cd "$ROOT_DIR"

  case "$LINT_MODE" in
    patch)
      local staged_go_files
      staged_go_files="$(git diff --cached --name-only -- '*.go' 'go.mod' 'go.sum' '.golangci.yml')"
      if [[ -z "$staged_go_files" ]]; then
        log_step "no staged Go-related changes; skipping Go checks"
        return 0
      fi
      local snapshot index_file object_format tree
      snapshot="$(mktemp -d -- "$(cd -- "${TMPDIR:-/tmp}" && pwd -P)/chatbotgo-staged.XXXXXXXX")"
      trap 'rm -rf -- "$snapshot"' EXIT
      object_format="$(git rev-parse --show-object-format)"
      index_file="$(git rev-parse --path-format=absolute --git-path index)"
      cp -- "$index_file" "$snapshot/index"
      mkdir -p -- "$snapshot/objects/info"
      git rev-parse --path-format=absolute --git-path objects >"$snapshot/objects/info/alternates"
      (
        export GIT_INDEX_FILE="$snapshot/index" GIT_OBJECT_DIRECTORY="$snapshot/objects"
        git -c core.splitIndex=false write-tree >"$snapshot/tree-id"
        git pack-objects --stdout --revs --compression=0 <"$snapshot/tree-id" >"$snapshot/staged.pack"
      )
      unset GIT_DIR GIT_WORK_TREE GIT_INDEX_FILE GIT_OBJECT_DIRECTORY GIT_ALTERNATE_OBJECT_DIRECTORIES \
        GIT_COMMON_DIR GIT_NAMESPACE GIT_PREFIX GIT_IMPLICIT_WORK_TREE GIT_GRAFT_FILE GIT_SHALLOW_FILE \
        GIT_REPLACE_REF_BASE GIT_QUARANTINE_PATH GIT_ATTR_SOURCE GIT_SUPER_PREFIX GIT_INTERNAL_SUPER_PREFIX
      git init --quiet --template= --object-format="$object_format" "$snapshot/tree"
      cd "$snapshot/tree"
      git unpack-objects -q <"$snapshot/staged.pack"
      read -r tree <"$snapshot/tree-id"
      git read-tree --reset -u "$tree"
      ;;
    full) ;;
    *)
      echo "[pre-commit] unsupported CHATBOTGO_HOOK_LINT_MODE: $LINT_MODE (expected patch or full)" >&2
      return 1
      ;;
  esac

  require_command go

  log_step "running log attr privacy gate"
  GOWORK=off GOFLAGS=-mod=readonly go test -count=1 ./internal/platform/privacylog/

  log_step "running Go lint matrix"
  run_lint_entry

  log_step "all pre-commit Go checks passed"
)

if [[ "${BASH_SOURCE[0]}" == "$0" ]]; then
  main "$@"
fi
