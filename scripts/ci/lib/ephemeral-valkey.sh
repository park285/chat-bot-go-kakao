#!/usr/bin/env bash
# miniredis에 없는 Valkey 명령(DELIFEQ, SET IFEQ)의 서버 의미를 검증하는 시험용 일회용 Valkey다(rootless podman).
set -euo pipefail

VALKEY_TEST_CONTAINER=""
# internal/testsupport/valkeytest의 ownerSentinelKey와 같아야 한다. 시험은 FLUSHDB 전에 이 key의 토큰을 확인한다.
VALKEY_TEST_OWNER_SENTINEL_KEY="ci:ephemeral-valkey:owner-token"

cleanup_ephemeral_valkey() {
  if [[ -n "${VALKEY_TEST_CONTAINER}" ]]; then
    podman rm -f "${VALKEY_TEST_CONTAINER}" >/dev/null 2>&1 || true
    VALKEY_TEST_CONTAINER=""
  fi
  unset TEST_VALKEY_ADDR TEST_VALKEY_OWNER_TOKEN
}

# 반드시 메인 셸에서 호출해야 한다. 정리 trap과 VALKEY_TEST_CONTAINER 상태가 이 셸에만 남는다.
start_ephemeral_valkey() {
  local image="$1"
  local container_prefix="$2"
  local ready_timeout="$3"

  [[ "${container_prefix}" =~ ^[A-Za-z0-9][A-Za-z0-9_.-]*$ ]] || {
    echo "[pre-push] invalid ephemeral valkey container prefix" >&2
    exit 1
  }

  VALKEY_TEST_CONTAINER="${container_prefix}-$$-${RANDOM}"
  echo "[pre-push] starting ephemeral valkey image=${image} container=${VALKEY_TEST_CONTAINER}"
  # 다른 플랫폼 이미지가 같은 digest로 로컬에 있어도 에뮬레이션으로 돌지 않도록 호스트 플랫폼을 명시한다.
  local platform
  platform="$(podman info --format '{{.Host.OS}}/{{.Host.Arch}}')"
  podman run -d --rm --name "${VALKEY_TEST_CONTAINER}" \
    --platform "${platform}" \
    --log-driver k8s-file \
    --label io.iris.observability.logs=exclude \
    -p 127.0.0.1::6379 \
    "${image}" >/dev/null

  local port_line port
  port_line="$(podman port "${VALKEY_TEST_CONTAINER}" 6379/tcp 2>/dev/null | head -n1 || true)"
  port="${port_line##*:}"
  if [[ ! "${port}" =~ ^[0-9]+$ ]]; then
    echo "[pre-push] failed to resolve mapped host port for ${VALKEY_TEST_CONTAINER}" >&2
    exit 1
  fi

  local deadline=$((SECONDS + ready_timeout))
  until podman exec "${VALKEY_TEST_CONTAINER}" valkey-cli ping 2>/dev/null | grep -qx PONG \
    && bash -c 'exec 3<>"/dev/tcp/127.0.0.1/${1}"' _ "${port}" 2>/dev/null; do
    if (( SECONDS >= deadline )); then
      echo "[pre-push] valkey not ready after ${ready_timeout}s" >&2
      podman logs --tail 30 "${VALKEY_TEST_CONTAINER}" >&2 2>&1 || true
      exit 1
    fi
    sleep 0.2
  done

  local owner_token set_reply
  owner_token="$(openssl rand -hex 16)"
  [[ "${owner_token}" =~ ^[0-9a-f]{32}$ ]] || {
    echo "[pre-push] failed to generate bounded hexadecimal valkey ownership token" >&2
    exit 1
  }
  # valkey-cli는 오류 응답에도 0으로 끝나므로 응답 본문으로 성공을 확인한다.
  set_reply="$(printf '%s' "${owner_token}" \
    | podman exec -i "${VALKEY_TEST_CONTAINER}" valkey-cli -x SET "${VALKEY_TEST_OWNER_SENTINEL_KEY}")"
  if [[ "${set_reply}" != "OK" ]]; then
    echo "[pre-push] failed to write ephemeral valkey ownership sentinel" >&2
    exit 1
  fi

  export TEST_VALKEY_OWNER_TOKEN="${owner_token}"
  export TEST_VALKEY_ADDR="127.0.0.1:${port}"
  echo "[pre-push] valkey ready; TEST_VALKEY_ADDR=${TEST_VALKEY_ADDR}"
}
