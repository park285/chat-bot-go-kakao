SELECT target_id::text, disposition IN ('fresh', 'imported') FROM public.chatbot_valkey_cutover WHERE singleton
