SELECT target_id::text, disposition FROM public.chatbot_valkey_cutover WHERE singleton FOR UPDATE NOWAIT
