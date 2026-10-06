#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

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

echo "database runtime and migration role separation contract passed"
