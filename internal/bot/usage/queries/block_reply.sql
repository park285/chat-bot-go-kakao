UPDATE question_reply_outbox
SET state = 'blocked', delivered_at = NULL, terminal_at = COALESCE(terminal_at, now())
WHERE canonical_message_id = $1 AND state IN ('staged', 'blocked')
