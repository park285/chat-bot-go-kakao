SELECT count(*) || ':' || encode(sha256(convert_to(string_agg(to_jsonb(s)::text, E'\n' ORDER BY filename COLLATE "C"), 'UTF8')), 'hex')
FROM public.schema_migrations AS s
HAVING current_setting('transaction_read_only') = 'on'
   AND session_user = 'chatbot_migrator'
   AND current_user = session_user
   AND current_database() = 'chatbot'
   AND SYSTEM_USER = 'scram-sha-256:chatbot_migrator'
   AND pg_catalog.current_setting('server_version_num')::integer / 10000 = 19
   AND (SELECT ssl FROM pg_catalog.pg_stat_ssl WHERE pid = pg_catalog.pg_backend_pid())
   AND count(*) > 0
