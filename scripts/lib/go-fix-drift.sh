#!/usr/bin/env bash
# go fix drift 게이트 공통 구현.
# 호출 측 계약: source 전에 ROOT_DIR을 정의하고, validate_root_dir 함수를 제공하며,
# 로그 prefix를 GO_FIX_LOG_PREFIX로 지정한다(미지정 시 "go-fix").

make_go_fix_tmp_dir() {
  local tmp_parent="${CHATBOTGO_HOOK_TMPDIR:-/var/tmp}"
  mkdir -p "$tmp_parent"
  mktemp -d "${tmp_parent%/}/chatbotgo-go-fix.XXXXXX"
}

check_go_fix_drift() {
  local prefix="${GO_FIX_LOG_PREFIX:-go-fix}"
  local tmp_dir=""

  validate_root_dir

  tmp_dir="$(make_go_fix_tmp_dir)"
  trap '[[ -n "${tmp_dir:-}" ]] && rm -rf "$tmp_dir"' RETURN

  tar \
    --exclude='./.agents' \
    --exclude='./.claude' \
    --exclude='./.git' \
    --exclude='./.gocache' \
    --exclude='./.tmp' \
    --exclude='./bin' \
    --exclude='./bot' \
    --exclude='./dist' \
    --exclude='./iris-query-poc' \
    --exclude='./logs' \
    --exclude='./memory-service' \
    --exclude='./out' \
    --exclude='./tmp' \
    --exclude='./vendor' \
    -C "$ROOT_DIR" -cf - . | tar -C "$tmp_dir" -xf -

  if ! (cd "$tmp_dir" && GOWORK=off go fix ./...); then
    echo "[$prefix] go fix failed" >&2
    return 1
  fi

  local changed=()
  local file
  while IFS= read -r -d '' file; do
    local rel="${file#"$ROOT_DIR"/}"
    if [[ -f "$tmp_dir/$rel" ]] && ! cmp -s "$file" "$tmp_dir/$rel"; then
      changed+=("$rel")
    fi
  done < <(find "$ROOT_DIR" -name '*.go' -not -path '*/vendor/*' -not -path '*/.git/*' -print0)

  if (( ${#changed[@]} > 0 )); then
    echo "[$prefix] go fix would update the following files:" >&2
    printf '  - %s\n' "${changed[@]}" >&2
    echo "[$prefix] run 'go fix ./...' and stage the result." >&2
    return 1
  fi
}
