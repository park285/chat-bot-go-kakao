# Cleanup Prompt Gemini Implementation Plan

> **For agentic workers:** REQUIRED: Use superpowers:subagent-driven-development (if subagents available) or superpowers:executing-plans to implement this plan. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Continue the cleanup project by separating prompt block rendering in `internal/bot/prompt_composer.go` and response parsing/normalization in `internal/gemini/client.go` without changing behavior.

**Architecture:** Keep the current exported behavior while moving mixed local responsibilities behind smaller helpers. The prompt composer slice should isolate block descriptors and line rendering from bundle assembly, and the Gemini slice should isolate response decoding/extraction and candidate normalization from API orchestration.

**Tech Stack:** Go 1.26, Go `testing`, internal prompt store, Google `genai` SDK, stdlib strings/time/json helpers

---

## Chunk 1: Prompt Composer Rendering Split

### Task 1: Add regression tests for prompt block helper extraction

**Files:**
- Modify: `internal/bot/prompt_composer_test.go`
- Modify: `internal/bot/prompt_composer.go`

- [ ] **Step 1: Write the failing test**

Add focused tests for the extracted prompt block descriptor/render helper API so the rendering path is covered without going through full `Compose`.

- [ ] **Step 2: Run the focused prompt test to verify it fails**

Run: `go test ./internal/bot -run 'Test(RenderPromptBlock|PromptBlockDescriptor)'`
Expected: FAIL because the new helper API does not exist yet.

- [ ] **Step 3: Write the minimal implementation**

Extract the prompt block descriptor/render helpers from `internal/bot/prompt_composer.go` and route `buildMessages` through them while preserving the current prompt output.

- [ ] **Step 4: Run the focused prompt test to verify it passes**

Run: `go test ./internal/bot -run 'Test(RenderPromptBlock|PromptBlockDescriptor)'`
Expected: PASS

## Chunk 2: Gemini Response Parsing Split

### Task 2: Add regression tests for response parsing helpers

**Files:**
- Modify: `internal/gemini/client_test.go`
- Modify: `internal/gemini/client.go`

- [ ] **Step 1: Write the failing test**

Add focused tests for extracted Gemini response parsing helpers, covering text extraction and JSON memory candidate decoding/normalization.

- [ ] **Step 2: Run the focused Gemini test to verify it fails**

Run: `go test ./internal/gemini -run 'Test(ParseMemoryExtraction|ExtractGenerateContentText)'`
Expected: FAIL because the new helper API does not exist yet.

- [ ] **Step 3: Write the minimal implementation**

Extract response parsing/normalization helpers from `internal/gemini/client.go` and route `ExtractMemories` through them while keeping embedding behavior unchanged.

- [ ] **Step 4: Run the focused Gemini test to verify it passes**

Run: `go test ./internal/gemini -run 'Test(ParseMemoryExtraction|ExtractGenerateContentText)'`
Expected: PASS

## Chunk 3: Verification

### Task 3: Re-verify the affected cleanup surface

**Files:**
- Modify: `docs/CODEBASE_CLEANUP_AUDIT_20260313.md`
- Modify: `internal/bot/prompt_composer.go`
- Modify: `internal/bot/prompt_composer_test.go`
- Modify: `internal/gemini/client.go`
- Modify: `internal/gemini/client_test.go`

- [ ] **Step 1: Run focused package tests**

Run: `go test ./internal/bot ./internal/gemini`
Expected: PASS

- [ ] **Step 2: Run repository-level verification**

Run: `go test ./...`
Expected: PASS unless unrelated pre-existing worktree changes fail independently; if so, capture the exact boundary.

- [ ] **Step 3: Run static verification**

Run: `go vet ./...`
Expected: PASS
