#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

rg -q 'ALTER DATABASE %I OWNER TO %I.*chatbot_migrator_user' "$ROOT_DIR/scripts/init-db/01-init-chatbot-roles.sh"
rg -q 'REASSIGN OWNED BY %I TO %I.*chatbot_user.*chatbot_migrator_user' "$ROOT_DIR/scripts/init-db/01-init-chatbot-roles.sh"
rg -q 'DATABASE_MIGRATION_URL' "$ROOT_DIR/internal/config/load_database.go" "$ROOT_DIR/cmd/db-migrate/main.go"
rg -q 'db-migrate-chatbotgo' "$ROOT_DIR/deploy/compose/chatbotgo.yml" "$ROOT_DIR/scripts/chatbotgo-redeploy.sh"

if awk '
  /^  bot-chatbotgo:/ { in_bot = 1; next }
  in_bot && /^  [[:alnum:]_-]+:/ { exit }
  in_bot { print }
' "$ROOT_DIR/deploy/compose/chatbotgo.yml" | rg -q 'DATABASE_MIGRATION_URL'; then
  echo "runtime bot service must not receive DATABASE_MIGRATION_URL" >&2
  exit 1
fi

migrator_block="$(awk '
  /^  db-migrate-chatbotgo:/ { in_migrator = 1; next }
  in_migrator && /^  [[:alnum:]_-]+:/ { exit }
  in_migrator { print }
' "$ROOT_DIR/deploy/compose/chatbotgo.yml")"
bot_block="$(awk '
  /^  bot-chatbotgo:/ { in_bot = 1; next }
  in_bot && /^  [[:alnum:]_-]+:/ { exit }
  in_bot { print }
' "$ROOT_DIR/deploy/compose/chatbotgo.yml")"

rg -q '/etc/stack-secrets/chatbotgo/migrator:/run/chatbotgo/migrator:ro' <<<"$migrator_block"
if rg -q '/run/chatbotgo/migrator|DATABASE_MIGRATION_URL' <<<"$bot_block"; then
  echo "runtime bot service must not receive migrator credentials or mounts" >&2
  exit 1
fi

rg -q 'CHATBOTGO_VALIDATED_MIGRATION_URL' "$ROOT_DIR/scripts/chatbotgo-redeploy.sh"
rg -q -- '-e DATABASE_MIGRATION_URL -e DATABASE_MIGRATION_URL_FILE db-migrate-chatbotgo' "$ROOT_DIR/scripts/chatbotgo-redeploy.sh"

echo "database runtime and migration role separation contract passed"
