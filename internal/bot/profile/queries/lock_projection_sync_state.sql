INSERT INTO nickname_projection_sync_state (room_id)
VALUES ($1)
ON CONFLICT (room_id) DO SELECT FOR UPDATE
RETURNING as_of_source_log_id
