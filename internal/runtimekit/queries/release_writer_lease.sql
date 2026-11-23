DELETE FROM public.chatbot_writer_lease WHERE singleton AND owner_token = $1
