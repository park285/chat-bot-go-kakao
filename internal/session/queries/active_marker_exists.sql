SELECT EXISTS (SELECT FROM session_catalog_active WHERE room_id=$1 AND user_id=$2 AND session_id=$3 AND expires_at IS NOT DISTINCT FROM $4)
AND NOT EXISTS (SELECT FROM session_deletion_tombstones WHERE session_id=$3)
