#!/usr/bin/env bash
# shellcheck disable=SC2154

source_run_id() { vcli info server | awk -F: '$1=="run_id" {sub(/\r$/, "", $2); print $2}'; }
cutover_row() { sql 'SELECT row_to_json(c) FROM public.chatbot_valkey_cutover c WHERE singleton'; }

seed_legacy_samples() {
  local now audit draw_key obs_key epoch
  epoch=$(date +%s)
  now=$(date -u -d "@$epoch" +%FT%TZ)
  nonce_ts=$((epoch * 1000))
  nonce_expiry_ms=$((nonce_ts + 600000))
  expiry_ms=$(((epoch + 3600) * 1000))
  draw_key='bot:draw:state:{81:43}:room-root:43'
  obs_key='bot:observed:image:v2:{records}:81:anchor:919'
  draw=$(jq -cn --arg at "$now" '{prompt:"fixture draw",image:{data:"AQID",mimeType:"image/png"},meta:{roomId:"81",userId:"43"},storedAt:$at}')
  observed=$(jq -cn --arg at "$now" '{sources:[{url:"https://fixture.invalid/image"}],meta:{roomId:"81",userId:"43",chatLogId:"919"},storedAt:$at}')
  audit=$(jq -cn --arg at "$now" '{action:"fixture-cutover",adminUserId:"42",createdAt:$at}')
  vcli set "$draw_key" "$draw" pxat "$expiry_ms" >/dev/null
  vcli hset bot:draw:state:index:bytes "$draw_key" "${#draw}" >/dev/null
  vcli zadd bot:draw:state:index:expiry "$expiry_ms" "$draw_key" >/dev/null
  vcli set bot:draw:state:index:ready 1 >/dev/null
  vcli set "$obs_key" "$observed" pxat "$expiry_ms" >/dev/null
  vcli zadd 'bot:observed:image:v2:{records}:index' "$nonce_ts" "$obs_key" >/dev/null
  vcli pexpireat 'bot:observed:image:v2:{records}:index' "$expiry_ms" >/dev/null
  vcli lpush chatbot:admin:audit "$audit" >/dev/null
  vcli set 'bot:guard:vio:{81/43}' 3 pxat "$expiry_ms" >/dev/null
  nonce_key=$(printf 'POST\n/webhook/iris\n%s\nc1-fixture-nonce' "$nonce_ts")
  nonce_digest=$(printf %s "$nonce_key" | sha256sum)
  nonce_digest=${nonce_digest%% *}
  vcli set "$nonce_key" 1 pxat "$nonce_expiry_ms" >/dev/null
  printf '%s\n' "$draw" "$observed" "$audit" "$nonce_expiry_ms" >"$evidence/source.samples"
}

verify_legacy_samples() {
  sql "SELECT convert_from(payload,'UTF8') FROM draw_image_context WHERE expires_at=to_timestamp($expiry_ms/1000); SELECT convert_from(payload,'UTF8') FROM observed_image_context WHERE expires_at=to_timestamp($expiry_ms/1000); SELECT convert_from(payload,'UTF8') FROM chatbot_admin_audit WHERE convert_from(payload,'UTF8')::jsonb->>'action'='fixture-cutover'; SELECT (extract(epoch FROM expires_at)*1000)::bigint FROM iris_nonce WHERE scope='chatbotgo' AND nonce_key='$nonce_digest'" >"$evidence/imported.samples"
  cmp "$evidence/source.samples" "$evidence/imported.samples"
  [[ $(sql "SELECT value FROM chatbot_abuse_state WHERE subject='81/43' AND kind='vio' AND expires_at=to_timestamp($expiry_ms/1000)") == 3 ]]
}

