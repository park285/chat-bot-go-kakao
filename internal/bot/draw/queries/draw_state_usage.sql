SELECT count(*), coalesce(sum(octet_length(payload)), 0),
count(*) FILTER (WHERE owner_id = $2), coalesce(sum(octet_length(payload)) FILTER (WHERE owner_id = $2), 0)
FROM public.draw_image_context WHERE NOT (scope_id = ANY($1)) AND least(expires_at, valid_until) > $3
