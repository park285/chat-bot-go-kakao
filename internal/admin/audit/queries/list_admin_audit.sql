WITH visible AS MATERIALIZED (
	SELECT id FROM public.chatbot_admin_audit WHERE created_utc >= $1
	AND (expires_at IS NULL OR expires_at > statement_timestamp())
), page AS (SELECT id FROM visible ORDER BY id DESC LIMIT $2 OFFSET $3)
SELECT total.n, a.payload FROM (SELECT count(*) AS n FROM visible) total
LEFT JOIN page ON true LEFT JOIN public.chatbot_admin_audit a ON a.id = page.id ORDER BY page.id DESC
