#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
cd "${ROOT_DIR}"
export GOWORK=off

usage() {
  cat <<'EOF'
usage: bash scripts/ci/manual-smokes.sh <live-e2e|llm-role>

  live-e2e  Run the integration-tag webhook/admin flow against VALKEY_URL.
  llm-role  Run the opt-in live CLIProxy role-layer contract smoke.
EOF
}

if (( $# != 1 )); then
  usage >&2
  exit 2
fi

case "$1" in
  live-e2e)
    export CHATBOT_LIVE_E2E=1
    exec go test -count=1 -tags=integration \
      -run '^TestLiveIntegrationWebhookAndAdminCrossRoomFlow$' ./internal/app
    ;;
  llm-role)
    export RUN_LLM_ROLE_SMOKE=true
    exec go test -count=1 \
      -run '^TestInstructionProfileIntegration$' ./internal/bot/cliproxy
    ;;
  -h|--help)
    usage
    ;;
  *)
    usage >&2
    exit 2
    ;;
esac
