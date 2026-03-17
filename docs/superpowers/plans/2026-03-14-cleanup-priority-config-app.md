# Cleanup Priority Config App Implementation Plan

> **For agentic workers:** REQUIRED: Use superpowers:subagent-driven-development (if subagents available) or superpowers:executing-plans to implement this plan. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Continue the cleanup project by splitting the remaining concentrated config loading logic and extracting the duplicated bot/memory runtime bootstrap shell without changing behavior.

**Architecture:** Keep public `config.Load*`, `app.New`, and `memoryapp.New` contracts unchanged while moving their mixed responsibilities behind smaller local helpers. The config slice should separate role-aware load orchestration from env section assembly, and the app slice should reuse shared logger/tracing/valkey bootstrap helpers so each app keeps only service-specific wiring.

**Tech Stack:** Go 1.26, Go `testing`, stdlib env/time/fs helpers, GORM-free startup wiring, Valkey client, OpenTelemetry setup

---

## Chunk 1: Config Loading Split

### Task 1: Add regression tests for role-aware loading helpers

**Files:**
- Modify: `internal/config/config_test.go`
- Modify: `internal/config/config.go`
- Create: `internal/config/load.go`
- Create: `internal/config/load_sections.go`

- [ ] **Step 1: Write the failing test**

Add focused tests for `LoadBot` and `LoadMemory` role defaults when `LOG_FILE` / `OTEL_SERVICE_NAME` are unset versus explicitly set, so the new orchestration helpers have concrete behavioral coverage beyond the broad `TestLoad`.

- [ ] **Step 2: Run the focused config test to verify it fails**

Run: `go test ./internal/config -run 'TestLoad(Bot|Memory)RoleDefaults'`
Expected: FAIL because the new helper-focused coverage references behavior not yet exposed in isolated tests.

- [ ] **Step 3: Write the minimal implementation**

Move role-aware load orchestration and env section assembly into smaller files/helpers while preserving exported API and defaults. Keep `env.go` and `validate.go` untouched except for imports if required.

- [ ] **Step 4: Run the focused config test to verify it passes**

Run: `go test ./internal/config -run 'TestLoad(Bot|Memory)RoleDefaults'`
Expected: PASS

## Chunk 2: Shared App Runtime Bootstrap

### Task 2: Add regression tests for shared startup shell extraction

**Files:**
- Modify: `internal/app/app_test.go`
- Modify: `internal/app/app.go`
- Modify: `internal/memoryapp/app.go`
- Create: `internal/app/runtime_bootstrap.go`

- [ ] **Step 1: Write the failing test**

Add targeted tests for the shared runtime bootstrap helper, covering logger/tracing/valkey creation success and cleanup on failure with the existing app test hooks.

- [ ] **Step 2: Run the focused app test to verify it fails**

Run: `go test ./internal/app -run 'TestBuildRuntimeBootstrap'`
Expected: FAIL because the shared helper does not exist yet.

- [ ] **Step 3: Write the minimal implementation**

Extract a shared helper in `internal/app` that owns logger, metrics, tracing, valkey creation/ping, and cleanup wiring. Keep service-specific message/prompt/store wiring inside each app package.

- [ ] **Step 4: Run the focused app test to verify it passes**

Run: `go test ./internal/app -run 'TestBuildRuntimeBootstrap'`
Expected: PASS

## Chunk 3: Verification

### Task 3: Re-verify the affected cleanup surface

**Files:**
- Modify: `docs/CODEBASE_CLEANUP_AUDIT_20260313.md`
- Modify: `internal/config/config.go`
- Modify: `internal/config/config_test.go`
- Modify: `internal/app/app.go`
- Modify: `internal/app/app_test.go`
- Modify: `internal/memoryapp/app.go`

- [ ] **Step 1: Run focused package tests**

Run: `go test ./internal/config ./internal/app ./internal/memoryapp`
Expected: PASS

- [ ] **Step 2: Run repository-level verification**

Run: `go test ./...`
Expected: PASS unless unrelated pre-existing worktree changes fail independently; if so, capture the exact boundary.

- [ ] **Step 3: Run static verification for the modified Go packages**

Run: `go vet ./...`
Expected: PASS
