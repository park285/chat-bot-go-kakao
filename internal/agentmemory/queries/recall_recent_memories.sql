SELECT id, scope_key, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, created_at, updated_at,
       0::float8 AS sim
FROM memories
WHERE scope_key = $1 AND room_id = $2
ORDER BY updated_at DESC
LIMIT $3
