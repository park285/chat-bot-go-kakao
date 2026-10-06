#!/usr/bin/env bash

GOLANGCI_LINT_VERSION="${GOLANGCI_LINT_VERSION:-v2.14.0}"

go_bin_tool() {
  local tool="$1" minimum="${2:-}" probe="${3:-}" pattern=""
  local gobin gopath bin output invalid_bin=""
  local required_major required_minor required_patch
  local -a candidates=()

  case "${tool}" in
    golangci-lint)
      minimum="${minimum:-${GOLANGCI_LINT_VERSION}}"
      probe="${probe:-version}"
      pattern='version[[:space:]]+([0-9]+)\.([0-9]+)\.([0-9]+)($|[[:space:]])'
      ;;
    govulncheck)
      minimum="${minimum:-${GOVULNCHECK_VERSION}}"
      probe="${probe:--version}"
      pattern='govulncheck@v([0-9]+)\.([0-9]+)\.([0-9]+)($|[[:space:]])'
      ;;
  esac
  if [[ -n "${pattern}" ]]; then
    [[ "${minimum}" =~ ^v?[0-9]+\.[0-9]+\.[0-9]+$ ]] || {
      echo "invalid minimum version for ${tool}: ${minimum}" >&2
      return 1
    }
    IFS=. read -r required_major required_minor required_patch <<<"${minimum#v}"
  fi

  gobin="$(go env GOBIN)" || return
  gopath="$(go env GOPATH)" || return
  [[ -z "${gobin}" ]] || candidates+=("${gobin}/${tool}")
  [[ -z "${gopath}" ]] || candidates+=("${gopath}/bin/${tool}")
  bin="$(command -v "${tool}" || true)"
  [[ -z "${bin}" ]] || candidates+=("${bin}")

  for bin in "${candidates[@]}"; do
    [[ -x "${bin}" ]] || continue
    if [[ -z "${pattern}" ]]; then
      printf '%s\n' "${bin}"
      return
    fi
    if ! output="$("${bin}" "${probe}" 2>/dev/null)" || [[ ! "${output}" =~ ${pattern} ]]; then
      invalid_bin="${bin}"
      continue
    fi
    if (( 10#${BASH_REMATCH[1]} > 10#${required_major}
      || (10#${BASH_REMATCH[1]} == 10#${required_major} && 10#${BASH_REMATCH[2]} > 10#${required_minor})
      || (10#${BASH_REMATCH[1]} == 10#${required_major} && 10#${BASH_REMATCH[2]} == 10#${required_minor}
        && 10#${BASH_REMATCH[3]} >= 10#${required_patch}) )); then
      printf '%s\n' "${bin}"
      return
    fi
  done
  if [[ -n "${invalid_bin}" ]]; then
    echo "cannot verify ${tool} version: ${invalid_bin}" >&2
    return 1
  fi
}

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
  configure_golangci_lint_cache || return
  GOLANGCI_LINT_BIN="$(go_bin_tool golangci-lint)" || return
  if [[ -z "${GOLANGCI_LINT_BIN}" ]]; then
    printf '[%s] installing golangci-lint %s\n' "$prefix" "${GOLANGCI_LINT_VERSION}"
    go install "github.com/golangci/golangci-lint/v2/cmd/golangci-lint@${GOLANGCI_LINT_VERSION}" || return
    GOLANGCI_LINT_BIN="$(go_bin_tool golangci-lint)" || return
  fi
  [[ -n "${GOLANGCI_LINT_BIN}" ]] || {
    echo "[$prefix] golangci-lint >= ${GOLANGCI_LINT_VERSION} is required" >&2
    return 1
  }
}
