SELECT target_id::text=$1 AND (disposition='pending_legacy' OR
(disposition='imported' AND source_run_id=$2)), source_fence FROM public.chatbot_valkey_cutover WHERE singleton
