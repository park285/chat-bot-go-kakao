SELECT EXISTS(SELECT FROM session_metadata WHERE session_id=$1 AND room_id<>'' AND user_id<>''
AND btrim(room_id)=room_id AND btrim(user_id)=user_id AND seq>0) AND NOT EXISTS(SELECT FROM session_deletion_tombstones WHERE session_id=$1)
