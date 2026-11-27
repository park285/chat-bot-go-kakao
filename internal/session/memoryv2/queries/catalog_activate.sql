INSERT INTO session_catalog_active (room_id, user_id, session_id, expires_at)
VALUES (?1, ?2, ?3, ?4)
ON CONFLICT (room_id, user_id) DO UPDATE SET session_id = excluded.session_id, expires_at = excluded.expires_at
