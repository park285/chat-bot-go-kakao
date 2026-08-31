WITH ready AS (
    SELECT candidate.id, candidate.created_at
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
)
SELECT COUNT(id),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(created_at))), 0)
FROM ready
