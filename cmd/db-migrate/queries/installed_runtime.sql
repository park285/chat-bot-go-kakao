SELECT pg_catalog.current_database() = 'chatbot'
   AND session_user = 'chatbot_runtime'
   AND current_user = session_user
   AND SYSTEM_USER = 'scram-sha-256:chatbot_runtime'
   AND pg_catalog.current_setting('server_version_num')::integer / 10000 = 19
   AND pg_catalog.current_setting('transaction_read_only') = 'on'
   AND (SELECT ssl FROM pg_catalog.pg_stat_ssl WHERE pid = pg_catalog.pg_backend_pid())
