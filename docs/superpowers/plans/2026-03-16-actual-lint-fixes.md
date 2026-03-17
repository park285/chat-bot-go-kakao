# Actual Lint Fixes Implementation Plan

> **For agentic workers:** REQUIRED: Use superpowers:subagent-driven-development (if subagents available) or superpowers:executing-plans to implement this plan. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Re-enable the lint rules that were relaxed as a workaround and make `golangci-lint run` pass via real code and test fixes.

**Architecture:** Start by restoring the strict `.golangci.yml` surface that was previously disabled. Then fix failures in bounded waves: configuration-free mechanical fixes, test cleanup, and finally structural production-code refactors in hotspot packages. Keep public behavior unchanged unless a failing test proves the current behavior is unsound.

**Tech Stack:** Go 1.26, golangci-lint, testify, stdlib HTTP/testing, existing repository packages under `internal/*`.

---

## Chunk 1: Restore Lint Surface And Capture The Real Failure Set

### Task 1: Re-enable the previously relaxed linter settings

**Files:**
- Modify: `.golangci.yml`
- Test: none

- [ ] **Step 1: Restore the disabled linters and relaxed revive/gocritic rules**

Re-enable:
- `containedctx`
- `dupl`
- `funlen`
- `gocognit`
- `goconst`
- `gocyclo`
- `interfacebloat`
- `maintidx`
- `nestif`
- `nonamedreturns`
- `wrapcheck`
- `wsl_v5`

Restore revive rules:
- `context-as-argument`
- `unused-parameter`
- `unsecure-url-scheme`
- `use-errors-new`
- `unnecessary-format`

Restore gocritic checks:
- `emptyStringTest`
- `hugeParam`
- `unnamedResult`
- `unlambda`

Remove workaround exclusion rules added only to hide failures in `_test.go`.

- [ ] **Step 2: Verify config syntax**

Run: `golangci-lint config verify`
Expected: exit 0

- [ ] **Step 3: Run strict lint and capture the new baseline**

Run: `golangci-lint run`
Expected: non-zero with the restored failure set

### Task 2: Group the strict failures into bounded implementation batches

**Files:**
- Modify: `.tasklists/fix-go-lint-errors/todolist.md`
- Test: none

- [ ] **Step 1: Classify failures into these buckets**

Buckets:
- Test-only mechanical failures
- Error propagation and wrapping
- Context ownership and heavy-parameter API cleanup
- Complexity/duplication refactors

- [ ] **Step 2: Update the checklist with the actual batch order**

Record the first blocking batch and note which packages are in scope.

---

## Chunk 2: Remove Test-Side Workarounds By Real Test Fixes

### Task 3: Fix test request/context and helper warnings

**Files:**
- Modify: `internal/admin/*_test.go`
- Modify: `internal/app/*_test.go`
- Modify: `internal/iris/*_test.go`
- Modify: `internal/memoryapp/*_test.go`
- Modify: `internal/memoryhttp/*_test.go`
- Modify: `internal/observability/*_test.go`
- Test: affected package tests

- [ ] **Step 1: Replace `httptest.NewRequest` with `httptest.NewRequestWithContext` where lint requires it**
- [ ] **Step 2: Fix `tparallel`, `unused`, `govet shadow`, and test-only `errcheck` without new suppressions**
- [ ] **Step 3: Run targeted package tests**

Run: `go test ./internal/admin ./internal/app ./internal/iris ./internal/memoryapp ./internal/memoryhttp ./internal/observability`
Expected: exit 0

### Task 4: Remove duplicate and overlong test patterns by extracting helpers

**Files:**
- Modify: `internal/bot/*_test.go`
- Modify: `internal/config/*_test.go`
- Modify: `internal/gemini/*_test.go`
- Modify: `internal/security/*_test.go`
- Test: affected package tests

- [ ] **Step 1: Extract repeated fixtures/builders to shared test helpers**
- [ ] **Step 2: Split overlong tests into focused table rows or helper-backed subtests**
- [ ] **Step 3: Run targeted package tests**

Run: `go test ./internal/bot ./internal/config ./internal/gemini ./internal/security`
Expected: exit 0

---

## Chunk 3: Fix Production Error-Handling And Structural Buckets

### Task 5: Fix `wrapcheck` and `errcheck` in app/admin/http/client layers

**Files:**
- Modify: `internal/app/app.go`
- Modify: `internal/app/bootstrap.go`
- Modify: `internal/admin/handler.go`
- Modify: `internal/admin/audit.go`
- Modify: `internal/iris/client.go`
- Modify: `internal/memoryhttp/client.go`
- Modify: `internal/memoryhttp/admin_client.go`
- Modify: `internal/memory/store.go`
- Test: affected package tests

- [ ] **Step 1: Remove helper shortcuts that only existed to appease weaker lint**
- [ ] **Step 2: Wrap returned internal errors with concrete operation context**
- [ ] **Step 3: Handle close/encode/append failures in-place with clear logging or joined errors**
- [ ] **Step 4: Run targeted tests**

Run: `go test ./internal/app ./internal/admin ./internal/iris ./internal/memoryhttp ./internal/memory`
Expected: exit 0

### Task 6: Fix `containedctx`, `contextcheck`, and heavy-parameter warnings in bot/memory flows

**Files:**
- Modify: `internal/bot/service.go`
- Modify: `internal/bot/memory_capture_coordinator.go`
- Modify: `internal/bot/admin_service.go`
- Modify: `internal/bot/prompt_composer.go`
- Modify: `internal/bot/prompt_context_renderer.go`
- Modify: `internal/security/rulepack.go`
- Test: affected package tests

- [ ] **Step 1: Remove stored `context.Context` fields where strict lint forbids them**
- [ ] **Step 2: Reorder function signatures so `context.Context` is first**
- [ ] **Step 3: Convert large value parameters to pointers only where call sites stay clear and semantics stay unchanged**
- [ ] **Step 4: Run targeted tests**

Run: `go test ./internal/bot ./internal/security`
Expected: exit 0

### Task 7: Address complexity and duplication warnings with narrow refactors

**Files:**
- Modify: `internal/app/app.go`
- Modify: `internal/admin/handler.go`
- Modify: `internal/security/rulepack.go`
- Modify: `internal/memory/store.go`
- Modify: `cmd/import-hololive/main.go`
- Test: affected package tests

- [ ] **Step 1: Split long functions at existing responsibility boundaries**
- [ ] **Step 2: Extract duplicate logic into package-local helpers**
- [ ] **Step 3: Keep behavior stable and re-run targeted tests**

Run: `go test ./internal/app ./internal/admin ./internal/security ./internal/memory ./cmd/import-hololive/...`
Expected: exit 0

---

## Chunk 4: Final Verification

### Task 8: Run strict final verification

**Files:**
- Modify: `.tasklists/fix-go-lint-errors/todolist.md`
- Test: full repo verification

- [ ] **Step 1: Run the full strict lint suite**

Run: `golangci-lint run`
Expected: exit 0

- [ ] **Step 2: Run the full test suite**

Run: `go test ./...`
Expected: exit 0

- [ ] **Step 3: Reconcile the checklist and summarize residual risk**

Document any remaining rule exclusions that predated this effort and any areas still at structural risk even though lint passes.
