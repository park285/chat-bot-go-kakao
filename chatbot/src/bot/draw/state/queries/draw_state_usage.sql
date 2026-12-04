SELECT count(*), coalesce(sum(length(payload)), 0),
count(*) FILTER (WHERE owner_id = ?2), coalesce(sum(length(payload)) FILTER (WHERE owner_id = ?2), 0)
FROM draw_image_context
WHERE scope_id NOT IN (SELECT unhex(scopes.value) FROM json_each(?1) AS scopes) AND min(coalesce(expires_at, valid_until), valid_until) > ?3
