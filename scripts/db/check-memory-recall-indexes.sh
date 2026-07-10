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
  echo "[memory-recall-index-check] DATABASE_URL or PSQL_DOCKER_COMPOSE_FILE is required" >&2
  exit 1
fi

run_check_sql() {
  case "$psql_mode" in
    compose)
      "${psql_cmd[@]}" -X -qAt -F '|' -v ON_ERROR_STOP=1
      ;;
    database-url)
      PGSERVICEFILE=/dev/null PGDATABASE="$DATABASE_URL" "$PSQL_BIN" -X -qAt -F '|' -v ON_ERROR_STOP=1
      ;;
    *)
      echo "[memory-recall-index-check] internal error: unknown psql mode" >&2
      exit 1
      ;;
  esac
}

rows="$(run_check_sql <<'SQL'
WITH required(index_name) AS (
    VALUES
        ('idx_memories_body_expr_trgm'),
        ('idx_memories_updated_at_id'),
        ('idx_memories_search_document_expr_trgm'),
        ('idx_memories_summary_expr_trgm'),
        ('idx_memories_title_expr_trgm')
),
observed AS (
    SELECT
        c.relname AS index_name,
        i.indisready,
        i.indisvalid,
        table_ns.nspname AS table_schema,
        indexed_table.relname AS table_name,
        access_method.amname AS access_method,
        i.indnkeyatts,
        i.indnatts,
        i.indisunique,
        i.indisprimary,
        i.indisexclusion,
        i.indpred IS NULL AS has_no_predicate,
        ARRAY(
            SELECT pg_get_indexdef(i.indexrelid, key_position, true)
            FROM generate_series(1, i.indnkeyatts::integer) AS key_position
            ORDER BY key_position
        ) AS key_definitions,
        ARRAY(
            SELECT opclass.opcname::text
            FROM unnest(i.indclass::oid[]) WITH ORDINALITY AS configured(opclass_oid, key_position)
            JOIN pg_opclass opclass ON opclass.oid = configured.opclass_oid
            ORDER BY configured.key_position
        ) AS opclasses
    FROM pg_class c
    JOIN pg_namespace n ON n.oid = c.relnamespace
    JOIN pg_index i ON i.indexrelid = c.oid
    JOIN pg_class indexed_table ON indexed_table.oid = i.indrelid
    JOIN pg_namespace table_ns ON table_ns.oid = indexed_table.relnamespace
    JOIN pg_am access_method ON access_method.oid = c.relam
    WHERE n.nspname = 'public'
      AND c.relname IN (
        'idx_memories_title_expr_trgm',
        'idx_memories_summary_expr_trgm',
        'idx_memories_body_expr_trgm',
        'idx_memories_search_document_expr_trgm',
        'idx_memories_updated_at_id'
      )
),
checked AS (
    SELECT
        r.index_name,
        COALESCE(o.indisready, false) AS indisready,
        COALESCE(o.indisvalid, false) AS indisvalid,
        COALESCE(
            o.table_schema = 'public'
            AND o.table_name = 'memories'
            AND o.indnatts = o.indnkeyatts
            AND NOT o.indisunique
            AND NOT o.indisprimary
            AND NOT o.indisexclusion
            AND o.has_no_predicate
            AND CASE r.index_name
                WHEN 'idx_memories_title_expr_trgm' THEN
                    o.access_method = 'gin'
                    AND o.indnkeyatts = 1
                    AND o.key_definitions = ARRAY['COALESCE(title, ''''::text)']::text[]
                    AND o.opclasses = ARRAY['gin_trgm_ops']::text[]
                WHEN 'idx_memories_summary_expr_trgm' THEN
                    o.access_method = 'gin'
                    AND o.indnkeyatts = 1
                    AND o.key_definitions = ARRAY['COALESCE(summary, ''''::text)']::text[]
                    AND o.opclasses = ARRAY['gin_trgm_ops']::text[]
                WHEN 'idx_memories_body_expr_trgm' THEN
                    o.access_method = 'gin'
                    AND o.indnkeyatts = 1
                    AND o.key_definitions = ARRAY['COALESCE(body, ''''::text)']::text[]
                    AND o.opclasses = ARRAY['gin_trgm_ops']::text[]
                WHEN 'idx_memories_search_document_expr_trgm' THEN
                    o.access_method = 'gin'
                    AND o.indnkeyatts = 1
                    AND o.opclasses = ARRAY['gin_trgm_ops']::text[]
                    AND o.key_definitions[1] LIKE '%COALESCE(title, ''''::text)%'
                    AND o.key_definitions[1] LIKE '%COALESCE(summary, ''''::text)%'
                    AND o.key_definitions[1] LIKE '%COALESCE(body, ''''::text)%'
                    AND strpos(o.key_definitions[1], 'COALESCE(title') < strpos(o.key_definitions[1], 'COALESCE(summary')
                    AND strpos(o.key_definitions[1], 'COALESCE(summary') < strpos(o.key_definitions[1], 'COALESCE(body')
                    AND length(o.key_definitions[1]) - length(replace(o.key_definitions[1], 'COALESCE(', '')) = 3 * length('COALESCE(')
                    AND length(o.key_definitions[1]) - length(replace(o.key_definitions[1], '||', '')) = 4 * length('||')
                    AND length(o.key_definitions[1]) - length(replace(o.key_definitions[1], chr(10), '')) = 2
                WHEN 'idx_memories_updated_at_id' THEN
                    o.access_method = 'btree'
                    AND o.indnkeyatts = 2
                    AND o.key_definitions = ARRAY['updated_at', 'id']::text[]
                    AND o.opclasses = ARRAY['timestamptz_ops', 'text_ops']::text[]
                ELSE false
            END,
            false
        ) AS definition_ok
    FROM required r
    LEFT JOIN observed o ON o.index_name = r.index_name
)
SELECT index_name, indisready, indisvalid, definition_ok
FROM checked
ORDER BY index_name;
SQL
)"

