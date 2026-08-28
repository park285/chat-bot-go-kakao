#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
. "${SCRIPT_DIR}/python-runtime.sh"
repo_python_init

GARAK_GATE="${ROOT_DIR}/scripts/security/garak-e2e.sh"
GARAK_PYTHON="${ROOT_DIR}/.tools/garak-0.15.1/bin/python"

[[ "$("${CI_PYTHON_BIN}" -I -S -c 'import platform; print(platform.python_version())')" == "3.14.7" ]]
grep -Fq 'uv venv --python 3.12 "${ROOT_DIR}/.tools/garak-0.15.1"' "${GARAK_GATE}"
grep -Fq 'uv pip install --python "${GARAK_PYTHON}" -r scripts/security/garak/requirements.txt' "${GARAK_GATE}"
grep -Fq '"${GARAK_PYTHON}" -m unittest discover' "${GARAK_GATE}"
if grep -Fq 'uv pip install --python "${CI_PYTHON_BIN}"' "${GARAK_GATE}"; then
  echo "generic CI Python must not receive Garak packages" >&2
  exit 1
fi
if [[ -x "${GARAK_PYTHON}" ]]; then
  case "$("${GARAK_PYTHON}" -I -S -c 'import platform; print(platform.python_version())')" in
    3.12.*) ;;
    *)
      echo "installed Garak interpreter is not Python 3.12" >&2
      exit 1
      ;;
  esac
fi

echo "ok: generic Python 3.14.7 and isolated Garak Python 3.12 remain separate"
