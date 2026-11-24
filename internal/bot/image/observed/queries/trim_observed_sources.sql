DELETE FROM public.observed_image_context WHERE scope_id IN
(SELECT scope_id FROM public.observed_image_context WHERE least(expires_at, valid_until) > $1
ORDER BY indexed_at_ms DESC, scope_key DESC OFFSET $2)
