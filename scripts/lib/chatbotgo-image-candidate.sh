#!/usr/bin/env bash

resolve_and_bind_chatbotgo_candidate_image() {
  local declared_ref="$CHATBOTGO_IMAGE_REF"
  local -a declared_images=()
  local -a bound_images=()

  mapfile -t declared_images < <(compose config --images | awk 'NF && !seen[$0]++')
  if [[ "${#declared_images[@]}" -ne 1 || "${declared_images[0]}" != "$declared_ref" ]]; then
    echo "[chatbotgo-redeploy] expected one declared candidate image before any stack mutation" >&2
    return 1
  fi

  CHATBOTGO_CANDIDATE_IMAGE_ID="$(docker image inspect --format '{{.Id}}' "$declared_ref" 2>/dev/null || true)"
  if [[ ! "$CHATBOTGO_CANDIDATE_IMAGE_ID" =~ ^sha256:[0-9a-f]{64}$ ]]; then
    echo "[chatbotgo-redeploy] candidate image has no immutable Docker image ID" >&2
    return 1
  fi
  verify_container_image_provenance "$CHATBOTGO_CANDIDATE_IMAGE_ID" || return 1

  CHATBOTGO_IMAGE_REF="$CHATBOTGO_CANDIDATE_IMAGE_ID"
  export CHATBOTGO_IMAGE_REF CHATBOTGO_CANDIDATE_IMAGE_ID
  mapfile -t bound_images < <(compose config --images | awk 'NF && !seen[$0]++')
  if [[ "${#bound_images[@]}" -ne 1 || "${bound_images[0]}" != "$CHATBOTGO_CANDIDATE_IMAGE_ID" ]]; then
    echo "[chatbotgo-redeploy] Compose did not bind every application stage to the candidate image ID" >&2
    return 1
  fi
  echo "[chatbotgo-redeploy] candidate image identity bound before side effects: $CHATBOTGO_CANDIDATE_IMAGE_ID"
}

verify_running_chatbotgo_candidate_image() {
  local container_id="$1"
  local actual_image_id

  actual_image_id="$(docker inspect --format '{{.Image}}' "$container_id" 2>/dev/null || true)"
  if [[ "$actual_image_id" != "$CHATBOTGO_CANDIDATE_IMAGE_ID" ]]; then
    echo "[chatbotgo-redeploy] running container image differs from the bound candidate" >&2
    return 1
  fi
}

# 앱만 교체할 때는 현재 실행본과 후보 사이의 schema 적용 경로가 같아야 한다.
verify_chatbotgo_app_only_revision() {
  local current_revision="$1"
  if [[ ! "$current_revision" =~ ^[0-9a-f]{40}$ ]] ||
    ! chatbotgo_source_git "$PWD" cat-file -e "${current_revision}^{commit}" 2>/dev/null ||
    ! chatbotgo_source_git "$PWD" diff --quiet "$current_revision" "$REVISION" -- \
      scripts/migrations cmd/db-migrate internal/storage/dbmigrate; then
    echo "[chatbotgo-redeploy] app-only requires a known current revision and unchanged migration inputs" >&2
    return 1
  fi
}
