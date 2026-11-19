#!/usr/bin/env bash
set -euo pipefail

usage() {
  cat <<'USAGE'
Usage: scripts/verify/chatbotgo-runtime.sh [--released-db] preference
       scripts/verify/chatbotgo-runtime.sh message 'CHAT COMMAND' 'EXPECTED REPLY SUBSTRING'
       scripts/verify/chatbotgo-runtime.sh scenario < synthetic-events.jsonl
       scripts/verify/chatbotgo-runtime.sh api GET|POST /local-route 'BODY' STATUS 'EXPECTED SUBSTRING'
       scripts/verify/chatbotgo-runtime.sh --help

--released-db initializes the owned DB with the local v12.0.1 migrator first.
Without it only the newly built migrator is used; every mode starts a new DB.
Build bot and migrator, launch owned PostgreSQL/Valkey on an internal bridge,
check admin status, drive a signed H3 webhook, compare reply and inbox read-back,
remove the containers and print the private evidence directory. preference also
checks that thread replies were disabled for user 42, not merely acknowledged.
message uses one DirectChat message from 42 in room 81, without attachments.
scenario takes one JSON object per line: {"event":{"text":"!내아이디"},"expect":"42"}.
Event fields override the synthetic DirectChat defaults (messageId is assigned).
Use "expect":null to require silence up to completion of this inbox item.
No dotenv, production services or published host ports. Fixed OpenAI response;
Iris serves readiness, epoch, empty history/stats and reply acceptance. Requires local gate
images, Podman, Go, openssl and jq. Run from a checkout with dependencies cached.
USAGE
}

