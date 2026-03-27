#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
OUTPUT_DIR="${BUILD_OUTPUT_DIR:-$ROOT_DIR/bin}"
PRIVATE_MODULE_HOST="github.com/park285/iris-client-go"
PRIVATE_MODULE_GITCONFIG=""

require_command() {
  local cmd="$1"
  if ! command -v "$cmd" >/dev/null 2>&1; then
    echo "[build] required command not found: $cmd" >&2
    exit 1
  fi
}

log_step() {
  printf '\n[build] %s\n' "$1"
}

cleanup_private_module_auth() {
  if [[ -n "$PRIVATE_MODULE_GITCONFIG" ]]; then
    rm -f "$PRIVATE_MODULE_GITCONFIG"
  fi
}

load_modules_token() {
  if [[ -n "${MODULES_TOKEN:-}" ]]; then
    return 0
  fi

  if [[ -n "${MODULES_TOKEN_FILE:-}" ]]; then
    if [[ ! -f "$MODULES_TOKEN_FILE" ]]; then
      echo "[build] MODULES_TOKEN_FILE not found: $MODULES_TOKEN_FILE" >&2
      exit 1
    fi

    MODULES_TOKEN="$(tr -d '\r\n' < "$MODULES_TOKEN_FILE")"
    export MODULES_TOKEN

    return 0
  fi

  if command -v gh >/dev/null 2>&1 && gh auth status >/dev/null 2>&1; then
    MODULES_TOKEN="$(gh auth token 2>/dev/null || true)"
    export MODULES_TOKEN
  fi
}

configure_private_module_access() {
  export GOPRIVATE="${GOPRIVATE:-$PRIVATE_MODULE_HOST}"

  load_modules_token
  if [[ -z "${MODULES_TOKEN:-}" ]]; then
    return 0
  fi

  PRIVATE_MODULE_GITCONFIG="$(mktemp)"
  git config --file "$PRIVATE_MODULE_GITCONFIG" url."https://x-access-token:${MODULES_TOKEN}@github.com/".insteadOf "https://github.com/"
  export GIT_CONFIG_GLOBAL="$PRIVATE_MODULE_GITCONFIG"
  trap cleanup_private_module_auth EXIT
}

build_binary() {
  local name="$1"
  local pkg="$2"
  local output="$OUTPUT_DIR/$name"

  log_step "building ${pkg} -> ${output}"
  go build -o "$output" "$pkg"
}

main() {
  require_command go
  require_command golangci-lint
  require_command git

  cd "$ROOT_DIR"
  mkdir -p "$OUTPUT_DIR"
  configure_private_module_access

  log_step "running go vet ./..."
  go vet ./...

  log_step "running golangci-lint run"
  golangci-lint run

  build_binary "bot" "./cmd/bot"
  build_binary "memory-migrate" "./cmd/memory-migrate"
  build_binary "memory-service" "./cmd/memory-service"
  build_binary "factorio-bot" "./cmd/factorio-bot"
  build_binary "factorio-ingest" "./cmd/factorio-ingest"

  log_step "build completed successfully"
}

main "$@"
