#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
TMP_DIR="$(mktemp -d)"
trap 'rm -rf "${TMP_DIR}"' EXIT

CHECKER="${ROOT_DIR}/scripts/ci/check-workflow-secrets.sh"

write_workflow() {
  local file="$1"
  shift
  mkdir -p "$(dirname "$file")"
  printf '%s\n' "$@" >"$file"
}

expect_success() {
  local label="$1"
  shift
  if ! "$CHECKER" "$@" >"${TMP_DIR}/${label}.out" 2>"${TMP_DIR}/${label}.err"; then
    cat "${TMP_DIR}/${label}.out" >&2
    cat "${TMP_DIR}/${label}.err" >&2
    echo "[FAIL] expected success: ${label}" >&2
    exit 1
  fi
  echo "[PASS] ${label}"
}

expect_failure() {
  local label="$1"
  local expected="$2"
  shift 2
  if "$CHECKER" "$@" >"${TMP_DIR}/${label}.out" 2>"${TMP_DIR}/${label}.err"; then
    cat "${TMP_DIR}/${label}.out" >&2
    cat "${TMP_DIR}/${label}.err" >&2
    echo "[FAIL] expected failure: ${label}" >&2
    exit 1
  fi
  if ! grep -Fq "$expected" "${TMP_DIR}/${label}.err"; then
    cat "${TMP_DIR}/${label}.out" >&2
    cat "${TMP_DIR}/${label}.err" >&2
    echo "[FAIL] missing expected output '${expected}': ${label}" >&2
    exit 1
  fi
  echo "[PASS] ${label}"
}

repo_fixture="${TMP_DIR}/repo"
mkdir -p "${repo_fixture}/.github"
cp -R "${ROOT_DIR}/.github/workflows" "${repo_fixture}/.github/workflows"
expect_success "repository workflows pass policy" "${repo_fixture}/.github/workflows"/*.yml

disallowed_secret="${TMP_DIR}/disallowed-secret.yml"
write_workflow "$disallowed_secret" \
  "name: disallowed-secret" \
  "on:" \
  "  pull_request:" \
  "permissions:" \
  "  contents: read" \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  '      - run: echo "${{ secrets.MODULES_TOKEN }}"'
expect_failure "pull_request repository secret fails" "secrets.MODULES_TOKEN" "$disallowed_secret"

bracket_secret="${TMP_DIR}/bracket-secret.yml"
write_workflow "$bracket_secret" \
  "name: bracket-secret" \
  "on:" \
  "  pull_request:" \
  "permissions:" \
  "  contents: read" \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  '      - run: echo "${{ secrets['\''MODULES_TOKEN'\''] }}"'
expect_failure "pull_request bracket secret fails" "secrets.MODULES_TOKEN" "$bracket_secret"

multiline_secret="${TMP_DIR}/multiline-secret.yml"
write_workflow "$multiline_secret" \
  "name: multiline-secret" \
  "on:" \
  "  pull_request:" \
  "permissions:" \
  "  contents: read" \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  "      - env:" \
  '          TOKEN: ${{' \
  "            secrets.MODULES_TOKEN" \
  "          }}" \
  "        run: echo masked"
expect_failure "pull_request multiline secret fails" "secrets.MODULES_TOKEN" "$multiline_secret"

missing_permissions="${TMP_DIR}/missing-permissions.yml"
write_workflow "$missing_permissions" \
  "name: missing-permissions" \
  "on:" \
  "  pull_request:" \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  "      - run: echo ok"
expect_failure "pull_request missing permissions fails" "top-level read-only permissions" "$missing_permissions"

job_write_permissions="${TMP_DIR}/job-write-permissions.yml"
write_workflow "$job_write_permissions" \
  "name: job-write-permissions" \
  "on:" \
  "  pull_request:" \
  "permissions:" \
  "  contents: read" \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    permissions:" \
  "      contents: write" \
  "    steps:" \
  "      - run: echo ok"
expect_failure "pull_request job write permissions fails" "read-only permissions" "$job_write_permissions"

trusted_push="${TMP_DIR}/trusted-push.yml"
write_workflow "$trusted_push" \
  "name: trusted-push" \
  "on:" \
  "  push:" \
  "    branches:" \
  "      - main" \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  '      - run: echo "${{ secrets.MODULES_TOKEN }}"'
expect_success "trusted push repository secret passes" "$trusted_push"

echo "ok: workflow secret checker tests passed"
