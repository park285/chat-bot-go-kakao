#!/usr/bin/env bash

chatbotrs_image_id() {
  local id
  id="$(podman image inspect --format '{{.Id}}' "$1" 2>/dev/null || true)"
  [[ "$id" =~ ^[0-9a-f]{64}$ ]] || return 1
  printf 'sha256:%s\n' "$id"
}

chatbotrs_image_platform() {
  podman image inspect --format '{{.Os}}/{{.Architecture}}' "$1" 2>/dev/null || true
}

resolve_and_bind_chatbotrs_candidate_image() {
  local platform

  if ! CHATBOTRS_CANDIDATE_IMAGE_ID="$(chatbotrs_image_id "$CHATBOTRS_IMAGE_REF")"; then
    echo "[chatbotrs-redeploy] candidate image has no immutable image ID" >&2
    return 1
  fi
  platform="$(chatbotrs_image_platform "$CHATBOTRS_CANDIDATE_IMAGE_ID")"
  if [[ "$platform" != "$CHATBOTRS_TARGET_PLATFORM" ]]; then
    echo "[chatbotrs-redeploy] candidate image platform ${platform:-unknown} does not match target ${CHATBOTRS_TARGET_PLATFORM}" >&2
    return 1
  fi
  verify_container_image_provenance "$CHATBOTRS_CANDIDATE_IMAGE_ID" || return 1

  export CHATBOTRS_CANDIDATE_IMAGE_ID
  echo "[chatbotrs-redeploy] candidate image identity bound before side effects: $CHATBOTRS_CANDIDATE_IMAGE_ID"
}

verify_running_chatbotrs_candidate_image() {
  local container="$1"
  local actual_image_id

  actual_image_id="$(podman inspect --format '{{.Image}}' "$container" 2>/dev/null || true)"
  if [[ "sha256:${actual_image_id}" != "$CHATBOTRS_CANDIDATE_IMAGE_ID" ]]; then
    echo "[chatbotrs-redeploy] running container image differs from the bound candidate" >&2
    return 1
  fi
}
