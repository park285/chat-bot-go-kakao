# WP-C01 runtime observation

- Observer: local `bot-chatbotgo` container and static host-mirror metadata.
- Container state: running and healthy.
- Process observation window: `2026-08-18T04:26:32.340323084Z` through
  `2026-08-18T06:16:20Z`.
- Effective non-secret settings: `IMAGE_QUOTA_DAILY=2`, `IMAGE_QUOTA_FAIL_OPEN=false`,
  `IMAGE_QUOTA_DISABLED=unset`.
- Count-only log scan from process start:
  - `image_quota_database_missing`: 0
  - `quota_reserve_failed`: 0
  - `quota_release_failed`: 0
- `docker compose ... config --quiet`: PASS.

The distroless container had no shell, so effective values were filtered through container metadata instead of
dumping the environment. Raw secrets, payloads, user IDs, and error values were not read or copied.
