INSERT INTO public.user_preferences (user_id, created_at, updated_at, thread_replies_enabled, persona_id)
VALUES ('user-1', '2026-11-20 01:02:03.456789+00', '2026-11-20 01:02:03.456789+00', false, 'persona-a');

INSERT INTO public.chat_summary_cursors (room_id, user_id, thread_id, last_message_id, updated_at)
VALUES ('100', 'user-1', '', 42, '2026-11-20 01:02:03+00');

INSERT INTO public.nickname_projection_sync_state
    (room_id, as_of_source_log_id, iris_head_source_log_id, complete, built_at, expires_at, status, last_error)
VALUES ('100', 5, 6, true, '2026-11-20 01:00:00+00', '2026-11-21 01:00:00+00', 'ready', '');

INSERT INTO public.nickname_projection_events
    (room_id, source_log_id, user_id, previous_display_name, current_display_name, created_at_ms)
VALUES ('100', 5, 'user-1', 'old', 'new', 1763600000000);

INSERT INTO public.nickname_projection_negative_queries (room_id, query, observed_head, expires_at)
VALUES ('100', 'nobody', 6, '2026-11-21 01:00:00+00');

INSERT INTO public.admin_ai_observations
    (id, provider, model, operation, started_at, duration_ms, outcome, usage_reported, input_tokens, output_tokens,
     cached_input_tokens, cache_write_tokens, reasoning_output_tokens, estimated_cost_nanousd, cost_complete,
     price_version, search_requests, billing)
VALUES ('00000000-0000-4000-8000-000000000001', 'openai', 'gpt', 'question', '2026-11-20 01:02:03.5+00', 1200,
        'succeeded', true, 10, 20, 5, 0, 3, 777, true, 'v1', 0, '{"z": 1, "a": [1, 2]}');

INSERT INTO public.chatbot_admin_audit (id, created_utc, payload, expires_at)
VALUES (7, '2026-11-20T01:02:03Z', '\x0102', '2026-12-20 00:00:00+00');
SELECT setval(pg_get_serial_sequence('public.chatbot_admin_audit', 'id'), 50);

INSERT INTO public.chatbot_abuse_state (subject, kind, value, expires_at) VALUES ('user-1', 'vio', 2, NULL);

INSERT INTO public.iris_nonce (scope, nonce_key, expires_at, created_at) VALUES
    ('chatbotgo', repeat('a', 64), '2026-11-21 00:00:00+00', '2026-11-20 01:02:03.123456+00'),
    ('chatbotgo', repeat('b', 64), '2026-11-21 00:00:00+00', '2026-11-20 01:02:03.123789+00');

INSERT INTO public.iris_webhook_inbox
    (id, scope, message_id, ordering_key, payload, status, attempts, available_at, claim_token, lease_until,
     terminal_at, terminal_reason, created_at, updated_at)
VALUES
    (1, 'chatbotgo', 'msg-pending', 'room-100', '{"text": "hi", "n": 1}', 'pending', 0, '2026-11-20 01:00:00+00',
     NULL, NULL, NULL, NULL, '2026-11-20 01:00:00+00', '2026-11-20 01:00:00+00'),
    (2, 'chatbotgo', 'msg-1', 'room-100', '{}', 'manual_review', 3, '2026-11-20 01:00:00+00',
     NULL, NULL, '2026-11-20 02:00:00+00', 'poison', '2026-11-20 01:00:00+00', '2026-11-20 02:00:00+00');
SELECT setval('public.iris_webhook_inbox_id_seq', 100);

INSERT INTO public.chatbot_webhook_inbox_metadata (inbox_id, last_error, retry_scheduled) VALUES (2, 'boom', false);

INSERT INTO public.mention_digest_claims
    (id, room_id, target_user_id, return_message_id, reply_thread_id, reply_thread_scope, returned_at, state,
     attempts, last_attempt_at, created_at, updated_at)
VALUES (repeat('c', 64), '100', 'user-1', '555', '556', 2, '2026-11-20 01:00:00+00', 'preparing',
        1, '2026-11-20 01:00:01+00', '2026-11-20 01:00:00+00', '2026-11-20 01:00:01+00');

INSERT INTO public.mention_inbox_items
    (id, room_id, target_user_id, source_message_id, sender_user_id, sender_name_snapshot, mentioned_at, state,
     claim_id, resolution_reason, consumed_at, created_at, updated_at, source_thread_scope, source_thread_id)
VALUES (3, '100', 'user-1', '777', 'user-2', 'Sender', '2026-11-20 01:00:00+00', 'pending',
        NULL, '', NULL, '2026-11-20 01:00:00+00', '2026-11-20 01:00:00+00', 0, NULL);
SELECT setval('public.mention_inbox_items_id_seq', 3);

