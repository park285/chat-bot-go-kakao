SELECT count(*) FROM unnest($4::text[], $5::float8[]) s(id,score) JOIN session_catalog_index i
ON i.room_id=$1 AND i.user_id=$2 AND i.session_id=s.id AND i.score=s.score AND i.expires_at IS NOT DISTINCT FROM $3
WHERE NOT EXISTS (SELECT FROM session_deletion_tombstones t WHERE t.session_id=s.id)
