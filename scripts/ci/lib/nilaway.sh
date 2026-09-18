#!/usr/bin/env bash

NILAWAY_VERSION="v0.0.0-20260808063849-8649a03c818a"
NILAWAY_GOMEMLIMIT="${NILAWAY_GOMEMLIMIT:-10GiB}"

nilaway_install_path() {
  local gobin
  gobin="$(go env GOBIN)"
  if [[ -n "${gobin}" ]]; then
    printf '%s/nilaway\n' "${gobin}"
    return 0
  fi

  local gopath
  gopath="$(go env GOPATH)"
  if [[ -z "${gopath}" ]]; then
    echo "[nilaway] GOPATH is empty; cannot locate the installed tool" >&2
    return 1
  fi

  local goos
  goos="$(go env GOOS)"
  if [[ "${goos}" == "windows" ]]; then
    gopath="${gopath%%;*}"
  else
    gopath="${gopath%%:*}"
  fi

  printf '%s/bin/nilaway\n' "${gopath}"
}

nilaway_module_version_matches() {
  local bin="$1"
  go version -m "${bin}" 2>/dev/null | awk \
    -v version="${NILAWAY_VERSION}" \
    '$1 == "mod" && $2 == "go.uber.org/nilaway" && $3 == version { found = 1 } END { exit !found }'
}

ensure_nilaway() {
  local bin
  bin="$(command -v nilaway || true)"
  if [[ -z "${bin}" ]]; then
    bin="$(nilaway_install_path)"
  fi

  if [[ ! -x "${bin}" ]] || ! nilaway_module_version_matches "${bin}"; then
    echo "[pre-push] installing nilaway ${NILAWAY_VERSION}" >&2
    go install "go.uber.org/nilaway/cmd/nilaway@${NILAWAY_VERSION}"
    bin="$(nilaway_install_path)"
  fi

  if [[ ! -x "${bin}" ]] || ! nilaway_module_version_matches "${bin}"; then
    echo "[pre-push] expected nilaway go.uber.org/nilaway@${NILAWAY_VERSION}, got:" >&2
    go version -m "${bin}" >&2 || true
    return 1
  fi

  printf '%s\n' "${bin}"
}

run_nilaway() {
  local bin root
  bin="$(ensure_nilaway)" || return 1
  # Go와 같은 논리 PWD를 써야 symlink 체크아웃의 진단이 필터링되지 않는다.
  root="$(pwd)"
  # 고정 바이너리의 unitchecker 경로는 Go fact 캐시를 재사용한다. 패키지별 cwd에서도
  # 기존 루트 기준 진단과 테스트 파일을 유지하고 분석 프로세스는 하나로 제한한다.
  echo "[pre-push] go vet NilAway -p 1 -exclude-test-files=false ./... (GOMEMLIMIT=${NILAWAY_GOMEMLIMIT})"
  env GOMEMLIMIT="${NILAWAY_GOMEMLIMIT}" \
    GOFLAGS="${GOFLAGS:+${GOFLAGS} }-mod=readonly" \
    go vet -p 1 -vettool="${bin}" -pretty-print -exclude-test-files=false \
      -include-errors-in-files="${root}" ./...
}
