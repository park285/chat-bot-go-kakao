DELETE FROM public.chatbot_abuse_state s USING (
	SELECT subject, kind FROM public.chatbot_abuse_state WHERE expires_at <= statement_timestamp()
	ORDER BY expires_at LIMIT $1 FOR UPDATE SKIP LOCKED
) expired WHERE s.subject = expired.subject AND s.kind = expired.kind
