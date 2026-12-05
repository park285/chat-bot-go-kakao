#!/usr/bin/env bash
set -euo pipefail

usage() {
  echo "usage: check-glibc <readelf> <max-version> <binary>..." >&2
  exit 2
}

(( $# >= 3 )) || usage
readelf=$1
max=$2
shift 2

for binary in "$@"; do
  version_info=$("$readelf" --version-info "$binary")
  required=$(grep -oE 'GLIBC_[0-9]+(\.[0-9]+)+' <<<"$version_info" | sed 's/^GLIBC_//' | sort -Vu | tail -n1 || true)
  if [[ -z $required ]]; then
    echo "check-glibc: ${binary} has no verifiable GLIBC requirement" >&2
    exit 1
  fi
  if [[ $(printf '%s\n%s\n' "$required" "$max" | sort -V | tail -n1) != "$max" ]]; then
    echo "check-glibc: ${binary} requires GLIBC_${required}, newer than GLIBC_${max}" >&2
    exit 1
  fi
  echo "check-glibc: ${binary} requires at most GLIBC_${required}"
done
