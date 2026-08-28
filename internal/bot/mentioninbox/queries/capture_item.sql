INSERT INTO mention_inbox_items (
    room_id,
    target_user_id,
    source_message_id,
    source_thread_scope,
    source_thread_id,
    sender_user_id,
    sender_name_snapshot,
    mentioned_at
)
VALUES ($1, $2, $3, $4, NULLIF($5, ''), $6, $7, $8)
ON CONFLICT (room_id, target_user_id, source_message_id) DO NOTHING;
