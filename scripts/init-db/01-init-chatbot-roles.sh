#!/bin/sh
set -eu
set +x

# Role reconciliation can run with server slow/error logging enabled. Keep
# credential SQL out of both server logs and psql startup/echo customization.
PGOPTIONS="${PGOPTIONS:+$PGOPTIONS }-c log_statement=none -c log_min_duration_statement=-1 \
-c log_min_duration_sample=-1 -c log_transaction_sample_rate=0 \
-c log_min_error_statement=panic -c log_min_messages=panic \
-c log_parameter_max_length=0 -c log_parameter_max_length_on_error=0 \
-c debug_print_parse=off -c debug_print_rewritten=off -c debug_print_plan=off \
-c auto_explain.log_min_duration=-1 -c pg_stat_statements.track=none \
-c track_activities=off -c password_encryption=scram-sha-256 -c client_encoding=UTF8"
export PGOPTIONS
export PGAPPNAME=chatbotgo-role-bootstrap

CHATBOT_DB_NAME="${POSTGRES_DB:-chatbot}"
CHATBOT_DB_USER="${CHATBOT_DB_USER:-chatbot_runtime}"
CHATBOT_DB_MIGRATOR_USER="${CHATBOT_DB_MIGRATOR_USER:-chatbot_migrator}"
CHATBOT_EXPORTER_USER="${CHATBOT_EXPORTER_USER:-postgres_exporter}"

if [ -z "${CHATBOT_DB_PASSWORD:-}" ]; then
  echo "CHATBOT_DB_PASSWORD is empty. The runtime role cannot be created." >&2
  exit 1
fi
if [ -z "${CHATBOT_DB_MIGRATOR_PASSWORD:-}" ]; then
  echo "CHATBOT_DB_MIGRATOR_PASSWORD is empty. The migration role cannot be created." >&2
  exit 1
fi
if [ -z "${POSTGRES_EXPORTER_PASSWORD:-}" ]; then
  echo "POSTGRES_EXPORTER_PASSWORD is empty. The exporter role cannot be created." >&2
  exit 1
fi
export CHATBOT_DB_PASSWORD CHATBOT_DB_MIGRATOR_PASSWORD POSTGRES_EXPORTER_PASSWORD

psql -X -v ON_ERROR_STOP=1 -v ECHO=none -v ECHO_HIDDEN=off -v VERBOSITY=sqlstate \
  --username "${POSTGRES_USER}" \
  --dbname "postgres" \
  --set=chatbot_db="${CHATBOT_DB_NAME}" \
  --set=chatbot_user="${CHATBOT_DB_USER}" \
  --set=chatbot_migrator_user="${CHATBOT_DB_MIGRATOR_USER}" \
  --set=exporter_user="${CHATBOT_EXPORTER_USER}" <<'EOSQL'
\getenv chatbot_user_password CHATBOT_DB_PASSWORD
\getenv chatbot_migrator_password CHATBOT_DB_MIGRATOR_PASSWORD
\getenv exporter_user_password POSTGRES_EXPORTER_PASSWORD

SELECT format('CREATE ROLE %I LOGIN PASSWORD %L', :'chatbot_user', :'chatbot_user_password')
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'chatbot_user') \gexec

SELECT format(
  'ALTER ROLE %I WITH LOGIN NOSUPERUSER NOCREATEDB NOCREATEROLE NOREPLICATION INHERIT PASSWORD %L',
  :'chatbot_user', :'chatbot_user_password'
) \gexec

SELECT format('CREATE ROLE %I LOGIN PASSWORD %L', :'chatbot_migrator_user', :'chatbot_migrator_password')
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'chatbot_migrator_user') \gexec

SELECT format(
  'ALTER ROLE %I WITH LOGIN NOSUPERUSER NOCREATEDB NOCREATEROLE NOREPLICATION INHERIT PASSWORD %L',
  :'chatbot_migrator_user', :'chatbot_migrator_password'
) \gexec

