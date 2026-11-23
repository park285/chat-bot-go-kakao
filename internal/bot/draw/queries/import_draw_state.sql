INSERT INTO public.draw_image_context(scope_id, owner_id, payload, stored_at, expires_at, valid_until)
SELECT id, $2, $3, $4, $5, $6 FROM unnest($1::bytea[]) AS scopes(id)
ON CONFLICT DO NOTHING
