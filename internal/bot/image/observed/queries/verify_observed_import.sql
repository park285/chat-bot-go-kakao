SELECT count(*) > $2 OR coalesce(bool_or(NOT(scope_id = ANY(coalesce($1::bytea[], '{}')))), false)
FROM public.observed_image_context WHERE least(expires_at, valid_until) > statement_timestamp()
