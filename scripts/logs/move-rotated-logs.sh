#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="${REPO_ROOT:-$(cd "${SCRIPT_DIR}/../.." && pwd)}"
LOG_ROOT="${LOG_ROOT:-${REPO_ROOT}/logs}"
ARCHIVE_DIR="${LOG_ARCHIVE_DIR:-${LOG_ROOT}/archive}"
LOCK_FILE="${LOG_ROTATED_MOVE_LOCK_FILE:-${LOG_ROOT}/.move-rotated-logs.lock}"

die() {
  echo "ERROR: $*" >&2
  exit 1
}

archive_destination() {
  local base="$1"
  local dest="${ARCHIVE_DIR}/${base}"

  if [[ -e "${dest}" ]]; then
    die "archive destination already exists: ${dest}"
  fi

  printf '%s\n' "${dest}"
}

move_rotated_logs() {
  mkdir -p "${LOG_ROOT}" "${ARCHIVE_DIR}"

  exec 9>"${LOCK_FILE}"
  flock -n 9 || die "rotated log move is already running"

  local log_file base dest
  shopt -s nullglob
  for log_file in "${LOG_ROOT}"/*.log "${LOG_ROOT}"/*.log.gz; do
    [[ -f "${log_file}" && ! -L "${log_file}" ]] || continue

    base="$(basename "${log_file}")"
    if [[ ! "${base}" =~ ^.+-[0-9]{4}-[0-9]{2}-[0-9]{2}T[0-9]{2}-[0-9]{2}-[0-9]{2}(\.[0-9]+)?\.log(\.gz)?$ ]]; then
      continue
    fi

    dest="$(archive_destination "${base}")"
    mv -- "${log_file}" "${dest}"
    echo "moved: ${log_file} -> ${dest}"
  done
}

cmd="${1:-once}"
case "${cmd}" in
  once)
    move_rotated_logs
    ;;
  help|-h|--help)
    echo "Usage: move-rotated-logs.sh once"
    ;;
  *)
    die "unknown command: ${cmd}"
    ;;
esac
