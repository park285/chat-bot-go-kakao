DELETE FROM nickname_projection_events
WHERE room_id = $1
  AND user_id = ANY($2::text[])
