#!/usr/bin/env bash

chatbotgo_state_db_file() {
  printf '%s/state/chatbotgo-state.db\n' "$CHATBOTGO_STATE_DIR"
}

require_chatbotgo_state_db() {
  local db
  db=$(chatbotgo_state_db_file)
  [[ -f $db && ! -L $db && ! -L ${db%/*} ]] || {
    echo "[chatbotgo-redeploy] SQLite 상태 DB(${db})가 없습니다. 새 호스트는 --fresh-install로 만드십시오." >&2
    return 1
  }
}

require_chatbotgo_state_db_absent() {
  local db
  db=$(chatbotgo_state_db_file)
  [[ ! -e $db && ! -L $db ]] || {
    echo "[chatbotgo-redeploy] SQLite 상태 DB(${db})가 이미 있습니다. --fresh-install 없이 배포하십시오." >&2
    return 1
  }
}

run_chatbotgo_state_init() {
  local conf="$CHATBOTGO_QUADLET_DIR/chatbotgo-runtime.conf" network id level line value
  local -a args
  network=$(sed -n 's/^NetworkName=//p' "$CHATBOTGO_QUADLET_DIR/chatbotgo.network") || return 1
  [[ $network == chat-bot-go-kakao_default ]] || return 1
  id=$(podman network inspect --format '{{.ID}}' "$network") || return 1
  [[ $id =~ ^[0-9a-f]{64}$ ]] || return 1
  level=$(installed_mcs_policy chatbotgo-bot) || return 1
  chatbotgo_scoped_container_args args "$id" 900
  args+=(--security-opt "label=level:${level}" --env-file "$CHATBOTGO_BOT_ENV_FILE" --env-file "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE")
  while IFS= read -r line; do
    value=${line#*=}
    value=${value//'${CHATBOTGO_ROOT}'/$ROOT_DIR}
    value=${value//\/var\/lib\/chat-bot-go-kakao\//$CHATBOTGO_STATE_DIR/}
    value=${value//'${IRIS_PEER_IPV4}'/$IRIS_PEER_IPV4}
    case "$line" in
      Environment=*) args+=(--env "$value") ;;
      AddHost=*) args+=(--add-host "$value") ;;
      Volume=*) args+=(--volume "$value") ;;
    esac
  done <"$conf" || return 1
  require_chatbotgo_writer_absent || return 1
  record_chatbotgo_state_cutover_pending || return 1
  podman "${args[@]}" --entrypoint /app/chat-bot "$CHATBOTGO_CANDIDATE_IMAGE_ID" --fresh-install 2>/dev/null || return 1
}

record_chatbotgo_state_cutover_pending() {
  local pending="$CHATBOTGO_STATE_DIR/state-cutover.pending"
  (umask 077; set -o noclobber; printf '%s\n' "$CHATBOTGO_CANDIDATE_IMAGE_ID" fresh >"$pending") || return 1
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

complete_chatbotgo_state_cutover() {
  local pending="$CHATBOTGO_STATE_DIR/state-cutover.pending"
  confirm_chatbotgo_cutover_hold || return 1
  if ! run_chatbotgo_state_init; then
    confirm_chatbotgo_cutover_hold || return 1
    if [[ -e $pending ]]; then
      echo '[chatbotgo-redeploy] SQLite 상태 초기화 결과를 확정하지 못했습니다. 상태 DB를 확인하기 전에는 재실행하지 마십시오.' >&2
    fi
    return 1
  fi
  confirm_chatbotgo_cutover_hold && require_chatbotgo_state_db || return 1
  rm -- "$pending" && sync -f "$CHATBOTGO_STATE_DIR"
}
