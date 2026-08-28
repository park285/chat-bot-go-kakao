#!/usr/bin/env bash
if [[ -z "${BASH_VERSION:-}" ]]; then
  echo "[build] scripts/build-go-binaries.sh must be run with bash" >&2
  return 2 2>/dev/null || exit 2
fi

set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
. "${ROOT_DIR}/scripts/ci/python-runtime.sh"
repo_python_init
OUTPUT_DIR="${BUILD_OUTPUT_DIR:-$ROOT_DIR/bin}"
GO_FIX_LOG_PREFIX="build"
# GOAMD64/UPX opt-in: 기본은 현 동작(v1, 압축 없음). 배포 호스트 CPU가 AVX2(Haswell
# 2013+)면 GOAMD64=v3, 이미지 축소가 필요하면 UPX_ENABLE=1 환경변수로 켠다. 빼면 즉시 비활성.
GOAMD64="${GOAMD64:-v1}"
UPX_ENABLE="${UPX_ENABLE:-}"
# PGO 기본 적용: 비우면 go 기본값 -pgo=auto가 main package의 default.pgo를 집어간다.
# GO_PGO_FILE로 다른 profile 경로를 지정할 수 있다. cmd/bot은 -pgo 스탬프가 없으면
# 빌드를 실패시켜 기본 배포 빌드에서 PGO 누락을 막는다.
GO_PGO_FILE="${GO_PGO_FILE:-}"
source "$ROOT_DIR/scripts/lib/go-fix-drift.sh"
source "$ROOT_DIR/scripts/lib/go-tooling.sh"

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
  # timetzdata: distroless 런타임에는 zoneinfo가 없어 time.LoadLocation("Asia/Seoul")가
  # 실패한다. tzdata를 바이너리에 임베드해 런타임 의존성을 제거한다.
  local pgo_flag=()
  if [[ -n "$GO_PGO_FILE" ]]; then
    pgo_flag=("-pgo=$GO_PGO_FILE")
  fi
  CGO_ENABLED=0 GOOS=linux GOARCH=amd64 GOAMD64="$GOAMD64" GOWORK=off GOFLAGS=-mod=readonly \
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
  require_command go
  ensure_golangci_lint

  validate_root_dir
  validate_output_ownership
  cd "$ROOT_DIR"

  log_step "clearing prebuilt binaries from ${OUTPUT_DIR} (block unverified host binary ingress)"
  rm -rf "$OUTPUT_DIR"
  mkdir -p "$OUTPUT_DIR"

  log_step "running responsibility gate"
  ./scripts/check-responsibility-gate.sh

  log_step "running cross-cutting boundary guardrail"
  ./scripts/check-crosscutting-boundaries.sh

  log_step "running go fix drift gate"
  check_go_fix_drift

  log_step "running go vet ./..."
  go vet ./...

  log_step "running modern Go syntax gate"
  ./scripts/check-modern-go.sh

  log_step "running golangci-lint fmt --diff"
  "${GOLANGCI_LINT_BIN}" fmt --diff

  log_step "running go test -race ./internal/bot/..."
  go test -race ./internal/bot/...

  log_step "running go test -race ./internal/session/... ./internal/simstate/..."
  go test -race ./internal/session/... ./internal/simstate/...

  log_step "running golangci-lint run"
  "${GOLANGCI_LINT_BIN}" run

  build_binary "bot" "./cmd/bot" "require-pgo"
  build_binary "db-migrate" "./cmd/db-migrate"
  build_binary "healthcheck" "./cmd/healthcheck"

  log_step "build completed successfully"
}

main "$@"
