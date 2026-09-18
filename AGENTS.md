# ChatBotGo repository guidance

These rules apply across agent runtimes; Claude Code additions belong in untracked local `CLAUDE.md`. In an iris-stack checkout, also read `../AGENTS.md`. Use tracked `README.md` for architecture and `docs/current/LONG_TERM_MEMORY_RETIREMENT.md` for the boundary between retired long-term memory and current session context.

## Ownership and contracts

This single-service Go bot integrates Iris, Valkey, PostgreSQL, Gemini, and CLIProxy. `cmd/bot` owns webhook admission, answer generation, structured artifact/file replies, session context, and managed workers/finalizers. `cmd/db-migrate` and `cmd/healthcheck` are companion binaries.

- `POST /webhook/iris` requires authority-bound HMAC v3, promotes `X-Iris-Message-Id` to canonical payload identity, and returns `200 OK` only after PostgreSQL `webhook_inbox` commit; commit failure returns `503` for Iris retry. Pending/processing/retry rows survive restart and preserve per-room/thread ordering.
- Bounded managed workers own inbox work. Async command/draw/summary paths own exactly one tracked finalizer. Shutdown drains workers/finalizers within configured budgets before shared clients close; `/ready/runtime` and `chat_bot_worker_*` expose the state.
- After durable admission, load Valkey context, apply prompt guardrails, generate, and durably stage text/artifact replies before Iris delivery.
- Valkey session memory supports one `cmd/bot` writer, guarded at startup by `chatbot:writer-guard`; another owner fails initialization. HA/scale-out requires memoryv2/session coordination redesign.
- Long-term user memory capture/recall/pruning are retired. PostgreSQL `user_preferences` owns thread reply settings only; Valkey context is a separate short-lived contract.
- `IMAGE_THREAD_GRAFT_READY` gates thread-bound image draws; absence of readiness fails closed.

Webhook auth, prompt guards, session storage, and memory filtering are ordinary source-maintenance topics; runtime effects follow the operations boundary below.

## Code and verification

Write comments in Korean. Use Go 1.27 generic methods directly when a method needs its own type parameter; no package-level generic aliases or compatibility wrappers. Keep `.golangci.yml` `exclusions.rules`/`exclusions.paths` empty apart from `generated`/`warn-unused` (DEC-20260824-golangci-suppression-must-be-local). Fix code first; only a genuine false positive permits a line-scoped `//nolint`/`#nosec` with a reason.

Select relevant checks; docs-only edits normally need diff inspection. `build-go-binaries.sh` is the canonical build; use `pre-commit-go-checks.sh` for relevant Go changes and the full pre-push gate for publication.

```bash
./scripts/build-go-binaries.sh
./scripts/pre-commit-go-checks.sh
go test ./...
golangci-lint run
```

`scripts/ci/pre-push-gate.sh` owns all required verification: canonical build, race tests, full Go tests with digest-pinned ephemeral PostgreSQL, govulncheck, workflow-secret checks, and shell syntax. DB tests must execute rather than self-skip. `RUN_DB_TESTS=false` is an emergency opt-out; inherited `TEST_DATABASE_URL` is rejected unless a dedicated disposable server is explicitly selected with `ALLOW_EXTERNAL_TEST_DB=true`. `ci.yml` and `security.yml` remain manual `workflow_dispatch:`-only because the Actions budget is exhausted; do not restore push/PR/schedule triggers without matching local coverage.

## Operations and static secrets

Use `chatbotgo-ops` to select `./scripts/chatbotgo-redeploy.sh` scope/flags for authorized deploy/restart work, including restarts required by an approved config change. Apply global approval/credential rules. Before local service runs, verify disposable test backing services and configuration; `docker compose -f deploy/compose/infra.yml up -d valkey postgres` and `go run ./cmd/bot` change runtime state.

- Production master: `/home/kapu/work/stack-secrets/hosts/kt032/chatbotgo`; `hosts/kt032/manifest` owns mode/uid/gid. The mirror is `/etc/stack-secrets/chatbotgo`; host tools read only the byte-identically synced `/etc/stack-secrets/manifest`.
- Compose reads `/etc/stack-secrets/chatbotgo/common.env` and `/etc/stack-secrets/chatbotgo/bot.env`. `kimi.env` may remain for rollback/reference but is not consumed by `bot-chatbotgo`. Local `.env*` files are development-only.
- Containers mount the mirror read-only at existing `/run/chatbotgo/...` paths for secret/cert consumers; those paths are not another authority.
- Use `stack-platform-ops` and its secrets runbook: change the master, apply `tools/sync-host.sh kt032 --apply`, then recreate only affected consumers within the approved stages.
- Verify migration/recovery with manifest metadata, `stat`, `docker compose ... config --quiet`, and health checks; never dump env values.
