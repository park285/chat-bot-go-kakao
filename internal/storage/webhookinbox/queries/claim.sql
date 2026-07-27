WITH candidates AS (
    SELECT candidate.id
    FROM webhook_inbox AS candidate
    WHERE candidate.status IN ('pending', 'retry')
      AND candidate.available_at <= NOW()
      AND (
          (
              candidate.ordering_partition IS NULL
              AND candidate.id = (
                  SELECT earlier.id
                  FROM webhook_inbox AS earlier
                  WHERE earlier.ordering_key = candidate.ordering_key
                    AND earlier.status IN ('pending', 'processing', 'retry')
                  ORDER BY earlier.id
                  LIMIT 1
              )
          )
          OR
          (
              candidate.ordering_partition IS NOT NULL
              AND candidate.id = (
                  SELECT earlier.id
                  FROM webhook_inbox AS earlier
                  WHERE earlier.ordering_key = candidate.ordering_key
                    AND earlier.ordering_partition = candidate.ordering_partition
                    AND earlier.status IN ('pending', 'processing', 'retry')
                  ORDER BY earlier.id
                  LIMIT 1
              )
              AND NOT EXISTS (
                  SELECT 1
                  FROM webhook_inbox AS legacy
                  WHERE legacy.ordering_key = candidate.ordering_key
                    AND legacy.ordering_partition IS NULL
                    AND legacy.id < candidate.id
                    AND legacy.status IN ('pending', 'processing', 'retry')
              )
          )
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
RETURNING inbox.id, inbox.message_id, inbox.payload, inbox.attempts, inbox.created_at
