SELECT payload FROM public.observed_image_context
WHERE scope_id = sha256($1) AND least(expires_at, valid_until) > $2
