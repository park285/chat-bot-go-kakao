WITH candidates AS (
    SELECT candidate.id
    FROM webhook_inbox AS candidate
    WHERE candidate.status IN ('pending', 'retry')
      AND candidate.available_at <= NOW()
      AND candidate.id = (
          SELECT earlier.id
          FROM webhook_inbox AS earlier
          WHERE earlier.ordering_key = candidate.ordering_key
            AND earlier.status IN ('pending', 'processing', 'retry')
            AND (
                candidate.ordering_partition IS NULL
                OR earlier.ordering_partition IS NULL
                OR earlier.ordering_partition = candidate.ordering_partition
            )
          ORDER BY earlier.id
          LIMIT 1
      )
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
