#!/usr/bin/env bash

read_chatbotgo_valkey_receipt() {
  local row target
  row=$(podman exec -i -e 'PGOPTIONS=-c default_transaction_read_only=on -c statement_timeout=10s' chatbotgo-postgres sh -c \
    'exec psql --username postgres --dbname chatbot --no-psqlrc --quiet --tuples-only --no-align --set=ON_ERROR_STOP=1' <<'SQL'
SELECT to_regclass('public.chatbot_valkey_cutover') IS NOT NULL AS installed \gset
\if :installed
SELECT target_id::text || '|' || disposition || coalesce(':' || source_run_id, '') FROM public.chatbot_valkey_cutover WHERE singleton;
\else
SELECT 'absent';
\endif
SQL
  ) || return 1
  if [[ $row == absent ]]; then
    [[ -z $CUTOVER_TARGET ]] || return 1
    CUTOVER_RECEIPT=absent
    return 0
  fi
  target=${row%%|*}
  [[ $row == *'|'* && $target =~ ^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$ && ( -z $CUTOVER_TARGET || $target == "$CUTOVER_TARGET" ) ]] || return 1
  CUTOVER_TARGET=$target
  CUTOVER_RECEIPT=${row#*|}
}

chatbotgo_cutover_receipt_matches() {
  case "$1" in
    fresh) [[ -z $CUTOVER_SOURCE || $CUTOVER_SOURCE == fresh ]] ;;
    imported:*) [[ ${1#imported:} =~ ^[0-9a-f]{40}$ && ( -z $CUTOVER_SOURCE || $CUTOVER_SOURCE == "${1#imported:}" ) ]] ;;
    *) return 1 ;;
  esac
}

require_chatbotgo_cutover_receipt() {
  read_chatbotgo_valkey_receipt && chatbotgo_cutover_receipt_matches "$CUTOVER_RECEIPT" || {
    echo '[chatbotgo-redeploy] 완료된 PostgreSQL 이관 영수증을 확인하지 못했습니다. writer 차단을 유지합니다.' >&2
    return 1
  }
}

chatbotgo_import_secret_id() {
  local id
  id=$(podman secret inspect --format '{{.ID}}' chatbotgo-valkey-import-password) || return 1
  [[ $id =~ ^[a-zA-Z0-9]{20,64}$ ]] || return 1
  printf '%s\n' "$id"
}

run_chatbotgo_valkey_import() {
  local conf="$CHATBOTGO_QUADLET_DIR/chatbotgo-runtime.conf" network id level line value
  local -a args command=(--import-valkey-state "--target-id=$CUTOVER_TARGET")
  network=$(sed -n 's/^NetworkName=//p' "$CHATBOTGO_QUADLET_DIR/chatbotgo.network") || return 1
  [[ $network == chat-bot-go-kakao_default ]] || return 1
  id=$(podman network inspect --format '{{.ID}}' "$network") || return 1
  [[ $id =~ ^[0-9a-f]{64}$ ]] || return 1
  level=$(podman inspect --format '{{.ProcessLabel}}' chatbotgo-postgres) || return 1
  [[ $level == system_u:system_r:container_t:s0:c902,c903 ]] || return 1
  chatbotgo_scoped_container_args args "$id" 900
  args+=(--security-opt "label=level:${level#system_u:system_r:container_t:}" --env-file "$CHATBOTGO_BOT_ENV_FILE" --env-file "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE")
  while IFS= read -r line; do
    value=${line#*=}
    value=${value//'${CHATBOTGO_ROOT}'/$PROTECTED_ROOT}
    value=${value//'${IRIS_PEER_IPV4}'/$IRIS_PEER_IPV4}
    case "$line" in
      Environment=*) args+=(--env "$value") ;;
      AddHost=*) args+=(--add-host "$value") ;;
      Volume=*) args+=(--volume "$value") ;;
    esac
  done <"$conf" || return 1
  podman "${args[@]}" --entrypoint /app/db-migrate "$CHATBOTGO_CANDIDATE_IMAGE_ID" --verify-installed-runtime >/dev/null 2>&1 || return 1
  if [[ $CUTOVER_SOURCE == fresh ]]; then
    command+=(--fresh-install)
  else
    [[ $CUTOVER_SECRET_ID =~ ^[a-zA-Z0-9]{20,64}$ ]] || return 1
    args+=(--secret "$CUTOVER_SECRET_ID,type=mount,target=/run/secrets/valkey-import-password,uid=$CHATBOTGO_UID,gid=$CHATBOTGO_GID,mode=0400"
      --env VALKEY_URL=rediss://100.100.1.8:16380/0 --env VALKEY_USERNAME=chatbotgo-import --env VALKEY_PASSWORD=
      --env VALKEY_PASSWORD_FILE=/run/secrets/valkey-import-password --env VALKEY_TLS_CA_FILE=/run/chatbotgo/certs/iris-ca.pem)
    command+=("--source-run-id=$CUTOVER_SOURCE")
    podman "${args[@]}" --entrypoint /app/chat-bot "$CHATBOTGO_CANDIDATE_IMAGE_ID" --verify-valkey-source "--target-id=$CUTOVER_TARGET" "--source-run-id=$CUTOVER_SOURCE" >/dev/null 2>&1 || return 1
  fi
  require_chatbotgo_writer_absent || return 1
  record_chatbotgo_valkey_import_pending || return 1
  podman "${args[@]}" --entrypoint /app/chat-bot "$CHATBOTGO_CANDIDATE_IMAGE_ID" "${command[@]}" >/dev/null 2>&1 || return 1
  if [[ $CUTOVER_SOURCE != fresh ]]; then
    require_chatbotgo_writer_absent || return 1
    podman "${args[@]}" --entrypoint /app/chat-bot "$CHATBOTGO_CANDIDATE_IMAGE_ID" --verify-valkey-source "--target-id=$CUTOVER_TARGET" "--source-run-id=$CUTOVER_SOURCE" >/dev/null 2>&1 || return 1
  fi
}

record_chatbotgo_valkey_import_pending() {
  local pending="$CHATBOTGO_STATE_DIR/valkey-import.pending"
  (umask 077; set -o noclobber; printf '%s\n' "$CHATBOTGO_CANDIDATE_IMAGE_ID" "$CUTOVER_TARGET" "$CUTOVER_SOURCE" >"$pending") || return 1
  sync -f "$pending" && sync -f "$CHATBOTGO_STATE_DIR"
}

chatbotgo_scoped_container_args() {
  local -n target_args=$1
  # shellcheck disable=SC2034
  target_args=(run --rm --pull=never "--timeout=$3" --read-only --read-only-tmpfs=false --userns=auto:size=65536 --user "$CHATBOTGO_UID:$CHATBOTGO_GID"
    --network "$2" --cap-drop=all --security-opt=no-new-privileges --memory=512m --pids-limit=256 --tmpfs '/tmp:size=64m,mode=1777,noexec,nosuid,nodev' --log-driver=none)
}

chatbotgo_root_exec_path_trusted() {
  python3 -I -S - "$1" <<'PY'
import os
import stat
import sys

path = sys.argv[1]
chain = [path]
while os.path.isabs(path) and chain[-1] != "/":
    chain.append(os.path.dirname(chain[-1]))
for entry in chain:
    try:
        info = os.lstat(entry)
        acl = any(name.startswith("system.posix_acl_") for name in os.listxattr(entry, follow_symlinks=False))
    except OSError as error:
        sys.exit(f"cannot inspect {entry}: {error.strerror}")
    if stat.S_ISLNK(info.st_mode) or info.st_uid != 0 or info.st_mode & 0o022 or acl:
        sys.exit(f"untrusted root execution path: {entry}")
if not os.path.isabs(path) or not stat.S_ISREG(os.lstat(path).st_mode):
    sys.exit(f"not an absolute regular file: {path}")
PY
}

require_chatbotgo_valkey_stage_tool() {
  local contract
  chatbotgo_root_exec_path_trusted /opt/iris-stack/valkey-ha/stage.py || {
    echo '[chatbotgo-redeploy] /opt/iris-stack/valkey-ha/stage.py와 모든 상위 경로가 root 소유이고 그룹·기타 쓰기, 심볼릭 링크, POSIX ACL이 없어야 합니다. 이 도구를 실행하지 않습니다.' >&2
    return 1
  }
  if ! contract=$(python3 -I /opt/iris-stack/valkey-ha/stage.py --contract 2>/dev/null) || [[ $contract != record-source-confirmed-commit-2 ]]; then
    echo '[chatbotgo-redeploy] 설치된 /opt/iris-stack/valkey-ha/stage.py가 record-source-confirmed-commit-2 계약(같은 세션의 COMMIT 확인, 미확정 기록 표식, 기록 호출의 계약 재확인)을 지원하지 않습니다. 플랫폼 helper를 먼저 갱신하십시오.' >&2
    return 1
  fi
}

record_chatbotgo_valkey_source() {
  require_chatbotgo_valkey_stage_tool || return 1
  python3 -I /opt/iris-stack/valkey-ha/stage.py record-source chatbotgo "--source-run-id=$CUTOVER_SOURCE" "--target-id=$CUTOVER_TARGET" --require-contract=record-source-confirmed-commit-2 >/dev/null || {
    echo '[chatbotgo-redeploy] fence 원본 세대를 단계 기록에 남기지 못했습니다. 이관기를 실행하지 않습니다.' >&2
    return 1
  }
}

confirm_chatbotgo_cutover_hold() {
  if require_chatbotgo_writer_absent; then return 0; fi
  if ! stop_chatbotgo_writer || ! require_chatbotgo_writer_absent; then
    echo '[chatbotgo-redeploy] writer 차단 상태를 확인할 수 없습니다. 호스트에서 즉시 확인하십시오.' >&2
  fi
  return 1
}

complete_chatbotgo_valkey_cutover() {
  local pending="$CHATBOTGO_STATE_DIR/valkey-import.pending"
  confirm_chatbotgo_cutover_hold || return 1
  read_chatbotgo_valkey_receipt || return 1
  if chatbotgo_cutover_receipt_matches "$CUTOVER_RECEIPT"; then [[ -z $CUTOVER_SOURCE ]]; return; fi
  case "$CUTOVER_RECEIPT" in
    pending_fresh) [[ $CUTOVER_SOURCE == fresh ]] || return 1 ;;
    pending_legacy)
      [[ $CUTOVER_SOURCE =~ ^[0-9a-f]{40}$ ]] || return 1
      record_chatbotgo_valkey_source || return 1
      if [[ -z $CUTOVER_SECRET_ID ]]; then CUTOVER_SECRET_ID=$(chatbotgo_import_secret_id) || return 1; fi ;;
    *) return 1 ;;
  esac
  if ! run_chatbotgo_valkey_import; then
    confirm_chatbotgo_cutover_hold || return 1
    if read_chatbotgo_valkey_receipt && chatbotgo_cutover_receipt_matches "$CUTOVER_RECEIPT"; then
      echo '[chatbotgo-redeploy] 대상 DB에 영수증이 있으나 이관기 종료·원본 검증이 확정되지 않았습니다. 재실행하지 마십시오.' >&2
    fi
    return 1
  fi
  confirm_chatbotgo_cutover_hold && require_chatbotgo_cutover_receipt || return 1
  rm -- "$pending" && sync -f "$CHATBOTGO_STATE_DIR"
}
