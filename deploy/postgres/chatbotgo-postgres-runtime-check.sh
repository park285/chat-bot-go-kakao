#!/bin/sh
# 기존 PG 컨테이너의 비밀을 재사용하며 pooler 준비 뒤에만 실행한다.
set -eu
set +x
export PGSSLMODE=verify-full PGSSLROOTCERT=/run/chatbotgo/certs/iris-ca.pem
export PGAPPNAME=chatbotgo-postgres-runtime-check PGCONNECT_TIMEOUT=5
test "$(PGPASSWORD="$CHATBOT_DB_PASSWORD" psql -v ON_ERROR_STOP=1 --no-psqlrc \
  -w -h chatbotgo-pgbouncer -p 6432 -U chatbot_runtime -d chatbot -Atqc \
  "SELECT current_user = 'chatbot_runtime' AND current_database() = 'chatbot'
    AND EXISTS (SELECT 1 FROM pg_extension WHERE extname = 'pg_stat_statements')")" = t
