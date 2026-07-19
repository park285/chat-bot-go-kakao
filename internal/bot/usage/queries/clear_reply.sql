UPDATE question_reply_outbox
SET state = 'finalized',
    reply_text = '[finalized]',
    storage_text = '',
    model = '',
    capture_thread_id = '',
    memory_enabled = false,
    terminal_at = COALESCE(terminal_at, now())
WHERE canonical_message_id = $1 AND state IN ('delivered', 'finalized')
