SELECT 'relation', c.relname::text, c.relkind::text, pg_get_userbyid(c.relowner),
       c.relrowsecurity::text, c.relforcerowsecurity::text, coalesce(c.relacl::text, '')
FROM pg_class c WHERE c.relnamespace = 'public'::regnamespace
UNION ALL
SELECT 'function', p.oid::regprocedure::text, p.prokind::text, pg_get_userbyid(p.proowner),
       p.prosecdef::text, coalesce(p.proconfig::text, ''), coalesce(p.proacl::text, '')
FROM pg_proc p WHERE p.pronamespace = 'public'::regnamespace
UNION ALL
SELECT 'defaults', pg_get_userbyid(d.defaclrole), d.defaclobjtype::text, '', '', '', d.defaclacl::text
FROM pg_default_acl d WHERE d.defaclnamespace = 'public'::regnamespace
UNION ALL
SELECT 'schema', n.nspname, '', pg_get_userbyid(n.nspowner), '', '', coalesce(n.nspacl::text, '')
FROM pg_namespace n WHERE n.nspname = 'public'
UNION ALL
SELECT 'database', '', '', pg_get_userbyid(d.datdba), '', '', coalesce(d.datacl::text, '')
FROM pg_database d WHERE d.datname = current_database()
UNION ALL
SELECT 'database-settings', '', '', '', '', '', s.setconfig::text
FROM pg_db_role_setting s JOIN pg_database d ON d.oid = s.setdatabase
WHERE s.setrole = 0 AND d.datname = current_database()
UNION ALL
SELECT 'sequence', sequencename::text, data_type::text, sequenceowner::text,
       concat_ws(':', start_value, min_value, max_value), concat_ws(':', increment_by, cycle), cache_size::text
FROM pg_sequences WHERE schemaname = 'public'
ORDER BY 1, 2, 3, 4, 5, 6, 7;
