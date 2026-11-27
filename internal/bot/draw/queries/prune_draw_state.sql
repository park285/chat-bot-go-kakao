DELETE FROM draw_image_context WHERE scope_id IN (
    SELECT scope_id FROM draw_image_context
    WHERE min(coalesce(expires_at, valid_until), valid_until) <= ?2
    ORDER BY min(coalesce(expires_at, valid_until), valid_until) LIMIT ?1
)
