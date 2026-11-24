INSERT INTO public.observed_image_context(scope_key, payload, indexed_at_ms, stored_at, expires_at, valid_until)
VALUES ($1, $2, $3, $4, $5, $6)
ON CONFLICT DO NOTHING
