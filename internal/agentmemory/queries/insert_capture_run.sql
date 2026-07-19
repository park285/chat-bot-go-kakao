INSERT INTO memory_capture_runs (
    capture_id, scope_key, room_id, user_id, thread_id, record_count
) VALUES ($1, $2, $3, $4, $5, $6)
ON CONFLICT (capture_id) DO NOTHING
RETURNING capture_id
