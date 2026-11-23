SELECT relname FROM pg_catalog.pg_class WHERE relnamespace='public'::regnamespace
AND relkind IN ('r','p') AND relname NOT IN ('schema_migrations','chatbot_valkey_cutover') ORDER BY oid
