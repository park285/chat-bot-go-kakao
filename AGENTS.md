# Repository Guidelines

## Project Structure & Module Organization
This repository is a Go chatbot split into `cmd/bot` for the Iris webhook bot and `cmd/memory-service` for memory indexing and retrieval. Shared code lives under `internal/`, with `app`, `bot`, `iris`, `session`, `memory`, and `security`. Config and prompt assets live in `configs/`. Docs are in `docs/`, and scripts and hooks live in `scripts/` and `githooks/`.

## Build, Test, and Development Commands
Prefer repository scripts for repeatable build and redeploy workflows.

- `cp .env.example .env` — create local configuration.
- `docker compose up -d valkey postgres` — start required backing services.
- `./scripts/build-go-binaries.sh` — standard local build path; always runs `go vet ./...` and `golangci-lint run` before building `cmd/*` binaries into `bin/`.
- `go run ./cmd/bot` — run the webhook bot locally.
- `go run ./cmd/memory-service` — run the memory worker locally.
- `go build ./cmd/bot ./cmd/memory-service` — verify both binaries compile.
- `go test ./...`, `go vet ./...`, `golangci-lint run` — run ad-hoc checks when needed.
- `./scripts/pre-commit-go-checks.sh` — run the standard Go verification gate (`go vet`, `go test`, lint).
- `./scripts/install-githooks.sh` — install the repo-managed pre-commit hook.
- `./scripts/chatbotgo-redeploy.sh` — preferred way to rebuild/restart the `chatbotgo` stack and verify `/health` and `/ready`.
- `./scripts/chatbotgo-redeploy.sh --no-build` — restart without rebuilding images.
- `./scripts/chatbotgo-redeploy.sh --follow-logs` — redeploy and tail `bot-chatbotgo` and `memory-service` logs.

## Coding Style & Naming Conventions
Target Go `1.26.x` and keep code `gofmt`-formatted. Follow standard Go conventions: tabs, lowercase package names, PascalCase for exported identifiers, and camelCase for unexported helpers. Keep env vars uppercase with underscores, for example `IRIS_WEBHOOK_TOKEN` and `MEMORY_TOP_K`.

## Language & Output
Write notes, reviews, and explanations in Korean by default. Keep code identifiers, package names, env vars, and API paths in their original form.
When explaining something, use plain language, short sentences, and concrete examples so that even a complete beginner can understand. If a technical term is unavoidable, explain it immediately in simple Korean.

## Testing Guidelines
Use Go’s `testing` package, with `testify` available for assertions. Place tests beside the code they cover and name them `*_test.go`. Prefer table-driven tests for parsers, guards, webhook handling, and memory edge cases. Use `t.Parallel()` when safe.

## Commit & Pull Request Guidelines
Recent history uses Conventional Commit-style subjects such as `feat(admin): ...`, `fix(session): ...`, and `docs(repo): ...`; keep that format. PRs should include a summary, linked issue or context, config/env changes, and verification notes. For webhook or API changes, include sample requests, responses, or relevant log snippets.

## Security & Configuration Tips
Do not commit `.env`, secret files, or real tokens. Prefer `*_FILE` secret injection where supported. Update `.env.example` when adding new configuration. If you change webhook headers, readiness checks, memory behavior, or operational scripts, update `README.md` and `docs/IMPLEMENTATION.md`.
