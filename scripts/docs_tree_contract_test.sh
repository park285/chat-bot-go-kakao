#!/usr/bin/env bash
set -euo pipefail

root_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
allowlist="$root_dir/docs/tracked-local-docs.allowlist"

fail() {
  echo "chatbotgo docs tree contract failed: $*" >&2
  exit 1
}

tmpdir="$(mktemp -d)"
trap 'rm -rf "$tmpdir"' EXIT

LC_ALL=C sort -u "$allowlist" >"$tmpdir/allowed"
cmp -s "$allowlist" "$tmpdir/allowed" || fail "tracked-local-docs.allowlist must be sorted and duplicate-free"
git -C "$root_dir" ls-files docs/agent-workflows docs/superpowers | LC_ALL=C sort -u >"$tmpdir/tracked"
cmp -s "$tmpdir/allowed" "$tmpdir/tracked" || {
  diff -u "$tmpdir/allowed" "$tmpdir/tracked" >&2 || true
  fail "tracked local-only paths must equal the exact allowlist"
}

while IFS= read -r path; do
  [[ "$path" == docs/agent-workflows/* || "$path" == docs/superpowers/* ]] ||
    fail "allowlist entry is outside a local-only tree: $path"
done <"$tmpdir/allowed"

git -C "$root_dir" check-ignore -q docs/agent-workflows/__contract_probe__.md ||
  fail "new agent-workflows files are not ignored"
git -C "$root_dir" check-ignore -q docs/superpowers/__contract_probe__.md ||
  fail "new superpowers files are not ignored"
if grep -Eq '^!/?docs/(agent-workflows|superpowers)(/|$)' "$root_dir/.gitignore"; then
  fail "local-only trees must not have gitignore negation exceptions"
fi

[[ ! -e "$root_dir/docs/MENTION_INBOX_IMPLEMENTATION_STATUS.md" ]] ||
  fail "completed mention inbox status remains at the docs root"
grep -Fq 'Status: archived.' "$root_dir/docs/archive/MENTION_INBOX_IMPLEMENTATION_STATUS_20260716.md" ||
  fail "archived mention inbox record lacks explicit historical status"

cp "$allowlist" "$tmpdir/mutated"
printf 'docs/agent-workflows/untracked.md\n' >>"$tmpdir/mutated"
LC_ALL=C sort -u "$tmpdir/mutated" >"$tmpdir/mutated-sorted"
if cmp -s "$tmpdir/mutated-sorted" "$tmpdir/tracked"; then
  fail "mutated allowlist unexpectedly matched the tracked set"
fi

echo "chatbotgo docs tree contract passed"
