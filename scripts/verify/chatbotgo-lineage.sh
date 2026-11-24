#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/../.."
umask 077
[[ -z ${CONTAINER_HOST:-}${CONTAINER_CONNECTION:-} ]] || { echo 'Local Podman is required' >&2; exit 1; }
work=$(mktemp -d)
evidence=$(mktemp -d /tmp/chatbotgo-lineage.XXXXXXXX)
pg=''
cleanup() {
  local rc=$?
  trap - EXIT
  if [[ -n $pg ]]; then podman rm -fv "$pg" >"$evidence/cleanup.log" || rc=1; fi
  rm -rf -- "$work" || rc=1
  printf '%d\n' "$rc" >"$evidence/exit-code"
  printf '%s\n' "$evidence"
  exit "$rc"
}
trap cleanup EXIT
release=3ece00ad477541918829de72899e2c4027f21c8d
old_image=3e1128c3538d5fc6d136e3e926aba3cfcb867245fef99b1e51d90567928bbce2
pg_image=docker.io/library/postgres:19.0-alpine@sha256:8b0ff4cdf221f0c53d7fcda681d3b461be725c492cd881c5ec9c0ad25023f188
[[ $(podman image inspect --format '{{index .Labels "org.opencontainers.image.revision"}}' "$old_image") == "$release" ]]
git archive "$release" scripts/migrations internal/storage/dbmigrate/testdata | tar -x -C "$work"
GOWORK=off CGO_ENABLED=0 GOPROXY=off go build -mod=readonly -o "$work/current" ./cmd/db-migrate
sha256sum "$work/current" >"$evidence/current-binary.sha256"
pg=$(podman run -d --pull=never --network none --tmpfs /var/lib/postgresql -e POSTGRES_USER=postgres \
  -e POSTGRES_HOST_AUTH_METHOD=trust "$pg_image" postgres -c listen_addresses=127.0.0.1)
