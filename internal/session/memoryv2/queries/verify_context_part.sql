SELECT body=$3 AND expires_at IS NOT DISTINCT FROM $4::timestamptz FROM session_context_parts WHERE session_id=$1 AND part=$2
