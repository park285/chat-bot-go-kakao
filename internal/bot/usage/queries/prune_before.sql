DELETE FROM ai_usage_ledger
WHERE canonical_message_id = ANY (ARRAY(
    SELECT ledger.canonical_message_id
    FROM ai_usage_ledger AS ledger
    WHERE ledger.used_date < $1
      AND NOT EXISTS (
          SELECT 1
          FROM webhook_inbox
          WHERE webhook_inbox.message_id = ledger.canonical_message_id
            AND webhook_inbox.status IN ('pending', 'processing', 'retry')
      )
    ORDER BY ledger.used_date, ledger.canonical_message_id
    LIMIT $2
))
