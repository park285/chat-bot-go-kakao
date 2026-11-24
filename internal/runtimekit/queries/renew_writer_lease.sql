UPDATE public.chatbot_writer_lease
SET expires_at = clock_timestamp() + $2::bigint * interval '1 millisecond'
WHERE singleton AND owner_token = $1 AND expires_at > clock_timestamp()
