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

verify_production_module_metadata() {
  local name="$1"
  local metadata="$2"
  local module version sum required

  for module in \
    github.com/park285/shared-go/v2 \
    github.com/park285/shared-go/core \
    github.com/park285/shared-go/postgres \
    github.com/park285/shared-go/transport \
    github.com/park285/shared-go/openai \
    github.com/park285/iris-client-go/adapters/valkeydedup \
    github.com/park285/iris-client-go/v5; do
    version="$(awk -v module="$module" '$1 == module { print $2; exit }' go.mod)"
    sum="$(awk -v module="$module" -v version="$version" '$1 == module && $2 == version { print $3; exit }' go.sum)"
    if [[ -z "$version" || -z "$sum" ]]; then
      echo "[chatbotgo-redeploy] ${name} could not resolve reviewed module metadata for ${module}" >&2
      return 1
    fi

    required=$'dep\t'"${module}"$'\t'"${version}"$'\t'"${sum}"
    if ! metadata_has_normalized_line "$metadata" "$required"; then
      echo "[chatbotgo-redeploy] ${name} binary module metadata mismatch for ${module}" >&2
      return 1
    fi
  done
}
