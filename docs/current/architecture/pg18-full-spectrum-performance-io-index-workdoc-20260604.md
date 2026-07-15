# PostgreSQL 18 performance and I/O review (sanitized)

This repository copy intentionally excludes live service names, host topology, volume identifiers, row counts, enabled-extension inventory, credentials systems, and deployment state. Operational measurements belong in an access-controlled incident or observability system, not source control.

## Review method

1. Capture query latency, buffer hit ratio, WAL volume, checkpoint behavior, table/index size, autovacuum lag, and connection-pool saturation from the approved monitoring system.
2. Replace database, host, container, room, user, and network identifiers with stable synthetic labels before sharing results.
3. Compare a fixed workload before and after one change at a time. Record the query fingerprint and plan shape, but remove literal values and tenant identifiers.
4. Validate extension and preload requirements against the deployment manifest rather than documenting the live inventory here.
5. Store raw `EXPLAIN (ANALYZE, BUFFERS, WAL)` output only in the restricted performance workspace; commit only a redacted conclusion and the reproducible benchmark harness.

## Safe decision record template

- Hypothesis: describe the expected bottleneck without naming a live host or service.
- Evidence: link to the restricted dashboard/trace and include only aggregate, non-identifying numbers here.
- Change: migration or configuration change under review.
- Rollback: deterministic reversal steps, with secrets and network coordinates omitted.
- Result: percentage change and confidence interval from the synthetic or redacted workload.

No statement in this document should be interpreted as the current production posture. Production configuration must be read from the approved deployment and secrets-management systems at execution time.
