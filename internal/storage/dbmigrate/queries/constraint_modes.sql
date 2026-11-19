WITH modes AS (
    SELECT format('%I.%I', n.nspname, c.conname) AS target,
           bool_or(c.condeferred) AS initially_deferred,
           bool_or(c.condeferred) <> bool_and(c.condeferred) AS ambiguous
    FROM pg_catalog.pg_constraint c
    JOIN pg_catalog.pg_namespace n ON n.oid = c.connamespace
    WHERE NOT pg_catalog.pg_is_other_temp_schema(n.oid)
    GROUP BY n.oid, n.nspname, c.conname
    HAVING bool_or(c.condeferrable)
)
SELECT coalesce('SET CONSTRAINTS ' || string_agg(target, ', ') || ' IMMEDIATE', ''),
       coalesce('SET CONSTRAINTS ' || string_agg(target, ', ') FILTER (WHERE initially_deferred) || ' DEFERRED', ''),
       coalesce(min(target) FILTER (WHERE ambiguous), '')
FROM modes;
