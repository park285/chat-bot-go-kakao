DELETE FROM public.observed_image_context WHERE scope_id IN
(SELECT scope_id FROM public.observed_image_context WHERE least(expires_at, valid_until) <= statement_timestamp()
ORDER BY least(expires_at, valid_until) LIMIT $1 FOR UPDATE SKIP LOCKED)
