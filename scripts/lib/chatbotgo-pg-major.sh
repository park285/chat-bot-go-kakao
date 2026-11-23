#!/usr/bin/env bash

CHATBOTGO_PG_MAJOR_MARKER="${CHATBOTGO_STATE_DIR}/.pg-major.pending"
CHATBOTGO_PG_MAJOR_SOURCE_MIN=180000
CHATBOTGO_PG_MAJOR_SOURCE_MAX=189999
CHATBOTGO_PG_MAJOR_BOOTSTRAP_ROLES=postgres,chatbot_runtime,chatbot_migrator,postgres_exporter
CHATBOTGO_PG_MAJOR_DIR=""
CHATBOTGO_PG_MAJOR_GLOBALS=""

chatbotgo_pg_major_psql() {
  podman exec -i ${PGOPTIONS:+-e PGOPTIONS} chatbotgo-postgres psql \
    --username postgres \
    --dbname chatbot \
    --no-psqlrc \
    --set=ON_ERROR_STOP=1 \
    --set=VERBOSITY=terse \
    --set=SHOW_CONTEXT=never \
    --tuples-only \
    --no-align \
    --quiet "$@"
}

chatbotgo_pg_major_require_source() {
  local source version volume_status=0

  source="$(podman inspect --format '{{range .Mounts}}{{if eq .Destination "/var/lib/postgresql"}}{{.Name}}{{end}}{{end}}' chatbotgo-postgres)"
  if [[ -z "$source" || "$source" == "$CHATBOTGO_POSTGRES_VOLUME" ]]; then
    echo "[chatbotgo-redeploy] running chatbotgo-postgres must use a volume other than ${CHATBOTGO_POSTGRES_VOLUME}; observed: ${source:-none}" >&2
    exit 1
  fi
  podman volume exists "$CHATBOTGO_POSTGRES_VOLUME" || volume_status=$?
  if (( volume_status != 1 )); then
    echo "[chatbotgo-redeploy] target volume ${CHATBOTGO_POSTGRES_VOLUME} already exists or cannot be confirmed; inspect it before an upgrade" >&2
    exit 1
  fi
  version="$(chatbotgo_pg_major_psql <<<'SHOW server_version_num;')"
  if [[ ! "$version" =~ ^[0-9]+$ ]] || (( version < CHATBOTGO_PG_MAJOR_SOURCE_MIN || version > CHATBOTGO_PG_MAJOR_SOURCE_MAX )); then
    echo "[chatbotgo-redeploy] --pg-major-upgrade supports PostgreSQL 18 sources only; observed server_version_num=${version:-unknown}" >&2
    exit 1
  fi
  echo "[chatbotgo-redeploy] PostgreSQL major upgrade source: server_version_num=${version}, ${source} -> ${CHATBOTGO_POSTGRES_VOLUME}"
}

chatbotgo_pg_major_preflight() {
  local size avail unit

  if [[ -z "$CURRENT_BOT_IMAGE_ID" ]]; then
    echo "[chatbotgo-redeploy] --pg-major-upgrade requires an existing deployment" >&2
    exit 1
  fi
  if [[ ! -d "$CHATBOTGO_QUADLET_DIR" || -L "$CHATBOTGO_QUADLET_DIR" ]]; then
    echo "[chatbotgo-redeploy] --pg-major-upgrade requires the installed Quadlet units in ${CHATBOTGO_QUADLET_DIR} as its recovery point" >&2
    exit 1
  fi
  for unit in chatbotgo-postgres.service admin-dashboard-ingress-firewall.service; do
    if ! systemctl is-active --quiet "$unit"; then
      echo "[chatbotgo-redeploy] --pg-major-upgrade requires active ${unit}" >&2
      exit 1
    fi
  done
  chatbotgo_pg_major_require_source
  size="$(chatbotgo_pg_major_psql <<<"SELECT pg_database_size('chatbot');")"
  avail="$(df --output=avail -B1 -- "$CHATBOTGO_STATE_DIR" | tail -n 1 | tr -d ' ')"
  if [[ ! "$size" =~ ^[0-9]+$ || ! "$avail" =~ ^[0-9]+$ ]] || (( avail < size * 3 )); then
    echo "[chatbotgo-redeploy] free space ${avail:-unknown} bytes is below three times the database size ${size:-unknown}" >&2
    exit 1
  fi
  if ! CHATBOTGO_PG_MAJOR_GLOBALS="$(chatbotgo_pg_major_psql --set=bootstrap_roles="$CHATBOTGO_PG_MAJOR_BOOTSTRAP_ROLES" \
    <"$ROOT_DIR/scripts/db/maintenance/pg-major-globals.sql")"; then
    echo "[chatbotgo-redeploy] cluster role inventory cannot be carried to the new cluster; writer was not stopped" >&2
    exit 1
  fi
}

