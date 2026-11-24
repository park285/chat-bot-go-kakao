DO $hold$
BEGIN
  IF EXISTS (SELECT 1 FROM pg_catalog.pg_roles WHERE rolname = 'chatbot_runtime') THEN
    ALTER ROLE chatbot_runtime NOLOGIN;
  END IF;
END
$hold$;
SELECT count(*) = 0 FROM pg_catalog.pg_stat_activity WHERE usename = 'chatbot_runtime';
