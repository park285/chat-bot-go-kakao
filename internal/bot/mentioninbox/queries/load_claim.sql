SELECT id,
       room_id,
       target_user_id,
       return_message_id,
       reply_thread_id,
       reply_thread_scope,
       returned_at,
       state,
       COALESCE(markdown_body, ''),
       COALESCE(body_sha256, ''),
       remaining_count,
       attempts,
       first_attempt_at,
       last_attempt_at,
       completed_at,
       created_at,
       updated_at
FROM mention_digest_claims
WHERE id = $1;
