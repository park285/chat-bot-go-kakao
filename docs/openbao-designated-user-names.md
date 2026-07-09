# ChatBotGo designated user names runbook

Status: active
Scope: ChatBotGo fixed display-name map (`DESIGNATED_USER_NAMES`)

## Purpose

`DESIGNATED_USER_NAMES` maps a `(Kakao room id, Kakao user id)` pair to a designated display name. ChatBotGo uses it to render the `고정닉 : [...]` line in nickname-history and member-identity responses, the `!고정닉` list, the `!고정닉 <name>` reverse search, and the designated-name source in `!닉검색`.

Designated names are **room-isolated**: the same user id can carry a different designated name per room, and a name registered in one room is never shown in another.

## Format

Each entry is `roomID/userID:name`, comma- or newline-separated. The `roomID` and `userID` are split on the first `/`.

```text
DESIGNATED_USER_NAMES=<room-id-a>/<user-id-a>:철수,<room-id-a>/<user-id-b>:영희,<room-id-b>/<user-id-a>:카푸치노
```

- `<room-id-a>/<user-id-a>:철수` — in room `<room-id-a>`, user `<user-id-a>` shows as `철수`.
- `<room-id-b>/<user-id-a>:카푸치노` — the same user id shows differently in room `<room-id-b>`.

`roomID` and `userID` are numeric Kakao ids; the OpenBao update helper validates this shape (`[0-9]+/[0-9]+:name`).
- An entry **without** a `/` (legacy global `userID:name`) is dropped — there is no global fallback. A slash-less value silently disappears.

## Source of Truth

- Production source of truth: OpenBao `kv/prod/chatbotgo/bot-env`, key `DESIGNATED_USER_NAMES`
- Rendered runtime file: `/run/chatbotgo/bot.env`
- Compose input: `deploy/compose/chatbotgo.yml` reads `/run/chatbotgo/common.env` and `/run/chatbotgo/bot.env`
- Runtime effect: the bot container must be recreated after the rendered env changes

Do not commit real user ids or the full map value. Treat the map as user identity data even though it is not a token.

## Migration from the global format

The room-isolation change is a breaking value-format change. Before (or together with) the deploy that ships this code, the KV value must be rewritten from `userID:name` to `roomID/userID:name`. **If the old flat value is left in place, every designated name is dropped at startup and the `고정닉` line disappears for all rooms.** Prefix each existing entry with the intended room id; an entry that should apply to several rooms must be duplicated once per room id.

## Update Rules

- Updating `DESIGNATED_USER_NAMES` is a live OpenBao KV write.
- The existing helper replaces the whole map, not one entry.
- Helper output is redacted to presence and entry count (`DESIGNATED_USER_NAMES=present entries=N`); do not paste manual `bao kv get -field=...` output or rendered-file grep results into issues, PRs, chat transcripts, or logs.
- The helper restarts `openbao-agent-chatbotgo.service` itself when the rendered value is stale; only manual (non-helper) updates need an explicit restart of that unit.
- Apply the env-only change with `scripts/chatbotgo-redeploy.sh --no-build`.

## Redacted Verification

Verify with counts rather than values:

- before update: target partial match count is exactly `1`
- after KV patch: KV version increased
- after render: old target match count is `0`, new designated name match count is `1`
- after recreate: container env has the same counts
- service health: `GET /health` and `GET /ready` return ok/ready
- container status: `bot-chatbotgo` is healthy

For env-only redeploys, `scripts/chatbotgo-redeploy.sh --no-build` verifies the container binary via Go build metadata (`go version -m` module path), not a host/container hash comparison; a metadata failure is a separate binary-sync signal, not proof that the env failed to apply. Env success requires container recreation plus the redacted env counts and health checks above.

## Private Procedure

The command-level runbook lives in the private OpenBao stack document:

```text
/home/kapu/work/openbao-secrets-stack/docs/08-current-env-centralization.md
```

Use that document for maintenance-token handling, Agent render checks, and redacted awk verification snippets.
