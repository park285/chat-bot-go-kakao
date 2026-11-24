UPDATE session_metadata SET pinned=$2, pin_expires_at=NULL, updated_at=statement_timestamp()
WHERE session_id=$1 AND NOT EXISTS (SELECT FROM session_deletion_tombstones WHERE session_id=$1)
