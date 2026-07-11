#!/usr/bin/env bash

chatbotgo_source_git() {
  local repo_path="$1"
  shift
  git -c "safe.directory=${repo_path}" -C "$repo_path" "$@"
}

clean_git_source_revision() {
  local repo_path="$1"
  local label="$2"
  local status revision

  if ! chatbotgo_source_git "$repo_path" rev-parse --is-inside-work-tree >/dev/null 2>&1; then
    echo "[chatbotgo-redeploy] ${label} build source is not a git worktree: ${repo_path}" >&2
    return 1
  fi

  status="$(chatbotgo_source_git "$repo_path" status --porcelain --untracked-files=normal)"
  if [[ -n "$status" ]]; then
    echo "[chatbotgo-redeploy] refusing to build from dirty ${label} worktree: ${repo_path}" >&2
    printf '%s\n' "$status" >&2
    return 1
  fi

  revision="$(chatbotgo_source_git "$repo_path" rev-parse HEAD)"
  if [[ ! "$revision" =~ ^[0-9a-f]{40}$ ]]; then
    echo "[chatbotgo-redeploy] ${label} HEAD is not a full git revision: ${revision}" >&2
    return 1
  fi

  printf '%s\n' "$revision"
}

require_matching_revision() {
  local name="$1"
  local configured="$2"
  local actual="$3"

  if [[ -n "$configured" && "$configured" != "unknown" && "$configured" != "$actual" ]]; then
    echo "[chatbotgo-redeploy] ${name} does not match build source HEAD: configured=${configured}, actual=${actual}" >&2
    return 1
  fi
}

configure_chatbotgo_build_metadata() {
  local root_dir="$1"
  local shared_go_path iris_client_go_path
  local chatbotgo_revision shared_go_revision iris_client_go_revision

  shared_go_path="${SHARED_GO_WORKSPACE_PATH:-$root_dir/../shared-go}"
  iris_client_go_path="${IRIS_CLIENT_GO_WORKSPACE_PATH:-$root_dir/../iris-client-go}"
  if [[ ! -d "$shared_go_path" || ! -d "$iris_client_go_path" ]]; then
    echo "[chatbotgo-redeploy] required build workspaces were not found" >&2
    return 1
  fi

  SHARED_GO_WORKSPACE_PATH="$(cd "$shared_go_path" && pwd)"
  IRIS_CLIENT_GO_WORKSPACE_PATH="$(cd "$iris_client_go_path" && pwd)"
  export SHARED_GO_WORKSPACE_PATH IRIS_CLIENT_GO_WORKSPACE_PATH

  chatbotgo_revision="$(clean_git_source_revision "$root_dir" "chat-bot-go-kakao")" || return 1
  shared_go_revision="$(clean_git_source_revision "$SHARED_GO_WORKSPACE_PATH" "shared-go")" || return 1
  iris_client_go_revision="$(clean_git_source_revision "$IRIS_CLIENT_GO_WORKSPACE_PATH" "iris-client-go")" || return 1

  require_matching_revision "REVISION" "${REVISION:-}" "$chatbotgo_revision" || return 1
  require_matching_revision "SHARED_GO_REVISION" "${SHARED_GO_REVISION:-}" "$shared_go_revision" || return 1
  require_matching_revision "IRIS_CLIENT_GO_REVISION" "${IRIS_CLIENT_GO_REVISION:-}" "$iris_client_go_revision" || return 1

  REVISION="$chatbotgo_revision"
  SHARED_GO_REVISION="$shared_go_revision"
  IRIS_CLIENT_GO_REVISION="$iris_client_go_revision"
  if [[ -z "${VERSION:-}" || "$VERSION" == "dev" || "$VERSION" == "unknown" ]]; then
    VERSION="0.0.0+g${chatbotgo_revision:0:12}"
  fi
  if [[ -z "${CREATED:-}" || "$CREATED" == "unknown" ]]; then
    CREATED="$(date -u +%Y-%m-%dT%H:%M:%SZ)"
  fi

  export VERSION REVISION CREATED SHARED_GO_REVISION IRIS_CLIENT_GO_REVISION
}

metadata_has_normalized_line() {
  local metadata="$1"
  local required="$2"
  local line

  while IFS= read -r line; do
    line="${line#$'\t'}"
    if [[ "$line" == "$required" ]]; then
      return 0
    fi
  done <<<"$metadata"

  return 1
}

metadata_has_normalized_prefix() {
  local metadata="$1"
  local required_prefix="$2"
  local line

  while IFS= read -r line; do
    line="${line#$'\t'}"
    if [[ "$line" == "$required_prefix"* ]]; then
      return 0
    fi
  done <<<"$metadata"

  return 1
}

verify_go_build_metadata_entries() {
  local name="$1"
  local metadata="$2"
  local want_path="$3"
  local required

  for required in \
    $'path\t'"$want_path" \
    $'build\t-tags=timetzdata' \
    $'build\t-trimpath=true' \
    $'build\tCGO_ENABLED=0' \
    $'build\tGOOS=linux'; do
    if ! metadata_has_normalized_line "$metadata" "$required"; then
      echo "[chatbotgo-redeploy] ${name} binary metadata missing required entry: ${required}" >&2
      return 1
    fi
  done

  if ! metadata_has_normalized_prefix "$metadata" $'mod\tgithub.com/kapu/chat-bot-go-kakao'; then
    echo "[chatbotgo-redeploy] ${name} binary metadata missing module path" >&2
    return 1
  fi
}
