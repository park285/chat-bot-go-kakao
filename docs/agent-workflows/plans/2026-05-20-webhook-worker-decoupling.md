# Webhook Worker Decoupling Implementation Plan

> **For Codex agents:** Use `subagent-driven-development` only when the user authorized subagents; otherwise use `executing-plans` or implement directly with `update_plan`. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Keep Iris webhook scheduler `room + thread` ordering intact while moving long-running bot command work out of webhook workers so same-room follow-up webhooks can be scheduled promptly.

**Architecture:** Preserve Iris scheduler key ordering and existing per-user/per-session locks. Add one internal `commandPool` for long command jobs, similar to existing `drawPool` and `chatSummaryPool`; handlers should validate, acquire the relevant lock, enqueue, send a short accepted/progress reply when appropriate, then return. Background jobs run with `context.WithoutCancel(ctx)` and release the acquired lock after completion.

**Tech Stack:** Go, existing `captureTaskQueue`/`captureWorkerPool`, Iris webhook scheduler, Valkey-backed user locks, existing bot tests and pre-commit gates.

---

## Current Classification

**Intentional serial behavior to preserve:**
- Iris scheduler order by `room` or `room:threadID`.
- `userLockScopeAsk`, `userLockScopeImage`, `userLockScopeSim`, and `userLockScopeDraw` for same user/session state protection.
- `drawPool` and `chatSummaryPool` behavior.

**Accidental webhook-worker occupancy to fix:**
- `!질문`: LLM generation and session finalization run in the webhook worker.
- image question: image download and vision generation run in the webhook worker.
- `!법령`: route LLM, law API lookups, and answer generation run in the webhook worker.
- `!시뮬 시작/행동/저장`: narrative generation, state update, and manual compaction run in the webhook worker.

**Lower-priority candidates:**
- `!채팅 @user`, profile, who, and Hangang lookups can occupy a worker during external reads or pagination, but are lower risk than LLM paths.

## File Map

- Modify `internal/bot/service_options.go`: add `CommandWorkers` and `CommandQueueSize`.
- Modify `internal/bot/service_options_defaults.go`: default `CommandWorkers=4`, `CommandQueueSize=128`.
- Modify `internal/bot/service.go`: construct `commandPool`.
- Modify `internal/bot/service_deps.go`: store `commandPool` in `serviceAsyncDeps`.
- Modify `internal/bot/service_runtime.go`: close `commandPool`; enqueue `!질문`.
- Modify `internal/bot/image_handler.go`: enqueue image question jobs.
- Modify `internal/bot/law_handler.go`: enqueue law jobs.
- Modify `internal/bot/sim_commands.go`: enqueue long sim jobs.
- Test in `internal/bot/service_lock_memory_test.go`, `internal/bot/service_part*.go`, `internal/bot/image_handler_*_test.go`, `internal/bot/service_law_test.go`, and `internal/bot/sim_service_*_test.go`.

## Task 1: Add Shared Command Worker Pool

- [x] **Step 1: Write default option test**

Update `TestWithDefaultOptions` in `internal/bot/service_lock_memory_test.go`:

```go
if got.CommandWorkers != 4 {
	t.Fatalf("CommandWorkers = %d, want %d", got.CommandWorkers, 4)
}
if got.CommandQueueSize != 128 {
	t.Fatalf("CommandQueueSize = %d, want %d", got.CommandQueueSize, 128)
}
```

- [x] **Step 2: Run red test**

Run: `go test ./internal/bot -run TestWithDefaultOptions -count=1`

Expected: compile/test failure because the fields do not exist.

- [x] **Step 3: Implement pool wiring**

Add option fields, defaults, `newCommandPool(opts)`, `serviceAsyncDeps.commandPool`, `newServiceAsyncDeps(..., commandPool, ...)`, and `Service.Close()` shutdown.

- [x] **Step 4: Run green test**

Run: `go test ./internal/bot -run TestWithDefaultOptions -count=1`

Expected: PASS.

## Task 2: Async `!질문`

- [x] **Step 1: Write failing handler-return test**

Add a test near existing ask lock tests using `blockingGenerator`:

```go
func TestHandleAskCommandReturnsWhileAnswerJobRuns(t *testing.T) {
	started := make(chan struct{}, 1)
	unblock := make(chan struct{})
	gen := &blockingGenerator{reply: "answer", started: started, unblock: unblock}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, gen, replier, allowGuard{}, nil, Options{CaptureTimeout: time.Second})
	defer func() {
		close(unblock)
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	done := make(chan struct{})
	go func() {
		defer close(done)
		(askCommandController{svc}).handleAskCommand(t.Context(), &messageContext{roomID: "room-1", userID: "user-1"}, ParsedCommand{Prompt: "hello"})
	}()

	select {
	case <-done:
	case <-time.After(200 * time.Millisecond):
		t.Fatal("handleAskCommand did not return while answer job was still running")
	}
	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("answer job did not start")
	}
}
```

- [x] **Step 2: Run red test**

Run: `go test ./internal/bot -run TestHandleAskCommandReturnsWhileAnswerJobRuns -count=1`

Expected: FAIL before implementation.

- [x] **Step 3: Implement enqueue helper**

