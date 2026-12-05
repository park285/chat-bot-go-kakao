#!/usr/bin/env bash

chatbotgo_source_git() {
  local repo_path="$1"
  shift
  if [[ ${INSTALLED_APP_ONLY:-0} == 1 ]]; then
    [[ $repo_path == "$CHATBOTGO_SOURCE_ROOT" ]] || return 1
    chatbotgo_release_git "$@"
    return
  fi
  GIT_OPTIONAL_LOCKS=0 git -c "safe.directory=${repo_path}" -C "$repo_path" "$@"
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
  local chatbotgo_revision
  local release_version
  local commit_epoch
  local commit_timestamp

  chatbotgo_revision="$(clean_git_source_revision "$root_dir" "chat-bot-go-kakao")" || return 1

  require_matching_revision "REVISION" "${REVISION:-}" "$chatbotgo_revision" || return 1

  if [[ ! -r "${root_dir}/VERSION" ]]; then
    echo "[chatbotgo-redeploy] VERSION file is missing or unreadable: ${root_dir}/VERSION" >&2
    return 1
  fi
  release_version="$(<"${root_dir}/VERSION")"
  if [[ ! "${release_version}" =~ ^(0|[1-9][0-9]*)\.(0|[1-9][0-9]*)\.(0|[1-9][0-9]*)$ ]]; then
    echo "[chatbotgo-redeploy] VERSION must use MAJOR.MINOR.PATCH: ${release_version}" >&2
    return 1
  fi
  if [[ -n "${VERSION:-}" && "${VERSION}" != "dev" && "${VERSION}" != "unknown" && "${VERSION}" != "${release_version}" ]]; then
    echo "[chatbotgo-redeploy] configured VERSION does not match the repository VERSION: configured=${VERSION}, actual=${release_version}" >&2
    return 1
  fi

  REVISION="$chatbotgo_revision"
  VERSION="${release_version}"
  commit_epoch="$(chatbotgo_source_git "$root_dir" show -s --format=%ct "$chatbotgo_revision")"
  if [[ ! "$commit_epoch" =~ ^[0-9]+$ ]]; then
    echo "[chatbotgo-redeploy] failed to resolve commit timestamp for ${chatbotgo_revision}" >&2
    return 1
  fi
  commit_timestamp="$(date -u -d "@${commit_epoch}" +%Y-%m-%dT%H:%M:%SZ)"
  if [[ -n "${CREATED:-}" && "$CREATED" != "unknown" && "$CREATED" != "$commit_timestamp" ]]; then
    echo "[chatbotgo-redeploy] configured CREATED does not match the source commit timestamp" >&2
    return 1
  fi
  CREATED="$commit_timestamp"

  export VERSION REVISION CREATED
}
