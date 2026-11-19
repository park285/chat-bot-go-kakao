SELECT CASE
    WHEN to_regclass('public.schema_migrations') IS NOT NULL THEN
        CASE WHEN EXISTS (
            SELECT FROM pg_class c
            WHERE c.oid = to_regclass('public.schema_migrations')
              AND c.relkind = 'r' AND c.relpersistence = 'p' AND NOT c.relrowsecurity
              AND c.relnatts = 2 AND NOT c.relispartition AND NOT c.relhassubclass AND NOT c.relhasrules
              AND NOT EXISTS (SELECT FROM pg_inherits i WHERE i.inhrelid = c.oid)
              AND NOT EXISTS (SELECT FROM pg_trigger t WHERE t.tgrelid = c.oid AND NOT t.tgisinternal)
              AND EXISTS (SELECT FROM pg_attribute a WHERE a.attrelid = c.oid AND a.attnum = 1
                          AND a.attgenerated = '' AND a.attidentity = '' AND NOT a.atthasdef
                          AND a.attname = 'filename' AND a.atttypid = 'text'::regtype AND a.attnotnull)
              AND EXISTS (SELECT FROM pg_attribute a WHERE a.attrelid = c.oid AND a.attnum = 2
                          AND a.attgenerated = '' AND a.attidentity = '' AND a.atthasdef
                          AND a.attname = 'applied_at' AND a.atttypid = 'timestamptz'::regtype AND a.attnotnull)
              AND EXISTS (SELECT FROM pg_attrdef a WHERE a.adrelid = c.oid AND a.adnum = 2
                          AND pg_get_expr(a.adbin, a.adrelid) = 'now()')
              AND EXISTS (SELECT FROM pg_constraint k WHERE k.conrelid = c.oid AND k.contype = 'p'
                          AND k.convalidated AND k.conkey = ARRAY[1]::smallint[])
        ) THEN 'ledger' ELSE 'invalid ledger schema' END
    WHEN EXISTS (
        SELECT FROM pg_depend d
        JOIN pg_namespace n ON d.refclassid = 'pg_namespace'::regclass AND n.oid = d.refobjid
        WHERE n.nspname = 'public' AND d.classid <> 'pg_default_acl'::regclass
          AND NOT (d.classid = 'pg_extension'::regclass AND EXISTS (
              SELECT FROM pg_extension e WHERE e.oid = d.objid AND e.extname = 'pg_stat_statements'
          )) AND NOT EXISTS (
              SELECT FROM pg_depend member JOIN pg_extension e ON member.refobjid = e.oid
              WHERE member.classid = d.classid AND member.objid = d.objid AND member.deptype = 'e'
                AND member.refclassid = 'pg_extension'::regclass AND e.extname = 'pg_stat_statements'
          )
    ) OR EXISTS (SELECT FROM pg_namespace WHERE nspname <> 'public' AND nspname <> 'information_schema'
                 AND nspname !~ '^pg_') THEN 'objects without a migration ledger'
    ELSE 'empty'
END AS catalog;
