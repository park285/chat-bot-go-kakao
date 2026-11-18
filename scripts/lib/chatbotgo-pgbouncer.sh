#!/usr/bin/env bash

CHATBOTGO_PGBOUNCER_CONFIG_DIR="${CHATBOTGO_STATE_DIR}/pgbouncer"
CHATBOTGO_PGBOUNCER_TLS_DIR=/etc/stack-secrets/chatbotgo/pgbouncer

bind_verified_pgbouncer_candidate() {
  local requested="${PGBOUNCER_IMAGE:-localhost/iris-stack-pgbouncer:1.26.1-guc1}" image_id platform revision
  if [[ "$requested" != localhost/iris-stack-pgbouncer:1.26.1-guc1 && ! "$requested" =~ ^[^[:space:]@]+@sha256:[0-9a-f]{64}$ && ! "$requested" =~ ^sha256:[0-9a-f]{64}$ ]]; then
    echo "[chatbotgo-redeploy] PgBouncer requires the shared local image or an immutable identity" >&2
    return 1
  fi
  image_id="$(chatbotgo_image_id "$requested")" || { echo "[chatbotgo-redeploy] shared PgBouncer image is not available locally" >&2; return 1; }
  platform="$(chatbotgo_image_platform "$image_id")"
  [[ "$platform" == "$CHATBOTGO_TARGET_PLATFORM" ]] || { echo "[chatbotgo-redeploy] PgBouncer platform does not match target" >&2; return 1; }
  revision="$(podman image inspect --format '{{index .Labels "org.opencontainers.image.revision"}}' "$image_id")"
  if [[ ! "$revision" =~ ^[0-9a-f]{40}$ ]] ||
    [[ "$(podman image inspect --format '{{index .Labels "org.opencontainers.image.title"}}' "$image_id")" != iris-stack-pgbouncer ]] ||
    [[ "$(podman image inspect --format '{{index .Labels "org.opencontainers.image.version"}}' "$image_id")" != 1.26.1-guc1 ]] ||
    [[ "$(podman image inspect --format '{{index .Labels "org.opencontainers.image.source"}}' "$image_id")" != https://github.com/park285/hololive-bot ]]; then
    echo "[chatbotgo-redeploy] shared PgBouncer provenance mismatch" >&2
    return 1
  fi
  PGBOUNCER_IMAGE_ID="$image_id"
}

chatbotgo_runtime_pool_limit() {
  local key="$1" default="$2" value
  # 이 두 키는 보간 대상이 아니므로 common.env·호스트 환경이 아니라 bot.env만 실제 컨테이너에 전달된다.
  value="$(read_env_assignment_from_files "$key" "$CHATBOTGO_BOT_ENV_FILE" || true)"
  value="$(trim_env_whitespace "$value")"
  [[ -n "$value" ]] || value="$default"
  [[ "$value" =~ ^\+?[0-9]+$ ]] || { echo "[chatbotgo-redeploy] invalid runtime pool limit: $key" >&2; return 1; }
  value="${value#+}"
  while [[ "${#value}" -gt 1 && "$value" == 0* ]]; do value="${value#0}"; done
  if [[ "${#value}" -gt 2 ]] || (( 10#$value < 2 || 10#$value > 28 )); then
    echo "[chatbotgo-redeploy] runtime pool limit exceeds the PostgreSQL budget or lacks its control reserve: $key" >&2
    return 1
  fi
  printf '%s' "$((10#$value))"
}

render_chatbotgo_pgbouncer_config() {
  local metadata quota
  metadata="$(chatbotgo_runtime_pool_limit DATABASE_MAX_OPEN_CONNS 8)" || return 1
  quota="$(chatbotgo_runtime_pool_limit DATABASE_QUOTA_MAX_OPEN_CONNS 4)" || return 1
  # app 외 8개(auth 1, role check 1, migration 1, exporter 2, nightly 2, health 1), 일반 정비 슬롯 최소 1개.
  if (( metadata + quota + 8 >= 37 )); then
    echo "[chatbotgo-redeploy] runtime pools exhaust the ordinary PostgreSQL connection budget" >&2
    return 1
  fi
  CHATBOTGO_PGBOUNCER_CONFIG="$(cat <<EOF
[databases]
chatbot = host=postgres port=5432 dbname=chatbot auth_dbname=chatbot_auth pool_size=$((metadata + quota + 1)) max_db_connections=$((metadata + quota + 1))
chatbot_auth = host=postgres port=5432 dbname=chatbot_auth pool_size=1 max_db_connections=1

[users]
chatbot_runtime = max_user_connections=$((metadata + quota + 1))
chatbot_pgbouncer_auth = max_user_connections=1

[pgbouncer]
listen_addr = 0.0.0.0
listen_port = 6432
unix_socket_dir = /tmp
unix_socket_mode = 0700
pidfile = /tmp/pgbouncer.pid
auth_type = hba
auth_hba_file = /etc/pgbouncer/pg_hba.conf
auth_file = /etc/pgbouncer/stats-users.txt
auth_user = chatbot_pgbouncer_auth
auth_query = SELECT username, password FROM chatbot_pooler_auth.lookup(\$1)
stats_users = pgbouncer
pool_mode = transaction
max_client_conn = 100
default_pool_size = $((metadata + quota + 1))
min_pool_size = 0
reserve_pool_size = 0
max_prepared_statements = 200
server_idle_timeout = 600
query_wait_timeout = 5
track_extra_parameters = statement_timeout,idle_in_transaction_session_timeout,lock_timeout
client_tls_sslmode = require
client_tls_cert_file = /run/chatbotgo/pgbouncer/server.crt
client_tls_key_file = /run/chatbotgo/pgbouncer/server.key
server_tls_sslmode = verify-full
server_tls_ca_file = /run/chatbotgo/certs/iris-ca.pem
server_tls_cert_file = /run/chatbotgo/pgbouncer/backend-client.crt
server_tls_key_file = /run/chatbotgo/pgbouncer/backend-client.key
EOF
)"
}

require_chatbotgo_pgbouncer_tls() {
  local file
  for file in server.crt server.key backend-client.crt backend-client.key; do
    require_boot_file_ready PGBOUNCER_TLS "$CHATBOTGO_PGBOUNCER_TLS_DIR/$file" || return 1
    if [[ "$file" == *.key ]]; then
      require_secret_file_ready PGBOUNCER_TLS "$CHATBOTGO_PGBOUNCER_TLS_DIR/$file" || return 1
      [[ "$(stat -c '%u' "$CHATBOTGO_PGBOUNCER_TLS_DIR/$file")" == 10001 ]] || {
        echo "[chatbotgo-redeploy] PgBouncer private keys must be owned by uid 10001 for the idmapped mount" >&2
        return 1
      }
    fi
  done
  require_boot_file_ready PGBOUNCER_CA "$CHATBOTGO_HOST_CERTS_DIR/iris-ca.pem"
}

chatbotgo_pgbouncer_config_digest() {
  {
    printf '%s\n' "$CHATBOTGO_PGBOUNCER_CONFIG" "$PGBOUNCER_IMAGE_ID" "$ROOT_DIR" "$CHATBOTGO_STATE_DIR"
    cat "$CHATBOTGO_QUADLET_SOURCE_DIR/chatbotgo-pgbouncer.container" "$CHATBOTGO_QUADLET_SOURCE_DIR/chatbotgo.network" \
      "$ROOT_DIR/deploy/pgbouncer/pg_hba.conf" "$ROOT_DIR/deploy/pgbouncer/stats-users.txt"
  } | sha256sum | awk '{ print $1 }'
}

stage_chatbotgo_pgbouncer_config() {
  local candidate="${CHATBOTGO_PGBOUNCER_CONFIG_DIR}.candidate"
  install -Z -d -m 0755 -- "$candidate"
  printf '%s\n' "$CHATBOTGO_PGBOUNCER_CONFIG" >"$candidate/pgbouncer.ini"
  cp -- "$ROOT_DIR/deploy/pgbouncer/pg_hba.conf" "$ROOT_DIR/deploy/pgbouncer/stats-users.txt" "$candidate/"
  chmod 0644 -- "$candidate/pgbouncer.ini" "$candidate/pg_hba.conf" "$candidate/stats-users.txt"
}

activate_chatbotgo_pgbouncer_config() {
  if [[ -d "$CHATBOTGO_PGBOUNCER_CONFIG_DIR" ]]; then
    [[ -e "${CHATBOTGO_PGBOUNCER_CONFIG_DIR}.previous" ]] || cp -a -- "$CHATBOTGO_PGBOUNCER_CONFIG_DIR" "${CHATBOTGO_PGBOUNCER_CONFIG_DIR}.previous"
    rm -rf -- "$CHATBOTGO_PGBOUNCER_CONFIG_DIR"
  fi
  mv -- "${CHATBOTGO_PGBOUNCER_CONFIG_DIR}.candidate" "$CHATBOTGO_PGBOUNCER_CONFIG_DIR"
}

require_unchanged_chatbotgo_pgbouncer() {
  local running_image digest
  if ! cmp -s <(printf '%s\n' "$CHATBOTGO_PGBOUNCER_CONFIG") "$CHATBOTGO_PGBOUNCER_CONFIG_DIR/pgbouncer.ini" ||
    ! cmp -s "$ROOT_DIR/deploy/pgbouncer/pg_hba.conf" "$CHATBOTGO_PGBOUNCER_CONFIG_DIR/pg_hba.conf" ||
    ! cmp -s "$ROOT_DIR/deploy/pgbouncer/stats-users.txt" "$CHATBOTGO_PGBOUNCER_CONFIG_DIR/stats-users.txt"; then
    echo "[chatbotgo-redeploy] app-only cannot change or repair the installed PgBouncer configuration" >&2
    return 1
  fi
  running_image="$(podman inspect --format '{{.Image}}' chatbotgo-pgbouncer 2>/dev/null || true)"
  digest="$(podman inspect --format '{{index .Config.Labels "io.iris.config-digest"}}' chatbotgo-pgbouncer 2>/dev/null || true)"
  if [[ "$(chatbotgo_container_health chatbotgo-pgbouncer)" != healthy || "sha256:${running_image#sha256:}" != "$PGBOUNCER_IMAGE_ID" || "$digest" != "$CHATBOTGO_PGBOUNCER_CONFIG_DIGEST" ]]; then
    echo "[chatbotgo-redeploy] app-only requires unchanged healthy PgBouncer image, capacity and configuration; run a full redeploy" >&2
    return 1
  fi
}
