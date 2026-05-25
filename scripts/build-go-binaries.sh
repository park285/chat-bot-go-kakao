#!/usr/bin/env bash
if [[ -z "${BASH_VERSION:-}" ]]; then
  echo "[build] scripts/build-go-binaries.sh must be run with bash" >&2
  return 2 2>/dev/null || exit 2
fi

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

validate_root_dir() {
  if [[ -z "${ROOT_DIR:-}" || "$ROOT_DIR" == "/" || ! -f "$ROOT_DIR/go.mod" ]]; then
    echo "[build] invalid ROOT_DIR for build: ${ROOT_DIR:-<unset>}" >&2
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
    echo "[build] go fix failed" >&2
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
    echo "[build] go fix would update the following files:" >&2
    printf '  - %s\n' "${changed[@]}" >&2
    echo "[build] run 'go fix ./...' and stage the result." >&2
    return 1
  fi
}

build_binary() {
  local name="$1"
  local pkg="$2"
  local output="$OUTPUT_DIR/$name"

  log_step "building ${pkg} -> ${output}"
  CGO_ENABLED=0 GOOS=linux GOARCH=amd64 GOWORK=off \
    go build -trimpath -ldflags="-s -w" -o "$output" "$pkg"
}

main() {
  require_command go
  require_command golangci-lint

  validate_root_dir
  cd "$ROOT_DIR"
  mkdir -p "$OUTPUT_DIR"

  log_step "running Go file size gate"
  ./scripts/check-go-file-size.sh

  log_step "running go fix drift gate"
  check_go_fix_drift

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