printf 'pg=%s\nimage=%s\nrelease=%s\n' "$pg" "$old_image" "$release" >"$evidence/identity"
deadline=$((SECONDS+60))
until podman exec "$pg" pg_isready -qh 127.0.0.1; do (( SECONDS < deadline )) || exit 1; sleep .25; done
podman cp "$work/current" "$pg:/tmp/chatbotgo-migrate"
podman cp scripts/init-db/01-init-chatbot-roles.sh "$pg:/tmp/roles.sh"
sql() { podman exec -i "$pg" psql -XqAt -v ON_ERROR_STOP=1 -U postgres -d "$@"; }
url() { printf 'postgres://chatbot_migrator@127.0.0.1:5432/%s?sslmode=disable' "$1"; }
old() { podman run --rm --pull=never --network "container:$pg" --entrypoint /app/db-migrate -e "DATABASE_MIGRATION_URL=$(url "$1")" "$old_image"; }
current() {
  local db=$1; shift
  podman exec -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e "DATABASE_MIGRATION_URL=$(url "$db")" "$pg" /tmp/chatbotgo-migrate "$@"
}
owned_db() {
  sql postgres -c "CREATE DATABASE $1"
  podman exec -e "POSTGRES_DB=$1" -e CHATBOT_DB_PASSWORD=fixture -e CHATBOT_DB_MIGRATOR_PASSWORD=fixture \
    -e POSTGRES_EXPORTER_PASSWORD=fixture "$pg" sh /tmp/roles.sh >>"$evidence/role-bootstrap.log"
  sql "$1" -c 'CREATE EXTENSION pg_stat_statements'
}
dump() { podman exec "$pg" pg_dump -U postgres -d "$1" --create --inserts --restrict-key=chatbotgolineage; }
unchanged() {
  local db=$1 step=$2; shift 2
  dump "$db" >"$evidence/$step.before.sql"
  "$@" >"$evidence/$step.log" 2>&1
  dump "$db" >"$evidence/$step.after.sql"
  cmp "$evidence/$step.before.sql" "$evidence/$step.after.sql"
}
refuse() {
  local expected=$1 diagnostic; shift
  if diagnostic=$("$@" 2>&1); then echo 'invalid database was accepted' >&2; return 1; fi
  printf '%s\n' "$diagnostic"
  [[ $diagnostic == *"$expected"* ]]
}
legacy_upgrade() {
  local db=$1; shift
  local receipts='SELECT filename,applied_at FROM schema_migrations'
  sql "$db" -c "$receipts ORDER BY filename" >"$evidence/$db.receipts.before"
  cut -d'|' -f1 "$evidence/$db.receipts.before" | cmp <(awk '$1~/^[0-9]{4}$/{print $2}' "$work/scripts/migrations/manifest.txt") -
  unchanged "$db" "$db.pending-verify" refuse 'pending migration 0056_session_context.sql' "$@" "$db" --verify
  "$@" "$db" >"$evidence/$db.apply.log" 2>&1
  sql "$db" -c "$receipts WHERE filename < '0055' ORDER BY filename" >"$evidence/$db.receipts.retained"
  cmp "$evidence/$db.receipts.before" "$evidence/$db.receipts.retained"
  sql "$db" -c "SELECT filename FROM schema_migrations WHERE filename >= '0055' ORDER BY filename" | cmp <(awk 'NR>1{print $2}' scripts/migrations/manifest.txt) -
  [[ $(sql "$db" -c 'SELECT disposition FROM chatbot_valkey_cutover WHERE singleton') == pending_legacy ]]
}
fresh_ledger() {
  sql "$1" -c 'SELECT filename FROM schema_migrations ORDER BY filename' | cmp <(awk '{print $2}' scripts/migrations/manifest.txt) -
  [[ $(sql "$1" -c 'SELECT disposition FROM chatbot_valkey_cutover WHERE singleton') == pending_fresh ]]
}
for db in reference fresh progress retained orphan; do owned_db "$db"; done
old reference >"$evidence/reference-migration.log" 2>&1
sql reference <internal/testsupport/dbtest/queries/schema_snapshot.sql >"$evidence/released.schema"
cmp "$evidence/released.schema" "$work/internal/storage/dbmigrate/testdata/schema_snapshot.golden.sql"
legacy_upgrade reference current
unchanged reference reference-restart current reference
unchanged reference reference-verify current reference --verify
unchanged fresh verify-empty refuse 'empty database' current fresh --verify
current fresh >"$evidence/bootstrap.log" 2>&1
unchanged fresh baseline-restart current fresh
unchanged fresh baseline-verify current fresh --verify
for db in reference fresh; do
  sql "$db" <internal/testsupport/dbtest/queries/schema_snapshot.sql >"$evidence/$db.schema"
  sql "$db" <internal/testsupport/dbtest/queries/installation_privileges.sql >"$evidence/$db.privileges"
  podman exec "$pg" pg_dump -U postgres -d "$db" --data-only --inserts --exclude-table-data=public.schema_migrations --exclude-table-data=public.chatbot_valkey_cutover \
    --restrict-key=chatbotgolineage >"$evidence/$db.seed-and-sequences"
