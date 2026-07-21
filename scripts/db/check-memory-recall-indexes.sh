#!/usr/bin/env bash
set -euo pipefail

query=$(cat <<'SQL'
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
)

run_psql() {
    if [[ -n "${PSQL_DOCKER_COMPOSE_FILE:-}" ]]; then
        local -a compose=(docker compose)

        if [[ -n "${PSQL_COMPOSE_ENV_FILE:-}" ]]; then
            compose+=(--env-file "$PSQL_COMPOSE_ENV_FILE")
        fi

        compose+=(-f "$PSQL_DOCKER_COMPOSE_FILE" exec -T postgres psql -U postgres -d chatbot)
        "${compose[@]}" -v ON_ERROR_STOP=1 -At -c "$query"

        return
    fi

    if [[ -z "${DATABASE_URL:-}" ]]; then
        echo "DATABASE_URL or PSQL_DOCKER_COMPOSE_FILE is required" >&2
        return 1
    fi

    PGDATABASE="$DATABASE_URL" psql -v ON_ERROR_STOP=1 -At -c "$query"
}

remaining="$(run_psql)"
remaining="$(printf '%s\n' "$remaining" | sed '/^[[:space:]]*$/d')"

if [[ -n "$remaining" ]]; then
    echo "long-term memory schema removal is incomplete:" >&2
    while IFS= read -r item; do
        printf '  - %s\n' "$item" >&2
    done <<<"$remaining"
    echo "run cmd/db-migrate through scripts/chatbotgo-redeploy.sh so migration 0028_drop_long_term_memory.sql is applied" >&2
    exit 1
fi

echo "long-term memory schema removed: ready"
