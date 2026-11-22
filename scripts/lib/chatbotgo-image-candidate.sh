#!/usr/bin/env bash

CHATBOTGO_POSTGRES_OWNED_REF='localhost/iris-stack-postgres:19.0-gosu-5e9b9b1f8bccd56da16b0b762439da37d678ec56'
CHATBOTGO_POSTGRES_VOLUME=chat-bot-go-kakao_pgdata19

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

bind_verified_postgres_candidate() {
  local requested="${POSTGRES_IMAGE:-$CHATBOTGO_POSTGRES_OWNED_REF}" image_id platform revision toolchain source

  if [[ "$requested" != "$CHATBOTGO_POSTGRES_OWNED_REF" && ! "$requested" =~ ^[^[:space:]@]+@sha256:[0-9a-f]{64}$ ]]; then
    echo "[chatbotgo-redeploy] PostgreSQL image must be the reviewed local build or one name@sha256 digest" >&2
    return 1
  fi
  if ! image_id="$(chatbotgo_image_id "$requested")"; then
    echo "[chatbotgo-redeploy] PostgreSQL image is unavailable locally; refusing redeploy" >&2
    return 1
  fi
  platform="$(chatbotgo_image_platform "$image_id")"
  if [[ "$platform" != "$CHATBOTGO_TARGET_PLATFORM" ]]; then
    echo "[chatbotgo-redeploy] PostgreSQL image platform ${platform:-unknown} does not match target ${CHATBOTGO_TARGET_PLATFORM}" >&2
    return 1
  fi
  if [[ "$requested" == "$CHATBOTGO_POSTGRES_OWNED_REF" ]]; then
    revision="$(podman image inspect --format '{{index .Config.Labels "org.opencontainers.image.revision"}}' "$image_id" 2>/dev/null || true)"
    toolchain="$(podman image inspect --format '{{index .Config.Labels "io.hololive.gosu.toolchain"}}' "$image_id" 2>/dev/null || true)"
    source="$(podman image inspect --format '{{index .Config.Labels "org.opencontainers.image.source"}}' "$image_id" 2>/dev/null || true)"
    if [[ "$revision" != 5e9b9b1f8bccd56da16b0b762439da37d678ec56 ||
          "$toolchain" != go1.27.4 || "$source" != https://github.com/park285/hololive-bot ]]; then
      echo "[chatbotgo-redeploy] source-built PostgreSQL image provenance mismatch" >&2
      return 1
    fi
  fi
  POSTGRES_IMAGE_ID="$image_id"
  export POSTGRES_IMAGE_ID
  echo "[chatbotgo-redeploy] PostgreSQL image identity bound: $POSTGRES_IMAGE_ID"
}

require_chatbotgo_postgres_volume() {
  local status=0

  [[ -n "$CURRENT_BOT_IMAGE_ID" ]] && (( INFRA_ONLY == 0 )) || return 0
  podman volume exists "$CHATBOTGO_POSTGRES_VOLUME" || status=$?
  case "$status" in
    0) return 0 ;;
    1) echo "[chatbotgo-redeploy] existing installation has no ${CHATBOTGO_POSTGRES_VOLUME} volume; an empty cluster would replace its data. Use --pg-major-upgrade" >&2 ;;
    *) echo "[chatbotgo-redeploy] cannot confirm PostgreSQL volume ${CHATBOTGO_POSTGRES_VOLUME}; refusing redeploy" >&2 ;;
  esac
  return 1
}

guard_postgres_image_transition() {
  local current=""

  if podman container exists chatbotgo-postgres; then
    current="$(podman inspect --format '{{.Image}}' chatbotgo-postgres 2>/dev/null || true)"
    if [[ -z "$current" ]]; then
      echo "[chatbotgo-redeploy] postgres container image is unavailable; refusing redeploy" >&2
      return 1
    fi
    current="sha256:${current}"
    [[ "$current" != "$POSTGRES_IMAGE_ID" ]] || return 0
  elif podman volume exists "$CHATBOTGO_POSTGRES_VOLUME"; then
    current="absent-container-with-${CHATBOTGO_POSTGRES_VOLUME}"
  else
    return 0
  fi

  if [[ "${ALLOW_PG_IMAGE_SWAP:-0}" == "1" ]]; then
    echo "[chatbotgo-redeploy] postgres image transition approved via ALLOW_PG_IMAGE_SWAP=1 (${current} -> ${POSTGRES_IMAGE_ID})"
    return 0
  fi

  echo "[chatbotgo-redeploy] postgres image transition pending: running=${current}, target=${POSTGRES_IMAGE_ID}" >&2
  echo "[chatbotgo-redeploy] refusing to recreate postgres; verify the data volume matches the target version, then re-run with ALLOW_PG_IMAGE_SWAP=1 (major upgrades use --pg-major-upgrade)" >&2
  return 1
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
