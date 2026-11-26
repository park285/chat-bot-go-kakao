#!/usr/bin/env bash
if [ -z "${BASH_VERSION:-}" ]; then
  echo "[build] scripts/build-go-binaries.sh must be run with bash" >&2
  if (return 0 2>/dev/null); then return 2; fi
  exit 2
fi

set -euo pipefail
unset CDPATH

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
OUTPUT_DIR="${BUILD_OUTPUT_DIR:-$ROOT_DIR/bin}"
GOAMD64="${GOAMD64:-v1}"
UPX_ENABLE="${UPX_ENABLE:-}"
GO_PGO_FILE="${GO_PGO_FILE:-}"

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

validate_root_dir() {
  if [[ -z "${ROOT_DIR:-}" || "$ROOT_DIR" == "/" || ! -f "$ROOT_DIR/go.mod" ]]; then
    echo "[build] invalid ROOT_DIR for build: ${ROOT_DIR:-<unset>}" >&2
    return 1
  fi
}

validate_output_ownership() {
  if [[ "${EUID:-$(id -u)}" -eq 0 && -z "${BUILD_OUTPUT_DIR:-}" ]]; then
    echo "[build] refusing to create repo-local bin/ as root; run as the repository owner or set BUILD_OUTPUT_DIR to a temporary path" >&2
    return 1
  fi
}

build_binary() {
  local name="$1"
  local pkg="$2"
  local require_pgo="${3:-}"
  local output="$OUTPUT_DIR/$name"

  log_step "building ${pkg} -> ${output}"
  local pgo_flag=()
  if [[ -n "$GO_PGO_FILE" ]]; then
    pgo_flag=("-pgo=$GO_PGO_FILE")
  fi
  CGO_ENABLED=0 GOOS=linux GOARCH=amd64 GOAMD64="$GOAMD64" GOFLAGS=-mod=readonly \
    go build "${pgo_flag[@]}" -mod=readonly -tags timetzdata -trimpath -ldflags="-s -w" -o "$output" "$pkg"
  if [[ "$require_pgo" == "require-pgo" ]] && ! go version -m "$output" | grep -q -- '-pgo='; then
    echo "[build] ${pkg} was built without PGO; expected ${pkg}/default.pgo (or GO_PGO_FILE)" >&2
    exit 1
  fi
  if [[ -n "$UPX_ENABLE" ]]; then
    require_command upx
    log_step "compressing ${output} with upx"
    upx --best --lzma "$output"
  fi
}

main() {
  local build_only=false
  if (( $# )); then
    [[ $# == 1 && $1 == --build-only ]] || { echo "usage: $0 [--build-only]" >&2; return 2; }
    build_only=true
  fi
  require_command go

  validate_root_dir
  validate_output_ownership
  cd "$ROOT_DIR"
  export GOWORK=off
  source scripts/ci/pre-push-gate.sh
  source scripts/lib/go-tooling.sh
  local binary
  binary="$(resolve_go_tool golangci-lint "$GOLANGCI_LINT_VERSION")"

  log_step "clearing prebuilt binaries from ${OUTPUT_DIR} (block unverified host binary ingress)"
  rm -rf "$OUTPUT_DIR"
  mkdir -p "$OUTPUT_DIR"

  log_step "running Go lint matrix"
  run_go_lint_matrix "$binary" "$GOLANGCI_LINT_VERSION"

  if [[ "$build_only" != true ]]; then
    log_step "running go test -race -count=1 ./internal/session/..."
    go test -race -count=1 ./internal/session/...
  fi

  build_binary "bot" "./cmd/bot" "require-pgo"
  build_binary "db-migrate" "./cmd/db-migrate"
  build_binary "healthcheck" "./cmd/healthcheck"

  log_step "build completed successfully"
}

main "$@"