INSERT INTO public.image_quota_usage (user_id, used_date, usage_count) VALUES ('user-1', '2026-11-20', 2);

INSERT INTO public.draw_operations
    (message_id, room_id, user_id, session_id, thread_id, thread_scope, quota_date, charged, remaining, state,
     claim_token, claim_expires_at, created_at, updated_at, terminal_reason, terminal_at)
VALUES ('draw-1', '100', 'user-1', 'sess-1', '', 0, '2026-11-20', true, 3, 'handoff_completed',
        'claim-1', '2026-11-20 01:05:00+00', '2026-11-20 01:00:00+00', '2026-11-20 01:01:00+00', '',
        '2026-11-20 01:01:00+00');

INSERT INTO public.draw_image_context (scope_id, owner_id, payload, stored_at, expires_at, valid_until)
VALUES (sha256('scope'), sha256('owner'), '\x89504e47', '2026-11-20 01:00:00+00', NULL, '2026-11-21 01:00:00+00');

INSERT INTO public.observed_image_context (scope_key, payload, indexed_at_ms, stored_at, expires_at, valid_until)
VALUES ('\x0a0b', '\x0c', 1763600000000, '2026-11-20 01:00:00+00', '2026-11-20 05:00:00+00', '2026-11-21 01:00:00+00');

INSERT INTO public.session_sequence_counters (room_id, user_id, next_seq) VALUES ('100', 'user-1', 2);

INSERT INTO public.session_metadata
    (session_id, room_id, user_id, thread_id, seq, preview, turn_count, pinned, model, temperature, created_at, updated_at)
VALUES ('sess-1', '100', 'user-1', '9001', 1, 'hello', 1, true, 'gpt', 0.25,
        '2026-11-20 01:00:00+00', '2026-11-20 01:00:00+00');

ALTER TABLE public.session_metadata DISABLE TRIGGER session_metadata_thread_guard;

INSERT INTO public.session_metadata
    (session_id, room_id, user_id, thread_id, seq, preview, turn_count, pinned, model, temperature, created_at, updated_at)
VALUES ('sess-legacy-a', '100', 'user-legacy', '9100', 1, NULL, 0, false, '', NULL,
        '2026-05-01 00:00:00+00', '2026-05-01 00:00:00+00'),
       ('sess-legacy-b', '100', 'user-legacy', '9100', 2, NULL, 0, false, '', NULL,
        '2026-05-02 00:00:00+00', '2026-05-02 00:00:00+00');

ALTER TABLE public.session_metadata ENABLE TRIGGER session_metadata_thread_guard;

INSERT INTO public.session_thread_bindings (room_id, user_id, thread_id, session_id, created_at, binding_kind)
VALUES ('100', 'user-1', '9002', 'sess-1', '2026-11-20 01:00:00+00', 'explicit_load');

INSERT INTO public.session_turn_applications (session_id, canonical_message_id, applied_at)
VALUES ('sess-1', 'msg-1', '2026-11-20 01:00:00+00');

INSERT INTO public.session_context_parts (session_id, part, body, expires_at) VALUES
    ('sess-1', 'state', '{"s": 1}', '2026-11-27 01:00:00+00'),
    ('sess-1', 'recent', '', NULL);

INSERT INTO public.session_context_items (session_id, part, item_key, ordinal, body)
VALUES ('sess-1', 'recent', 'k1', 1, 'turn');

INSERT INTO public.session_catalog_index (room_id, user_id, session_id, score, expires_at)
VALUES ('100', 'user-1', 'sess-1', 1763600000000, NULL);

INSERT INTO public.session_catalog_active (room_id, user_id, session_id, expires_at)
VALUES ('100', 'user-1', 'sess-1', NULL);

INSERT INTO public.session_deletion_tombstones (session_id, state, deleted_at)
VALUES ('sess-gone', 'deleted', '2026-11-19 01:00:00+00');

INSERT INTO public.question_reply_outbox
    (canonical_message_id, user_id, room_id, thread_id, thread_scope, client_request_id, active_session_id,
     session_thread_id, reply_text, storage_text, input_tokens, output_tokens, total_tokens, cached_input_tokens,
     reasoning_output_tokens, model, state, created_at, rich_text)
VALUES ('msg-1', 'user-1', '100', '9003', 2, 'req-1', 'sess-1', '9001', 'answer text', 'stored text',
        10, 20, 30, 0, 0, 'gpt', 'staged', '2026-11-20 01:02:03.987654+00', true);

INSERT INTO public.ai_usage_ledger (canonical_message_id, user_id, used_date, token_count, state, created_at)
VALUES ('msg-1', 'user-1', '2026-11-20', 30, 'pending', '2026-11-20 01:02:03.987654+00');
