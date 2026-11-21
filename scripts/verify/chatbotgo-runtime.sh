#!/usr/bin/env bash
set -euo pipefail

usage() {
  cat <<'USAGE'
Usage: scripts/verify/chatbotgo-runtime.sh [--released-db] preference
       scripts/verify/chatbotgo-runtime.sh --installed-app sha256:IMAGE preference
       scripts/verify/chatbotgo-runtime.sh --installed-app sha256:IMAGE missing-db-default|trust-migrator|trust-pooler|trust-backend
       scripts/verify/chatbotgo-runtime.sh message 'CHAT COMMAND' 'EXPECTED REPLY SUBSTRING'
       scripts/verify/chatbotgo-runtime.sh scenario < synthetic-events.jsonl
       scripts/verify/chatbotgo-runtime.sh api GET|POST /local-route 'BODY' STATUS 'EXPECTED SUBSTRING'
       scripts/verify/chatbotgo-runtime.sh --help

--released-db initializes the owned DB with the local v12.0.1 migrator first.
--installed-app uses the v12.1.0 and candidate OCI binaries, the existing ledger,
and the candidate's read-only verifier on both sides of the old writer stop.
missing-db-default injects the missing 0046 default only in the owned disposable DB
and checks that refusal leaves the incumbent ready without repairing the database.
The trust modes isolate HBA trust on one leg and require the candidate to reject it.
Installed mode requires PGBOUNCER_TEST_IMAGE naming the native local 1.26.1-guc1 image.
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
installed_image=''
if [[ ${1:-} == --installed-app ]]; then
  [[ $released_db == 0 && ${2:-} =~ ^sha256:[0-9a-f]{64}$ ]] || { usage >&2; exit 2; }
  installed_image=$2
  export GOWORK=off GOTOOLCHAIN=local
  shift 2
fi
case ${1:-} in
  --help|-h) usage; exit 0 ;;
  missing-db-default|trust-migrator|trust-pooler|trust-backend) [[ $# == 1 && -n $installed_image ]] || { usage >&2; exit 2; } ;;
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
pg_image='docker.io/library/postgres:19.0-alpine@sha256:8b0ff4cdf221f0c53d7fcda681d3b461be725c492cd881c5ec9c0ad25023f188'
vk_image='docker.io/valkey/valkey:9.1.3-alpine3.24@sha256:bf09d58e96d6b4524a15396b65b242bbe18beebbcc15a04d8ee75ddac62fae0b'
cleanup() {
  local rc=$? cleanup_rc=0 id kind file
  trap - EXIT INT TERM
  set +e
  for file in bot.log iris.log replies.jsonl provider.log; do
    if [[ -f $work/$file ]]; then cp "$work/$file" "$evidence/" || cleanup_rc=1; fi
  done
  for kind in candidate incumbent pooler vk pg; do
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

dependency_refusal() (
  set +e
  local kind id state
  for kind do
    id=$(<"$work/$kind.cid")
    [[ $id =~ ^[0-9a-f]{64}$ ]] || continue
    state=$(timeout -k 1 3 podman inspect --format '{{.State.Status}} {{.State.ExitCode}} {{.State.OOMKilled}}' "$id" 2>/dev/null)
    [[ $state =~ ^[a-z]+[[:space:]][0-9]+[[:space:]](true|false)$ ]] || state=unknown
    printf '%s state=%s\n' "$kind" "$state"
    timeout -k 1 3 podman logs --tail 64 "$id" 2>&1 | head -c 65536 |
      awk -v kind="$kind" '
        /evdns_base_new failed/{reason["dns-init"]=1}
        /[Pp]ermission denied/{reason["permission-denied"]=1}
        /[Aa]ddress already in use|[Cc]annot bind/{reason["bind"]=1}
        /[Aa]uthentication failed|[Ll]ogin failed/{reason["authentication"]=1}
        /[Cc]ertificate verify failed|TLS handshake failed/{reason["tls"]=1}
        /[Ii]nvalid configuration|[Cc]annot load config/{reason["configuration"]=1}
        END{if (!length(reason)) print kind " log-reason=unclassified"; for (r in reason) print kind " log-reason=" r}'
    if (( PIPESTATUS[0] != 0 )); then printf '%s log-sample=incomplete\n' "$kind"; fi
  done >"$evidence/dependency-refusal.txt"
)

build() {
  GOMAXPROCS=2 CGO_ENABLED=0 GOPROXY=off go build -p 2 -mod=readonly -o "$work/$1" "$2"
}
if [[ -n $installed_image ]]; then
  [[ -z ${CONTAINER_HOST:-}${CONTAINER_CONNECTION:-} && $(podman --remote=false info --format '{{.Host.Security.Rootless}}') == true ]]
  pool_image=$(podman --remote=false image inspect --format '{{.Id}}' "${PGBOUNCER_TEST_IMAGE:?native local PgBouncer test image required}")
  case $(uname -m) in x86_64) arch=amd64 ;; aarch64) arch=arm64 ;; *) exit 1 ;; esac
  [[ $(podman image inspect --format '{{.Os}}/{{.Architecture}} {{index .Labels "org.opencontainers.image.title"}} {{index .Labels "org.opencontainers.image.version"}} {{index .Labels "org.opencontainers.image.source"}}' "$pool_image") == "linux/$arch iris-stack-pgbouncer 1.26.1-guc1 https://github.com/park285/hololive-bot" ]]
  released_revision=5198afdfaedfe3995d6fec04aa4498a1db75dc6a
  released_image=sha256:d8a50c0ce42bfa0930b8c9e77dfd64cc3417a02c22366fa5ba948e437c3a6783
  . scripts/lib/chatbotgo-build-metadata.sh
  configure_chatbotgo_build_metadata "$PWD"
  for kind in incumbent candidate; do
    if [[ $kind == incumbent ]]; then image=$released_image; rev=$released_revision; version=12.1.0
    else image=$installed_image; rev=$REVISION; version=$VERSION; fi
    [[ $(podman image inspect --format '{{.Id}} {{index .Labels "org.opencontainers.image.revision"}} {{index .Labels "org.opencontainers.image.version"}}' "$image") == "${image#sha256:} $rev $version" ]]
    podman create --pull=never --network none --cidfile "$work/$kind.cid" "$image" >"$evidence/$kind.container"
    for binary in chat-bot db-migrate; do podman cp "$(<"$work/$kind.cid"):/app/$binary" "$work/$kind-$binary"; done
    printf '%s %s %s\n' "$image" "$rev" "$version" >"$evidence/$kind.identity"
  done
  incumbent=/work/incumbent-chat-bot
  if [[ $arch == amd64 ]]; then
    binfmt=/proc/sys/fs/binfmt_misc/qemu-aarch64
    [[ $(head -n1 "$binfmt") == enabled ]]
    interpreter=$(awk '$1=="interpreter"{print $2}' "$binfmt")
    flags=$(awk '$1=="flags:"{print $2}' "$binfmt")
    [[ $interpreter == /* && -f $interpreter && -x $interpreter && $flags =~ ^[POCF]*$ ]]
    stat -Lc '%d %i' "$interpreter" >"$work/incumbent.executable"
    printf '%s\0' "$interpreter" "$incumbent" >"$work/incumbent.argv"
    if [[ $flags == *P* ]]; then printf '%s\0' "$incumbent" >>"$work/incumbent.argv"; fi
  else
    stat -Lc '%d %i' "$work/incumbent-chat-bot" >"$work/incumbent.executable"
    printf '%s\0' "$incumbent" >"$work/incumbent.argv"
  fi
  mv "$work/candidate-chat-bot" "$work/bot"
  mv "$work/candidate-db-migrate" "$work/migrate"
else
  build bot ./cmd/bot
  build migrate ./cmd/db-migrate
fi
build wire ./scripts/verify/wire
build webhook scripts/http3-webhook-smoke.go
sha256sum "$work/bot" "$work/migrate" >"$evidence/binaries.sha256"
go version -m "$work/bot" >"$evidence/build.txt"
cp -R configs "$work/"
cp internal/config/testdata/stack-worker-profile.json "$work/profile.json"
cp scripts/init-db/01-init-chatbot-roles.sh "$work/init-roles.sh"
pg_command=(postgres -c listen_addresses=127.0.0.1)
if [[ -n $installed_image ]]; then
  git show "$released_revision:scripts/init-db/01-init-chatbot-roles.sh" >"$work/init-roles.sh"
  migrate_auth=scram-sha-256 backend_auth=scram-sha-256
  if [[ $mode == trust-migrator ]]; then migrate_auth=trust; fi
  if [[ $mode == trust-backend ]]; then backend_auth=trust; fi
  printf 'local all all trust\nhostssl chatbot chatbot_migrator 127.0.0.1/32 %s\nhostssl chatbot chatbot_runtime 127.0.0.1/32 %s\nhost all all all reject\n' "$migrate_auth" "$backend_auth" >"$work/pg_hba.conf"
  pg_command=(sh -ec 'install -m 0600 -o postgres /work/key.pem /tmp/server.key; install -m 0644 /work/cert.pem /tmp/server.crt; install -m 0644 /work/pg_hba.conf /tmp/fixture-hba.conf; exec docker-entrypoint.sh postgres -c listen_addresses=127.0.0.1 -c hba_file=/tmp/fixture-hba.conf -c ssl=on -c ssl_cert_file=/tmp/server.crt -c ssl_key_file=/tmp/server.key')
fi
openssl req -x509 -newkey rsa:2048 -nodes -days 1 -subj /CN=c1-fixture -addext 'subjectAltName=IP:127.0.0.1,DNS:api.openai.com,DNS:postgres,DNS:chatbotgo-pgbouncer' -keyout "$work/key.pem" -out "$work/cert.pem" >"$evidence/cert.log" 2>&1
if [[ -n $installed_image ]]; then
  openssl req -x509 -newkey rsa:2048 -nodes -days 1 -subj /CN=c1-untrusted -keyout "$work/untrusted.key" -out "$work/untrusted.pem" >/dev/null 2>&1
fi
admin=$(openssl rand -hex 32)
printf %s "$admin" >"$work/admin.token"
password=$(openssl rand -hex 18)
migrator_password=$(openssl rand -hex 18)
sign=$(openssl rand -hex 32)
network=$(podman network create --internal --disable-dns --driver bridge "$prefix")
network_id=$(podman network inspect --format '{{.ID}}' "$network")
[[ $network_id =~ ^[0-9a-f]{64}$ ]]
network=$network_id
podman run --pull=never --http-proxy=false -d --name "$prefix-pg" --cidfile "$work/pg.cid" --network "$network" --add-host api.openai.com:127.0.0.1 --add-host postgres:127.0.0.1 --add-host chatbotgo-pgbouncer:127.0.0.1 --dns 127.0.0.1 --dns-search . --tmpfs /var/lib/postgresql \
  -v "$work:/work:Z" -e PGDATA=/var/lib/postgresql/pgdata -e POSTGRES_USER=postgres -e POSTGRES_DB=chatbot -e "POSTGRES_PASSWORD=$(openssl rand -hex 20)" \
  -e 'POSTGRES_INITDB_ARGS=--auth-host=scram-sha-256 --data-checksums --locale-provider=builtin --builtin-locale=C.UTF-8 --encoding=UTF8' \
  "$pg_image" "${pg_command[@]}" >"$evidence/pg.id"
pg=$(cat "$work/pg.cid")
podman run --pull=never --http-proxy=false -d --name "$prefix-vk" --cidfile "$work/vk.cid" --network "container:$pg" "$vk_image" valkey-server --bind 127.0.0.1 >"$evidence/vk.id"
vk=$(cat "$work/vk.cid")
deadline=$((SECONDS+60))
until podman exec "$pg" pg_isready -q -h 127.0.0.1 && podman exec "$vk" valkey-cli ping | grep -qx PONG; do
  if (( SECONDS >= deadline )); then dependency_refusal pg vk; echo 'Disposable dependencies not ready' >&2; exit 1; fi
  sleep 0.25
done
sql() { podman exec "$pg" psql -XqAt -v ON_ERROR_STOP=1 -U postgres -d chatbot -c "$1"; }
owner=$(openssl rand -hex 12)
sql "ALTER DATABASE chatbot SET c1.owner = '$owner'"
CHATBOT_DB_PASSWORD=$password CHATBOT_DB_MIGRATOR_PASSWORD=$migrator_password POSTGRES_EXPORTER_PASSWORD=$(openssl rand -hex 18) \
  podman exec -e CHATBOT_DB_PASSWORD -e CHATBOT_DB_MIGRATOR_PASSWORD -e POSTGRES_EXPORTER_PASSWORD "$pg" sh /work/init-roles.sh >"$evidence/roles.log" 2>&1
migration_url="postgres://chatbot_migrator:$migrator_password@127.0.0.1:5432/chatbot?sslmode=disable"
runtime_url="postgres://chatbot_runtime:$password@127.0.0.1:5432/chatbot?sslmode=disable"
if (( released_db )); then
  released_image=3e1128c3538d5fc6d136e3e926aba3cfcb867245fef99b1e51d90567928bbce2
  podman run --rm --pull=never --http-proxy=false --network "container:$pg" --entrypoint /app/db-migrate \
    -e "DATABASE_MIGRATION_URL=$migration_url" "$released_image" >"$evidence/released-migration.log" 2>&1
fi
if [[ -n $installed_image ]]; then
  migration_url="postgres://chatbot_migrator:$migrator_password@postgres:5432/chatbot?sslmode=verify-full&sslrootcert=/work/cert.pem"
  runtime_url="postgres://chatbot_runtime:$password@chatbotgo-pgbouncer:6432/chatbot?sslmode=verify-full&sslrootcert=/work/cert.pem"
  DATABASE_MIGRATION_URL=$migration_url podman exec -e DATABASE_MIGRATION_URL "$pg" /work/incumbent-db-migrate >"$evidence/released-migration.log" 2>&1
  mkdir "$work/pooler"
  cp -- "$work"/{key,cert}.pem "$work/pooler/"
  printf '"chatbot_runtime" "%s"\n' "$password" >"$work/pooler/users.txt"
  frontend_auth=scram-sha-256
  if [[ $mode == trust-pooler ]]; then frontend_auth=trust; fi
  printf 'hostssl chatbot chatbot_runtime 127.0.0.1/32 %s\nhost all all 0.0.0.0/0 reject\n' "$frontend_auth" >"$work/pooler/hba.conf"
  cat >"$work/pooler/pgbouncer.ini" <<'EOF'
[databases]
chatbot = host=127.0.0.1 port=5432 dbname=chatbot
[pgbouncer]
listen_addr = 127.0.0.1
listen_port = 6432
unix_socket_dir = /tmp
auth_type = hba
auth_hba_file = /pooler/hba.conf
auth_file = /pooler/users.txt
pool_mode = transaction
track_extra_parameters = statement_timeout,idle_in_transaction_session_timeout,lock_timeout
client_tls_sslmode = require
client_tls_cert_file = /pooler/cert.pem
client_tls_key_file = /pooler/key.pem
server_tls_sslmode = verify-full
server_tls_ca_file = /pooler/cert.pem
EOF
  printf 'nameserver 127.0.0.1\noptions timeout:1 attempts:1\n' >"$work/pooler/resolv.conf"
  chmod 0755 "$work/pooler"
  chmod 0644 "$work/pooler"/{cert.pem,pgbouncer.ini,hba.conf,resolv.conf}
  podman unshare chown 10001:10001 "$work/pooler"/{key.pem,users.txt}
  podman run --pull=never --http-proxy=false -d --name "$prefix-pooler" --cidfile "$work/pooler.cid" --network "container:$pg" \
    -v "$work/pooler:/pooler:ro,Z" -v "$work/pooler/resolv.conf:/etc/resolv.conf:ro,Z" "$pool_image" /pooler/pgbouncer.ini >"$evidence/pooler.id"
  deadline=$((SECONDS+20))
  until podman exec "$pg" pg_isready -q -h chatbotgo-pgbouncer -p 6432 -U chatbot_runtime -d chatbot; do
    if (( SECONDS >= deadline )); then dependency_refusal pg pooler; echo 'Disposable pooler not ready' >&2; exit 1; fi
    sleep 0.25
  done
else
  podman exec -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e "DATABASE_MIGRATION_URL=$migration_url" "$pg" /work/migrate >"$evidence/migration.log" 2>&1
  podman exec -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e "DATABASE_MIGRATION_URL=$migration_url" "$pg" /work/migrate --verify >"$evidence/schema-verify.log" 2>&1
fi
podman exec -d "$pg" sh -c 'exec /work/wire iris >/work/replies.jsonl 2>/work/iris.log' >"$evidence/iris-exec.id"
podman exec -d "$pg" sh -c 'exec /work/wire provider >/work/provider.log 2>&1' >"$evidence/provider-exec.id"
printf 'DATABASE_URL=%s\n' "$runtime_url" >"$work/runtime.env"
bot_env=(--workdir /work -e STACK_WORKER_PROFILE_FILE=/work/profile.json -e LOG_DIR=/tmp/bot-logs -e VALKEY_URL=redis://127.0.0.1:6379/0
  --env-file "$work/runtime.env" -e CHAT_PROVIDER=openai -e CHAT_MODEL=gpt-5.6-terra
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
if [[ -n $installed_image ]]; then
  ledger() { sql 'SELECT filename, applied_at FROM public.schema_migrations ORDER BY filename COLLATE "C"'; }
  head_probe() {
    printf %s "$1" | DATABASE_MIGRATION_URL=${2:-$migration_url} podman exec -i \
      -e DB_MIGRATE_VERIFY_INSTALLED=1 -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e DATABASE_MIGRATION_URL "$pg" /work/migrate --verify
  }
  runtime_probe() {
    DATABASE_URL=$1 podman exec -e DATABASE_URL "$pg" /work/migrate --verify-installed-runtime
  }
  witness() {
    PGPASSWORD=$2 podman exec -e PGPASSWORD -e PGSSLMODE=verify-full -e PGSSLROOTCERT=/work/cert.pem "$pg" \
      psql -XqAtw -h "$3" -p "$4" -U "$1" -d chatbot -c "SELECT current_user || '|' || COALESCE(SYSTEM_USER, 'trust')"
  }
  ledger >"$evidence/ledger.before"
  [[ $(wc -l <"$evidence/ledger.before") == 52 ]]
  podman exec -d "${bot_env[@]}" "$pg" sh -ec 'read -r stat </proc/$$/stat; set -- ${stat##*) }; printf "%s %s\n" "$$" "${20}" >/work/incumbent.process; exec /work/incumbent-chat-bot >/work/incumbent.log 2>&1'
  deadline=$((SECONDS+60))
  until podman exec -e "ADMIN_TOKEN=$admin" "$pg" /work/wire http GET /admin/status '' >"$evidence/incumbent.ready" 2>/dev/null && jq -e '.status=="ready" and .runtime.stackWorkerProfile.profileId=="chatbotgo-test"' "$evidence/incumbent.ready" >/dev/null; do
    (( SECONDS < deadline )) || exit 1
    sleep 0.25
  done
  podman exec "$pg" /work/wire incumbent-identity >"$evidence/incumbent.process-before"
  case $mode in
    missing-db-default)
      [[ $(sql 'SHOW c1.owner') == "$owner" ]]
      sql 'ALTER DATABASE chatbot RESET idle_in_transaction_session_timeout'
      if head_probe "$migration_url" >"$evidence/schema-refusal.log" 2>&1; then exit 1; fi
      grep -Fq 'database idle_in_transaction_session_timeout' "$evidence/schema-refusal.log" ;;
    trust-migrator)
      [[ $(witness chatbot_migrator wrong postgres 5432) == 'chatbot_migrator|trust' ]]
      if head_probe "$migration_url" >"$evidence/schema-refusal.log" 2>&1; then exit 1; fi
      grep -Fq 'installed migration TLS/SCRAM connection rejected' "$evidence/schema-refusal.log" ;;
    trust-pooler)
      [[ $(witness chatbot_runtime wrong chatbotgo-pgbouncer 6432) == 'chatbot_runtime|scram-sha-256:chatbot_runtime' ]]
      if runtime_probe "$runtime_url" >"$evidence/schema-refusal.log" 2>&1; then exit 1; fi
      grep -Fq 'installed runtime TLS/SCRAM connection rejected' "$evidence/schema-refusal.log" ;;
    trust-backend)
      [[ $(witness chatbot_runtime "$password" chatbotgo-pgbouncer 6432) == 'chatbot_runtime|trust' ]]
      if runtime_probe "$runtime_url" >"$evidence/schema-refusal.log" 2>&1; then exit 1; fi
      grep -Fq 'installed runtime read-only backend verification failed' "$evidence/schema-refusal.log" ;;
  esac
  if [[ $mode == missing-db-default || $mode == trust-* ]]; then
    podman exec -e "ADMIN_TOKEN=$admin" "$pg" /work/wire http GET /admin/status '' >"$evidence/incumbent.after-refusal" 2>"$evidence/refusal-http.status"
    grep -qx 'HTTP 200' "$evidence/refusal-http.status"
    jq -e '.status=="ready" and .runtime.stackWorkerProfile.profileId=="chatbotgo-test"' "$evidence/incumbent.after-refusal" >/dev/null
    podman exec "$pg" /work/wire incumbent-identity >"$evidence/incumbent.process-after-refusal"
    cmp "$evidence/incumbent.process-before" "$evidence/incumbent.process-after-refusal"
    ledger >"$evidence/ledger.after"
    cmp "$evidence/ledger.before" "$evidence/ledger.after"
    if [[ $mode == missing-db-default ]]; then
      [[ $(sql "SELECT setting || '|' || unit FROM pg_settings WHERE name='idle_in_transaction_session_timeout'") == '0|ms' ]]
    fi
    exit 0
  fi
  if head_probe wrong >"$evidence/credential-mismatch.log" 2>&1; then exit 1; fi
  grep -Fq 'installed migration credential differs' "$evidence/credential-mismatch.log"
  for fault in password tls; do
    if [[ $fault == password ]]; then
      bad_direct=${migration_url/$migrator_password/wrong} bad_runtime=${runtime_url/$password/wrong}
    else
      bad_direct=${migration_url/cert.pem/untrusted.pem} bad_runtime=${runtime_url/cert.pem/untrusted.pem}
    fi
    if head_probe "$bad_direct" "$bad_direct" >"$evidence/direct-$fault-refusal.log" 2>&1; then exit 1; fi
    grep -Fq 'installed migration TLS/SCRAM connection rejected' "$evidence/direct-$fault-refusal.log"
    if runtime_probe "$bad_runtime" >"$evidence/pooled-$fault-refusal.log" 2>&1; then exit 1; fi
    grep -Fq 'installed runtime TLS/SCRAM connection rejected' "$evidence/pooled-$fault-refusal.log"
  done
  [[ $(witness chatbot_runtime "$password" chatbotgo-pgbouncer 6432) == 'chatbot_runtime|scram-sha-256:chatbot_runtime' ]]
  runtime_probe "$runtime_url" >"$evidence/pooled-pre-stop.log" 2>&1
  head_probe "$migration_url" >"$evidence/pre-stop-verify.log" 2>&1
  grep -Fq 'verified schema lineage: legacy' "$evidence/pre-stop-verify.log"
fi
podman exec "${bot_env[@]}" "$pg" /work/bot --check-ai-providers >"$evidence/provider-check.json" 2>"$evidence/preflight.log"
if [[ -n $installed_image ]]; then
  podman exec "$pg" /work/wire incumbent-stop >"$evidence/incumbent.stop"
  deadline=$((SECONDS+60))
  until podman exec "$pg" sh -ec 'read -r pid ticks </work/incumbent.process; test -d "/proc/$pid" || exit 0; read -r stat <"/proc/$pid/stat"; set -- ${stat##*) }; test "${20}" != "$ticks"'; do
    (( SECONDS < deadline )) || exit 1
    sleep 0.25
  done
  head_probe "$migration_url" >"$evidence/schema-verify.log" 2>&1
  grep -Fq 'verified schema lineage: legacy' "$evidence/schema-verify.log"
  ledger >"$evidence/ledger.after"
  cmp "$evidence/ledger.before" "$evidence/ledger.after"
fi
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
