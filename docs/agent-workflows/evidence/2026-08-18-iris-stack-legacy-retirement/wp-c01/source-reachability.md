# WP-C01 source reachability

- Repository source inspected at `eb8f5d4323632005f7dd8e755e3171694cd16e3b`.
- Running container image ID starts with `sha256:96e5e7`; the container was running and healthy.
- The current source still contains the explicit `IMAGE_QUOTA_FAIL_OPEN` parser, builder branch, unavailable
  enforcer policy, and reserve-error success conversion. This is the retirement target, not an inferred path.
- Runtime configuration comes from the static host mirror; no repository `.env` fallback is authoritative.

No raw environment value other than the approved effective boolean and non-secret quota limit was recorded.
