SELECT EXISTS(SELECT FROM session_metadata WHERE session_id=$1) AND NOT EXISTS(SELECT FROM session_deletion_tombstones WHERE session_id=$1)