complete_cutover() {
  local source_id import_password digest target_id rc
  local -a command=(/work/bot --import-valkey-state)
  ledger >"$evidence/ledger.after"
  cutover_row >"$evidence/cutover.before.json"
  target_id=$(jq -er '.target_id | select(test("^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$"))' "$evidence/cutover.before.json")
  command+=("--target-id=$target_id")
  rc=0
  timeout 35 podman exec "${bot_env[@]}" "$pg" /work/bot >"$evidence/pending-writer-refusal.log" 2>&1 || rc=$?
  [[ $rc == 1 ]]
  grep -Fq 'Valkey state cutover is incomplete' "$evidence/pending-writer-refusal.log"
  if [[ -f $evidence/ledger.before ]]; then
    awk -F'|' '$1<"0055"' "$evidence/ledger.after" | cmp "$evidence/ledger.before" -
    awk -F'|' '$1>="0055"{print $1}' "$evidence/ledger.after" | cmp <(awk 'NR>1{print $2}' scripts/migrations/manifest.txt) -
    jq -e '.disposition=="pending_legacy" and .counts==null' "$evidence/cutover.before.json" >/dev/null
    if podman exec "${bot_env[@]}" "$pg" "${command[@]}" --fresh-install >"$evidence/legacy-fresh-refusal.log" 2>&1; then return 1; fi
    grep -Fq 'fresh initialization requires a newly created unclaimed database' "$evidence/legacy-fresh-refusal.log"
    seed_legacy_samples
    source_id=$(source_run_id)
    [[ $source_id =~ ^[0-9a-f]{40}$ && $(vcli exists chatbot:writer-guard) == 0 ]]
    import_password=$(openssl rand -hex 24)
    printf %s "$import_password" >"$work/import-password"
    digest=$(sha256sum "$work/import-password")
    vcli acl setuser chatbotgo-import on "#${digest%% *}" '~*' \
      +info +scan +exists +get +type +pexpiretime +strlen +llen +lrange +sscan +scard +hgetall +zrange +zscore +xrange \
      +auth +ping +hello +select '+client|setinfo' '+client|setname' '+client|info' '+acl|users' '+acl|whoami' '+acl|dryrun' '+command|info' +time +dbsize +watch +multi +exec >/dev/null
    if VALKEYCLI_AUTH=$import_password podman exec -e VALKEYCLI_AUTH "$vk" "${valkey_command[@]}" --user chatbotgo-import SET chatbot:writer-guard forbidden NX >"$evidence/import-write-refusal" 2>&1; then return 1; fi
    grep -Fq 'NOPERM' "$evidence/import-write-refusal"
    local -a import_env=("${bot_env[@]}" -e VALKEY_USERNAME=chatbotgo-import -e VALKEY_PASSWORD_FILE=/work/import-password)
    command+=("--source-run-id=$source_id")
    if podman exec "${import_env[@]}" -e VALKEY_PASSWORD_FILE=/work/valkey-password "$pg" "${command[@]}" >"$evidence/import-auth-refusal.log" 2>&1; then return 1; fi
    grep -Eq 'connect to cutover source failed|cannot verify source identity and persistence' "$evidence/import-auth-refusal.log"
    if podman exec "${import_env[@]}" "$pg" /work/bot --import-valkey-state "--target-id=$target_id" "--source-run-id=$(openssl rand -hex 20)" >"$evidence/import-id-refusal.log" 2>&1; then return 1; fi
    grep -Fq 'source is not the selected healthy persistent primary' "$evidence/import-id-refusal.log"
    vcli set chatbot:writer-guard c1-fence nx | grep -qx OK
    if podman exec "${import_env[@]}" "$pg" "${command[@]}" >"$evidence/guard-refusal.log" 2>&1; then return 1; fi
    grep -Fq 'old writer lease is present or cannot be checked' "$evidence/guard-refusal.log"
    [[ $(vcli get chatbot:writer-guard) == c1-fence && $(vcli del chatbot:writer-guard) == 1 ]]
    cutover_row | cmp "$evidence/cutover.before.json" -
    if podman exec "${import_env[@]}" "$pg" "${command[@]}" >"$evidence/writable-default-refusal.log" 2>&1; then return 1; fi
    grep -Fq 'source principals other than the importer can write' "$evidence/writable-default-refusal.log"
    cutover_row | cmp "$evidence/cutover.before.json" -
    vcli acl setuser default off resetpass resetkeys resetchannels -@all >/dev/null
    vk_user=chatbotgo-import vk_auth=$import_password
    if VALKEYCLI_AUTH=$vk_password podman exec -e VALKEYCLI_AUTH "$vk" "${valkey_command[@]}" SET chatbot:writer-guard c1-default NX >"$evidence/default-fenced" 2>&1; then return 1; fi
    grep -Eq 'WRONGPASS|NOAUTH' "$evidence/default-fenced"
    podman exec "${import_env[@]}" "$pg" /work/bot --verify-valkey-source "--source-run-id=$source_id" "--target-id=$target_id" >"$evidence/source-preflight.log" 2>&1
    podman exec "${import_env[@]}" "$pg" "${command[@]}" >"$evidence/cutover.log" 2>&1
    cutover_row >"$evidence/cutover.after.json"
    jq -e --arg id "$source_id" '.disposition=="imported" and .source_run_id==$id and .imported_at!=null and (.counts|.draw==1 and .observed==1 and .audit>=1 and .abuse>=1 and .nonce>=1)' "$evidence/cutover.after.json" >/dev/null
    verify_legacy_samples
    podman exec "${import_env[@]}" "$pg" /work/bot --verify-valkey-source "--source-run-id=$source_id" "--target-id=$target_id" >"$evidence/sealed-source.log" 2>&1
    if podman exec "${import_env[@]}" "$pg" "${command[@]}" >"$evidence/reimport-refusal.log" 2>&1; then return 1; fi
    grep -Fq 'cutover already recorded' "$evidence/reimport-refusal.log"
    cutover_row | cmp "$evidence/cutover.after.json" -
  else
    cut -d'|' -f1 "$evidence/ledger.after" | cmp <(awk '{print $2}' scripts/migrations/manifest.txt) -
    jq -e '.disposition=="pending_fresh" and .counts==null' "$evidence/cutover.before.json" >/dev/null
    podman exec "${bot_env[@]}" "$pg" "${command[@]}" --fresh-install >"$evidence/cutover.log" 2>&1
    cutover_row >"$evidence/cutover.after.json"
    jq -e '.disposition=="fresh" and .source_run_id==null and .imported_at!=null and .counts=={}' "$evidence/cutover.after.json" >/dev/null
  fi
}

