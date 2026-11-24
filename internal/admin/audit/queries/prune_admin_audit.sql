DELETE FROM public.chatbot_admin_audit WHERE id IN (
SELECT id FROM public.chatbot_admin_audit WHERE created_utc < $1 OR expires_at <= statement_timestamp()
ORDER BY id LIMIT $2 FOR UPDATE SKIP LOCKED)
