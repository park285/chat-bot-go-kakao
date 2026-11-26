#!/usr/bin/env bash

resolve_go_tool() {
  local variable
  for variable in GOLANGCI_LINT GOLANGCI_LINT_BIN GOVULNCHECK GOVULNCHECK_BIN GO_TOOLING; do
    if [[ -v "$variable" ]]; then
      printf 'Go tool executable override %s is not supported\n' "$variable" >&2
      return 2
    fi
  done
  python3 -I scripts/ci/resolve-go-tool.py --tool "$1" --version "$2"
}

run_go_lint_matrix() {
  python3 -I scripts/ci/go-lint-matrix.py --golangci-lint "$1" --golangci-lint-version "$2"
}
