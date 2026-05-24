#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
OUTPUT_DIR="${BUILD_OUTPUT_DIR:-$ROOT_DIR/bin}"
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

build_binary() {
  local name="$1"
  local pkg="$2"
  local output="$OUTPUT_DIR/$name"

  log_step "building ${pkg} -> ${output}"
  CGO_ENABLED=0 GOOS=linux GOARCH=amd64 GOWORK=off \
    go build -mod=vendor -trimpath -ldflags="-s -w" -o "$output" "$pkg"
}

main() {
  require_command go
  require_command golangci-lint
  cd "$ROOT_DIR"
  mkdir -p "$OUTPUT_DIR"

  log_step "running Go file size gate"
  ./scripts/check-go-file-size.sh

  log_step "running go vet ./..."
  go vet ./...

  log_step "running modern Go syntax gate"
  ./scripts/check-modern-go.sh

  log_step "running golangci-lint fmt --diff"
  golangci-lint fmt --diff

  log_step "running go test -race ./internal/bot/..."
  go test -race ./internal/bot/...

  log_step "running go test -race ./internal/session/... ./internal/simstate/..."
  go test -race ./internal/session/... ./internal/simstate/...

  log_step "running golangci-lint run"
  golangci-lint run

  build_binary "bot" "./cmd/bot"
  build_binary "memory-migrate" "./cmd/memory-migrate"
  build_binary "memory-service" "./cmd/memory-service"

  log_step "build completed successfully"
}

main "$@"
