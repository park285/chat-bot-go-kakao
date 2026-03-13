# Repository Guidelines

## Project Structure & Module Organization
`cmd/bot/main.go` is the entrypoint. Core code lives under `internal/`: `app` wires dependencies, `iris` handles webhook/reply transport, `bot` owns `!질문` parsing and reply flow, `session` stores Valkey context, `memory` manages PostgreSQL/pgvector semantic memory, `gemini` and `cliproxy` wrap external APIs, and `security` contains response guards. Keep tests beside the code they cover, such as `internal/iris/webhook_test.go`. Docs live in `docs/`; local config starts from `.env.example`.

## Build, Test, and Development Commands
- `cp .env.example .env` — create local configuration.
- `docker compose up -d valkey postgres` — start required backing services.
- `go run ./cmd/bot` — run the bot locally on port `30001`.
- `go build ./cmd/bot` — compile the service binary.
- `go vet ./...` — catch suspicious Go code before review.
- `golangci-lint run` — run the repository lint pass.
- `go test ./...` — run all unit tests.
- `docker compose up --build` — build and run the full stack.
- `./scripts/install-githooks.sh` — install the repo-managed Git hook path (`core.hooksPath=githooks`) for commit-time checks.
- `./scripts/pre-commit-go-checks.sh` — run the same Go verification gate used by `githooks/pre-commit`.
- `./scripts/chatbotgo-redeploy.sh` — rebuild/restart the `chatbotgo` lane and verify `bot`/`memory-service` health endpoints.

## Coding Style & Naming Conventions
Target Go `1.26.x` and keep code `gofmt`-formatted. Follow Go defaults: tabs for indentation, lowercase package names, exported identifiers in PascalCase, and internal helpers in camelCase. Keep env var names uppercase with underscores, for example `IRIS_WEBHOOK_TOKEN` and `MEMORY_TOP_K`.

## Language & Output
User-facing agent output should be written in Korean by default. Keep technical identifiers, package names, env vars, and API paths in their original code form, but write explanations, summaries, reviews, and status updates in Korean unless another language is explicitly required.

## Testing Guidelines
Tests use Go’s standard `testing` package, with `testify` available for assertions. Name files `*_test.go` and favor table-driven tests for parsers, guards, and webhook edge cases. Use `t.Parallel()` when safe. No repository-wide coverage threshold is defined; add regression tests whenever behavior, parsing rules, or security filtering changes.

## Commit & Pull Request Guidelines
Recent history follows Conventional Commit-style subjects such as `feat(scope): ...`, `refactor: ...`, and `docs: ...`. Keep using that format and avoid leaving `wip:` commits in review branches. Install the repo-managed pre-commit hook with `./scripts/install-githooks.sh`; the hook enforces `go vet ./...`, `go test ./...`, and staged-patch `golangci-lint` checks before commit. PRs should include a brief summary, linked issue or context, config/env changes, and verification notes such as `golangci-lint run`, `go vet ./...`, and `go test ./...`. For webhook or API behavior changes, attach sample requests/responses or log snippets instead of screenshots.

## Security & Configuration Tips
Do not commit `.env` or real service tokens. Update `.env.example` when adding new configuration. If you change webhook headers, readiness checks, or memory-model settings, update `README.md` and `docs/IMPLEMENTATION.md` in the same PR.
