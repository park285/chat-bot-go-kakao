#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
cd "${ROOT_DIR}"
export GOWORK=off

usage() {
  cat <<'EOF'
usage: bash scripts/ci/manual-smokes.sh <live-e2e|llm-role|web-search-quality|claude-live|openai-live|vertex-live|gemini-live>

  live-e2e  Run the integration-tag webhook/admin flow against disposable Valkey and PostgreSQL.
  llm-role  Run the opt-in live CLIProxy role-layer contract smoke.
  web-search-quality  Run the billed native one-completion 10-case web-search quality E2E.
                      CHAT_PROVIDER=cliproxy|anthropic|vertex|gemini selects the provider with its runtime env.
  Billed provider smokes (stream, count, required search, image, memoryv2; Google adds YouTube video, a 20-minute agentic video and a one-minute clip of it):
  claude-live  ANTHROPIC_API_KEY[_FILE], ANTHROPIC_WORKSPACE_ID, CHAT_MODEL.
  openai-live  CLIPROXY_BASE_URL (https://api.openai.com/v1 for direct OpenAI), CLIPROXY_API_KEY[_FILE], CHAT_MODEL.
  vertex-live  GOOGLE_APPLICATION_CREDENTIALS, GOOGLE_CLOUD_PROJECT, CHAT_MODEL.
  gemini-live  GEMINI_API_KEY[_FILE], CHAT_MODEL.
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
      -run '^TestInstructionProfileIntegration$' ./internal/cliproxy
    ;;
  web-search-quality)
    export RUN_NATIVE_WEB_SEARCH_QUALITY_E2E=true
    exec go test -timeout 60m -count=1 -tags=integration -v \
      -run '^TestNativeWebSearchQualityE2E$' ./internal/bot/answer/pipeline
    ;;
  claude-live)
    export RUN_CLAUDE_LIVE_SMOKE=true
    exec go test -timeout 20m -count=1 -tags=integration -v \
      -run '^TestClaudeLiveSmoke$' ./internal/claude
    ;;
  openai-live)
    export RUN_OPENAI_LIVE_SMOKE=true
    exec go test -timeout 20m -count=1 -tags=integration -v \
      -run '^TestOpenAIResponsesLiveSmoke$' ./internal/cliproxy
    ;;
  vertex-live)
    export RUN_VERTEX_LIVE_SMOKE=true
    exec go test -timeout 20m -count=1 -tags=integration -v \
      -run '^TestVertexLiveSmoke$' ./internal/vertexai
    ;;
  gemini-live)
    export RUN_GEMINI_LIVE_SMOKE=true
    exec go test -timeout 20m -count=1 -tags=integration -v \
      -run '^TestGeminiAPILiveSmoke$' ./internal/vertexai
    ;;
  -h|--help)
    usage
    ;;
  *)
    usage >&2
    exit 2
    ;;
esac
