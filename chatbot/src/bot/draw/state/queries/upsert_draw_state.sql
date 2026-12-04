INSERT INTO draw_image_context (scope_id, owner_id, payload, stored_at, expires_at, valid_until)
SELECT unhex(scopes.value), ?2, ?3, ?4, ?5, ?6 FROM json_each(?1) AS scopes WHERE true
ON CONFLICT (scope_id) DO UPDATE SET
owner_id = excluded.owner_id, payload = excluded.payload, stored_at = excluded.stored_at,
expires_at = excluded.expires_at, valid_until = excluded.valid_until
