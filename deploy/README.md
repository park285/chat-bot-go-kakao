# Deploy Assets

## Docker

- `docker/Dockerfile`: checksum-verified production target `bot` and explicit sibling-source development target `bot-workspace`. Production Compose always selects `bot`; `bot-workspace` requires manually supplied `shared_go_workspace` and `iris_client_go_workspace` contexts.

## Compose

- `compose/infra.yml`: shared infrastructure only (`valkey`, `postgres`).
- `compose/chatbotgo.yml`: production ChatBotGo lane (`bot-chatbotgo`) that joins the infra network.

The production metrics listener binds inside the container and requires a bearer token of at least 32 bytes. By default, Compose reads it through `CHATBOTGO_METRICS_AUTH_TOKEN_FILE=/run/chatbotgo/certs/metrics-auth-token`; health and readiness endpoints remain on their existing listeners and do not use this token.

`cmd/bot` also requires the read-only `/run/chatbotgo/stack-worker-profile.json` mount. The redeploy script runs `--check-worker-profile` against that exact mount before stopping the running bot.

Use repository scripts for operational restarts:

```bash
./scripts/chatbotgo-redeploy.sh
```

For direct read-only/status or local Compose operations, use the canonical wrapper so non-secret topology
and runtime identity are derived and validated consistently:

```bash
./scripts/chatbotgo-compose.sh --infra ps
./scripts/chatbotgo-compose.sh ps bot-chatbotgo
```
