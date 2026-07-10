INSERT INTO memories (id, scope_key, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, created_at, updated_at)
VALUES ($1, $2, $3, $4, $5, $6, $7, $8, $9, $10, $11, $12, $13)
ON CONFLICT (id) DO UPDATE SET
    title       = EXCLUDED.title,
    summary     = EXCLUDED.summary,
    body        = EXCLUDED.body,
    tags        = EXCLUDED.tags,
    importance  = EXCLUDED.importance,
    source_kind = EXCLUDED.source_kind,
    updated_at  = EXCLUDED.updated_at
WHERE memories.scope_key = EXCLUDED.scope_key
  AND memories.room_id = EXCLUDED.room_id
  AND memories.user_id = EXCLUDED.user_id
  AND memories.thread_id = EXCLUDED.thread_id
RETURNING id
