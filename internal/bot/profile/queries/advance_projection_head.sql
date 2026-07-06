INSERT INTO nickname_projection_sync_state
    (room_id, as_of_source_log_id, iris_head_source_log_id, complete, built_at, expires_at, status, last_error)
VALUES ($1, 0, $2, false, now(), now(), 'stale', '')
ON CONFLICT (room_id) DO UPDATE SET
    iris_head_source_log_id = GREATEST(nickname_projection_sync_state.iris_head_source_log_id, EXCLUDED.iris_head_source_log_id)