SELECT format('CREATE ROLE %I LOGIN PASSWORD %L', :'exporter_user', :'exporter_user_password')
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'exporter_user') \gexec

SELECT format(
  'ALTER ROLE %I WITH LOGIN NOSUPERUSER NOCREATEDB NOCREATEROLE NOREPLICATION INHERIT PASSWORD %L',
  :'exporter_user', :'exporter_user_password'
) \gexec

SELECT format('GRANT pg_monitor TO %I', :'exporter_user') \gexec

-- 런타임 role에는 DDL 소유권을 주지 않고 migration role만 database owner로 둔다.
SELECT format('ALTER DATABASE %I OWNER TO %I', :'chatbot_db', :'chatbot_migrator_user') \gexec
EOSQL

psql -X -v ON_ERROR_STOP=1 -v ECHO=none -v ECHO_HIDDEN=off -v VERBOSITY=sqlstate \
  --username "${POSTGRES_USER}" \
  --dbname "${CHATBOT_DB_NAME}" \
  --set=chatbot_user="${CHATBOT_DB_USER}" \
  --set=chatbot_migrator_user="${CHATBOT_DB_MIGRATOR_USER}" <<'EOSQL'
SELECT format('REASSIGN OWNED BY %I TO %I', :'chatbot_user', :'chatbot_migrator_user') \gexec
SELECT format('ALTER SCHEMA public OWNER TO %I', :'chatbot_migrator_user') \gexec
REVOKE CREATE ON SCHEMA public FROM PUBLIC;
SELECT format('REVOKE CREATE ON SCHEMA public FROM %I', :'chatbot_user') \gexec
SELECT format('REVOKE CREATE ON DATABASE %I FROM %I', current_database(), :'chatbot_user') \gexec

-- 기존 membership/PUBLIC 권한은 임의로 회수하지 않고, 남은 DDL 권한이 있으면 배포를 거부한다.
SELECT set_config('chatbotgo.runtime_role', :'chatbot_user', false);
SELECT set_config('chatbotgo.migrator_role', :'chatbot_migrator_user', false);
DO $policy$
BEGIN
  IF has_database_privilege(current_setting('chatbotgo.runtime_role'), current_database(), 'CREATE')
    OR has_schema_privilege(current_setting('chatbotgo.runtime_role'), 'public', 'CREATE')
    OR pg_has_role(current_setting('chatbotgo.runtime_role'), current_setting('chatbotgo.migrator_role'), 'SET') THEN
    RAISE EXCEPTION 'runtime role retains CREATE or migrator SET ROLE authority; review inherited or PUBLIC grants';
  END IF;
END
$policy$;

SELECT format('GRANT CONNECT ON DATABASE %I TO %I', current_database(), :'chatbot_user') \gexec
SELECT format('GRANT USAGE ON SCHEMA public TO %I', :'chatbot_user') \gexec
SELECT format('GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA public TO %I', :'chatbot_user') \gexec
SELECT format('GRANT USAGE, SELECT, UPDATE ON ALL SEQUENCES IN SCHEMA public TO %I', :'chatbot_user') \gexec
SELECT format('GRANT EXECUTE ON ALL FUNCTIONS IN SCHEMA public TO %I', :'chatbot_user') \gexec
SELECT format('ALTER DEFAULT PRIVILEGES FOR ROLE %I IN SCHEMA public GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO %I', :'chatbot_migrator_user', :'chatbot_user') \gexec
SELECT format('ALTER DEFAULT PRIVILEGES FOR ROLE %I IN SCHEMA public GRANT USAGE, SELECT, UPDATE ON SEQUENCES TO %I', :'chatbot_migrator_user', :'chatbot_user') \gexec
SELECT format('ALTER DEFAULT PRIVILEGES FOR ROLE %I IN SCHEMA public GRANT EXECUTE ON FUNCTIONS TO %I', :'chatbot_migrator_user', :'chatbot_user') \gexec
EOSQL
