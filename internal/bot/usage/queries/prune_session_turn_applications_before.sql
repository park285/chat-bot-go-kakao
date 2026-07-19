DELETE FROM session_turn_applications
WHERE canonical_message_id = ANY (ARRAY(
    SELECT application.canonical_message_id
    FROM session_turn_applications AS application
    WHERE application.applied_at < $1
      AND NOT EXISTS (
          SELECT 1
          FROM webhook_inbox
          WHERE webhook_inbox.message_id = application.canonical_message_id
            AND webhook_inbox.status IN ('pending', 'processing', 'retry')
      )
      AND NOT EXISTS (
          SELECT 1
          FROM question_reply_outbox
          WHERE question_reply_outbox.canonical_message_id = application.canonical_message_id
            AND question_reply_outbox.state IN ('staged', 'delivered')
      )
    ORDER BY application.applied_at, application.canonical_message_id
    LIMIT $2
))
