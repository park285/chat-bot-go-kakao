DELETE FROM nickname_projection_negative_queries
WHERE (room_id, query) IN (
      SELECT room_id, query
      FROM nickname_projection_negative_queries
      WHERE room_id = $1
      ORDER BY expires_at DESC, query DESC
      OFFSET $2
  )
