DELETE FROM public.chatbot_admin_audit WHERE id <=
(SELECT id FROM public.chatbot_admin_audit ORDER BY id DESC OFFSET $1 LIMIT 1)