done
awk '/^bind_session_thread_internal\(/ {if (!sub(/md5=da202dedcb2ba16870885033d7d19c96$/, "md5=90f44c6a3eb8384c18505866b808e992")) exit 1; bind++}
     /^check_chatbot_inbox_resolution\(/ {if (!sub(/md5=ef4c82232aeb3cd73693b02936d85195$/, "md5=26465e2b0ebbf546732355a99204f203")) exit 1; guard++}
     {print} END {if (bind!=1 || guard!=1) exit 1}' "$evidence/reference.schema" | cmp "$evidence/fresh.schema" -
cmp "$evidence/reference.privileges" "$evidence/fresh.privileges"
cmp "$evidence/reference.seed-and-sequences" "$evidence/fresh.seed-and-sequences"
fresh_ledger fresh
for db in progress retained; do
  {
    printf 'SET ROLE chatbot_migrator; CREATE TABLE schema_migrations (filename text PRIMARY KEY, applied_at timestamptz NOT NULL DEFAULT now());\n'
    while read -r number file; do
      [[ $number =~ ^[0-9]{4}$ ]] || continue
      [[ $number != 0041 ]] || break
      printf 'BEGIN;\n'; cat "$work/scripts/migrations/$file"
      printf "\nINSERT INTO schema_migrations(filename) VALUES ('%s'); COMMIT;\n" "$file"
    done <"$work/scripts/migrations/manifest.txt"
    printf "INSERT INTO nickname_projection_events(room_id,user_id,source_log_id) VALUES ('room','user',42);\n"
    printf "INSERT INTO user_preferences(user_id,thread_replies_enabled) VALUES ('fixture',false);\n"
  } | sql "$db" >"$evidence/$db.prefix.log" 2>&1
done
unchanged progress partial refuse 'partial legacy ledger before 0041' current progress
sql progress -c 'SELECT filename,applied_at FROM schema_migrations ORDER BY filename' >"$evidence/prefix.receipts"
old progress >"$evidence/official-completion.log" 2>&1
sql progress -c "SELECT filename,applied_at FROM schema_migrations WHERE filename<'0041' ORDER BY filename" >"$evidence/completed-prefix.receipts"
cmp "$evidence/prefix.receipts" "$evidence/completed-prefix.receipts"
[[ $(sql progress -c "SELECT count(*) FROM nickname_projection_events WHERE source_log_id=42") == 1 ]]
[[ $(sql progress -c "SELECT thread_replies_enabled FROM user_preferences WHERE user_id='fixture'") == f ]]
sql progress -c "INSERT INTO iris_webhook_inbox(scope,message_id,ordering_key,payload) VALUES ('chatbotgo','seed','key','{}'); SELECT nextval('iris_webhook_inbox_id_seq')" >"$evidence/live-sequence"
populated_state() {
  sql progress -c "SELECT row_to_json(i) FROM iris_webhook_inbox i WHERE message_id='seed'; SELECT row_to_json(p) FROM user_preferences p WHERE user_id='fixture'; SELECT row_to_json(n) FROM nickname_projection_events n WHERE source_log_id=42; SELECT last_value,is_called FROM iris_webhook_inbox_id_seq"
}
populated_state >"$evidence/progress.data.before"
legacy_upgrade progress current
populated_state >"$evidence/progress.data.after"
cmp "$evidence/progress.data.before" "$evidence/progress.data.after"
unchanged progress populated-verify current progress --verify
sql retained -c "INSERT INTO webhook_inbox(message_id,ordering_key,payload,status,completed_at) VALUES ('terminal','key','{}','succeeded',now()-interval '8 days')"
if old retained >"$evidence/official-retention-refusal.log" 2>&1; then exit 1; fi
[[ $(sql retained -c "SELECT count(*) FROM schema_migrations WHERE filename LIKE '0041%' OR filename LIKE '0042%'") == 2 ]]
[[ $(sql retained -c "SELECT count(*) FROM schema_migrations WHERE filename LIKE '0043%'") == 0 ]]
[[ $(sql retained -c "SELECT count(*) FROM iris_webhook_inbox WHERE message_id='terminal' AND status='completed'") == 1 ]]
unchanged retained protected-cutover refuse 'partial legacy ledger before 0043' current retained
sql orphan -c 'CREATE FUNCTION public.leftover() RETURNS integer LANGUAGE sql AS $$ SELECT 1 $$'
unchanged orphan orphan-rejection refuse 'objects without a migration ledger' current orphan
for db in gap unknown corrupt retired_object; do sql postgres -c "CREATE DATABASE $db TEMPLATE reference"; done
sql gap -c "DELETE FROM schema_migrations WHERE filename='0018_nickname_projection_events_pk_user.sql'"
sql unknown -c "INSERT INTO schema_migrations(filename) VALUES ('9999_unknown.sql')"
sql corrupt -c 'DROP INDEX idx_iris_webhook_inbox_head_by_id'
sql retired_object -c 'CREATE TABLE public.webhook_inbox (id bigint)'
unchanged retired_object contradicted-0043 refuse 'retired webhook inbox objects' current retired_object
unchanged gap gap-rejection refuse 'unknown, mixed or gapped' current gap
unchanged unknown unknown-rejection refuse 'unknown, mixed or gapped' current unknown
unchanged corrupt corrupt-rejection refuse 'idx_iris_webhook_inbox_head_by_id' current corrupt
owned_db interrupted
sql postgres -c 'CREATE ROLE baseline_builder LOGIN'
sql interrupted -c 'GRANT USAGE, CREATE ON SCHEMA public TO baseline_builder'
interrupt() {
  local diagnostic
  if diagnostic=$(podman exec -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e 'DATABASE_MIGRATION_URL=postgres://baseline_builder@127.0.0.1:5432/interrupted?sslmode=disable' \
    "$pg" /tmp/chatbotgo-migrate 2>&1); then return 1; fi
  printf '%s\n' "$diagnostic"
  [[ $diagnostic == *'must be owner of database'* ]]
}
unchanged interrupted atomic-bootstrap interrupt

index=0
for requested in "$@"; do
  [[ ${requested#sha256:} =~ ^[0-9a-f]{64}$ ]] || { echo 'A local immutable packaged image ID is required' >&2; exit 2; }
  id=$(podman image inspect --format '{{.Id}}' "$requested")
  [[ $id == "${requested#sha256:}" ]]
  db=packaged_$((++index))
  owned_db "$db"
  printf '%s\n' "$id" >"$evidence/$db.image"
  packaged() {
    local target=$1; shift
    podman run --rm --pull=never --network "container:$pg" --entrypoint /app/db-migrate \
      -e DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime -e "DATABASE_MIGRATION_URL=$(url "$target")" "$id" "$@"
  }
  packaged "$db" >"$evidence/$db.bootstrap" 2>&1
  unchanged "$db" "$db.verify" packaged "$db" --verify
  packaged_legacy=${db}_legacy
  owned_db "$packaged_legacy"
  old "$packaged_legacy" >"$evidence/$db.released.log" 2>&1
  legacy_upgrade "$packaged_legacy" packaged
  unchanged "$packaged_legacy" "$db.legacy-verify" packaged "$packaged_legacy" --verify
  sql "$packaged_legacy" <internal/testsupport/dbtest/queries/schema_snapshot.sql >"$evidence/$packaged_legacy.schema"
  cmp "$evidence/$packaged_legacy.schema" "$evidence/reference.schema"
  sql "$db" <internal/testsupport/dbtest/queries/schema_snapshot.sql >"$evidence/$db.schema"
  cmp "$evidence/$db.schema" "$evidence/fresh.schema"
  fresh_ledger "$db"
done

for origin in fresh reference; do
  sql "$origin" -c 'REVOKE EXECUTE ON FUNCTION public.bind_explicit_session_thread(text,text,text,text) FROM chatbot_runtime'
  unchanged "$origin" "$origin-runtime-grant" refuse 'definition or EXECUTE privileges' current "$origin" --verify
  sql "$origin" -c 'GRANT EXECUTE ON FUNCTION public.bind_explicit_session_thread(text,text,text,text) TO chatbot_runtime'
  sql "$origin" -c 'ALTER TABLE public.admin_ai_observations DROP COLUMN billing'
  unchanged "$origin" "$origin-billing-column" refuse 'admin_ai_observations.billing' current "$origin" --verify
done
