INSERT INTO nickname_projection_negative_queries (room_id, query, observed_head, expires_at)
VALUES ($1, $2, $3, now() + $4::interval)
ON CONFLICT (room_id, query) DO UPDATE SET
    observed_head = EXCLUDED.observed_head,
    expires_at = EXCLUDED.expires_at
