INSERT INTO nickname_projection_events
    (room_id, source_log_id, user_id, previous_display_name, current_display_name, created_at_ms)
SELECT room_id, source_log_id, user_id, previous_display_name, current_display_name, created_at_ms
FROM unnest(
    $1::text[],
    $2::bigint[],
    $3::text[],
    $4::text[],
    $5::text[],
    $6::bigint[]
) AS t(room_id, source_log_id, user_id, previous_display_name, current_display_name, created_at_ms)
ON CONFLICT (room_id, source_log_id) DO UPDATE SET
    user_id = EXCLUDED.user_id,
    previous_display_name = EXCLUDED.previous_display_name,
    current_display_name = EXCLUDED.current_display_name,
    created_at_ms = EXCLUDED.created_at_ms
