# Deploy Assets

## Docker

- `docker/Dockerfile`: `bot` image build definition. Build context is the repository root.

## Compose

- `compose/infra.yml`: local/infra stack (`bot`, `valkey`, `postgres`).
- `compose/chatbotgo.yml`: production ChatBotGo lane (`bot-chatbotgo`) that joins the infra network.

Use repository scripts for operational restarts:

```bash
./scripts/chatbotgo-redeploy.sh
```
