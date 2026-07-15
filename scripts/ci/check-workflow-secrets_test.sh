#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
TMP_DIR="$(mktemp -d)"
trap 'rm -rf "${TMP_DIR}"' EXIT

CHECKER="${ROOT_DIR}/scripts/ci/check-workflow-secrets.sh"
failures=0

record_fail() {
  echo "[FAIL] $*" >&2
  failures=$((failures + 1))
}

pass() {
  echo "[PASS] $*"
}

write_workflow() {
  local file="$1"
  shift

  mkdir -p "$(dirname "${file}")"
  printf '%s\n' "$@" >"${file}"
}

expect_failure_app_profile() {
  local label="$1"
  local expected="$2"
  shift 2
  local out_file="${TMP_DIR}/${label}.out"
  local err_file="${TMP_DIR}/${label}.err"

  if WORKFLOW_GATE_PROFILE=app "${CHECKER}" "$@" >"${out_file}" 2>"${err_file}"; then
    cat "${out_file}" >&2
    cat "${err_file}" >&2
    record_fail "expected app-profile workflow secret check failure: ${label}"
    return
  fi

  if ! grep -Fq "${expected}" "${err_file}"; then
    cat "${out_file}" >&2
    cat "${err_file}" >&2
    record_fail "expected ${expected} in app-profile failure output: ${label}"
    return
  fi

  pass "${label}"
}

expect_success_app_profile() {
  local label="$1"
  shift
  local out_file="${TMP_DIR}/${label}.out"
  local err_file="${TMP_DIR}/${label}.err"

  if ! WORKFLOW_GATE_PROFILE=app "${CHECKER}" "$@" >"${out_file}" 2>"${err_file}"; then
    cat "${out_file}" >&2
    cat "${err_file}" >&2
    record_fail "expected app-profile workflow secret check success: ${label}"
    return
  fi

  pass "${label}"
}

quoted_pr_go_test="${TMP_DIR}/quoted-pr-go-test.yml"
write_workflow "${quoted_pr_go_test}" \
  "name: quoted-pr-go-test" \
  "on:" \
  "  pull_request:" \
  "permissions:" \
  "  contents: read" \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  '      - run: "go test ./..."'
expect_failure_app_profile "quoted pull_request full go test fails" "full repository go test" "${quoted_pr_go_test}"

quoted_permissions="${TMP_DIR}/quoted-permissions.yml"
write_workflow "${quoted_permissions}" \
  "name: quoted-permissions" \
  "on:" \
  "  pull_request:" \
  '"permissions":' \
  "  contents: write" \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  "      - run: echo ok"
expect_failure_app_profile "quoted permissions key fails closed" "quoted policy-sensitive YAML key" "${quoted_permissions}"

quoted_scope="${TMP_DIR}/quoted-scope.yml"
write_workflow "${quoted_scope}" \
  "name: quoted-scope" \
  "on:" \
  "  pull_request:" \
  "permissions:" \
  "  contents: read" \
  '  "pull-requests": write' \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  "      - run: echo ok"
expect_failure_app_profile "quoted permission scope fails closed" "read-only permissions" "${quoted_scope}"

if WORKFLOW_GATE_PROFILE=lib "${CHECKER}" "${quoted_pr_go_test}" >/dev/null 2>"${TMP_DIR}/profile-override.err"; then
  record_fail "WORKFLOW_GATE_PROFILE must not downgrade the fixed app profile"
elif ! grep -Fq "profile=app" "${TMP_DIR}/profile-override.err"; then
  cat "${TMP_DIR}/profile-override.err" >&2
  record_fail "profile downgrade failure must report profile=app"
else
  pass "environment profile downgrade is ignored"
fi

trusted_push="${TMP_DIR}/trusted-push.yml"
write_workflow "${trusted_push}" \
  "name: trusted-push" \
  "on:" \
  "  push:" \
  "    branches:" \
  "      - main" \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  '      - run: "go test ./..."'
expect_success_app_profile "trusted push quoted go test passes" "${trusted_push}"

if (( failures > 0 )); then
  echo "[FAIL] workflow secret checker tests failed: ${failures}" >&2
  exit 1
fi

echo "ok: workflow secret checker tests passed"
