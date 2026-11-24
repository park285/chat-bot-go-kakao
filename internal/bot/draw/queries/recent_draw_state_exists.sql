SELECT EXISTS(SELECT FROM public.draw_image_context
WHERE scope_id = ANY($1) AND stored_at > $2 AND least(expires_at, valid_until) > $3)
