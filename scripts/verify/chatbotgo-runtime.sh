#!/usr/bin/env bash
set -euo pipefail

usage() {
  cat <<'USAGE'
Usage: scripts/verify/chatbotgo-runtime.sh [--released-db] preference
       scripts/verify/chatbotgo-runtime.sh [--released-db | --released-app | --installed-app sha256:IMAGE] cold-start
       scripts/verify/chatbotgo-runtime.sh --installed-app sha256:IMAGE preference
       scripts/verify/chatbotgo-runtime.sh --installed-app sha256:IMAGE missing-db-default|trust-migrator|trust-runtime
       scripts/verify/chatbotgo-runtime.sh message 'CHAT COMMAND' 'EXPECTED REPLY SUBSTRING'
       scripts/verify/chatbotgo-runtime.sh scenario < synthetic-events.jsonl
       scripts/verify/chatbotgo-runtime.sh api GET|POST /local-route 'BODY' STATUS 'EXPECTED SUBSTRING'
       scripts/verify/chatbotgo-runtime.sh --help

--released-db initializes the owned DB with the local v12.0.1 migrator first.
--released-app migrates a conversation from the pinned r1.0.0 writer to binaries
built from this checkout, without labelling a dirty tree as a released image.
--installed-app uses a local r1.0.0 incumbent and the named candidate OCI; both
must match their source revisions. It retains the actual v12.0.1 ledger.
missing-db-default injects the missing 0046 default only in the owned disposable DB
and checks that refusal leaves the incumbent ready without repairing the database.
The trust modes isolate HBA trust on one role and require the candidate to reject it.
Every mode starts a new DB. cold-start pins a real conversation, replaces the
writer and its Valkey with an empty authenticated instance, and resends an event.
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
if [[ ${1:-} == --released-app ]]; then
  [[ $released_db == 0 && $# == 2 && $2 == cold-start ]] || { usage >&2; exit 2; }
  installed_image=source
  export GOWORK=off GOPROXY=off
  shift
fi
if [[ ${1:-} == --installed-app ]]; then
  [[ $released_db == 0 && ${2:-} =~ ^sha256:[0-9a-f]{64}$ ]] || { usage >&2; exit 2; }
  installed_image=$2
  export GOWORK=off GOTOOLCHAIN=local
  shift 2
fi
case ${1:-} in
  --help|-h) usage; exit 0 ;;
  missing-db-default|trust-migrator|trust-runtime) [[ $# == 1 && -n $installed_image ]] || { usage >&2; exit 2; } ;;
  cold-start) [[ $# == 1 ]] || { usage >&2; exit 2; } ;;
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
  for file in bot.log incumbent.log iris.log replies.jsonl provider.log; do
    if [[ -f $work/$file ]]; then cp "$work/$file" "$evidence/" || cleanup_rc=1; fi
  done
  for kind in candidate incumbent legacy-seed vk pg; do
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
[[ -z ${CONTAINER_HOST:-}${CONTAINER_CONNECTION:-} ]] || { echo 'Local Podman is required' >&2; exit 1; }
writer_identity_files() {
  local name=$1 binary=$2 guest_arch=$3 host_arch interpreter flags binfmt
  case $(uname -m) in x86_64) host_arch=amd64 ;; aarch64) host_arch=arm64 ;; *) return 1 ;; esac
  if [[ $guest_arch == "$host_arch" ]]; then
    stat -Lc '%d %i' "$work/$binary" >"$work/$name.executable"
    printf '%s\0' "/work/$binary" >"$work/$name.argv"
  else
    [[ $host_arch == amd64 && $guest_arch == arm64 ]]
    binfmt=/proc/sys/fs/binfmt_misc/qemu-aarch64
    [[ $(head -n1 "$binfmt") == enabled ]]
    interpreter=$(awk '$1=="interpreter"{print $2}' "$binfmt")
    flags=$(awk '$1=="flags:"{print $2}' "$binfmt")
    [[ $interpreter == /* && -x $interpreter && $flags =~ ^[POCF]*$ ]]
    stat -Lc '%d %i' "$interpreter" >"$work/$name.executable"
    printf '%s\0' "$interpreter" "/work/$binary" >"$work/$name.argv"
    if [[ $flags == *P* ]]; then printf '%s\0' "/work/$binary" >>"$work/$name.argv"; fi
  fi
}
if [[ -n $installed_image ]]; then
  [[ -z ${CONTAINER_HOST:-}${CONTAINER_CONNECTION:-} && $(podman --remote=false info --format '{{.Host.Security.Rootless}}') == true ]]
  released_revision=939fd2b7d534a8829df6a09de931e6dde653d6d5
  released_image=$(podman image inspect --format '{{.Id}}' "localhost/chat-bot-go-kakao-chatbotgo-bot:r1.0.0-${released_revision:0:12}")
  [[ $released_image =~ ^[0-9a-f]{64}$ ]] || { echo 'Pinned local r1.0.0 incumbent image is required' >&2; exit 1; }
  released_image="sha256:${released_image#sha256:}"
  extract_app() {
    local kind=$1 image=$2 rev=$3 version=$4
    [[ $(podman image inspect --format '{{.Id}} {{index .Labels "org.opencontainers.image.revision"}} {{index .Labels "org.opencontainers.image.version"}}' "$image") == "${image#sha256:} $rev $version" ]]
    podman create --pull=never --network none --cidfile "$work/$kind.cid" "$image" >"$evidence/$kind.container"
    for binary in chat-bot db-migrate; do podman cp "$(<"$work/$kind.cid"):/app/$binary" "$work/$kind-$binary"; done
    printf '%s %s %s\n' "$image" "$rev" "$version" >"$evidence/$kind.identity"
  }
  extract_app incumbent "$released_image" "$released_revision" 1.0.0
  writer_identity_files incumbent incumbent-chat-bot "$(podman image inspect --format '{{.Architecture}}' "$released_image")"
  if [[ $installed_image == source ]]; then
    build bot ./cmd/bot
    build migrate ./cmd/db-migrate
  else
    . scripts/lib/chatbotgo-build-metadata.sh
    configure_chatbotgo_build_metadata "$PWD"
    extract_app candidate "$installed_image" "$REVISION" "$VERSION"
    mv "$work/candidate-chat-bot" "$work/bot"
    mv "$work/candidate-db-migrate" "$work/migrate"
  fi
else
  build bot ./cmd/bot
  build migrate ./cmd/db-migrate
fi
if [[ $mode == cold-start && -z $installed_image ]]; then writer_identity_files bot bot "$(go env GOARCH)"; fi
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
  if [[ $mode == trust-runtime ]]; then backend_auth=trust; fi
  printf 'local all all trust\nhostssl chatbot chatbot_migrator 127.0.0.1/32 %s\nhostssl chatbot chatbot_runtime 127.0.0.1/32 %s\nhost all all all reject\n' "$migrate_auth" "$backend_auth" >"$work/pg_hba.conf"
  pg_command=(sh -ec 'install -m 0600 -o postgres /work/key.pem /tmp/server.key; install -m 0644 /work/cert.pem /tmp/server.crt; install -m 0644 /work/pg_hba.conf /tmp/fixture-hba.conf; exec docker-entrypoint.sh postgres -c listen_addresses=127.0.0.1 -c hba_file=/tmp/fixture-hba.conf -c ssl=on -c ssl_cert_file=/tmp/server.crt -c ssl_key_file=/tmp/server.key')
fi
openssl req -x509 -newkey rsa:2048 -nodes -days 1 -subj /CN=c1-fixture -addext 'subjectAltName=IP:127.0.0.1,DNS:api.openai.com,DNS:postgres' -keyout "$work/key.pem" -out "$work/cert.pem" >"$evidence/cert.log" 2>&1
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
podman run --pull=never --http-proxy=false -d --name "$prefix-pg" --cidfile "$work/pg.cid" --network "$network" --add-host api.openai.com:127.0.0.1 --add-host postgres:127.0.0.1 --dns 127.0.0.1 --dns-search . --tmpfs /var/lib/postgresql \
  -v "$work:/work:Z" -e PGDATA=/var/lib/postgresql/pgdata -e POSTGRES_USER=postgres -e POSTGRES_DB=chatbot -e "POSTGRES_PASSWORD=$(openssl rand -hex 20)" \
  -e 'POSTGRES_INITDB_ARGS=--auth-host=scram-sha-256 --data-checksums --locale-provider=builtin --builtin-locale=C.UTF-8 --encoding=UTF8' \
  "$pg_image" "${pg_command[@]}" >"$evidence/pg.id"
pg=$(cat "$work/pg.cid")
vk_password=$(openssl rand -hex 24)
printf %s "$vk_password" >"$work/valkey-password"
vk_user=default vk_auth=$vk_password
mkdir -m 0755 "$work/valkey-tls"
cp "$work"/{cert,key}.pem "$work/valkey-tls/"
chmod 0444 "$work/valkey-tls"/{cert,key}.pem
start_valkey() {
  local aof=$1
  podman run --pull=never --http-proxy=false -d --name "$prefix-vk" --cidfile "$work/vk.cid" --network "container:$pg" \
    -v "$work/valkey-tls:/fixture:ro,Z" "$vk_image" valkey-server --bind 127.0.0.1 --port 0 --tls-port 6379 \
    --tls-cert-file /fixture/cert.pem --tls-key-file /fixture/key.pem --tls-ca-cert-file /fixture/cert.pem \
    --tls-auth-clients no --appendonly "$aof" --save '' --requirepass "$vk_password" >>"$evidence/vk.id"
  vk=$(<"$work/vk.cid")
}
valkey_command=(valkey-cli --tls --cacert /fixture/cert.pem -h 127.0.0.1 -e --raw)
vcli() { VALKEYCLI_AUTH=$vk_auth podman exec -e VALKEYCLI_AUTH "$vk" "${valkey_command[@]}" --user "$vk_user" "$@"; }
configure_cache_acl() {
  local digest
  digest=$(sha256sum "$work/valkey-cache-password")
  vcli acl setuser chatbotgo-cache on "#${digest%% *}" '~chatbot:question-help-cards:*' '~chatbot:queue-full-notice:*' \
    +auth +hello +ping +select +role '+client|setinfo' '+client|tracking' +set +delifeq +info >/dev/null
}
if (( released_db )) || [[ -n $installed_image ]]; then start_valkey yes; else start_valkey no; fi
deadline=$((SECONDS+60))
until podman exec "$pg" pg_isready -q -h 127.0.0.1 && vcli ping | grep -qx PONG; do
  if (( SECONDS >= deadline )); then dependency_refusal pg vk; echo 'Disposable dependencies not ready' >&2; exit 1; fi
  sleep 0.25
done
openssl rand -hex 24 | tr -d '\n' >"$work/valkey-cache-password"
configure_cache_acl
sql() { podman exec "$pg" psql -XqAt -v ON_ERROR_STOP=1 -U postgres -d chatbot -c "$1"; }
owner=$(openssl rand -hex 12)
sql "ALTER DATABASE chatbot SET c1.owner = '$owner'"
CHATBOT_DB_PASSWORD=$password CHATBOT_DB_MIGRATOR_PASSWORD=$migrator_password POSTGRES_EXPORTER_PASSWORD=$(openssl rand -hex 18) \
  podman exec -e CHATBOT_DB_PASSWORD -e CHATBOT_DB_MIGRATOR_PASSWORD -e POSTGRES_EXPORTER_PASSWORD "$pg" sh /work/init-roles.sh >"$evidence/roles.log" 2>&1
migration_url="postgres://chatbot_migrator:$migrator_password@127.0.0.1:5432/chatbot?sslmode=disable"
runtime_url="postgres://chatbot_runtime:$password@127.0.0.1:5432/chatbot?sslmode=disable"
ledger() { sql 'SELECT filename, applied_at FROM public.schema_migrations ORDER BY filename COLLATE "C"'; }
migrate() {
  podman exec --workdir /work -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e "DATABASE_MIGRATION_URL=$migration_url" "$pg" /work/migrate "$@"
}
if (( released_db )) || [[ -n $installed_image ]]; then
  if [[ -n $installed_image ]]; then
    migration_url="postgres://chatbot_migrator:$migrator_password@postgres:5432/chatbot?sslmode=verify-full&sslrootcert=/work/cert.pem"
  fi
  legacy_seed_image=3e1128c3538d5fc6d136e3e926aba3cfcb867245fef99b1e51d90567928bbce2
  podman create --pull=never --network none --cidfile "$work/legacy-seed.cid" "$legacy_seed_image" >"$evidence/legacy-seed.id"
  podman cp "$(<"$work/legacy-seed.cid"):/app/db-migrate" "$work/legacy-db-migrate"
  podman exec --workdir /work -e "DATABASE_MIGRATION_URL=$migration_url" "$pg" /work/legacy-db-migrate >"$evidence/released-migration.log" 2>&1
  ledger >"$evidence/ledger.before"
  [[ $(wc -l <"$evidence/ledger.before") == 52 ]]
  git show 3ece00ad477541918829de72899e2c4027f21c8d:scripts/migrations/manifest.txt | awk '$1~/^[0-9]{4}$/{print $2}' >"$work/released.names"
  cut -d'|' -f1 "$evidence/ledger.before" | cmp "$work/released.names" -
else
  [[ $(sql "SELECT to_regclass('public.schema_migrations') IS NULL") == t ]]
  if migrate --verify >"$evidence/fresh-empty-verify.log" 2>&1; then exit 1; fi
  grep -Fq 'empty database; run cmd/db-migrate' "$evidence/fresh-empty-verify.log"
fi
if [[ -n $installed_image ]]; then
  podman exec --workdir /work -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e "DATABASE_MIGRATION_URL=$migration_url" "$pg" /work/incumbent-db-migrate >"$evidence/incumbent-migration.log" 2>&1
  ledger >"$evidence/incumbent.ledger"
  cmp "$evidence/ledger.before" "$evidence/incumbent.ledger"
fi
if [[ -n $installed_image ]]; then
  runtime_url="postgres://chatbot_runtime:$password@postgres:5432/chatbot?sslmode=verify-full&sslrootcert=/work/cert.pem"
else
  migrate >"$evidence/migration.log" 2>&1
  migrate --verify >"$evidence/schema-verify.log" 2>&1
fi
podman exec -d "$pg" sh -c 'exec /work/wire iris >/work/replies.jsonl 2>/work/iris.log' >"$evidence/iris-exec.id"
podman exec -d "$pg" sh -c 'exec /work/wire provider >/work/provider.log 2>&1' >"$evidence/provider-exec.id"
printf 'DATABASE_URL=%s\n' "$runtime_url" >"$work/runtime.env"
bot_env=(--workdir /work -e STACK_WORKER_PROFILE_FILE=/work/profile.json -e LOG_DIR=/tmp/bot-logs -e VALKEY_URL=rediss://127.0.0.1:6379/0 -e VALKEY_TLS_CA_FILE=/work/cert.pem
  -e VALKEY_USERNAME=chatbotgo-cache -e VALKEY_PASSWORD_FILE=/work/valkey-cache-password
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
  head_probe() {
    printf %s "$1" | DATABASE_MIGRATION_URL=${2:-$migration_url} podman exec -i --workdir /work \
      -e DB_MIGRATE_VERIFY_INSTALLED=1 -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e DATABASE_MIGRATION_URL "$pg" "${3:-/work/migrate}" --verify
  }
  runtime_probe() {
    DATABASE_URL=$1 podman exec --workdir /work -e DATABASE_URL "$pg" /work/migrate --verify-installed-runtime
  }
  witness() {
    PGPASSWORD=$2 podman exec -e PGPASSWORD -e PGSSLMODE=verify-full -e PGSSLROOTCERT=/work/cert.pem "$pg" \
      psql -XqAtw -h "$3" -p "$4" -U "$1" -d chatbot -c "SELECT current_user || '|' || COALESCE(SYSTEM_USER, 'trust')"
  }
  writer_password=$(openssl rand -hex 24)
  printf %s "$writer_password" >"$work/writer-password"
  writer_digest=$(sha256sum "$work/writer-password")
  vcli acl setuser chatbotgo on "#${writer_digest%% *}" '~*' '&*' '+@all' >/dev/null
  incumbent_env=("${bot_env[@]}" -e VALKEY_USERNAME=chatbotgo -e VALKEY_PASSWORD_FILE=/work/writer-password)
  podman exec -d "${incumbent_env[@]}" "$pg" sh -ec 'read -r stat </proc/$$/stat; set -- ${stat##*) }; printf "%s %s\n" "$$" "${20}" >/work/incumbent.process; exec /work/incumbent-chat-bot >/work/incumbent.log 2>&1'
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
    trust-runtime)
      [[ $(witness chatbot_runtime wrong postgres 5432) == 'chatbot_runtime|trust' ]]
      if runtime_probe "$runtime_url" >"$evidence/schema-refusal.log" 2>&1; then exit 1; fi
      grep -Fq 'installed runtime TLS/SCRAM connection rejected' "$evidence/schema-refusal.log" ;;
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
    if runtime_probe "$bad_runtime" >"$evidence/runtime-$fault-refusal.log" 2>&1; then exit 1; fi
    grep -Fq 'installed runtime TLS/SCRAM connection rejected' "$evidence/runtime-$fault-refusal.log"
  done
  [[ $(witness chatbot_runtime "$password" postgres 5432) == 'chatbot_runtime|scram-sha-256:chatbot_runtime' ]]
  runtime_probe "$runtime_url" >"$evidence/runtime-pre-stop.log" 2>&1
  head_probe "$migration_url" "$migration_url" /work/incumbent-db-migrate >"$evidence/pre-stop-verify.log" 2>&1
  grep -Eq 'verified schema lineage: legacy receipt=52:[0-9a-f]{64}$' "$evidence/pre-stop-verify.log"
  if head_probe "$migration_url" >"$evidence/pending-schema.log" 2>&1; then exit 1; fi
  grep -Fq 'pending migration 0056_session_context.sql' "$evidence/pending-schema.log"
fi
podman exec "${bot_env[@]}" "$pg" /work/bot --check-ai-providers >"$evidence/provider-check.json" 2>"$evidence/preflight.log"
. scripts/verify/chatbotgo-cold-start.sh
step=0
post_webhook() {
  podman exec -i -e "IRIS_WEBHOOK_TOKEN=$sign" "$pg" /work/webhook -url https://127.0.0.1:31001/webhook/iris -ca /work/cert.pem <"$1"
}
drive_step() {
  local spec=$1 dir id lines deadline
  step=$((step+1))
  dir="$evidence/step-$step"
  mkdir "$dir"
  id="c1-journey-$step"
  jq -c --arg id "$id" --arg log "$((910+step))" '{route:"chatbotgo",room:"81",userId:"42",chatLogId:$log,roomType:"DirectChat",type:"1",sender:"검증"} + .event + {messageId:$id}' <<<"$spec" >"$dir/webhook.json"
  jq '.expect' <<<"$spec" >"$dir/expected.json"
  lines=$(wc -l <"$work/replies.jsonl")
  post_webhook "$dir/webhook.json" >"$dir/admission.txt" 2>&1
  grep -Fq "status=200 message_id=$id " "$dir/admission.txt"
  deadline=$((SECONDS+35))
  while :; do
    sql "SELECT status, attempts, payload, terminal_reason FROM iris_webhook_inbox WHERE message_id='message:$id'" >"$dir/inbox.txt"
    if grep -q '^completed|' "$dir/inbox.txt"; then break; fi
    if grep -q '^manual_review|' "$dir/inbox.txt" || (( SECONDS >= deadline )); then echo "Step $step: expected a completed inbox receipt" >&2; exit 1; fi
    sleep 0.25
  done
  while :; do
    tail -n "+$((lines+1))" "$work/replies.jsonl" >"$dir/replies.jsonl"
    if jq -es --slurpfile want "$dir/expected.json" --slurpfile event "$dir/webhook.json" '
      if $want[0]==null then length==0 else
        any(.[]; .request.room==$event[0].room and (.request.data|contains($want[0])) and .response.delivery=="handoff_completed")
      end' "$dir/replies.jsonl" >/dev/null; then break; fi
    if [[ $(<"$dir/expected.json") == null ]] || (( SECONDS >= deadline )); then echo "Step $step: unexpected Iris replies" >&2; exit 1; fi
    sleep .25
  done
}
if [[ -n $installed_image ]]; then
  [[ $(vcli exists chatbot:writer-guard) == 1 ]]
  if [[ $mode == cold-start ]]; then seed_conversation; fi
  stop_writer incumbent
  [[ $(vcli acl deluser chatbotgo) == 1 ]]
  if VALKEYCLI_AUTH=$writer_password podman exec -e VALKEYCLI_AUTH "$vk" "${valkey_command[@]}" --user chatbotgo SET chatbot:writer-guard obsolete NX >"$evidence/source-writer-fenced" 2>&1; then exit 1; fi
  grep -Eq 'NOAUTH|WRONGPASS' "$evidence/source-writer-fenced"
  [[ $(vcli exists chatbot:writer-guard) == 0 ]]
  if [[ $mode == cold-start ]]; then
    sid=$(<"$evidence/pinned.before")
    [[ $(vcli get "chatbot:session-pinned:{$sid}") == 1 && $(vcli pttl "chatbot:session-pinned:{$sid}") == -1 ]]
    [[ $(vcli get 'chatbot:active-session:{81}:42') == "$sid" && $(vcli pttl "chatbot:session:{$sid}:recent") == -1 ]]
    vcli lrange "chatbot:session:{$sid}:recent" 0 -1 >"$evidence/source.turns"
    [[ $(wc -l <"$evidence/source.turns") == 2 ]]
  fi
  head_probe "$migration_url" "$migration_url" /work/incumbent-db-migrate >"$evidence/stopped-head.log" 2>&1
  grep -oE 'legacy receipt=52:[0-9a-f]{64}$' "$evidence/stopped-head.log" | cmp <(grep -oE 'legacy receipt=52:[0-9a-f]{64}$' "$evidence/pre-stop-verify.log") -
  ledger | cmp "$evidence/ledger.before" -
  migrate >"$evidence/migration.log" 2>&1
  head_probe "$migration_url" >"$evidence/schema-verify.log" 2>&1
  grep -Eq 'verified schema lineage: legacy receipt=57:[0-9a-f]{64}$' "$evidence/schema-verify.log"
fi
complete_cutover
if [[ -n $installed_image ]]; then
  if [[ $mode == cold-start ]]; then
    jq -e '.counts.catalog>=3 and .counts.context>=2' "$evidence/cutover.after.json" >/dev/null
    sql "SELECT body FROM session_context_items WHERE session_id='$sid' AND part='recent' ORDER BY ordinal" >"$evidence/imported.turns"
    cmp "$evidence/source.turns" "$evidence/imported.turns"
    [[ $(sql "SELECT session_id FROM session_catalog_active WHERE room_id='81' AND user_id='42'") == "$sid" ]]
  fi
  replace_valkey
  incumbent_rc=0
  podman exec "${incumbent_env[@]}" "$pg" timeout 70 /work/incumbent-chat-bot >"$evidence/obsolete-app-refusal.log" 2>&1 || incumbent_rc=$?
  [[ $incumbent_rc == 1 ]]
  grep -Fq 'bootstrap valkey' "$evidence/obsolete-app-refusal.log"
  [[ $(vcli dbsize) == 0 ]]
  cutover_row | cmp "$evidence/cutover.after.json" -
elif (( released_db )); then
  mkdir "$evidence/source-retirement"
  replace_valkey "$evidence/source-retirement"
fi
start_bot() {
  podman exec -d "${bot_env[@]}" "$pg" sh -ec 'read -r stat </proc/$$/stat; set -- ${stat##*) }; printf "%s %s\n" "$$" "${20}" >/work/bot.process; exec /work/bot >>/work/bot.log 2>&1' >>"$evidence/bot-exec.id"
  local deadline=$((SECONDS+35))
  printf 'GET /admin/status\nX-Admin-User-Id: 42\n' >"$evidence/doctor-request.txt"
  until podman exec -e "ADMIN_TOKEN=$admin" "$pg" /work/wire http GET /admin/status '' >"$evidence/doctor.json" 2>"$evidence/doctor.err" && grep -qx 'HTTP 200' "$evidence/doctor.err" && jq -e '.status=="ready" and .adminUserId=="42" and .adminRole=="admin" and .runtime.stackWorkerProfile.profileId=="chatbotgo-test"' "$evidence/doctor.json" >/dev/null; do
    if (( SECONDS >= deadline )); then echo 'Authenticated admin/status did not become ready' >&2; exit 1; fi
    sleep 0.25
  done
  [[ $(sql 'SHOW c1.owner') == "$owner" ]]
}
start_bot
if [[ $mode == cold-start ]]; then
  if [[ -z $installed_image ]]; then
    seed_conversation
    stop_writer bot
    cp "$evidence/doctor.json" "$evidence/doctor.before-restart.json"
    replace_valkey
    start_bot
  fi
  continue_conversation
fi
printf 'network=%s\npg=%s\nvalkey=%s\nsentinel=%s\n' "$network" "$pg" "$vk" "$owner" >"$evidence/identity.txt"
if [[ $mode == cold-start ]]; then exit 0; fi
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
while IFS= read -r spec; do drive_step "$spec"; done <"$evidence/scenario.jsonl"
if [[ $mode == preference ]]; then
  sql "SELECT user_id, thread_replies_enabled FROM user_preferences ORDER BY user_id" >"$evidence/preferences.txt"
  [[ $(cat "$evidence/preferences.txt") == '42|f' ]] || { echo "Expected preferences 42|f, observed $(cat "$evidence/preferences.txt")" >&2; exit 1; }
fi
