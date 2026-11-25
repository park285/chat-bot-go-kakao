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
    fresh) return 0 ;;
    imported:*) [[ ${1#imported:} =~ ^[0-9a-f]{40}$ ]] ;;
    *) return 1 ;;
  esac
}

require_chatbotgo_cutover_receipt() {
  read_chatbotgo_valkey_receipt && chatbotgo_cutover_receipt_matches "$CUTOVER_RECEIPT" || {
    echo '[chatbotgo-redeploy] 완료된 PostgreSQL 상태 영수증을 확인하지 못했습니다. writer 차단을 유지합니다.' >&2
    return 1
  }
}

run_chatbotgo_fresh_install() {
  local conf="$CHATBOTGO_QUADLET_DIR/chatbotgo-runtime.conf" network id level line value
  local -a args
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
  require_chatbotgo_writer_absent || return 1
  record_chatbotgo_valkey_import_pending || return 1
  podman "${args[@]}" --entrypoint /app/chat-bot "$CHATBOTGO_CANDIDATE_IMAGE_ID" --fresh-install "--target-id=$CUTOVER_TARGET" >/dev/null 2>&1 || return 1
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
  [[ $CUTOVER_RECEIPT == pending_fresh && $CUTOVER_SOURCE == fresh ]] || return 1
  if ! run_chatbotgo_fresh_install; then
    confirm_chatbotgo_cutover_hold || return 1
    if read_chatbotgo_valkey_receipt && chatbotgo_cutover_receipt_matches "$CUTOVER_RECEIPT"; then
      echo '[chatbotgo-redeploy] 대상 DB에 영수증이 있으나 초기화 종료가 확정되지 않았습니다. 재실행하지 마십시오.' >&2
    fi
    return 1
  fi
  confirm_chatbotgo_cutover_hold && require_chatbotgo_cutover_receipt || return 1
  rm -- "$pending" && sync -f "$CHATBOTGO_STATE_DIR"
}
