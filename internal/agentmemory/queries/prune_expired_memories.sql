DELETE FROM memories
WHERE id IN (
    SELECT id
    FROM memories
    WHERE updated_at < $1
    ORDER BY updated_at
    LIMIT $2
)
