UPDATE session_metadata SET pin_expires_at=$2 WHERE session_id=$1 AND pinned
AND NOT EXISTS (SELECT FROM session_deletion_tombstones WHERE session_id=$1) RETURNING pin_expires_at
