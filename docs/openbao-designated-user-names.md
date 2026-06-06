# ChatBotGo designated user names runbook

Status: active
Scope: ChatBotGo fixed display-name map (`DESIGNATED_USER_NAMES`)

## Purpose

`DESIGNATED_USER_NAMES` maps a Kakao user id to a designated display name. ChatBotGo uses it to render the `고정닉 : [...]` line in nickname-history and member-identity responses.

## Source of Truth

- Production source of truth: OpenBao `kv/prod/chatbotgo/bot-env`, key `DESIGNATED_USER_NAMES`
- Rendered runtime file: `/run/chatbotgo/bot.env`
- Compose input: `deploy/compose/chatbotgo.yml` reads `/run/chatbotgo/common.env` and `/run/chatbotgo/bot.env`
- Runtime effect: the bot container must be recreated after the rendered env changes

Do not commit real user ids or the full map value. Treat the map as user identity data even though it is not a token.

## Update Rules

- Updating `DESIGNATED_USER_NAMES` is a live OpenBao KV write.
- The existing helper replaces the whole map, not one entry.
- The helper can print the full map value; do not paste that output into issues, PRs, chat transcripts, or logs.
- If OpenBao Agent does not render the changed value, restart only `openbao-agent-chatbotgo.service`.
- Apply the env-only change with `scripts/chatbotgo-redeploy.sh --no-build`.

## Redacted Verification

Verify with counts rather than values:

- before update: target partial match count is exactly `1`
- after KV patch: KV version increased
- after render: old target match count is `0`, new designated name match count is `1`
- after recreate: container env has the same counts
- service health: `GET /health` and `GET /ready` return ok/ready
- container status: `bot-chatbotgo` is healthy

For env-only redeploys, a host/container binary hash mismatch from `scripts/chatbotgo-redeploy.sh --no-build` is not itself evidence that the env failed to apply. Treat it as a separate binary-sync signal. Env success requires container recreation plus the redacted env counts and health checks above.

## Private Procedure

The command-level runbook lives in the private OpenBao stack document:

```text
/home/kapu/work/openbao-secrets-stack/docs/08-current-env-centralization.md
```

Use that document for maintenance-token handling, Agent render checks, and redacted awk verification snippets.
