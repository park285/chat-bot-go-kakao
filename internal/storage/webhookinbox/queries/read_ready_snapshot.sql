WITH ready AS (
    SELECT candidate.id, candidate.created_at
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
)
SELECT COUNT(id),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(created_at))), 0)
FROM ready
