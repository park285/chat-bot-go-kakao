#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/../.."
umask 077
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
[[ $(podman image inspect "$old_image" --format '{{index .Labels "org.opencontainers.image.revision"}}') == "$release" ]]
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
  local db=$1 expected=$2 diagnostic; shift 2
  if diagnostic=$(current "$db" "$@" 2>&1); then echo 'invalid database was accepted' >&2; return 1; fi
  printf '%s\n' "$diagnostic"
  [[ $diagnostic == *"$expected"* ]]
}
for db in reference fresh progress retained orphan; do owned_db "$db"; done
old reference >"$evidence/reference-migration.log" 2>&1
unchanged reference reference-adopt current reference
unchanged reference reference-verify current reference --verify
unchanged fresh verify-empty refuse fresh 'empty database' --verify
current fresh >"$evidence/bootstrap.log" 2>&1
unchanged fresh baseline-restart current fresh
unchanged fresh baseline-verify current fresh --verify
for db in reference fresh; do
  sql "$db" <internal/testsupport/dbtest/queries/schema_snapshot.sql >"$evidence/$db.schema"
  sql "$db" <internal/testsupport/dbtest/queries/installation_privileges.sql >"$evidence/$db.privileges"
  podman exec "$pg" pg_dump -U postgres -d "$db" --data-only --inserts --exclude-table-data=public.schema_migrations \
    --restrict-key=chatbotgolineage >"$evidence/$db.seed-and-sequences"
done
cmp "$evidence/reference.schema" "$work/internal/storage/dbmigrate/testdata/schema_snapshot.golden.sql"
cmp "$evidence/fresh.schema" internal/storage/dbmigrate/testdata/schema_snapshot.golden.sql
cmp "$evidence/reference.privileges" "$evidence/fresh.privileges"
cmp "$evidence/reference.seed-and-sequences" "$evidence/fresh.seed-and-sequences"
[[ $(sql fresh -c 'SELECT filename FROM schema_migrations') == 0055_chatbotgo_baseline.sql ]]
[[ $(sql reference -c 'SELECT count(*) FROM schema_migrations') == 52 ]]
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
unchanged progress partial refuse progress 'partial legacy ledger before 0041'
sql progress -c 'SELECT filename,applied_at FROM schema_migrations ORDER BY filename' >"$evidence/prefix.receipts"
old progress >"$evidence/official-completion.log" 2>&1
sql progress -c "SELECT filename,applied_at FROM schema_migrations WHERE filename<'0041' ORDER BY filename" >"$evidence/completed-prefix.receipts"
cmp "$evidence/prefix.receipts" "$evidence/completed-prefix.receipts"
[[ $(sql progress -c "SELECT count(*) FROM nickname_projection_events WHERE source_log_id=42") == 1 ]]
[[ $(sql progress -c "SELECT thread_replies_enabled FROM user_preferences WHERE user_id='fixture'") == f ]]
sql progress -c "INSERT INTO iris_webhook_inbox(scope,message_id,ordering_key,payload) VALUES ('chatbotgo','seed','key','{}'); SELECT nextval('iris_webhook_inbox_id_seq')" >"$evidence/live-sequence"
unchanged progress populated-adopt current progress
unchanged progress populated-verify current progress --verify
sql retained -c "INSERT INTO webhook_inbox(message_id,ordering_key,payload,status,completed_at) VALUES ('terminal','key','{}','succeeded',now()-interval '8 days')"
if old retained >"$evidence/official-retention-refusal.log" 2>&1; then exit 1; fi
[[ $(sql retained -c "SELECT count(*) FROM schema_migrations WHERE filename LIKE '0041%' OR filename LIKE '0042%'") == 2 ]]
[[ $(sql retained -c "SELECT count(*) FROM schema_migrations WHERE filename LIKE '0043%'") == 0 ]]
[[ $(sql retained -c "SELECT count(*) FROM iris_webhook_inbox WHERE message_id='terminal' AND status='completed'") == 1 ]]
unchanged retained protected-cutover refuse retained 'partial legacy ledger before 0043'
sql orphan -c 'CREATE FUNCTION public.leftover() RETURNS integer LANGUAGE sql AS $$ SELECT 1 $$'
unchanged orphan orphan-rejection refuse orphan 'objects without a migration ledger'
for db in gap unknown corrupt retired_object; do sql postgres -c "CREATE DATABASE $db TEMPLATE reference"; done
sql gap -c "DELETE FROM schema_migrations WHERE filename='0018_nickname_projection_events_pk_user.sql'"
sql unknown -c "INSERT INTO schema_migrations(filename) VALUES ('9999_unknown.sql')"
sql corrupt -c 'DROP INDEX idx_iris_webhook_inbox_head_by_id'
sql retired_object -c 'CREATE TABLE public.webhook_inbox (id bigint)'
unchanged retired_object contradicted-0043 refuse retired_object 'retired webhook inbox objects'
unchanged gap gap-rejection refuse gap 'unknown, mixed or gapped'
unchanged unknown unknown-rejection refuse unknown 'unknown, mixed or gapped'
unchanged corrupt corrupt-rejection refuse corrupt 'idx_iris_webhook_inbox_head_by_id'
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
  id=$(podman image inspect "$requested" --format '{{.Id}}')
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
  unchanged reference "$db.legacy-adopt" packaged reference
  unchanged reference "$db.legacy-verify" packaged reference --verify
  sql "$db" <internal/testsupport/dbtest/queries/schema_snapshot.sql >"$evidence/$db.schema"
  cmp "$evidence/$db.schema" "$evidence/fresh.schema"
  [[ $(sql "$db" -c 'SELECT filename FROM schema_migrations') == 0055_chatbotgo_baseline.sql ]]
done

for origin in fresh reference; do
  sql "$origin" -c 'REVOKE EXECUTE ON FUNCTION public.bind_explicit_session_thread(text,text,text,text) FROM chatbot_runtime'
  unchanged "$origin" "$origin-runtime-grant" refuse "$origin" 'definition or EXECUTE privileges' --verify
  sql "$origin" -c 'GRANT EXECUTE ON FUNCTION public.bind_explicit_session_thread(text,text,text,text) TO chatbot_runtime'
  sql "$origin" -c 'ALTER TABLE public.admin_ai_observations DROP COLUMN billing'
  unchanged "$origin" "$origin-billing-column" refuse "$origin" 'admin_ai_observations.billing' --verify
done
