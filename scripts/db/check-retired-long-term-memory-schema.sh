#!/usr/bin/env bash
set -euo pipefail

PSQL_BIN="${PSQL_BIN:-psql}"

psql_cmd=()
psql_mode=""
if [[ -n "${PSQL_DOCKER_COMPOSE_FILE:-}" ]]; then
  psql_mode="compose"
  compose_env_args=()
  if [[ -n "${PSQL_COMPOSE_ENV_FILE:-}" ]]; then
    compose_env_args+=(--env-file "$PSQL_COMPOSE_ENV_FILE")
  fi
  psql_cmd=(
    docker compose
    "${compose_env_args[@]}"
    -f "$PSQL_DOCKER_COMPOSE_FILE"
    exec -T "${PSQL_COMPOSE_SERVICE:-postgres}"
    psql
    -U "${PSQL_USER:-postgres}"
    -d "${PSQL_DB:-chatbot}"
  )
elif [[ -n "${DATABASE_URL:-}" ]]; then
  psql_mode="database-url"
else
  echo "[long-term-memory-schema-check] DATABASE_URL or PSQL_DOCKER_COMPOSE_FILE is required" >&2
  exit 1
fi

run_check_sql() {
  case "$psql_mode" in
    compose)
      "${psql_cmd[@]}" -X -qAt -v ON_ERROR_STOP=1
      ;;
    database-url)
      PGSERVICEFILE=/dev/null PGDATABASE="$DATABASE_URL" "$PSQL_BIN" -X -qAt -v ON_ERROR_STOP=1
      ;;
    *)
      echo "[long-term-memory-schema-check] internal error: unknown psql mode" >&2
      exit 1
      ;;
  esac
}

remaining="$(run_check_sql <<'SQL'
WITH retired(name, present) AS (
    VALUES
        ('extension pg_trgm', EXISTS (
            SELECT 1 FROM pg_extension WHERE extname = 'pg_trgm'
        )),
        ('table memories', to_regclass('public.memories') IS NOT NULL),
        ('table memory_capture_runs', to_regclass('public.memory_capture_runs') IS NOT NULL),
        ('column user_preferences.memory_enabled', EXISTS (
            SELECT 1
            FROM information_schema.columns
            WHERE table_schema = 'public'
              AND table_name = 'user_preferences'
              AND column_name = 'memory_enabled'
        )),
        ('column question_reply_outbox.capture_thread_id', EXISTS (
            SELECT 1
            FROM information_schema.columns
            WHERE table_schema = 'public'
              AND table_name = 'question_reply_outbox'
              AND column_name = 'capture_thread_id'
        )),
        ('column question_reply_outbox.memory_enabled', EXISTS (
            SELECT 1
            FROM information_schema.columns
            WHERE table_schema = 'public'
              AND table_name = 'question_reply_outbox'
              AND column_name = 'memory_enabled'
        ))
)
SELECT name
FROM retired
WHERE present
ORDER BY name;
SQL
)"

remaining="$(printf '%s\n' "$remaining" | sed '/^[[:space:]]*$/d')"
if [[ -n "$remaining" ]]; then
  echo "[long-term-memory-schema-check] retired schema is still present:" >&2
  while IFS= read -r item; do
    printf '  - %s\n' "$item" >&2
  done <<<"$remaining"
  echo "[long-term-memory-schema-check] apply scripts/migrations/0029_drop_long_term_memory.sql through cmd/db-migrate, then rerun this check" >&2
  exit 1
fi

echo "[long-term-memory-schema-check] retired schema absent"
