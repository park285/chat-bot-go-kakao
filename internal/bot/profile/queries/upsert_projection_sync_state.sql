INSERT INTO nickname_projection_sync_state
    (room_id, as_of_source_log_id, iris_head_source_log_id, complete, built_at, expires_at, status, last_error)
VALUES ($1, $2, $2, true, now(), now() + $3::interval, $4, '')
ON CONFLICT (room_id) DO UPDATE SET
    as_of_source_log_id = EXCLUDED.as_of_source_log_id,
    iris_head_source_log_id = GREATEST(nickname_projection_sync_state.iris_head_source_log_id, EXCLUDED.iris_head_source_log_id),
    complete = true,
    built_at = now(),
    expires_at = EXCLUDED.expires_at,
    status = EXCLUDED.status,
    last_error = ''
