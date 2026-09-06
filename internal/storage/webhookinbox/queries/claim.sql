WITH candidates AS (
    SELECT candidate.id
    FROM webhook_inbox AS candidate
    WHERE candidate.status IN ('pending', 'retry')
      AND candidate.available_at <= NOW()
      AND CASE WHEN candidate.ordering_partition IS NULL THEN
          NOT EXISTS (
              SELECT 1
              FROM webhook_inbox AS earlier
              WHERE earlier.ordering_key = candidate.ordering_key
                AND earlier.status IN ('pending', 'processing', 'retry')
                AND earlier.id < candidate.id
          )
      ELSE
          NOT EXISTS (
              SELECT 1
              FROM webhook_inbox AS earlier
              WHERE earlier.ordering_key = candidate.ordering_key
                AND earlier.ordering_partition IS NULL
                AND earlier.status IN ('pending', 'processing', 'retry')
                AND earlier.id < candidate.id
          )
          AND NOT EXISTS (
              SELECT 1
              FROM webhook_inbox AS earlier
              WHERE earlier.ordering_key = candidate.ordering_key
                AND earlier.ordering_partition = candidate.ordering_partition
                AND earlier.status IN ('pending', 'processing', 'retry')
                AND earlier.id < candidate.id
          )
      END
    ORDER BY candidate.available_at, candidate.id
    FOR UPDATE SKIP LOCKED
    LIMIT $1
)
UPDATE webhook_inbox AS inbox
SET status = 'processing',
    attempts = inbox.attempts + 1,
    claimed_at = NOW(),
    updated_at = NOW()
FROM candidates
WHERE inbox.id = candidates.id
RETURNING inbox.id, inbox.message_id, inbox.payload, inbox.attempts, inbox.created_at, inbox.traceparent
