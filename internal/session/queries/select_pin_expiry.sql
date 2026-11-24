SELECT pin_expires_at FROM session_metadata WHERE session_id=$1 AND pinned
AND NOT EXISTS (SELECT FROM session_deletion_tombstones WHERE session_id=$1)
