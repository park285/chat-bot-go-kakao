## Summary

- 

## Ordering and timeout contract

Complete this section when the change touches webhook admission, durable inbox, worker dispatch, paid-work admission, timeout handling, draw state, or provider classification.

- [ ] I identified whether the ordering boundary changed.
- [ ] I preserved or explicitly migrated the persisted partition-key format.
- [ ] Same-user, same-lane ordering is preserved.
- [ ] Cross-user parallelism is preserved.
- [ ] Same-user `standard` and `draw` parallelism is preserved.
- [ ] Identity-less work still uses the room/thread fallback.
- [ ] Durable inbox and paid-work limiter consume the same canonical execution partition.
- [ ] Explicit worker-profile values are validated without silent rewriting.
- [ ] `command.ask_timeout_ms >= CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms` is verified.
- [ ] Timeout terminal/retry behavior and exactly-once finalization are covered.
- [ ] Draw edit selection uses image evidence rather than prompt keywords.
- [ ] `ErrNoGeneratedImage` remains excluded from breaker failure accounting.
- [ ] Output guard and safety recheck behavior is unchanged.

## Verification

- [ ] Formatter completed.
- [ ] Lint / `go vet` completed.
- [ ] `go test ./...` completed.
- [ ] PostgreSQL integration tests completed when claim or migration behavior changed.
- [ ] `go test -race` completed for affected packages or the full repository.
- [ ] Existing failures, skipped checks, and environment limitations are listed below.

Commands and results:

```text

```

## Migration, rollout, and rollback

- Migration impact:
- Existing-row compatibility:
- Rollout notes:
- Rollback notes:

## Risks and mitigations

- DB claim competition:
- Ordering-key compatibility:
- Same-user state ordering:
- Timeout duplicate completion:
- Breaker classification:
- Root `DrawState` reuse:
