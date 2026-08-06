#!/bin/sh
set -eu

CHATBOT_DB_NAME="${POSTGRES_DB:-chatbot}"
CHATBOT_DB_USER="${CHATBOT_DB_USER:-chatbot_runtime}"
CHATBOT_EXPORTER_USER="${CHATBOT_EXPORTER_USER:-postgres_exporter}"

if [ -z "${CHATBOT_DB_PASSWORD:-}" ]; then
  echo "CHATBOT_DB_PASSWORD is empty. The runtime role cannot be created." >&2
  exit 1
fi
if [ -z "${POSTGRES_EXPORTER_PASSWORD:-}" ]; then
  echo "POSTGRES_EXPORTER_PASSWORD is empty. The exporter role cannot be created." >&2
  exit 1
fi
export CHATBOT_DB_PASSWORD POSTGRES_EXPORTER_PASSWORD

psql -v ON_ERROR_STOP=1 \
  --username "${POSTGRES_USER}" \
  --dbname "postgres" \
  --set=chatbot_db="${CHATBOT_DB_NAME}" \
  --set=chatbot_user="${CHATBOT_DB_USER}" \
  --set=exporter_user="${CHATBOT_EXPORTER_USER}" <<'EOSQL'
\getenv chatbot_user_password CHATBOT_DB_PASSWORD
\getenv exporter_user_password POSTGRES_EXPORTER_PASSWORD

SELECT format('CREATE ROLE %I LOGIN PASSWORD %L', :'chatbot_user', :'chatbot_user_password')
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'chatbot_user') \gexec

SELECT format(
  'ALTER ROLE %I WITH LOGIN NOSUPERUSER NOCREATEDB NOCREATEROLE NOREPLICATION INHERIT PASSWORD %L',
  :'chatbot_user', :'chatbot_user_password'
) \gexec

SELECT format('CREATE ROLE %I LOGIN PASSWORD %L', :'exporter_user', :'exporter_user_password')
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'exporter_user') \gexec

SELECT format(
  'ALTER ROLE %I WITH LOGIN NOSUPERUSER NOCREATEDB NOCREATEROLE NOREPLICATION INHERIT PASSWORD %L',
  :'exporter_user', :'exporter_user_password'
) \gexec

SELECT format('GRANT pg_monitor TO %I', :'exporter_user') \gexec

-- entrypoint가 POSTGRES_DB를 이미 만들어 두므로 소유자만 넘긴다.
SELECT format('ALTER DATABASE %I OWNER TO %I', :'chatbot_db', :'chatbot_user') \gexec
EOSQL
