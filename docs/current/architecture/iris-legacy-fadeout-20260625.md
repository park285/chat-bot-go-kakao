# Iris legacy fadeout decision — 2026-06-25

## Scope

This decision covers the active Iris/Kakao integration surface that is still in the operational path:

- `park285/Iris` as the Iris runtime and diagnostics producer.
- `park285/iris-client-go` as the Go SDK consumed by bot services.
- `park285/chat-bot-go-kakao` as an in-scope consumer and the implementation target for this PR.
- `park285/twentyq-bot` as an in-scope consumer for compatibility assessment only.
- `park285/hololive-bot` as an in-scope consumer for compatibility assessment only.

Explicitly out of scope for this pass:

- `park285/llm-kakao-bots`.
- `hololive-app` or any app/UI surface that is not part of the bot runtime cutover path.

## Critical read

The remaining legacy risk is not one single old endpoint. It is a fallback shape that lets bot services keep running even when they are not consuming the runtime worker profile emitted by Iris diagnostics. That fallback was useful during the HTTP/3 and runtime-diagnostics rollout, but it now hides misconfiguration because the service can start with static queue/worker values while operators believe Iris-driven runtime sizing is active.

The current `chat-bot-go-kakao` behavior has three separate modes:

1. `auto`, the default: try Iris diagnostics, fall back to the static legacy profile if unavailable.
2. `strict`: try Iris diagnostics and fail on fetch errors.
3. `legacy`/`off`/`disabled`: skip Iris diagnostics and pin the static legacy profile.

The third mode is the highest-risk residue because it permanently opts out of the new contract. The first mode is still useful as a short fadeout safety net, but only if it is treated as temporary and observable. The second mode is the target production posture once Iris diagnostics are consistently available.

## Code-level decision in this PR

This PR retires explicit legacy pinning in `chat-bot-go-kakao` configuration validation:

- `IRIS_WORKER_PROFILE_MODE=legacy`, `off`, or `disabled` now fails bot config validation.
- `IRIS_WORKER_PROFILE_MODE=auto` remains allowed so a single controlled fallback path still exists during the fadeout window.
- `IRIS_WORKER_PROFILE_MODE=strict` remains allowed, but it now also fails validation if the final applied profile is still the shared legacy fallback profile.

The key distinction is intentional: fallback is still possible only through `auto`, but operators can no longer deliberately pin the process to legacy behavior and forget to complete the cutover.

## Repository-by-repository outcome

### Iris

Iris is already the source of truth for runtime diagnostics. The right action is not to remove diagnostics or change its response shape in this pass. The next Iris-side work should be limited to contract hardening: keep the diagnostics schema stable, keep worker profile fields present, and avoid introducing another static default that downstream bots can silently prefer over runtime diagnostics.

### iris-client-go

The SDK must stay backward compatible until all consumers have flipped to strict mode. `h3` remains the default transport direction, but this PR does not remove SDK support for older transports because that would force a multi-repo breaking change. The SDK fadeout should happen after consumer strict-mode adoption, ideally as a tagged release with migration notes.

### chat-bot-go-kakao

This is the implementation target. It now rejects explicit legacy worker-profile modes and documents the allowed values in `.env.example`. This is the safest first cut because it changes only the in-scope service that already owns its config validation path.

### twentyq-bot

`twentyq-bot` is already further along than `chat-bot-go-kakao` in two important places: its README states that runtime state is PostgreSQL-only, and its config rejects non-Postgres queue/lock backends. Its Iris egress transport parser also accepts only `h3` or `https`, not `h2c`/`http1`. No code change is required in this pass.

### hololive-bot

`hololive-bot` still consumes Iris runtime diagnostics for worker profile sizing, but it is a compatibility-assessment target here, not a code-change target. The important boundary is to avoid touching `hololive-app` while keeping bot-runtime behavior in mind. A follow-up should align its worker-profile fallback policy with the same `auto` versus `strict` posture once the chatbot change has soaked.

## Fadeout phases

### Phase 1 — stop explicit legacy pinning now

Status: implemented in this PR.

`chat-bot-go-kakao` no longer accepts `IRIS_WORKER_PROFILE_MODE=legacy`, `off`, or `disabled`. This closes the most dangerous operator footgun without removing the automatic fallback safety net.

### Phase 2 — production strict mode

After deployment, set `IRIS_WORKER_PROFILE_MODE=strict` in production only after Iris diagnostics are confirmed healthy. If startup fails in strict mode, the service is correctly telling us that the runtime profile contract is not ready.

### Phase 3 — SDK and cross-consumer cleanup

Once `chat-bot-go-kakao`, `twentyq-bot`, and the Hololive bot runtime all operate without legacy fallback, schedule SDK-level cleanup. The correct order is consumer strictness first, SDK deprecation second, SDK removal last.

## Validation expectation

Run the focused config tests first:

```bash
go test ./internal/config -run 'IrisWorkerProfile|Validate'
```

Then run the normal repository gate:

```bash
go test ./...
```

This PR was authored through the GitHub connector, so the code was reviewed structurally but not executed in a local checkout in this session.
