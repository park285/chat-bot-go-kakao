#!/usr/bin/env bash
if [[ -z "${BASH_VERSION:-}" ]]; then
  echo "[pre-commit] scripts/pre-commit-go-checks.sh must be run with bash" >&2
  return 2 2>/dev/null || exit 2
fi

set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
. "${ROOT_DIR}/scripts/ci/python-runtime.sh"
repo_python_init
LINT_MODE="${CHATBOTGO_HOOK_LINT_MODE:-patch}"
GO_FIX_LOG_PREFIX="pre-commit"
source "$ROOT_DIR/scripts/lib/go-fix-drift.sh"
source "$ROOT_DIR/scripts/lib/go-tooling.sh"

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

has_staged_go_changes() {
  git diff --cached --name-only --diff-filter=ACMR -- '*.go' 'go.mod' 'go.sum' '.golangci.yml' | grep -q .
}

run_patch_lint() {
  local patch_file=""

  if ! has_staged_go_changes; then
    log_step "no staged Go-related changes; skipping golangci-lint patch gate"
    return 0
  fi

  patch_file="$(mktemp)"
  trap '[[ -n "${patch_file:-}" ]] && rm -f "$patch_file"' RETURN
  git diff --cached --binary --diff-filter=ACMR -- '*.go' 'go.mod' 'go.sum' '.golangci.yml' >"$patch_file"

  if [[ ! -s "$patch_file" ]]; then
    log_step "staged patch is empty after filtering; skipping golangci-lint patch gate"
    return 0
  fi

  log_step "running golangci-lint patch gate"
  "${GOLANGCI_LINT_BIN}" run --new-from-patch "$patch_file" --whole-files
}

run_full_lint() {
  log_step "running full golangci-lint gate"
  "${GOLANGCI_LINT_BIN}" run
}

validate_root_dir() {
  if [[ -z "${ROOT_DIR:-}" || "$ROOT_DIR" == "/" || ! -f "$ROOT_DIR/go.mod" ]]; then
    echo "[pre-commit] invalid ROOT_DIR for pre-commit Go checks: ${ROOT_DIR:-<unset>}" >&2
    return 1
  fi
}

main() {
  require_command git
  require_command go
  ensure_golangci_lint

  validate_root_dir
  cd "$ROOT_DIR"

  log_step "running hard structure gate"
  ./scripts/check-responsibility-gate.sh

  log_step "running modern Go syntax gate"
  ./scripts/check-modern-go.sh

  log_step "running golangci-lint fmt --diff"
  "${GOLANGCI_LINT_BIN}" fmt --diff

  log_step "running go fix drift gate"
  check_go_fix_drift

  log_step "running go vet ./..."
  go vet ./...

  log_step "running log attr privacy gate"
  go test -count=1 ./internal/platform/privacylog/

  # go test ./... · race(internal/bot, internal/session, internal/simstate) · full golangci-lint 풀검증은
  # pre-push 게이트(scripts/ci/pre-push-gate.sh → build-go-binaries.sh + go test ./...)로 이관했다.
  # pre-commit 은 매 커밋 빠른 정적 검사(hard structure/modern-go/fmt/go-fix-drift/vet/변경분 lint)만 수행한다.
  case "$LINT_MODE" in
    patch)
      run_patch_lint
      ;;
    full)
      run_full_lint
      ;;
    *)
      echo "[pre-commit] unsupported CHATBOTGO_HOOK_LINT_MODE: $LINT_MODE" >&2
      echo "[pre-commit] supported values: patch, full" >&2
      exit 1
      ;;
  esac

  log_step "all pre-commit Go checks passed"
}

if [[ "${BASH_SOURCE[0]}" == "$0" ]]; then
  main "$@"
fi
