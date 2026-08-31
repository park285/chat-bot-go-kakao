#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
default_limit="$(env -u NILAWAY_GOMEMLIMIT bash -c 'source "$1"; printf "%s\n" "$NILAWAY_GOMEMLIMIT"' _ "${SCRIPT_DIR}/nilaway.sh")"
source "${SCRIPT_DIR}/nilaway.sh"
export NILAWAY_VERSION

if [[ "${default_limit}" != "10GiB" ]]; then
  echo "NilAway local memory limit default changed unexpectedly" >&2
  exit 1
fi
hosted_limit="$(NILAWAY_GOMEMLIMIT=5GiB bash -c 'source "$1"; printf "%s\n" "$NILAWAY_GOMEMLIMIT"' _ "${SCRIPT_DIR}/nilaway.sh")"
if [[ "${hosted_limit}" != "5GiB" ]]; then
  echo "NilAway hosted memory limit override was not preserved" >&2
  exit 1
fi
grep -Fq 'NILAWAY_GOMEMLIMIT: "5GiB"' "${SCRIPT_DIR}/../../../.github/workflows/gpt-pro-review.yml" || {
  echo "GPT Pro hosted workflow does not own its NilAway memory ceiling" >&2
  exit 1
}

tmp_dir="$(mktemp -d)"
trap 'rm -rf "${tmp_dir}"' EXIT
mkdir -p "${tmp_dir}/bin" "${tmp_dir}/gobin"

cat >"${tmp_dir}/bin/go" <<'STUB'
#!/usr/bin/env bash
set -euo pipefail
case "${1-} ${2-}" in
  "env GOBIN")
    printf '%s\n' "${NILAWAY_TEST_GOBIN-}"
    ;;
  "env GOPATH")
    printf '%s\n' "${NILAWAY_TEST_GOPATH:?}"
    ;;
  "env GOOS")
    printf '%s\n' "${NILAWAY_TEST_GOOS:?}"
    ;;
  "version -m")
    version_file="${3:?}.module-version"
    [[ -f "${version_file}" ]] || exit 1
    printf 'mod\tgo.uber.org/nilaway\t%s\n' "$(<"${version_file}")"
    ;;
  "install go.uber.org/nilaway/cmd/nilaway@${NILAWAY_VERSION}")
    printf '%s\n' "$2" >>"${NILAWAY_TEST_INSTALL_LOG:?}"
    printf '#!/usr/bin/env bash\nexit 0\n' >"${NILAWAY_TEST_GOBIN}/nilaway"
    chmod +x "${NILAWAY_TEST_GOBIN}/nilaway"
    printf '%s\n' "${NILAWAY_VERSION}" >"${NILAWAY_TEST_GOBIN}/nilaway.module-version"
    ;;
  *)
    printf 'unexpected go invocation: %q\n' "$*" >&2
    exit 1
    ;;
esac
STUB
chmod +x "${tmp_dir}/bin/go"

cat >"${tmp_dir}/bin/nilaway" <<'STUB'
#!/usr/bin/env bash
exit 0
STUB
chmod +x "${tmp_dir}/bin/nilaway"
printf '%s\n' 'v0.0.0-wrong' >"${tmp_dir}/bin/nilaway.module-version"

export NILAWAY_TEST_GOBIN="${tmp_dir}/gobin"
export NILAWAY_TEST_GOPATH="${tmp_dir}/gopath"
export NILAWAY_TEST_GOOS="linux"
export NILAWAY_TEST_INSTALL_LOG="${tmp_dir}/install.log"
export PATH="${tmp_dir}/bin:/usr/bin:/bin"

resolved="$(ensure_nilaway)"
if [[ "${resolved}" != "${tmp_dir}/gobin/nilaway" ]]; then
  echo "unexpected installed NilAway path: ${resolved}" >&2
  exit 1
fi
if [[ "$(<"${NILAWAY_TEST_INSTALL_LOG}")" != "go.uber.org/nilaway/cmd/nilaway@${NILAWAY_VERSION}" ]]; then
  echo "NilAway install did not use the exact pinned module version" >&2
  exit 1
fi

: >"${NILAWAY_TEST_INSTALL_LOG}"
export PATH="${tmp_dir}/gobin:${tmp_dir}/bin:/usr/bin:/bin"
cached="$(ensure_nilaway)"
if [[ "${cached}" != "${tmp_dir}/gobin/nilaway" || -s "${NILAWAY_TEST_INSTALL_LOG}" ]]; then
  echo "matching pinned NilAway binary was not reused" >&2
  exit 1
fi

export NILAWAY_TEST_GOBIN=""
export NILAWAY_TEST_GOPATH="${tmp_dir}/first:${tmp_dir}/second"
if [[ "$(nilaway_install_path)" != "${tmp_dir}/first/bin/nilaway" ]]; then
  echo "NilAway install path did not use the first GOPATH entry" >&2
  exit 1
fi

echo "nilaway tooling contract tests passed"
