SELECT id, scope_key, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, created_at, updated_at,
       GREATEST(
           similarity(coalesce(title, ''), $2),
           similarity(coalesce(summary, ''), $2),
           similarity(coalesce(body, ''), $2)
       ) AS sim
FROM memories
WHERE scope_key = $1
  AND room_id = $5
  AND (
      (coalesce(title, '') || E'\n' || coalesce(summary, '') || E'\n' || coalesce(body, '')) ILIKE '%' || $3 || '%' ESCAPE E'\\'
      OR coalesce(title, '') % $2
      OR coalesce(summary, '') % $2
      OR coalesce(body, '') % $2
  )
ORDER BY sim DESC, updated_at DESC
LIMIT $4
