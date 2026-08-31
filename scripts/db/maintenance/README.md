# Database maintenance SQL

This directory contains operator-run SQL that is not applied by the runtime bootstrap path.

## pg18-nickname-projection-index.sql

Large live databases can create the nickname projection history index without a write-blocking migration lock:

```bash
PGSERVICEFILE=/dev/null PGDATABASE="$DATABASE_URL" \
  psql -f scripts/db/maintenance/pg18-nickname-projection-index.sql
```

With the Compose PostgreSQL service, stream the host file over stdin because the repository path is not mounted in the container:

```bash
CHATBOTGO_COMMON_ENV_FILE="$CHATBOTGO_COMMON_ENV_FILE" ./scripts/chatbotgo-compose.sh --infra \
  exec -T postgres psql -U postgres -d chatbot -f - \
  < scripts/db/maintenance/pg18-nickname-projection-index.sql
```

Run it with autocommit enabled. PostgreSQL rejects `CREATE INDEX CONCURRENTLY` inside an explicit transaction block. New installs are covered by `scripts/migrations/0013_recall_projection_indexes.sql`; if the manual index already exists, that migration is an `IF NOT EXISTS` no-op.

## pg18-observe-chatbotgo.sql

This read-only observation query reports PostgreSQL activity and index usage for runtime diagnostics. Run it with `psql` against the target database and do not store its output in the repository.
