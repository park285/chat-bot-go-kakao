# AGENTS.md

Cross-runtime project canon for `chat-bot-go-kakao`. Claude Code additions, when present, live in an untracked local `CLAUDE.md`.
Keep this file limited to always-needed project rules across runtimes.

## Project Identity

This repository runs a single-service Go chatbot:

- `cmd/bot` commits accepted Iris webhooks to PostgreSQL `webhook_inbox` before returning success, then handles answer generation, structured artifact/file replies, and Valkey-backed session context through managed worker/finalizer lanes
- `cmd/db-migrate` and `cmd/healthcheck` are operational binaries built alongside the service (`scripts/build-go-binaries.sh`)

Use the repository as a user-controlled automation and memory system that integrates with Iris, Valkey, PostgreSQL, Gemini, and CLIProxy.

## Working Defaults

1. Use `./scripts/build-go-binaries.sh` as the canonical local build path.
2. Use `./scripts/pre-commit-go-checks.sh` for relevant Go changes; keep the full pre-push gate for publish work.
3. Before a local service run requiring backing services, verify the target is a disposable local test instance. Shared or production targets follow the runtime approval boundary below.
4. Use `./scripts/chatbotgo-redeploy.sh` for deployment or restart work when the user explicitly requests redeploy operations.
5. Treat `/home/kapu/work/stack-secrets/` as the production static-secret master and `hosts/kt032/manifest` as the mode/uid/gid authority. The host mirror is `/etc/stack-secrets/chatbotgo`; local `.env*` paths are development-only.
6. Keep CI weight placement fixed — do not regress it: the local pre-push gate (`scripts/ci/pre-push-gate.sh`) owns ALL verification (canonical build, race tests, full `go test` backed by an ephemeral digest-pinned PostgreSQL container so `TEST_DATABASE_URL`-gated DB-integration tests actually run instead of self-skipping — `RUN_DB_TESTS=false` opts out for emergencies, while an inherited `TEST_DATABASE_URL` is rejected unless a dedicated disposable server is explicitly selected with `ALLOW_EXTERNAL_TEST_DB=true` — govulncheck, plus the check-workflow-secrets and shell-syntax sweep moved from the old remote fast gate). Both GitHub Actions workflows (`ci.yml`, `security.yml`) are `workflow_dispatch:`-only and run manually on demand (the Actions budget is exhausted); do not add `push`, `pull_request`, or `schedule` triggers without restoring the matching local coverage.

## Verification Commands

Choose checks relevant to the changed behavior; this list does not require every command. Documentation-only edits normally need diff inspection. Publish-time and explicitly required gates remain mandatory.

```bash
./scripts/build-go-binaries.sh
./scripts/pre-commit-go-checks.sh
go test ./...
golangci-lint run
```

## Runtime Commands

These commands start services or change runtime state; they are not validation commands. Confirm the actual target and configuration first. A verified disposable local test instance may be used for in-scope testing. Shared or production runtime changes, secret inspection/export, and deployment require the corresponding explicit authorization. Existing configured credentials may be consumed in place for requested API/metrics/database checks or an already-authorized action without separate secret-use approval; never expose their values. Use `chatbotgo-ops` for live operations.

```bash
docker compose -f deploy/compose/infra.yml up -d valkey postgres
go run ./cmd/bot
```

## Repository-Specific Context

- Iris webhook admission, mandatory authority-bound HMAC v3 verification, durable inbox ordering/retry, session persistence, managed worker/finalizer ownership, prompt guardrails, structured artifact/file replies, and image-thread-graft readiness are normal maintenance topics in this repository.
- Security-adjacent code such as token validation, prompt guardrails, webhook headers, session storage, and memory filtering is ordinary repository work by default.
- Production static secrets are managed in `/home/kapu/work/stack-secrets/`. ChatBotGo reads the `/etc/stack-secrets/chatbotgo` host mirror; do not restore plaintext repository `.env` files as the runtime source of truth.

## Language Conventions

- Write code comments in Korean.
- Use Go 1.27 generic methods directly where a method needs its own type parameter (`internal/integrations/beopmang/client.go` `doGet[T]`, `internal/integrations/hangang/client.go` `fetchJSON[T]`, `internal/cliproxy/breaker.go` `execute[T]`, `internal/session/memoryv2/prune.go` `pruneByStatus[T]`). Do not add package-level generic function aliases or compatibility wrappers around them.
- Do not add entries to `exclusions.rules` or `exclusions.paths` in `.golangci.yml`; they must stay empty apart from `generated` and `warn-unused` (DEC-20260824-golangci-suppression-must-be-local). Fix the violation in code first. Suppress only a genuine false positive, and only with a `//nolint`/`#nosec` comment on that line stating the reason.

## Static Secret Runtime

- `/home/kapu/work/stack-secrets/hosts/kt032/chatbotgo` mirrors to `/etc/stack-secrets/chatbotgo` on the `kt032` runtime host; `hosts/kt032/manifest` owns file modes and identities. `tools/sync-host.sh` copies that manifest byte-identically to `/etc/stack-secrets/manifest`, which is the only copy a runtime-host tool can read.
- Current Compose inputs are `/etc/stack-secrets/chatbotgo/common.env` and `/etc/stack-secrets/chatbotgo/bot.env`. `kimi.env` may remain as rollback/reference material but is not consumed by `bot-chatbotgo`.
- Containers bind-mount the host mirror read-only while preserving internal `/run/chatbotgo/...` paths for certificate and secret-file consumers.
- Use `stack-platform-ops` and its secrets runbook to change the static master first and apply it through `tools/sync-host.sh kt032 --apply`, then recreate only the affected consumer. Sync and recreation must each be covered by explicit approval; one approval may cover both when both actions and targets are named.
- Verify secret migration or boot recovery without printing values: use manifest rows, `stat`, `docker compose ... config --quiet`, and service health checks rather than dumping env contents.

## Key Runtime Decisions

- `POST /webhook/iris` requires Iris HMAC, promotes `X-Iris-Message-Id` into the canonical payload, and returns `200 OK` only after committing the message to PostgreSQL `webhook_inbox`; commit failure returns `503` so Iris retries. Pending/processing/retry rows survive restart and preserve per-room/thread ordering.
- The inbox consumer hands work to bounded managed workers. Command, draw, and summary paths that claim asynchronous completion also own exactly one tracked finalizer; shutdown drains workers/finalizers within configured budgets before closing shared clients. `/ready/runtime` and `chat_bot_worker_*` metrics expose this state.
- After durable admission, the webhook bot loads Valkey session context, applies prompt guardrails, generates an answer, and durably stages text or structured artifact replies before Iris delivery.
- Valkey session memory is an external memory store for one `cmd/bot` writer process, not a cross-process coordination bus. The bot acquires `chatbot:writer-guard` at startup and fails initialization if another writer already holds it. HA or scale-out requires redesigning memoryv2/session coordination before adding another bot writer.
- User long-term memory capture, recall, and pruning are retired. PostgreSQL `user_preferences` owns thread reply settings only; Valkey session context remains a separate short-lived runtime contract.
- `IMAGE_THREAD_GRAFT_READY` controls whether thread-bound image draws proceed or fail closed.
- Runtime env files come from `/etc/stack-secrets/chatbotgo`; container-internal `/run/chatbotgo/...` paths are read-only bind-mount destinations, not a second source of truth.

## Reference

Use `docs/IMPLEMENTATION.md` for full architecture and implementation details.
