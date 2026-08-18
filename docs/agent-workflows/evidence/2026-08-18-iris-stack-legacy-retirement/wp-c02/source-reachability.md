# WP-C02 source reachability

- Patch base: `eb8f5d4323632005f7dd8e755e3171694cd16e3b`.
- Code contraction commit: `08a61af12e2c1b49b20f9a18a4d210935d08aa19`.
- Candidate removes `ImageQuotaFailOpen`, its env parser, policy constructors, unavailable-success behavior,
  builder branch, log field, example config, and fail-open tests.
- Exact retired env presence is rejected during startup for the migration release.
- The candidate is committed locally and not deployed.
