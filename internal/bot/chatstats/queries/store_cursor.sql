INSERT INTO chat_summary_cursors (room_id, user_id, thread_id, last_message_id, updated_at)
VALUES ($1, $2, $3, $4, now())
ON CONFLICT (room_id, user_id, thread_id)
DO UPDATE SET
    last_message_id = GREATEST(chat_summary_cursors.last_message_id, EXCLUDED.last_message_id),
    updated_at = now()
