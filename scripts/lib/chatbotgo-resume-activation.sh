#!/usr/bin/env bash

require_chatbotgo_writer_absent() {
  local mask active exists=0
  mask="$(systemctl show -p UnitFileState --value chatbotgo-bot.service)" || return 1
  active="$(systemctl show -p ActiveState --value chatbotgo-bot.service)" || return 1
  podman container exists chatbotgo-bot || exists=$?
  [[ "$mask" == masked && ( "$active" == failed || "$active" == inactive ) && "$exists" == 1 ]]
}

require_chatbotgo_migration_journal() {
  local unit=chatbotgo-db-migrate.service id="$RESUME_ACTIVATION"
  local -a journal=(journalctl -b --no-pager -q -o cat)

  "${journal[@]}" --output-fields=INVOCATION_ID "UNIT=$unit" _PID=1 \
    MESSAGE_ID=7d4958e842da4a758f6c1cdc7b36dcc5 -n1 | cmp -s - <(printf '%s\n' "$id") || return 1
  "${journal[@]}" --output-fields=INVOCATION_ID "UNIT=$unit" _PID=1 "INVOCATION_ID=$id" \
    MESSAGE_ID=39f53479d3a045ac8e11786248231fbf JOB_RESULT=done | cmp -s - <(printf '%s\n' "$id") || return 1
  "${journal[@]}" --output-fields=PODMAN_IMAGE "_SYSTEMD_UNIT=$unit" _UID=0 _COMM=podman \
    "_SYSTEMD_INVOCATION_ID=$id" PODMAN_EVENT=start PODMAN_NAME=chatbotgo-db-migrate "PODMAN_IMAGE=$CURRENT_BOT_IMAGE_ID" |
    cmp -s - <(printf '%s\n' "$CURRENT_BOT_IMAGE_ID")
}

require_chatbotgo_migration_ledger() {
  local manifest
  manifest="$(awk '
    /^[[:space:]]*(#|$)/ { next }
    NF != 2 || $1 !~ /^[0-9]+$/ || $2 !~ /^[^/]+\.sql$/ { exit 1 }
    { print $2; n++ }
    END { if (!n) exit 1 }
  ' "$ROOT_DIR/scripts/migrations/manifest.txt" | LC_ALL=C sort)" || return 1

  podman exec -i -e 'PGOPTIONS=-c default_transaction_read_only=on -c statement_timeout=30s -c lock_timeout=3s' chatbotgo-postgres sh -c \
    'exec psql --username postgres --dbname "$POSTGRES_DB" --no-psqlrc --quiet --tuples-only --no-align --set=ON_ERROR_STOP=1' \
    2>/dev/null <<'SQL' | cmp -s - <(printf '%s\n' "$manifest")
BEGIN READ ONLY;
DO $$ BEGIN
  IF current_setting('transaction_read_only') <> 'on' THEN
    RAISE EXCEPTION 'read-only transaction required';
  END IF;
END; $$;
COPY (SELECT filename FROM public.schema_migrations ORDER BY filename COLLATE "C") TO STDOUT;
COMMIT;
SQL
}

prepare_chatbotgo_activation_resume() {
  local postgres_image revision
  if ! require_chatbotgo_writer_absent; then
    echo "[chatbotgo-redeploy] resume requires a persistent writer mask, failed/inactive unit and absent bot container" >&2
    return 1
  fi
  if [[ ! "$CURRENT_BOT_IMAGE_ID" =~ ^sha256:[0-9a-f]{64}$ || -L "$CHATBOTGO_STATE_FILE" ]] ||
    [[ "$(chatbotgo_image_id "$CURRENT_BOT_IMAGE_ID")" != "$CURRENT_BOT_IMAGE_ID" ]] || ! require_chatbotgo_migration_journal; then
    echo "[chatbotgo-redeploy] resume cannot confirm the latest migration invocation, successful job and migrated image" >&2
    return 1
  fi
  revision="$(container_image_label "$CURRENT_BOT_IMAGE_ID" org.opencontainers.image.revision)"
  verify_chatbotgo_app_only_revision "$revision"
  require_unchanged_chatbotgo_infra
  postgres_image="$(podman inspect --format '{{.Image}}' chatbotgo-postgres)"
  if [[ ! "$POSTGRES_IMAGE_ID" =~ ^sha256:[0-9a-f]{64}$ || "sha256:${postgres_image#sha256:}" != "$POSTGRES_IMAGE_ID" ]] ||
    ! systemctl is-active --quiet chatbotgo-postgres.service || ! systemctl is-active --quiet chatbotgo-pgbouncer.service; then
    echo "[chatbotgo-redeploy] resume requires active unchanged PostgreSQL and PgBouncer" >&2
    return 1
  fi

  render_chatbotgo_state "$CURRENT_BOT_IMAGE_ID" "$CURRENT_BOT_IMAGE_ID"
  if ! grep -v '^#' "$CHATBOTGO_STATE_FILE" | cmp -s - <(printf '%s\n' "${CHATBOTGO_STATE_LINES[@]}") ||
    [[ ! -f "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" || -L "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" ]] ||
    [[ -e "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.candidate" || -L "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.candidate" ]] ||
    ! cmp -s "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" <(printf '%s\n' "${CHATBOTGO_BOT_INTERPOLATED_LINES[@]}") ||
    ! find "$CHATBOTGO_QUADLET_DIR" ! -type d ! -type f -print -quit | cmp -s - /dev/null ||
    ! diff -qr -- "$CHATBOTGO_QUADLET_SOURCE_DIR" "$CHATBOTGO_QUADLET_DIR" >/dev/null; then
    echo "[chatbotgo-redeploy] resume requires unchanged installed state, runtime env and Quadlet units" >&2
    return 1
  fi
  if ! require_chatbotgo_migration_ledger; then
    echo "[chatbotgo-redeploy] cannot confirm the complete migration ledger against the candidate manifest" >&2
    return 1
  fi

  write_chatbotgo_state "$CURRENT_BOT_IMAGE_ID"
  write_chatbotgo_bot_interpolated_env "${CHATBOTGO_BOT_INTERPOLATED_ENV_FILE}.candidate"
}
