#!/usr/bin/env bash

NILAWAY_VERSION="v0.0.0-20260918162853-acb8859b9031"
NILAWAY_GOMEMLIMIT="${NILAWAY_GOMEMLIMIT:-10GiB}"

ensure_nilaway() {
  local tooling_dir
  tooling_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd -P)" || return 1
  NILAWAY_VERSION="${NILAWAY_VERSION}" bash "${tooling_dir}/nilaway-models/build.sh"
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
