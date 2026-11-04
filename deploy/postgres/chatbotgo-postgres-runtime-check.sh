#!/bin/sh
# scripts/chatbotgo-redeploy.sh가 롤 정합 뒤 podman exec로 실행한다. runtime role이 루프백 TLS(scram)로 인증되고
# pg_stat_statements 확장이 있는지 확인한다. healthcheck에 두면 비밀번호 불일치·연결 슬롯 고갈이 postgres 정지로 번진다.
set -eu
export PGSSLMODE=require PGAPPNAME=chatbotgo-postgres-runtime-check
test "$(PGPASSWORD="$CHATBOT_DB_PASSWORD" psql -v ON_ERROR_STOP=1 --no-psqlrc \
  -h 127.0.0.1 -U chatbot_runtime -d chatbot -Atqc \
  "SELECT EXISTS (SELECT 1 FROM pg_extension WHERE extname = 'pg_stat_statements')")" = t
