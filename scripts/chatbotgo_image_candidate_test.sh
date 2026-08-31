#!/usr/bin/env bash
set -euo pipefail

repo_root="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
. "$repo_root/scripts/lib/chatbotgo-image-candidate.sh"

candidate_a="sha256:$(printf 'a%.0s' {1..64})"
candidate_b="sha256:$(printf 'b%.0s' {1..64})"
CHATBOTGO_IMAGE_REF='chat-bot-go-kakao-chatbotgo-bot:local'
stage_log="$(mktemp)"
trap 'rm -f "$stage_log"' EXIT

compose() {
  if [[ "${1:-}" == config && "${2:-}" == --images ]]; then
    printf '%s\n' "$CHATBOTGO_IMAGE_REF"
    return
  fi
  printf '%s\t%s\n' "$CHATBOTGO_IMAGE_REF" "$*" >>"$stage_log"
}
docker() {
  if [[ "${1:-}" == image ]]; then
    printf '%s\n' "$candidate_a"
    return
  fi
  if [[ "${1:-}" == inspect ]]; then
    printf '%s\n' "${RUNNING_IMAGE_ID:-$candidate_a}"
    return
  fi
  return 99
}
verify_container_image_provenance() {
  [[ "$1" == "$candidate_a" ]]
}

resolve_and_bind_chatbotgo_candidate_image >/dev/null
[[ "$CHATBOTGO_IMAGE_REF" == "$candidate_a" ]]

# 선언 tag가 후보 확정 직후 이동해도 모든 후속 stage는 최초 image ID만 받는다.
compose run --rm --no-deps --entrypoint /app/chat-bot bot-chatbotgo --check-worker-profile
compose --profile tools run --rm --no-deps db-migrate-chatbotgo
compose up -d --force-recreate bot-chatbotgo
awk -F '\t' -v expected="$candidate_a" '$1 != expected { exit 1 } END { exit(NR == 3 ? 0 : 1) }' "$stage_log"

verify_running_chatbotgo_candidate_image container-a
if RUNNING_IMAGE_ID="$candidate_b" verify_running_chatbotgo_candidate_image container-b >/dev/null 2>&1; then
  echo 'running image mismatch unexpectedly passed' >&2
  exit 1
fi

echo 'ok: ChatBotGo binds one immutable image through preflight, migration, runtime, and verification'
