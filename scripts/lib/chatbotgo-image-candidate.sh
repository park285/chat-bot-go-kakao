#!/usr/bin/env bash

chatbotgo_image_id() {
  local id
  id="$(podman image inspect --format '{{.Id}}' "$1" 2>/dev/null || true)"
  [[ "$id" =~ ^[0-9a-f]{64}$ ]] || return 1
  printf 'sha256:%s\n' "$id"
}

chatbotgo_image_platform() {
  podman image inspect --format '{{.Os}}/{{.Architecture}}' "$1" 2>/dev/null || true
}

resolve_and_bind_chatbotgo_candidate_image() {
  local platform

  if ! CHATBOTGO_CANDIDATE_IMAGE_ID="$(chatbotgo_image_id "$CHATBOTGO_IMAGE_REF")"; then
    echo "[chatbotgo-redeploy] candidate image has no immutable image ID" >&2
    return 1
  fi
  platform="$(chatbotgo_image_platform "$CHATBOTGO_CANDIDATE_IMAGE_ID")"
  if [[ "$platform" != "$CHATBOTGO_TARGET_PLATFORM" ]]; then
    echo "[chatbotgo-redeploy] candidate image platform ${platform:-unknown} does not match target ${CHATBOTGO_TARGET_PLATFORM}" >&2
    return 1
  fi
  verify_container_image_provenance "$CHATBOTGO_CANDIDATE_IMAGE_ID" || return 1

  export CHATBOTGO_CANDIDATE_IMAGE_ID
  echo "[chatbotgo-redeploy] candidate image identity bound before side effects: $CHATBOTGO_CANDIDATE_IMAGE_ID"
}

verify_running_chatbotgo_candidate_image() {
  local container="$1"
  local actual_image_id

  actual_image_id="$(podman inspect --format '{{.Image}}' "$container" 2>/dev/null || true)"
  if [[ "sha256:${actual_image_id}" != "$CHATBOTGO_CANDIDATE_IMAGE_ID" ]]; then
    echo "[chatbotgo-redeploy] running container image differs from the bound candidate" >&2
    return 1
  fi
}
