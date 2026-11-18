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
  root="$(pwd)"
  echo "[pre-push] go vet NilAway -p 1 -exclude-test-files=false ./... (GOMEMLIMIT=${NILAWAY_GOMEMLIMIT})"
  env GOMEMLIMIT="${NILAWAY_GOMEMLIMIT}" \
    GOFLAGS="${GOFLAGS:+${GOFLAGS} }-mod=readonly" \
    go vet -p 1 -vettool="${bin}" -pretty-print -exclude-test-files=false \
      -include-errors-in-files="${root}" ./...
}