Add helper, for example `enqueueCommandJob(ctx, meta, release, run func(context.Context, *messageContext)) bool`, that:
- clones `messageContext`;
- uses `context.WithoutCancel(ctx)`;
- submits to `s.commandPool`;
- releases the lock inside the job with `defer release()`;
- returns `false` when the queue is unavailable/full.

Change `handleAskCommand` so it acquires `userLockScopeAsk`, enqueues `handleAsk`, and returns. On enqueue failure, release the lock and send `bot.errors.generation_failed` until a dedicated queue-full message exists.

- [x] **Step 4: Preserve lock behavior**

Run existing tests:

`go test ./internal/bot -run 'TestServiceRejectsAskWhenUserAlreadyProcessing|TestServiceAllowsDifferentUserWhileProcessing|TestServiceAskLock_IsScopedByRoomAndThread|TestHandleAskCommandReturnsWhileAnswerJobRuns' -count=1`

Expected: PASS.

## Task 3: Async Image Question Jobs

- [x] **Step 1: Write failing return test**

Use a blocking `downloadImageFn` or blocking generator to prove `handleIncomingImageCommand` returns before image analysis completes.

Test name: `TestHandleIncomingImageCommandReturnsWhileVisionJobRuns`.

- [x] **Step 2: Implement enqueue**

Move `processImageQuestion` into a command job after short validation and session resolution. The job must still acquire/release `userLockScopeImage` in `handleImageAnswer`, or acquire before enqueue if duplicate rejection must happen immediately. Prefer immediate lock acquisition before enqueue so same-user duplicate commands still receive `already_processing` quickly.

- [x] **Step 3: Validate image paths**

Run:

`go test ./internal/bot -run 'Image|AskImage|HandleIncomingImageCommandReturnsWhileVisionJobRuns' -count=1`

Expected: PASS.

## Task 4: Async Law Command

- [x] **Step 1: Write failing return test**

Add `TestHandleLawCommandReturnsWhileLawJobRuns` with a blocking generator. Verify the handler returns within 200ms and final reply arrives after unblocking.

- [x] **Step 2: Implement enqueue**

Keep `resolveActiveSessionUnderLock` and `userLockScopeAsk`. Enqueue `handleLaw(ctx, meta, parsed.Prompt)` into `commandPool`, releasing the ask lock after the job finishes.

- [x] **Step 3: Validate law behavior**

Run:

`go test ./internal/bot -run 'Law|HandleLawCommandReturnsWhileLawJobRuns' -count=1`

Expected: PASS.

## Task 5: Async Simulation Long Paths

- [x] **Step 1: Write failing return tests**

Add targeted tests for:
- `TestHandleSimActionCommandReturnsWhileSimulationJobRuns`
- `TestHandleSimSaveCommandReturnsWhileCompactionJobRuns`

Use blocking generator/compaction dependencies already present in sim tests where possible.

- [x] **Step 2: Implement enqueue**

Keep `userLockScopeSim`. Enqueue `runSimulationPipeline` for start/action and manual compaction for save. Resume/reset can remain synchronous unless evidence shows they are slow.

- [x] **Step 3: Validate sim behavior**

Run:

`go test ./internal/bot -run 'Sim|Simulation' -count=1`

Expected: PASS.

## Task 6: Lower-Priority Lookup Commands

- [x] **Step 1: Reassess after P0/P1**

Inspect logs or user reports after LLM paths are fixed. Only proceed if `!채팅`, profile, who, or Hangang still cause visible same-room delays.

- [x] **Step 2: Add lookup async tests**

For each selected lookup command, add one handler-return test with a blocking external client.

- [x] **Step 3: Implement through `commandPool` or a smaller `lookupPool`**

Use `commandPool` first unless lookup traffic can starve LLM command jobs. Split only with evidence.

**Completion decision:** No lower-priority lookup command was selected in this pass because the available evidence only targeted LLM/image/law/simulation webhook-worker occupancy. Lookup async conversion remains a follow-up if logs or user reports show visible same-room delay after this rollout.

## Validation

Run after each task:

```bash
go test ./internal/bot -run 'Ask|Image|Law|Sim|ChatSummary|Draw' -count=1
```

Run before completion:

```bash
go test ./internal/bot -count=1
go test ./internal/app -run Webhook -count=1
./scripts/pre-commit-go-checks.sh
./scripts/build-go-binaries.sh
```

## Stop Rules

- Stop if the fix requires changing Iris scheduler `room + thread` ordering.
- Stop if same-user/session locks must be removed to make tests pass.
- Stop if a background job observes request-context cancellation; use `context.WithoutCancel` before proceeding.
- Stop if queue worker changes conflict with existing uncommitted user edits; inspect diff and preserve unrelated changes.
- Stop if async conversion changes final reply order for the same user/session beyond the existing lock contract.

## Handoff Notes

- The current working tree already contains unrelated edits in `docker-compose.chatbotgo.yml`, `internal/bot/member_identity_handler.go`, and `internal/bot/member_identity_handler_test.go`; preserve them.
- `!요약` and `!그림` are reference implementations for accepted/progress reply plus background work.
- Prefer one shared `commandPool` before inventing per-command pools. Keep `chatSummaryPool` as-is unless later evidence shows it should merge.