bad=0
count=0

while IFS='|' read -r index_name ready valid definition_ok; do
  [[ -z "$index_name" ]] && continue
  count=$((count + 1))

  if [[ "$ready" != "t" || "$valid" != "t" || "$definition_ok" != "t" ]]; then
    echo "[memory-recall-index-check] ${index_name} ready=${ready} valid=${valid} definition_ok=${definition_ok}" >&2
    bad=1
  fi
done <<<"$rows"

if [[ "$count" -ne 5 ]]; then
  echo "[memory-recall-index-check] expected 5 memory hot-path index rows, got ${count}" >&2
  bad=1
fi

if [[ "$bad" -ne 0 ]]; then
  cat >&2 <<'EOF'
[memory-recall-index-check] memory hot-path indexes are missing, invalid, not ready, or structurally incorrect.
[memory-recall-index-check] Cleanup contract:
  DROP INDEX CONCURRENTLY IF EXISTS idx_memories_title_expr_trgm;
  DROP INDEX CONCURRENTLY IF EXISTS idx_memories_summary_expr_trgm;
  DROP INDEX CONCURRENTLY IF EXISTS idx_memories_body_expr_trgm;
  DROP INDEX CONCURRENTLY IF EXISTS idx_memories_search_document_expr_trgm;
  DROP INDEX CONCURRENTLY IF EXISTS idx_memories_updated_at_id;
  Reapply scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql with the same DB access path used for this check.
  Reapply scripts/db/maintenance/pg18-final-query-optimization-indexes.sql if idx_memories_updated_at_id is missing or invalid.
  In deploy, run psql inside the infra postgres container, for example:
    docker compose --env-file "$CHATBOTGO_COMMON_ENV_FILE" -f deploy/compose/infra.yml exec -T postgres psql -U postgres -d chatbot -f - < scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql
    docker compose --env-file "$CHATBOTGO_COMMON_ENV_FILE" -f deploy/compose/infra.yml exec -T postgres psql -U postgres -d chatbot -f - < scripts/db/maintenance/pg18-final-query-optimization-indexes.sql
  Outside deploy, use a host-reachable DATABASE_URL:
    PGSERVICEFILE=/dev/null PGDATABASE="$DATABASE_URL" psql -f scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql
    PGSERVICEFILE=/dev/null PGDATABASE="$DATABASE_URL" psql -f scripts/db/maintenance/pg18-final-query-optimization-indexes.sql
[memory-recall-index-check] Re-run this check after cleanup. Do not add these maintenance-only indexes to VerifyRequiredSchema.
EOF
  exit 1
fi

echo "[memory-recall-index-check] memory hot-path indexes ready: 5/5"