released_db=0
if [[ ${1:-} == --released-db ]]; then released_db=1; shift; fi
case ${1:-} in
  --help|-h) usage; exit 0 ;;
  preference) [[ $# == 1 ]] || { usage >&2; exit 2; }; text='!질문 쓰레드 끄기'; expected='질문 답장을 이제 채팅방 루트로 보냅니다.' ;;
  message) [[ $# == 3 && -n $2 && -n $3 ]] || { usage >&2; exit 2; }; text=$2; expected=$3 ;;
  scenario) [[ $# == 1 ]] || { usage >&2; exit 2; } ;;
  api) [[ $# == 6 && ( $2 == GET || $2 == POST ) && $3 == /* && $5 =~ ^[1-5][0-9][0-9]$ && -n $6 ]] || { usage >&2; exit 2; } ;;
  *) usage >&2; exit 2 ;;
esac
mode=$1
cd "$(dirname "$0")/../.."
umask 077
evidence=$(mktemp -d /tmp/c1-chatbotgo-evidence.XXXXXXXX)
work=$(mktemp -d /tmp/c1-chatbotgo-work.XXXXXXXX)
prefix="c1-chatbotgo-$(openssl rand -hex 10)"
network=''
pg_image='docker.io/library/postgres:18.6-alpine@sha256:77f585114c32fbca283dc835b0596f4e52b51b4c6662d7810b2f4084f60a1873'
vk_image='docker.io/valkey/valkey:9.1.3-alpine3.24@sha256:bf09d58e96d6b4524a15396b65b242bbe18beebbcc15a04d8ee75ddac62fae0b'
cleanup() {
  local rc=$? cleanup_rc=0 id kind file
  trap - EXIT INT TERM
  set +e
  for file in bot.log iris.log replies.jsonl provider.log; do
    if [[ -f $work/$file ]]; then cp "$work/$file" "$evidence/" || cleanup_rc=1; fi
  done
  for kind in vk pg; do
    if [[ -s $work/$kind.cid ]]; then
      id=$(cat "$work/$kind.cid")
      podman rm -f -v "$id" >>"$evidence/cleanup.log" 2>&1 || cleanup_rc=1
    fi
  done
  if [[ -n $network ]]; then podman network rm "$network" >>"$evidence/cleanup.log" 2>&1 || cleanup_rc=1; fi
  rm -rf -- "$work" || cleanup_rc=1
  printf 'drive=%d\ncleanup=%d\n' "$rc" "$cleanup_rc" >"$evidence/exit-codes.txt"
  printf '%s\n' "$evidence"
  if (( rc != 0 )); then exit "$rc"; fi
  exit "$cleanup_rc"
}
trap cleanup EXIT
trap 'exit 130' INT
trap 'exit 143' TERM
exec 2> >(tee "$evidence/stderr.log" >&2)

build() {
  GOMAXPROCS=2 CGO_ENABLED=0 GOPROXY=off go build -p 2 -mod=readonly -o "$work/$1" "$2"
}
build bot ./cmd/bot
build migrate ./cmd/db-migrate
build wire ./scripts/verify/wire
build webhook scripts/http3-webhook-smoke.go
sha256sum "$work/bot" "$work/migrate" >"$evidence/binaries.sha256"
go version -m "$work/bot" >"$evidence/build.txt"
cp -R configs "$work/"
cp internal/config/testdata/stack-worker-profile.json "$work/profile.json"
cp scripts/init-db/01-init-chatbot-roles.sh "$work/init-roles.sh"
openssl req -x509 -newkey rsa:2048 -nodes -days 1 -subj /CN=c1-fixture -addext 'subjectAltName=IP:127.0.0.1,DNS:api.openai.com' -keyout "$work/key.pem" -out "$work/cert.pem" >"$evidence/cert.log" 2>&1
admin=$(openssl rand -hex 32)
printf %s "$admin" >"$work/admin.token"
password=$(openssl rand -hex 18)
sign=$(openssl rand -hex 32)
network=$(podman network create --internal --disable-dns --driver bridge "$prefix")
podman run --pull=never --http-proxy=false -d --name "$prefix-pg" --cidfile "$work/pg.cid" --network "$network" --add-host api.openai.com:127.0.0.1 --dns none --tmpfs /var/lib/postgresql \
  -v "$work:/work:Z" -e PGDATA=/var/lib/postgresql/pgdata -e POSTGRES_USER=postgres -e POSTGRES_DB=chatbot -e "POSTGRES_PASSWORD=$(openssl rand -hex 20)" \
  -e 'POSTGRES_INITDB_ARGS=--data-checksums --locale-provider=builtin --builtin-locale=C.UTF-8 --encoding=UTF8' \
  "$pg_image" postgres -c listen_addresses=127.0.0.1 >"$evidence/pg.id"
pg=$(cat "$work/pg.cid")
podman run --pull=never --http-proxy=false -d --name "$prefix-vk" --cidfile "$work/vk.cid" --network "container:$pg" "$vk_image" valkey-server --bind 127.0.0.1 >"$evidence/vk.id"
vk=$(cat "$work/vk.cid")
deadline=$((SECONDS+60))
until podman exec "$pg" pg_isready -q -h 127.0.0.1 && podman exec "$vk" valkey-cli ping | grep -qx PONG; do
  if (( SECONDS >= deadline )); then echo 'Disposable dependencies not ready' >&2; exit 1; fi
  sleep 0.25
done
sql() { podman exec "$pg" psql -XqAt -v ON_ERROR_STOP=1 -U postgres -d chatbot -c "$1"; }
owner=$(openssl rand -hex 12)
sql "ALTER DATABASE chatbot SET c1.owner = '$owner'"
podman exec -e "CHATBOT_DB_PASSWORD=$password" -e "CHATBOT_DB_MIGRATOR_PASSWORD=$password" -e "POSTGRES_EXPORTER_PASSWORD=$(openssl rand -hex 18)" "$pg" sh /work/init-roles.sh >"$evidence/roles.log" 2>&1
migration_url="postgres://chatbot_migrator:$password@127.0.0.1:5432/chatbot?sslmode=disable"
if (( released_db )); then
  released_image=3e1128c3538d5fc6d136e3e926aba3cfcb867245fef99b1e51d90567928bbce2
  podman run --rm --pull=never --http-proxy=false --network "container:$pg" --entrypoint /app/db-migrate \
    -e "DATABASE_MIGRATION_URL=$migration_url" "$released_image" >"$evidence/released-migration.log" 2>&1
fi
podman exec -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e "DATABASE_MIGRATION_URL=$migration_url" "$pg" /work/migrate >"$evidence/migration.log" 2>&1
podman exec -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e "DATABASE_MIGRATION_URL=$migration_url" "$pg" /work/migrate --verify >"$evidence/schema-verify.log" 2>&1
podman exec -d "$pg" sh -c 'exec /work/wire iris >/work/replies.jsonl 2>/work/iris.log' >"$evidence/iris-exec.id"
podman exec -d "$pg" sh -c 'exec /work/wire provider >/work/provider.log 2>&1' >"$evidence/provider-exec.id"
bot_env=(--workdir /work -e STACK_WORKER_PROFILE_FILE=/work/profile.json -e LOG_DIR=/tmp/bot-logs -e VALKEY_URL=redis://127.0.0.1:6379/0
  -e "DATABASE_URL=postgres://chatbot_runtime:$password@127.0.0.1:5432/chatbot?sslmode=disable" -e CHAT_PROVIDER=openai -e CHAT_MODEL=gpt-5.6-terra
  -e "OPENAI_API_KEY=$(openssl rand -hex 20)" -e SSL_CERT_FILE=/work/cert.pem -e WEB_SEARCH_MODE=disabled -e IRIS_BASE_URL=https://127.0.0.1:3001
  -e IRIS_TRANSPORT=h3 -e IRIS_H3_CA_FILE=/work/cert.pem -e "IRIS_WEBHOOK_TOKEN=$sign" -e "IRIS_BOT_TOKEN=$(openssl rand -hex 32)"
  -e CHATBOTGO_H3_ADDR=127.0.0.1:31001 -e CHATBOTGO_H3_CERT_FILE=/work/cert.pem -e CHATBOTGO_H3_KEY_FILE=/work/key.pem
  -e HANGANG_API_URL=https://127.0.0.1/hangang -e IMAGE_QUOTA_DAILY=5
  -e MENTION_INBOX_RECENT_WINDOW=1ms
  -e ADMIN_ENABLED=true -e ADMIN_TOKEN_FILE=/work/admin.token -e ADMIN_USER_IDS=42 -e ADMIN_ROOM_IDS=81 -e GOMAXPROCS=2)
deadline=$((SECONDS+10))
until podman exec "$pg" awk '$2=="0100007F:01BB" && $4=="0A" {ready=1} END {exit !ready}' /proc/net/tcp; do
  if (( SECONDS >= deadline )); then echo 'TLS provider fixture did not bind' >&2; exit 1; fi
  sleep 0.1
done
podman exec "${bot_env[@]}" "$pg" /work/bot --check-ai-providers >"$evidence/provider-check.json" 2>"$evidence/preflight.log"
podman exec -d "${bot_env[@]}" "$pg" sh -c 'exec /work/bot >/work/bot.log 2>&1' >"$evidence/bot-exec.id"
printf 'GET /admin/status\nX-Admin-User-Id: 42\n' >"$evidence/doctor-request.txt"
deadline=$((SECONDS+35))
until podman exec -e "ADMIN_TOKEN=$admin" "$pg" /work/wire http GET /admin/status '' >"$evidence/doctor.json" 2>"$evidence/doctor.err" && grep -qx 'HTTP 200' "$evidence/doctor.err" && jq -e '.status=="ready" and .adminUserId=="42" and .adminRole=="admin" and .runtime.stackWorkerProfile.profileId=="chatbotgo-test"' "$evidence/doctor.json" >/dev/null; do
  if (( SECONDS >= deadline )); then echo 'Authenticated admin/status did not become ready' >&2; exit 1; fi
  sleep 0.25
done
[[ $(sql 'SHOW c1.owner') == "$owner" ]]
printf 'network=%s\npg=%s\nvalkey=%s\nsentinel=%s\n' "$network" "$pg" "$vk" "$owner" >"$evidence/identity.txt"
if [[ $mode == api ]]; then
  printf '%s %s\n%s\n' "$2" "$3" "$4" >"$evidence/api-request.txt"
  printf '%s\n%s\n' "$5" "$6" >"$evidence/api-expected.txt"
  podman exec -e "ADMIN_TOKEN=$admin" "$pg" /work/wire http "$2" "$3" "$4" >"$evidence/api-response.txt" 2>"$evidence/api-status.txt"
  grep -qx "HTTP $5" "$evidence/api-status.txt"
  grep -Fq -- "$6" "$evidence/api-response.txt"
  exit 0
fi
if [[ $mode == scenario ]]; then
  jq -ces 'if length>0 and all(.[]; (.event|type)=="object" and has("expect") and (.expect==null or ((.expect|type)=="string" and (.expect|length)>0))) then .[] else error("expected event and nonempty expected reply or null") end' >"$evidence/scenario.jsonl"
else
  jq -cn --arg text "$text" --arg expected "$expected" '{event:{text:$text},expect:$expected}' >"$evidence/scenario.jsonl"
fi
step=0
while IFS= read -r spec; do
  step=$((step+1))
  dir="$evidence/step-$step"
  mkdir "$dir"
  id="c1-journey-$step"
  jq -c --arg id "$id" --arg log "$((910+step))" '{route:"chatbotgo",room:"81",userId:"42",chatLogId:$log,roomType:"DirectChat",type:"1",sender:"검증"} + .event + {messageId:$id}' <<<"$spec" >"$dir/webhook.json"
  jq '.expect' <<<"$spec" >"$dir/expected.json"
  lines=$(wc -l <"$work/replies.jsonl")
  podman exec -i -e "IRIS_WEBHOOK_TOKEN=$sign" "$pg" /work/webhook -url https://127.0.0.1:31001/webhook/iris -ca /work/cert.pem <"$dir/webhook.json" >"$dir/admission.txt" 2>&1
  grep -q 'status=200 ' "$dir/admission.txt"
  deadline=$((SECONDS+35))
  while :; do
    sql "SELECT status, attempts, payload, terminal_reason FROM iris_webhook_inbox WHERE message_id='message:$id'" >"$dir/inbox.txt"
    if grep -q '^completed|' "$dir/inbox.txt"; then break; fi
    if grep -q '^manual_review|' "$dir/inbox.txt" || (( SECONDS >= deadline )); then echo "Step $step: expected a completed inbox receipt" >&2; exit 1; fi
    sleep 0.25
  done
  tail -n "+$((lines+1))" "$work/replies.jsonl" >"$dir/replies.jsonl"
  jq -es --slurpfile want "$dir/expected.json" --slurpfile event "$dir/webhook.json" '
    if $want[0]==null then length==0 else
      any(.[]; .request.room==$event[0].room and (.request.data|contains($want[0])) and .response.delivery=="handoff_completed")
    end' "$dir/replies.jsonl" >/dev/null || { echo "Step $step: Iris replies did not match $(cat "$dir/expected.json")" >&2; exit 1; }
done <"$evidence/scenario.jsonl"
if [[ $mode == preference ]]; then
  sql "SELECT user_id, thread_replies_enabled FROM user_preferences ORDER BY user_id" >"$evidence/preferences.txt"
  [[ $(cat "$evidence/preferences.txt") == '42|f' ]] || { echo "Expected preferences 42|f, observed $(cat "$evidence/preferences.txt")" >&2; exit 1; }
fi