replace_valkey() {
  local old_id old_password new_id deadline proof=${1:-$evidence}
  old_id=$(source_run_id)
  old_password=$vk_password
  podman rm -fv "$vk" >"$proof/removed-valkey.id"
  rm -f -- "$work/vk.cid"
  vk_password=$(openssl rand -hex 24)
  printf %s "$vk_password" >"$work/valkey-password"
  # shellcheck disable=SC2034
  vk_user=default vk_auth=$vk_password
  start_valkey no
  deadline=$((SECONDS+30))
  until vcli ping | grep -qx PONG; do (( SECONDS < deadline )) || return 1; sleep .25; done
  configure_cache_acl
  new_id=$(source_run_id)
  [[ $old_id =~ ^[0-9a-f]{40}$ && $new_id =~ ^[0-9a-f]{40}$ && $old_id != "$new_id" ]]
  vcli dbsize >"$proof/cold-dbsize"
  grep -qx 0 "$proof/cold-dbsize"
  printf '%s\n%s\n' "$old_id" "$new_id" >"$proof/valkey-generations"
  if VALKEYCLI_AUTH=$old_password podman exec -e VALKEYCLI_AUTH "$vk" "${valkey_command[@]}" SET chatbot:writer-guard c1-obsolete NX >"$proof/obsolete-writer-refusal" 2>&1; then return 1; fi
  grep -Eq 'WRONGPASS|NOAUTH' "$proof/obsolete-writer-refusal"
  [[ $(vcli exists chatbot:writer-guard) == 0 ]]
}

