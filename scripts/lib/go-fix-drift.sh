#!/usr/bin/env bash
# go fix drift 게이트 공통 구현.
# 호출 측 계약: source 전에 ROOT_DIR을 정의하고, validate_root_dir 함수를 제공하며,
# 로그 prefix를 GO_FIX_LOG_PREFIX로 지정한다(미지정 시 "go-fix").

make_go_fix_tmp_dir() {
  local tmp_parent="${CHATBOTGO_HOOK_TMPDIR:-/var/tmp}"
  mkdir -p "$tmp_parent"
  mktemp -d "${tmp_parent%/}/chatbotgo-go-fix.XXXXXX"
}

# go fix drift 는 (Go 소스 트리, go 버전)의 순수 함수라 동일 키 재실행을 건너뛴다.
# 키를 못 만드는 상황(비추적 .go, unstaged Go 변경, git 실패)은 빈 출력 → 호출자가 무조건 실행.
go_fix_drift_memo_key() {
  local porcelain tree
  porcelain="$(git -C "$ROOT_DIR" status --porcelain 2>/dev/null)" || return 0
  if [[ -z "$porcelain" ]]; then
    tree="$(git -C "$ROOT_DIR" rev-parse 'HEAD^{tree}' 2>/dev/null)" || return 0
  else
    local go_unstaged
    go_unstaged="$(git -C "$ROOT_DIR" status --porcelain -- '*.go' 'go.mod' 'go.sum' | grep -v '^[ACDMRT]  ' || true)"
    if [[ -n "$go_unstaged" ]]; then
      return 0
    fi
    tree="$(git -C "$ROOT_DIR" write-tree 2>/dev/null)" || return 0
  fi
  if [[ -z "$tree" ]]; then
    return 0
  fi
  printf '%s|%s' "$tree" "$(go version)"
}

go_fix_drift_stamp_file() {
  local git_dir
  git_dir="$(git -C "$ROOT_DIR" rev-parse --absolute-git-dir 2>/dev/null)" || return 0
  if [[ -z "$git_dir" ]]; then
    return 0
  fi
  printf '%s/gate-cache/go-fix-drift.ok' "$git_dir"
}

check_go_fix_drift() {
  local prefix="${GO_FIX_LOG_PREFIX:-go-fix}"
  local tmp_dir=""

  validate_root_dir

  local memo_key stamp_file
  memo_key="$(go_fix_drift_memo_key)"
  stamp_file="$(go_fix_drift_stamp_file)"
  if [[ -n "$memo_key" && -n "$stamp_file" && -f "$stamp_file" ]] \
    && [[ "$(cat "$stamp_file")" == "$memo_key" ]]; then
    echo "[$prefix] go fix drift: tree unchanged since last pass; skipping"
    return 0
  fi

  tmp_dir="$(make_go_fix_tmp_dir)"
  trap '[[ -n "${tmp_dir:-}" ]] && rm -rf "$tmp_dir"' RETURN

  tar \
    --exclude='./.agents' \
    --exclude='./.claude' \
    --exclude='./.git' \
    --exclude='./.gocache' \
    --exclude='./.tmp' \
    --exclude='./.worktrees' \
    --exclude='./bin' \
    --exclude='./bot' \
    --exclude='./dist' \
    --exclude='./logs' \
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
  done < <(find "$ROOT_DIR" -name '*.go' -not -path '*/vendor/*' -not -path '*/.git/*' -not -path '*/.worktrees/*' -print0)

  if (( ${#changed[@]} > 0 )); then
    echo "[$prefix] go fix would update the following files:" >&2
    printf '  - %s\n' "${changed[@]}" >&2
    echo "[$prefix] run 'go fix ./...' and stage the result." >&2
    return 1
  fi

  if [[ -n "$memo_key" && -n "$stamp_file" ]]; then
    mkdir -p "$(dirname "$stamp_file")"
    printf '%s' "$memo_key" >"$stamp_file"
  fi
}
