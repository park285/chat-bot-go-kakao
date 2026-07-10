DELETE FROM memories
WHERE scope_key = $1 AND room_id = $2
