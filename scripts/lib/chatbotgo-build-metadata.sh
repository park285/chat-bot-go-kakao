#!/usr/bin/env bash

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
