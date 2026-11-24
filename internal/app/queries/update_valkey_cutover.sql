UPDATE public.chatbot_valkey_cutover SET disposition=$1,source_run_id=$2,imported_at=clock_timestamp(),counts=$3::jsonb,source_fence=$5 WHERE singleton AND target_id=$4::uuid
