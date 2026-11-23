INSERT INTO public.chatbot_admin_audit (id, created_utc, payload, expires_at)
VALUES ($1, $2, $3, $4) RETURNING id = $1 AND created_utc = $2 AND payload = $3 AND expires_at IS NOT DISTINCT FROM $4
