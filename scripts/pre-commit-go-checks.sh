#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
LINT_MODE="${CHATBOTGO_HOOK_LINT_MODE:-full}"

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
  golangci-lint run --new-from-patch "$patch_file" --whole-files
}

run_full_lint() {
  log_step "running full golangci-lint gate"
  golangci-lint run
}

main() {
  require_command git
  require_command go
  require_command golangci-lint
  require_command python3

  cd "$ROOT_DIR"

  log_step "running Go file size gate"
  ./scripts/check-go-file-size.sh

  log_step "running responsibility gate"
  ./scripts/check-responsibility-gate.sh

  log_step "running modern Go syntax gate"
  ./scripts/check-modern-go.sh

  log_step "running golangci-lint fmt --diff"
  golangci-lint fmt --diff

  log_step "running go vet ./..."
  go vet ./...

  log_step "running go test ./..."
  go test ./...

  log_step "running go test -race ./internal/bot/..."
  go test -race ./internal/bot/...

  log_step "running go test -race ./internal/session/... ./internal/simstate/..."
  go test -race ./internal/session/... ./internal/simstate/...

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

main "$@"
