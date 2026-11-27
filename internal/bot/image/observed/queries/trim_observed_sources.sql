DELETE FROM observed_image_context WHERE scope_id IN (
    SELECT scope_id FROM observed_image_context
    WHERE min(coalesce(expires_at, valid_until), valid_until) > ?1
    ORDER BY indexed_at_ms DESC, scope_key DESC LIMIT -1 OFFSET ?2
)
