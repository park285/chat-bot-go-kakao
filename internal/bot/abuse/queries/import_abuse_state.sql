INSERT INTO public.chatbot_abuse_state (subject, kind, value, expires_at)
VALUES ($1, $2, $3, $4) RETURNING subject = $1 AND kind = $2 AND value = $3 AND expires_at IS NOT DISTINCT FROM $4