chatbotgo_pg_major_abort() {
  local status=$? failed=()

  (( status != 0 )) || return 0
  trap - EXIT
  set +e
  systemctl stop chatbotgo-postgres.service || failed+=("stop chatbotgo-postgres.service")
  require_chatbotgo_container_stopped chatbotgo-postgres || failed+=("confirm the chatbotgo-postgres container stopped")
  restore_previous_chatbotgo_install || failed+=("restore the previous units")
  require_chatbotgo_writer_absent || failed+=("confirm chatbotgo-bot.service is persistently masked and inactive with no container")
  if (( ${#failed[@]} )); then
    printf '[chatbotgo-redeploy] PostgreSQL major upgrade aborted, but recovery is unconfirmed; failed to: %s.\n' "$(IFS=';'; echo "${failed[*]}")" >&2
    cat >&2 <<EOF
[chatbotgo-redeploy] Do not start chatbotgo-postgres or chatbotgo-bot. Keep ${CHATBOTGO_PG_MAJOR_MARKER} and the dump in ${CHATBOTGO_PG_MAJOR_DIR}, finish the failed steps by hand, and verify the installed units, the data volume and the bot mask before choosing how to resume.
EOF
    exit "$status"
  fi
  cat >&2 <<EOF
[chatbotgo-redeploy] PostgreSQL major upgrade aborted. chatbotgo-postgres is stopped, chatbotgo-bot is masked and the previous units are installed.
[chatbotgo-redeploy] The previous data volume was only read. The dump and fingerprints are kept in ${CHATBOTGO_PG_MAJOR_DIR}.
[chatbotgo-redeploy] Before retrying, inspect and remove the volume ${CHATBOTGO_POSTGRES_VOLUME} and ${CHATBOTGO_PG_MAJOR_MARKER}.
EOF
  if [[ -f "${CHATBOTGO_QUADLET_DIR}/chatbotgo-pgbouncer.container" ]]; then
    cat >&2 <<EOF
[chatbotgo-redeploy] The restored units still route the bot through chatbotgo-pgbouncer. Before starting anything, return ${ROOT_DIR} to the previous revision so deploy/postgres/pg_hba.conf accepts the pooler again, and restore the pooler DATABASE_URL in ${CHATBOTGO_BOT_ENV_FILE} from the copy taken before this redeploy.
[chatbotgo-redeploy] Then systemctl start chatbotgo-postgres.service chatbotgo-pgbouncer.service, confirm a chatbot_runtime TLS login through chatbotgo-pgbouncer:6432 with that URL, and only then systemctl unmask chatbotgo-bot.service and systemctl start chatbotgo-bot.service.
EOF
  else
    echo "[chatbotgo-redeploy] To resume on the previous cluster: systemctl start chatbotgo-postgres.service, then systemctl unmask chatbotgo-bot.service and systemctl start chatbotgo-bot.service." >&2
  fi
  exit "$status"
}

chatbotgo_pg_major_begin() {
  local stamp temporary

  if [[ ! -d "$(chatbotgo_previous_quadlet_dir)" ]]; then
    echo "[chatbotgo-redeploy] the previous Quadlet units were not kept; refusing to stop the writer for a major upgrade" >&2
    exit 1
  fi

  stamp="$(date -u +%Y%m%dT%H%M%SZ)"
  install -d -m 0700 -- "${CHATBOTGO_STATE_DIR}/pg-major"
  CHATBOTGO_PG_MAJOR_DIR="${CHATBOTGO_STATE_DIR}/pg-major/${stamp}"
  install -d -m 0700 -- "$CHATBOTGO_PG_MAJOR_DIR"
  temporary="$(mktemp "${CHATBOTGO_PG_MAJOR_MARKER}.XXXXXX")"
  printf '%s\n' "$CHATBOTGO_PG_MAJOR_DIR" >"$temporary"
  chmod 0600 -- "$temporary"
  mv -- "$temporary" "$CHATBOTGO_PG_MAJOR_MARKER"
  trap chatbotgo_pg_major_abort EXIT
}

chatbotgo_pg_major_export() {
  chatbotgo_pg_major_require_source
  log_step "PostgreSQL major upgrade: dump to ${CHATBOTGO_PG_MAJOR_DIR}"
  (
    umask 077
    podman exec chatbotgo-postgres pg_dump --username postgres --format=custom --dbname chatbot >"${CHATBOTGO_PG_MAJOR_DIR}/chatbot.dump"
    chatbotgo_pg_major_psql <"$ROOT_DIR/scripts/db/maintenance/pg-major-fingerprint.sql" >"${CHATBOTGO_PG_MAJOR_DIR}/fingerprint.source"
  )
  systemctl stop chatbotgo-postgres.service
  if ! require_chatbotgo_container_stopped chatbotgo-postgres; then
    echo "[chatbotgo-redeploy] previous chatbotgo-postgres stop is unconfirmed" >&2
    exit 1
  fi
}

chatbotgo_pg_major_restore() {
  log_step "PostgreSQL major upgrade: roles, database settings and restore"
  if ! PGOPTIONS='-c log_statement=none -c log_min_duration_statement=-1 -c log_min_error_statement=panic -c log_min_messages=panic -c pg_stat_statements.track=none' chatbotgo_pg_major_psql --single-transaction <<<"$CHATBOTGO_PG_MAJOR_GLOBALS" >/dev/null; then
    echo "[chatbotgo-redeploy] carrying cluster roles to the new cluster failed" >&2
    exit 1
  fi
  podman exec -i chatbotgo-postgres pg_restore --username postgres --dbname chatbot --single-transaction --exit-on-error \
    <"${CHATBOTGO_PG_MAJOR_DIR}/chatbot.dump"
  (
    umask 077
    chatbotgo_pg_major_psql <"$ROOT_DIR/scripts/db/maintenance/pg-major-fingerprint.sql" >"${CHATBOTGO_PG_MAJOR_DIR}/fingerprint.target"
  )
  if ! cmp -s -- "${CHATBOTGO_PG_MAJOR_DIR}/fingerprint.source" "${CHATBOTGO_PG_MAJOR_DIR}/fingerprint.target"; then
    echo "[chatbotgo-redeploy] restored cluster differs from the source fingerprint:" >&2
    diff -- "${CHATBOTGO_PG_MAJOR_DIR}/fingerprint.source" "${CHATBOTGO_PG_MAJOR_DIR}/fingerprint.target" | head -n 40 >&2 || true
    exit 1
  fi
  echo "[chatbotgo-redeploy] restored cluster matches the source fingerprint"
  chatbotgo_pg_major_psql <<<'ANALYZE;'
}

chatbotgo_pg_major_finish() {
  rm -f -- "$CHATBOTGO_PG_MAJOR_MARKER"
  echo "[chatbotgo-redeploy] PostgreSQL major upgrade committed; previous volume and ${CHATBOTGO_PG_MAJOR_DIR} are kept"
}
