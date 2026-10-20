# ChatBotGo

- Read ../AGENTS.md in iris-stack. [README](README.md) owns architecture/admission; [memory boundary](docs/current/LONG_TERM_MEMORY_RETIREMENT.md) owns retirement/session scope. Read relevant sections before changing them. Claude additions stay in untracked CLAUDE.md.
- Webhooks require HMAC v3/canonical X-Iris-Message-Id and committed durable inbox before 200, else 503; preserve restart durability/room-thread ordering. Managed workers/finalizers drain within budgets before shared-client close; each async command/draw/summary has one finalizer. Keep /ready/runtime and chat_bot_worker_* signals.
- Admission → Valkey context → guards → generation → durable reply staging → Iris. Thread images always use the Iris graft path. One chatbot:writer-guard owner; HA needs memoryv2/session redesign. Long-term memory stays retired; PG user_preferences owns thread reply settings only.
- Korean comments; Go 1.27 generic methods, no facades/wrappers. Golangci exclusions.rules/paths: generated/warn-unused only; line-scoped nolint/nosec only for reasoned false positives.
- Go: scripts/pre-commit-go-checks.sh; build: scripts/build-go-binaries.sh; select go test ./... or golangci-lint run. Docs: diff review. Publish: scripts/ci/pre-push-gate.sh.
- DB tests must execute; RUN_DB_TESTS=false is emergency-only. External TEST_DATABASE_URL needs explicitly selected disposable DB and ALLOW_EXTERNAL_TEST_DB=true. ci.yml/security.yml stay manual-only; restored triggers need equivalent local checks.
- Runtime/config/deploys use chatbotgo-ops; verify disposable local backing services first. Production secrets use stack-platform-ops and chatbotgo-ops runtime-configuration; local .env is dev-only. Preserve master/manifest/read-only mirror authority; bot-chatbotgo never consumes kimi.env.
