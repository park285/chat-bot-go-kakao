#!/usr/bin/env bash

GOLANGCI_LINT_VERSION="${GOLANGCI_LINT_VERSION:-v2.12.2}"

configure_golangci_lint_cache() {
  if [[ -n "${GOLANGCI_LINT_CACHE:-}" ]]; then
    return 0
  fi

  local git_dir
  if ! git_dir="$(git rev-parse --absolute-git-dir 2>/dev/null)"; then
    echo "[tooling] cannot resolve git directory for golangci-lint cache" >&2
    return 1
  fi

  GOLANGCI_LINT_CACHE="${git_dir}/gate-cache/golangci-lint"
  export GOLANGCI_LINT_CACHE
  mkdir -p "$GOLANGCI_LINT_CACHE"
}

ensure_golangci_lint() {
  local prefix="${GO_FIX_LOG_PREFIX:-tooling}"
  local marker="version ${GOLANGCI_LINT_VERSION#v}"
  local gobin go_tool_dir
  configure_golangci_lint_cache
  gobin="$(go env GOBIN)"
  go_tool_dir="${gobin:-$(go env GOPATH)/bin}"
  GOLANGCI_LINT_BIN="$(command -v golangci-lint || true)"
  if [[ -z "${GOLANGCI_LINT_BIN}" && -x "${go_tool_dir}/golangci-lint" ]]; then
    GOLANGCI_LINT_BIN="${go_tool_dir}/golangci-lint"
  fi
  if [[ -z "${GOLANGCI_LINT_BIN}" ]] || [[ "$("${GOLANGCI_LINT_BIN}" version 2>/dev/null || true)" != *"${marker}"* ]]; then
    printf '[%s] installing golangci-lint %s\n' "$prefix" "${GOLANGCI_LINT_VERSION}"
    go install "github.com/golangci/golangci-lint/v2/cmd/golangci-lint@${GOLANGCI_LINT_VERSION}"
    GOLANGCI_LINT_BIN="${go_tool_dir}/golangci-lint"
  fi
  if [[ "$("${GOLANGCI_LINT_BIN}" version 2>/dev/null || true)" != *"${marker}"* ]]; then
    echo "[$prefix] expected golangci-lint ${GOLANGCI_LINT_VERSION}, got: $("${GOLANGCI_LINT_BIN}" version 2>/dev/null || true)" >&2
    exit 1
  fi
}
