#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
default_limit="$(unset NILAWAY_GOMEMLIMIT; source "${SCRIPT_DIR}/nilaway.sh"; printf '%s\n' "$NILAWAY_GOMEMLIMIT")"
[[ "$default_limit" == 10GiB ]] || { echo 'NilAway local memory limit changed' >&2; exit 1; }
hosted_limit="$(NILAWAY_GOMEMLIMIT=5GiB; source "${SCRIPT_DIR}/nilaway.sh"; printf '%s\n' "$NILAWAY_GOMEMLIMIT")"
[[ "$hosted_limit" == 5GiB ]] || { echo 'NilAway memory override was not preserved' >&2; exit 1; }
bash "${SCRIPT_DIR}/../nilaway-models/build_test.sh"
