#!/usr/bin/env bash
set -euo pipefail

# 임시 Git 저장소에는 호출자의 -c 훅·설정 override를 상속하지 않는다.
unset GIT_CONFIG_PARAMETERS GIT_CONFIG_COUNT

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
source "${SCRIPT_DIR}/go-tooling.sh"

tmp_dir="$(mktemp -d)"
trap 'rm -rf "$tmp_dir"' EXIT

git -C "$tmp_dir" init -q

(
  cd "$tmp_dir"
  unset GOLANGCI_LINT_CACHE
  configure_golangci_lint_cache
  expected="$(git rev-parse --absolute-git-dir)/gate-cache/golangci-lint"
  if [[ "$GOLANGCI_LINT_CACHE" != "$expected" ]]; then
    echo "repository cache mismatch: got=$GOLANGCI_LINT_CACHE want=$expected" >&2
    exit 1
  fi
)

(
  cd "$tmp_dir"
  export GOLANGCI_LINT_CACHE="${tmp_dir}/operator-cache"
  configure_golangci_lint_cache
  if [[ "$GOLANGCI_LINT_CACHE" != "${tmp_dir}/operator-cache" ]]; then
    echo "explicit cache override was not preserved" >&2
    exit 1
  fi
)

echo "go tooling cache tests passed"
