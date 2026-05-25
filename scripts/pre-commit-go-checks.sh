#!/usr/bin/env bash
if [[ -z "${BASH_VERSION:-}" ]]; then
  echo "[pre-commit] scripts/pre-commit-go-checks.sh must be run with bash" >&2
  return 2 2>/dev/null || exit 2
fi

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

validate_root_dir() {
  if [[ -z "${ROOT_DIR:-}" || "$ROOT_DIR" == "/" || ! -f "$ROOT_DIR/go.mod" ]]; then
    echo "[pre-commit] invalid ROOT_DIR for pre-commit Go checks: ${ROOT_DIR:-<unset>}" >&2
    return 1
  fi
}

make_go_fix_tmp_dir() {
  local tmp_parent="${CHATBOTGO_HOOK_TMPDIR:-/var/tmp}"
  mkdir -p "$tmp_parent"
  mktemp -d "${tmp_parent%/}/chatbotgo-go-fix.XXXXXX"
}

check_go_fix_drift() {
  local tmp_dir=""

  validate_root_dir

  tmp_dir="$(make_go_fix_tmp_dir)"
  trap '[[ -n "${tmp_dir:-}" ]] && rm -rf "$tmp_dir"' RETURN

  tar \
    --exclude='./.agents' \
    --exclude='./.claude' \
    --exclude='./.git' \
    --exclude='./.gocache' \
    --exclude='./.tmp' \
    --exclude='./bin' \
    --exclude='./bot' \
    --exclude='./dist' \
    --exclude='./iris-query-poc' \
    --exclude='./logs' \
    --exclude='./memory-service' \
    --exclude='./out' \
    --exclude='./tmp' \
    --exclude='./vendor' \
    -C "$ROOT_DIR" -cf - . | tar -C "$tmp_dir" -xf -

  if ! (cd "$tmp_dir" && GOWORK=off go fix ./...); then
    echo "[pre-commit] go fix failed" >&2
    return 1
  fi

  local changed=()
  local file
  while IFS= read -r -d '' file; do
    local rel="${file#"$ROOT_DIR"/}"
    if [[ -f "$tmp_dir/$rel" ]] && ! cmp -s "$file" "$tmp_dir/$rel"; then
      changed+=("$rel")
    fi
  done < <(find "$ROOT_DIR" -name '*.go' -not -path '*/vendor/*' -not -path '*/.git/*' -print0)

  if (( ${#changed[@]} > 0 )); then
    echo "[pre-commit] go fix would update the following files:" >&2
    printf '  - %s\n' "${changed[@]}" >&2
    echo "[pre-commit] run 'go fix ./...' and stage the result." >&2
    return 1
  fi
}

main() {
  require_command git
  require_command go
  require_command golangci-lint
  require_command python3

  validate_root_dir
  cd "$ROOT_DIR"

  log_step "running Go file size gate"
  ./scripts/check-go-file-size.sh

  log_step "running responsibility gate"
  ./scripts/check-responsibility-gate.sh

  log_step "running modern Go syntax gate"
  ./scripts/check-modern-go.sh

  log_step "running golangci-lint fmt --diff"
  golangci-lint fmt --diff

  log_step "running go fix drift gate"
  check_go_fix_drift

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

if [[ "${BASH_SOURCE[0]}" == "$0" ]]; then
  main "$@"
fi
