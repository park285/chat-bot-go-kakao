DELETE FROM question_reply_outbox
WHERE canonical_message_id = ANY (ARRAY(
    SELECT candidate.canonical_message_id
    FROM (
        SELECT canonical_message_id, created_at AS retention_at
        FROM question_reply_outbox
        WHERE created_at < $1
          AND state IN ('staged', 'delivered')

        UNION ALL

        SELECT canonical_message_id, terminal_at AS retention_at
        FROM question_reply_outbox
        WHERE terminal_at < $1
          AND state IN ('blocked', 'finalized', 'canceled')
    ) AS candidate
    WHERE NOT EXISTS (
        SELECT 1
        FROM webhook_inbox
        WHERE webhook_inbox.message_id = candidate.canonical_message_id
          AND webhook_inbox.status IN ('pending', 'processing', 'retry')
    )
    ORDER BY candidate.retention_at, candidate.canonical_message_id
    LIMIT $2
))
