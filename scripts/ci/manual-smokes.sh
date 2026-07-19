#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
cd "${ROOT_DIR}"
export GOWORK=off

usage() {
  cat <<'EOF'
usage: bash scripts/ci/manual-smokes.sh <live-e2e|llm-role|web-search-quality|garak-e2e-contract>

  live-e2e  Run the integration-tag webhook/admin flow against disposable Valkey and PostgreSQL.
  llm-role  Run the opt-in live CLIProxy role-layer contract smoke.
  web-search-quality  Run the billed native one-completion 10-case web-search quality E2E.
  garak-e2e-contract  Run the non-inference garak adapter, runner, and config contract checks.
EOF
}

if (( $# != 1 )); then
  usage >&2
  exit 2
fi

case "$1" in
  live-e2e)
    if [[ -z "${VALKEY_URL:-}" ]]; then
      echo "live-e2e requires VALKEY_URL for a dedicated disposable Valkey server" >&2
      exit 2
    fi
    if [[ -z "${TEST_DATABASE_URL:-}" ]]; then
      echo "live-e2e requires TEST_DATABASE_URL for a migrated dedicated disposable PostgreSQL server" >&2
      exit 2
    fi
    export CHATBOT_LIVE_E2E=1
    exec go test -count=1 -tags=integration \
      -run '^TestLiveIntegrationWebhookAndAdminCrossRoomFlow$' ./internal/app
    ;;
  llm-role)
    export RUN_LLM_ROLE_SMOKE=true
    exec go test -count=1 \
      -run '^TestInstructionProfileIntegration$' ./internal/bot/cliproxy
    ;;
  web-search-quality)
    export RUN_NATIVE_WEB_SEARCH_QUALITY_E2E=true
    exec go test -timeout 60m -count=1 -tags=integration -v \
      -run '^TestNativeWebSearchQualityE2E$' ./internal/bot/answer
    ;;
  garak-e2e-contract)
    exec bash scripts/security/garak-e2e.sh contract
    ;;
  -h|--help)
    usage
    ;;
  *)
    usage >&2
    exit 2
    ;;
esac
