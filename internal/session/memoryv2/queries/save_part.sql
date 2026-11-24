INSERT INTO session_context_parts(session_id,part,body) VALUES($1,$2,$3)
ON CONFLICT(session_id,part) DO UPDATE SET body=EXCLUDED.body WHERE session_context_parts.body IS DISTINCT FROM EXCLUDED.body
