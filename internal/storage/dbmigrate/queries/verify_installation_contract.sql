WITH required(signature, legacy_body, baseline_body, restricted) AS (
    VALUES
        ('public.bind_explicit_session_thread(text,text,text,text)', '1156d7c859d53cf0f0da214de9428c6c', '1156d7c859d53cf0f0da214de9428c6c', true),
        ('public.bind_question_reply_thread()', 'c28236b2a2208c91a8a2ed6b90cd9710', 'c28236b2a2208c91a8a2ed6b90cd9710', false),
        ('public.bind_session_thread(text,text,text,text)', '9f5fa908b31a4dd5f7d345cbed689cf7', '9f5fa908b31a4dd5f7d345cbed689cf7', true),
        ('public.bind_session_thread_internal(text,text,text,text,timestamp with time zone)', 'da202dedcb2ba16870885033d7d19c96', '90f44c6a3eb8384c18505866b808e992', true),
        ('public.check_chatbot_inbox_resolution()', 'ef4c82232aeb3cd73693b02936d85195', '26465e2b0ebbf546732355a99204f203', false),
        ('public.check_chatbot_inbox_resolved_state()', 'e6f1f178357ebd6689bd5582a3d94fd7', 'e6f1f178357ebd6689bd5582a3d94fd7', false),
        ('public.guard_session_metadata_thread()', 'c24c59c24342222fa22cc3ecb19af15e', 'c24c59c24342222fa22cc3ecb19af15e', false),
        ('public.set_mention_digest_first_attempt_at()', 'f663756162d98cb9286550c714e487e0', 'f663756162d98cb9286550c714e487e0', false)
), baseline AS (
    SELECT EXISTS (SELECT FROM public.schema_migrations WHERE filename = '0055_chatbotgo_baseline.sql') AS installed
)
SELECT r.signature || ' definition or EXECUTE privileges'
FROM required r CROSS JOIN baseline b
LEFT JOIN pg_proc p ON p.oid = to_regprocedure(r.signature)
WHERE md5(pg_get_functiondef(p.oid)) IS DISTINCT FROM CASE WHEN b.installed THEN r.baseline_body ELSE r.legacy_body END
   OR (r.restricted AND NOT coalesce((SELECT has_function_privilege(u.oid, p.oid, 'EXECUTE') FROM pg_roles u
                                 WHERE u.rolname = current_setting('chatbotgo.runtime_role') AND u.rolcanlogin), false))
   OR (r.restricted AND EXISTS (
       SELECT FROM aclexplode(coalesce(p.proacl, acldefault('f', p.proowner))) a
       WHERE a.grantee = 0 AND a.privilege_type = 'EXECUTE'
   ))
UNION ALL
SELECT 'retired webhook inbox objects at completed head'
WHERE to_regclass('public.webhook_inbox') IS NOT NULL
   OR to_regprocedure('public.reject_retired_webhook_inbox_write()') IS NOT NULL
UNION ALL
SELECT 'database idle_in_transaction_session_timeout'
WHERE NOT EXISTS (
    SELECT FROM pg_db_role_setting s JOIN pg_database d ON d.oid = s.setdatabase
    WHERE d.datname = current_database() AND s.setrole = 0
      AND 'idle_in_transaction_session_timeout=5min' = ANY(s.setconfig)
);
