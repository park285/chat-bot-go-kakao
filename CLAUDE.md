# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

<commands>
```bash
# Canonical build (vet → lint → build; always use this path)
./scripts/build-go-binaries.sh

# Tests
go test ./...
go test ./internal/bot/...              # single package
go test ./internal/bot -run TestParse   # single test

# Lint (golangci-lint v2.11.3)
golangci-lint run

# Pre-commit verification gate (vet + test + lint)
./scripts/pre-commit-go-checks.sh

# Live E2E (optional, requires running external services)
CHATBOT_LIVE_E2E=1 go test -tags=integration ./internal/app -run LiveIntegration

# Local run
docker compose up -d valkey postgres
go run ./cmd/bot
go run ./cmd/memory-service

# chatbotgo lane redeploy (build + restart + health/ready check)
./scripts/chatbotgo-redeploy.sh
./scripts/chatbotgo-redeploy.sh --no-build      # restart only
./scripts/chatbotgo-redeploy.sh --follow-logs    # redeploy + tail logs
```
</commands>

<architecture>
Two-service split: bot-webhook (Kakao Iris webhook → CLIProxy answer generation) + memory-service (Valkey Stream async consumer → Gemini extract/embed → pgvector store/search).

```
KakaoTalk → Iris webhook (POST /webhook/iris) → bot-webhook
  ├─ X-Iris-Token verify + X-Iris-Message-Id dedup (Valkey)
  ├─ Command parse (bot/parser.go) → !질문, !리셋, !관리자
  ├─ Session load (Valkey) → memory-service /internal/memory/context call
  ├─ Security guard (YAML rulepack) → prompt composition → CLIProxy answer
  ├─ Iris /reply response → session save → Valkey Stream XADD (capture)
  └─ memory-service: Stream XREAD → Gemini embed/extract → pgvector upsert
```

  <packages>
    internal/app — bot DI + HTTP server setup; internal/memoryapp — memory-service DI
    internal/bot — command parsing, session, guard, prompt composition, answer orchestration
    github.com/park285/iris-client-go/client — Iris /reply client
    github.com/park285/iris-client-go/webhook — webhook handler, auth, dedup contract, striped worker handling
    github.com/park285/iris-client-go/dedup — Valkey-backed webhook deduplicator
    internal/memory — pgvector Store (GORM), vector search + composite score ranking
    internal/memoryqueue — Valkey Stream capture consumer + DLQ + worker pool
    internal/cliproxy — OpenAI-compatible Chat Completions client (circuit breaker)
    internal/gemini — Gemini API (memory extraction + embedding)
    internal/security — YAML rulepack prompt guard (regex, singleflight cache)
    internal/session — Valkey session store (TTL-based turn list)
    internal/config — .env loader, *_FILE secret injection, type coercion, validation
    internal/prompt — YAML prompt template rendering
    internal/observability — Prometheus metrics (atomic counters) + OTLP trace
  </packages>

  <image-thread-graft>
    IMAGE_THREAD_GRAFT_READY (bool, default: false) — Iris Frida agent의 session-chain graft readiness.
    false: threadID가 있는 !그림 요청은 skipThreadedImageIfGraftNotReady()에서 fail-closed (draw_handler.go).
    true: 이미지가 thread 내부로 전송 (Iris agent가 b6→bh.c.A 경로로 threadId/scope 주입).
    기존 BANNED_ROOM_IDS는 제거됨 — room 기반 차단에서 readiness 기반 admission으로 전환.
    Iris side spec: /home/kapu/gemini/Iris/docs/superpowers/specs/2026-03-25-session-chain-graft-live-validation.md
  </image-thread-graft>

  <deploy>
    Dockerfile: multi-stage (golangci-lint → go build → distroless)
    Lane separation: default docker-compose.yml / chatbotgo-specific docker-compose.chatbotgo.yml
  </deploy>
</architecture>

<lint>
.golangci.yml v2 — 55 linters enabled, very strict:
  funlen: 60 lines / 35 statements per function
  gocyclo: 12, gocognit: 14, nestif: 4
  errcheck: checks type assertions + blank identifiers
  nolintlint: //nolint requires explanation + specific linter name
  wrapcheck: errors from external packages must be wrapped
  godot: declaration comments must start uppercase and end with period
  nlreturn, wsl_v5: blank line before return, block separation rules enforced
  import order: stdlib → external → github.com/kapu/chat-bot-go-kakao (gci auto-sort)
  formatters: gofumpt (extra-rules) + goimports
</lint>

<conventions>
  lang: output=Korean, code=English, comments=Korean
  go: 1.26.x target, gofmt-formatted
  interfaces: small consumer-side interfaces declared within the consuming package (see bot/service.go)
  DI: explicit functional wiring (all dependencies constructed in app.New)
  tests: table-driven + testify; use t.Parallel() when safe
  JSON: use internal/json (sonic wrapper), not stdlib encoding/json
  config: env-var based with *_FILE secret injection support
  YAML externalization: security rulepacks (configs/rulepacks/), message templates, prompt templates
  commits: Conventional Commit format (feat(scope):, fix(scope):, refactor(scope):)
</conventions>
