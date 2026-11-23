SELECT k.ord, d.payload FROM unnest($1::bytea[]) WITH ORDINALITY AS k(id, ord)
JOIN public.draw_image_context d ON d.scope_id = k.id WHERE least(d.expires_at, d.valid_until) > $2 ORDER BY k.ord
