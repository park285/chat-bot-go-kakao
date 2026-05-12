# Go Modernization Refactor Follow-up Implementation Plan

> **For Codex agents:** Use `subagent-driven-development` only when the user authorized subagents; otherwise use `executing-plans` or implement directly with `update_plan`. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Remove the highest-risk duplication left after the Go modernization pass and keep the remaining refactor backlog explicit.

**Architecture:** Keep runtime/shared construction in `internal/runtimekit` and let `internal/app` delegate to it. Avoid widening bot behavior changes in this pass; mention parsing and chat stats decomposition stay as follow-up items.

**Tech Stack:** Go 1.26, `valkey-go`, repository scripts `./scripts/check-modern-go.sh`, `./scripts/pre-commit-go-checks.sh`.

---

### Task 1: Centralize Valkey Client Construction

**Files:**
- Modify: `internal/runtimekit/valkey_client.go`
- Modify: `internal/runtimekit/bootstrap.go`
- Modify: `internal/runtimekit/valkey_client_test.go`
- Modify: `internal/app/app_valkey_client.go`
- Modify: `internal/app/app_io_test.go`

- [x] **Step 1: Add a test for exported runtimekit construction**

Add a test that calls `runtimekit.NewValkeyClient("://bad", true)` and expects a `parse valkey url` error.

- [x] **Step 2: Verify the test fails**

Run: `go test ./internal/runtimekit -run TestNewValkeyClientRejectsInvalidURL -count=1`

Expected: fail because `NewValkeyClient` is not exported yet.

- [x] **Step 3: Export the runtimekit factory and delegate app wrapper**

Rename `runtimekit.newValkeyClient` to `runtimekit.NewValkeyClient`, update `BuildRuntimeBootstrap`, and replace `internal/app`'s duplicated parser with a small wrapper around `runtimekit.NewValkeyClient`.

- [x] **Step 4: Remove duplicate app address tests**

Keep address parsing coverage in `internal/runtimekit/valkey_client_test.go`; keep app wrapper coverage for invalid URL behavior.

- [x] **Step 5: Validate**

Run:

```bash
go test ./internal/runtimekit ./internal/app -count=1
./scripts/check-modern-go.sh
./scripts/pre-commit-go-checks.sh
```

### Follow-up Backlog

- `internal/bot/incoming_mentions.go`: move from ordinal mention matching to `At`/`Len` offset-first resolution, with emoji and multi-mention tests.
- `internal/bot/chat_stats.go`: split event decoding, timestamp coercion, event type classification, and counter aggregation into focused helpers.
- `internal/moderncheck/checker.go` plus `scripts/check-go-modernization-gates.sh`: move shared rule definitions into one source of truth if the gate list grows.
