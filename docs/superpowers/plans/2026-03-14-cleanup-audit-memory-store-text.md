# Cleanup Audit Memory Store Text Implementation Plan

> **For agentic workers:** REQUIRED: Use superpowers:subagent-driven-development (if subagents available) or superpowers:executing-plans to implement this plan. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Sync the cleanup audit after the completed bot/cache slices, then finish the next low-risk cleanup slices in `internal/memory/store.go` and `internal/security/text.go` without changing behavior.

**Architecture:** Keep the current public API and isolate the remaining mixed responsibilities behind small local helpers. `internal/memory/store.go` should separate search planning and scope-migration prep from the transactional shell, while `internal/security/text.go` should replace manual base64 normalization with stdlib decoder selection and keep only local policy checks.

**Tech Stack:** Go 1.26, GORM, pgvector, Go `testing`, Go `encoding/base64`

---

## Chunk 1: Cleanup Audit Sync

### Task 1: Update the audit document for the finished bot/cache slice and next priorities

**Files:**
- Modify: `docs/CODEBASE_CLEANUP_AUDIT_20260313.md`

- [ ] **Step 1: Update the completed TODO entries**

Record the completed status for TODO-4 and TODO-6 with concrete 2026-03-14 notes, and adjust any stale caveats that were resolved by the finished slice.

- [ ] **Step 2: Tighten the next-slice language**

Update the TODO-5 and `internal/security/text.go` sections so they describe the current target boundary rather than the older pre-cleanup wording.

## Chunk 2: Memory Store Separation

### Task 2: Add a failing regression/unit test for the new planning helpers

**Files:**
- Modify: `internal/memory/store_test.go`
- Modify: `internal/memory/store.go`

- [ ] **Step 1: Write the failing test**

Add a unit test for the extracted search planning and migration scope normalization helpers. The test should compile only after the helpers exist and should lock the trimmed scope behavior and candidate limit calculation.

- [ ] **Step 2: Run the focused memory test to verify it fails**

Run: `go test ./internal/memory -run 'Test(SearchPlan|NormalizeMigration)'`
Expected: FAIL because the new helper API does not exist yet.

- [ ] **Step 3: Write the minimal implementation**

Extract small local helpers in `internal/memory/store.go` for normalized search planning and scope migration preparation, then route `Search` and `MigrateScope` through those helpers without changing the external behavior.

- [ ] **Step 4: Run the focused memory test to verify it passes**

Run: `go test ./internal/memory -run 'Test(SearchPlan|NormalizeMigration)'`
Expected: PASS

## Chunk 3: Security Text Base64 Cleanup

### Task 3: Add a failing regression/unit test for stdlib-based base64 decoding

**Files:**
- Modify: `internal/security/text_test.go`
- Modify: `internal/security/text.go`

- [ ] **Step 1: Write the failing test**

Add a test that exercises standard and URL-safe base64 inputs through a new stdlib-backed decode helper, including rejection of malformed candidates.

- [ ] **Step 2: Run the focused security test to verify it fails**

Run: `go test ./internal/security -run 'TestDecodeBase64Candidate'`
Expected: FAIL because the helper does not exist yet.

- [ ] **Step 3: Write the minimal implementation**

Replace manual base64 normalization with a helper that tries strict stdlib decoders (`StdEncoding`, `URLEncoding`, `RawStdEncoding`, `RawURLEncoding`) and keep `containsSuspiciousBase64` unchanged except for calling the new helper.

- [ ] **Step 4: Run the focused security test to verify it passes**

Run: `go test ./internal/security -run 'TestDecodeBase64Candidate'`
Expected: PASS

## Chunk 4: Verification

### Task 4: Re-run the affected verification surface

**Files:**
- Modify: `docs/CODEBASE_CLEANUP_AUDIT_20260313.md`
- Modify: `internal/memory/store.go`
- Modify: `internal/memory/store_test.go`
- Modify: `internal/security/text.go`
- Modify: `internal/security/text_test.go`

- [ ] **Step 1: Run focused package tests**

Run: `go test ./internal/memory ./internal/security`
Expected: PASS

- [ ] **Step 2: Run a compile-level repository check**

Run: `go test ./...`
Expected: PASS unless unrelated existing worktree changes fail independently; if so, record the exact boundary.
