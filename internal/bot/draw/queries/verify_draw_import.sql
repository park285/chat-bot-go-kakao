WITH live AS (SELECT scope_id, owner_id, octet_length(payload) AS bytes
FROM public.draw_image_context WHERE least(expires_at, valid_until) > statement_timestamp())
SELECT EXISTS(SELECT FROM live WHERE NOT (scope_id = ANY(coalesce($1::bytea[], '{}'))))
OR EXISTS(SELECT FROM live GROUP BY owner_id HAVING count(*) > $2 OR sum(bytes) > $3)
OR (SELECT count(*) > $4 OR coalesce(sum(bytes),0) > $5 FROM live)
