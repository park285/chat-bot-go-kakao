DELETE FROM nickname_projection_negative_queries
WHERE room_id = $1
  AND ctid IN (
      SELECT ctid
      FROM nickname_projection_negative_queries
      WHERE room_id = $1
      ORDER BY expires_at DESC, query DESC
      OFFSET $2
  )