stop_writer() {
  local kind=$1 deadline
  podman exec "$pg" /work/wire "$kind-stop" >"$evidence/$kind.stop"
  deadline=$((SECONDS+60))
  until podman exec "$pg" sh -ec 'read -r pid ticks <"/work/$1.process"; test -d "/proc/$pid" || exit 0; read -r stat <"/proc/$pid/stat"; set -- ${stat##*) }; test "${20}" != "$ticks"' sh "$kind"; do
    (( SECONDS < deadline )) || return 1
    sleep .25
  done
}

cold_event() {
  drive_step "$(jq -cn --arg text "$1" --arg expect "$2" '{event:{threadId:"701",text:$text},expect:$expect}')"
}

session_readback() {
  podman exec -e "ADMIN_TOKEN=$admin" "$pg" /work/wire http GET '/admin/sessions?roomId=81&userId=42&threadId=701' '' >"$evidence/session.$1.json" 2>"$evidence/session.$1.status"
  grep -qx 'HTTP 200' "$evidence/session.$1.status"
}

pinned_session() {
  sql "SELECT session_id FROM session_metadata WHERE room_id='81' AND user_id='42' AND seq=1 AND pinned"
}

seed_conversation() {
  cold_event '!질문 C1-SEED-71 기억해 주세요' 'C1 고정 답변'
  cold_event '!세션 핀 1' '세션 [1]을 고정했습니다'
  session_readback before
  jq -e '.turnCount==2 and any(.turns[]; .role=="user" and (.contentPreview|contains("C1-SEED-71")))' "$evidence/session.before.json" >/dev/null
  pinned_session >"$evidence/pinned.before"
  grep -Exq '[0-9A-HJKMNP-TV-Z]{26}' "$evidence/pinned.before"
  sql "SELECT row_to_json(i) FROM iris_webhook_inbox i WHERE message_id='message:c1-journey-1'" >"$evidence/replay.before.json"
  jq -e '.status=="completed" and .attempts==1' "$evidence/replay.before.json" >/dev/null
}

continue_conversation() {
  local replies
  pinned_session | cmp "$evidence/pinned.before" -
  sql "SELECT m.session_id FROM session_metadata m JOIN session_catalog_index i USING(room_id,user_id,session_id) JOIN session_context_parts p USING(session_id) WHERE m.room_id='81' AND m.user_id='42' AND m.seq=1 AND m.pinned AND m.pin_expires_at IS NULL AND p.part='recent' AND p.expires_at IS NULL" | cmp "$evidence/pinned.before" -
  session_readback restored
  diff -u <(jq -S . "$evidence/session.before.json") <(jq -S . "$evidence/session.restored.json")
  replies=$(wc -l <"$work/replies.jsonl")
  post_webhook "$evidence/step-1/webhook.json" >"$evidence/replay.admission" 2>&1
  grep -Fq 'status=200 message_id=c1-journey-1' "$evidence/replay.admission"
  cold_event '!질문 C1-FOLLOW-83 이어서 답해 주세요' 'C1 고정 답변'
  sql "SELECT row_to_json(i) FROM iris_webhook_inbox i WHERE message_id='message:c1-journey-1'" | tee "$evidence/replay.after.json" | cmp "$evidence/replay.before.json" -
  tail -n "+$((replies+1))" "$work/replies.jsonl" >"$evidence/replay-and-followup.replies"
  jq -es --slurpfile seed "$evidence/step-1/replies.jsonl" '
    ($seed|map(.request.clientRequestId)) as $old |
    length>0 and all(.[]; .request.clientRequestId as $id | ($id|type)=="string" and ($old|index($id))==null)
    and ([.[] | select(.request.data|contains("C1 고정 답변"))]|length)==1' "$evidence/replay-and-followup.replies" >/dev/null
  [[ $(grep -c '^generation ' "$work/provider.log") == 2 ]]
  grep -qx 'generation seed=true followup=true' "$work/provider.log"
  session_readback continued
  jq -e '.turnCount==4 and any(.turns[]; .role=="user" and (.contentPreview|contains("C1-FOLLOW-83")))' "$evidence/session.continued.json" >/dev/null
  cutover_row | cmp "$evidence/cutover.after.json" -
  pinned_session | cmp "$evidence/pinned.before" -
}
