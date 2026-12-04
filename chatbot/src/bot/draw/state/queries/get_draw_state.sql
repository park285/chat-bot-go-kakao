SELECT scopes.key + 1, d.payload
FROM json_each(?1) AS scopes
JOIN draw_image_context AS d ON d.scope_id = unhex(scopes.value)
WHERE min(coalesce(d.expires_at, d.valid_until), d.valid_until) > ?2
ORDER BY scopes.key
