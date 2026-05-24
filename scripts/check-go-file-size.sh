#!/usr/bin/env bash
set -euo pipefail

limit="${GO_FILE_SIZE_LIMIT:-400}"
test_limit="${GO_TEST_FILE_SIZE_LIMIT:-400}"
status=0

while IFS= read -r -d '' file; do
  lines=$(wc -l < "$file" | tr -d ' ')
  case "$file" in
    *_test.go) file_limit="$test_limit" ;;
    *) file_limit="$limit" ;;
  esac

  if [ "$lines" -gt "$file_limit" ]; then
    printf '%s %s lines exceeds limit %s\n' "$file" "$lines" "$file_limit" >&2
    status=1
  fi
done < <(find . -type f -name '*.go' \
  ! -path './.git/*' \
  ! -path './vendor/*' \
  ! -path './bin/*' \
  ! -path './artifacts/*' \
  ! -path './logs/*' \
  ! -path './.tmp/*' \
  -print0)

exit "$status"
