== relations ==
admin_ai_observations kind=r persistence=p options= toast_options=
ai_usage_ledger kind=r persistence=p options= toast_options=
chat_summary_cursors kind=r persistence=p options= toast_options=
chatbot_webhook_inbox_metadata kind=r persistence=p options= toast_options=
chatbotgo_observed_rooms kind=r persistence=p options= toast_options=
image_quota_usage kind=r persistence=p options=autovacuum_analyze_scale_factor=0.05,autovacuum_analyze_threshold=50,autovacuum_vacuum_scale_factor=0.05,autovacuum_vacuum_threshold=50 toast_options=
iris_webhook_inbox kind=r persistence=p options= toast_options=
iris_webhook_inbox_id_seq kind=S persistence=p options= toast_options=
mention_digest_claims kind=r persistence=p options= toast_options=
mention_inbox_items kind=r persistence=p options= toast_options=
mention_inbox_items_id_seq kind=S persistence=p options= toast_options=
nickname_projection_events kind=r persistence=p options=autovacuum_analyze_scale_factor=0.05,autovacuum_analyze_threshold=100,autovacuum_vacuum_scale_factor=0.05,autovacuum_vacuum_threshold=100 toast_options=
nickname_projection_negative_queries kind=r persistence=p options=autovacuum_analyze_scale_factor=0.05,autovacuum_analyze_threshold=50,autovacuum_vacuum_scale_factor=0.05,autovacuum_vacuum_threshold=50 toast_options=
nickname_projection_sync_state kind=r persistence=p options= toast_options=
question_reply_outbox kind=r persistence=p options= toast_options=
schema_migrations kind=r persistence=p options= toast_options=
session_deletion_tombstones kind=r persistence=p options= toast_options=
session_metadata kind=r persistence=p options=autovacuum_analyze_scale_factor=0.05,autovacuum_analyze_threshold=50,autovacuum_vacuum_scale_factor=0.05,autovacuum_vacuum_threshold=50 toast_options=
session_sequence_counters kind=r persistence=p options=autovacuum_analyze_scale_factor=0.05,autovacuum_analyze_threshold=50,autovacuum_vacuum_scale_factor=0.05,autovacuum_vacuum_threshold=50 toast_options=
session_thread_bindings kind=r persistence=p options= toast_options=
session_turn_applications kind=r persistence=p options= toast_options=
user_preferences kind=r persistence=p options= toast_options=
webhook_inbox kind=r persistence=p options= toast_options=
webhook_inbox_id_seq kind=S persistence=p options= toast_options=
== columns ==
admin_ai_observations.id uuid NOT NULL
admin_ai_observations.provider text NOT NULL
admin_ai_observations.model text NOT NULL
admin_ai_observations.operation text NOT NULL
admin_ai_observations.started_at timestamp with time zone NOT NULL
admin_ai_observations.duration_ms bigint NOT NULL
admin_ai_observations.outcome text NOT NULL
admin_ai_observations.usage_reported boolean NOT NULL
admin_ai_observations.input_tokens bigint NOT NULL
admin_ai_observations.output_tokens bigint NOT NULL
admin_ai_observations.cached_input_tokens bigint NOT NULL
admin_ai_observations.cache_write_tokens bigint NOT NULL
admin_ai_observations.reasoning_output_tokens bigint NOT NULL
admin_ai_observations.estimated_cost_nanousd bigint
admin_ai_observations.cost_complete boolean NOT NULL
admin_ai_observations.price_version text NOT NULL
admin_ai_observations.search_requests bigint NOT NULL
ai_usage_ledger.canonical_message_id text NOT NULL
ai_usage_ledger.user_id text NOT NULL
ai_usage_ledger.used_date date NOT NULL
ai_usage_ledger.token_count bigint NOT NULL
ai_usage_ledger.state text NOT NULL DEFAULT 'pending'::text
ai_usage_ledger.created_at timestamp with time zone NOT NULL DEFAULT now()
chat_summary_cursors.room_id text NOT NULL
chat_summary_cursors.user_id text NOT NULL DEFAULT ''::text
chat_summary_cursors.thread_id text NOT NULL DEFAULT ''::text
chat_summary_cursors.last_message_id bigint NOT NULL
chat_summary_cursors.updated_at timestamp with time zone NOT NULL DEFAULT now()
chatbot_webhook_inbox_metadata.inbox_id bigint NOT NULL
chatbot_webhook_inbox_metadata.traceparent text
chatbot_webhook_inbox_metadata.last_error text NOT NULL DEFAULT ''::text
chatbot_webhook_inbox_metadata.retry_scheduled boolean NOT NULL DEFAULT false
chatbot_webhook_inbox_metadata.resolved_at timestamp with time zone
chatbot_webhook_inbox_metadata.resolved_by text
chatbot_webhook_inbox_metadata.resolution_disposition text
chatbotgo_observed_rooms.room_id text NOT NULL
chatbotgo_observed_rooms.first_seen_at timestamp with time zone NOT NULL DEFAULT now()
image_quota_usage.user_id text NOT NULL
image_quota_usage.used_date date NOT NULL
image_quota_usage.usage_count integer NOT NULL DEFAULT 0
iris_webhook_inbox.id bigint NOT NULL DEFAULT nextval('iris_webhook_inbox_id_seq'::regclass)
iris_webhook_inbox.scope text NOT NULL
iris_webhook_inbox.message_id text NOT NULL
iris_webhook_inbox.ordering_key text NOT NULL
iris_webhook_inbox.payload jsonb NOT NULL
iris_webhook_inbox.status text NOT NULL DEFAULT 'pending'::text
iris_webhook_inbox.attempts integer NOT NULL DEFAULT 0
iris_webhook_inbox.available_at timestamp with time zone NOT NULL DEFAULT now()
iris_webhook_inbox.claim_token text
iris_webhook_inbox.lease_until timestamp with time zone
iris_webhook_inbox.terminal_at timestamp with time zone
iris_webhook_inbox.terminal_reason text
iris_webhook_inbox.created_at timestamp with time zone NOT NULL DEFAULT now()
iris_webhook_inbox.updated_at timestamp with time zone NOT NULL DEFAULT now()
mention_digest_claims.id text NOT NULL
mention_digest_claims.room_id text NOT NULL
mention_digest_claims.target_user_id text NOT NULL
mention_digest_claims.return_message_id text NOT NULL
mention_digest_claims.reply_thread_id text NOT NULL
mention_digest_claims.reply_thread_scope integer NOT NULL DEFAULT 2
mention_digest_claims.returned_at timestamp with time zone NOT NULL
mention_digest_claims.state text NOT NULL DEFAULT 'preparing'::text
mention_digest_claims.markdown_body text
mention_digest_claims.body_sha256 text
mention_digest_claims.remaining_count integer NOT NULL DEFAULT 0
mention_digest_claims.attempts integer NOT NULL DEFAULT 0
mention_digest_claims.last_attempt_at timestamp with time zone
mention_digest_claims.completed_at timestamp with time zone
mention_digest_claims.created_at timestamp with time zone NOT NULL DEFAULT now()
mention_digest_claims.updated_at timestamp with time zone NOT NULL DEFAULT now()
mention_digest_claims.first_attempt_at timestamp with time zone
mention_inbox_items.id bigint NOT NULL DEFAULT nextval('mention_inbox_items_id_seq'::regclass)
mention_inbox_items.room_id text NOT NULL
mention_inbox_items.target_user_id text NOT NULL
mention_inbox_items.source_message_id text NOT NULL
mention_inbox_items.sender_user_id text NOT NULL
mention_inbox_items.sender_name_snapshot text NOT NULL DEFAULT ''::text
mention_inbox_items.mentioned_at timestamp with time zone NOT NULL
mention_inbox_items.state text NOT NULL DEFAULT 'pending'::text
mention_inbox_items.claim_id text
mention_inbox_items.resolution_reason text NOT NULL DEFAULT ''::text
mention_inbox_items.consumed_at timestamp with time zone
mention_inbox_items.created_at timestamp with time zone NOT NULL DEFAULT now()
mention_inbox_items.updated_at timestamp with time zone NOT NULL DEFAULT now()
mention_inbox_items.source_thread_scope integer NOT NULL
mention_inbox_items.source_thread_id text
nickname_projection_events.room_id text NOT NULL
nickname_projection_events.source_log_id bigint NOT NULL
nickname_projection_events.user_id text NOT NULL
nickname_projection_events.previous_display_name text NOT NULL DEFAULT ''::text
nickname_projection_events.current_display_name text NOT NULL DEFAULT ''::text
nickname_projection_events.created_at_ms bigint NOT NULL DEFAULT 0
nickname_projection_negative_queries.room_id text NOT NULL
nickname_projection_negative_queries.query text NOT NULL
nickname_projection_negative_queries.observed_head bigint NOT NULL DEFAULT 0
nickname_projection_negative_queries.expires_at timestamp with time zone NOT NULL
nickname_projection_sync_state.room_id text NOT NULL
nickname_projection_sync_state.as_of_source_log_id bigint NOT NULL DEFAULT 0
nickname_projection_sync_state.iris_head_source_log_id bigint NOT NULL DEFAULT 0
nickname_projection_sync_state.complete boolean NOT NULL DEFAULT false
nickname_projection_sync_state.built_at timestamp with time zone NOT NULL DEFAULT now()
nickname_projection_sync_state.expires_at timestamp with time zone NOT NULL DEFAULT now()
nickname_projection_sync_state.status text NOT NULL DEFAULT ''::text
nickname_projection_sync_state.last_error text NOT NULL DEFAULT ''::text
question_reply_outbox.canonical_message_id text NOT NULL
question_reply_outbox.user_id text NOT NULL
question_reply_outbox.room_id text NOT NULL
question_reply_outbox.thread_id text NOT NULL
question_reply_outbox.thread_scope integer NOT NULL
question_reply_outbox.client_request_id text NOT NULL
question_reply_outbox.active_session_id text NOT NULL DEFAULT ''::text
question_reply_outbox.session_thread_id text NOT NULL DEFAULT ''::text
question_reply_outbox.reply_text text NOT NULL
question_reply_outbox.storage_text text NOT NULL
question_reply_outbox.input_tokens bigint NOT NULL
question_reply_outbox.output_tokens bigint NOT NULL
question_reply_outbox.total_tokens bigint NOT NULL
question_reply_outbox.cached_input_tokens bigint NOT NULL
question_reply_outbox.reasoning_output_tokens bigint NOT NULL
question_reply_outbox.model text NOT NULL
question_reply_outbox.state text NOT NULL DEFAULT 'staged'::text
question_reply_outbox.created_at timestamp with time zone NOT NULL DEFAULT now()
question_reply_outbox.delivered_at timestamp with time zone
question_reply_outbox.terminal_at timestamp with time zone
question_reply_outbox.artifact_format text NOT NULL DEFAULT ''::text
question_reply_outbox.artifact_file_name text NOT NULL DEFAULT ''::text
question_reply_outbox.artifact_content_type text NOT NULL DEFAULT ''::text
question_reply_outbox.artifact_content bytea NOT NULL DEFAULT '\\x'::bytea
question_reply_outbox.reply_kind text NOT NULL DEFAULT 'answer'::text
schema_migrations.filename text NOT NULL
schema_migrations.applied_at timestamp with time zone NOT NULL DEFAULT now()
session_deletion_tombstones.session_id text NOT NULL
session_deletion_tombstones.state text NOT NULL DEFAULT 'deleting'::text
session_deletion_tombstones.deleted_at timestamp with time zone NOT NULL DEFAULT now()
session_metadata.session_id text NOT NULL
session_metadata.room_id text NOT NULL
session_metadata.user_id text NOT NULL
session_metadata.thread_id text NOT NULL DEFAULT ''::text
session_metadata.seq integer NOT NULL
session_metadata.preview text
session_metadata.summary text
session_metadata.turn_count integer NOT NULL DEFAULT 0
session_metadata.pinned boolean NOT NULL DEFAULT false
session_metadata.model text NOT NULL DEFAULT ''::text
session_metadata.temperature double precision
session_metadata.created_at timestamp with time zone NOT NULL DEFAULT now()
session_metadata.updated_at timestamp with time zone NOT NULL DEFAULT now()
session_sequence_counters.room_id text NOT NULL
session_sequence_counters.user_id text NOT NULL
session_sequence_counters.next_seq integer NOT NULL
session_thread_bindings.room_id text NOT NULL
session_thread_bindings.user_id text NOT NULL
session_thread_bindings.thread_id text NOT NULL
session_thread_bindings.session_id text NOT NULL
session_thread_bindings.created_at timestamp with time zone NOT NULL DEFAULT now()
session_thread_bindings.binding_kind text NOT NULL DEFAULT 'implicit_reply'::text
session_turn_applications.session_id text NOT NULL
session_turn_applications.canonical_message_id text NOT NULL
session_turn_applications.applied_at timestamp with time zone NOT NULL DEFAULT now()
user_preferences.user_id text NOT NULL
user_preferences.chat_model text NOT NULL DEFAULT ''::text
user_preferences.chat_temperature double precision
user_preferences.created_at timestamp with time zone NOT NULL DEFAULT now()
user_preferences.updated_at timestamp with time zone NOT NULL DEFAULT now()
user_preferences.thread_replies_enabled boolean NOT NULL DEFAULT true
user_preferences.persona_id text NOT NULL DEFAULT ''::text
webhook_inbox.id bigint NOT NULL DEFAULT nextval('webhook_inbox_id_seq'::regclass)
webhook_inbox.message_id text NOT NULL
webhook_inbox.ordering_key text NOT NULL
webhook_inbox.payload jsonb NOT NULL
webhook_inbox.status text NOT NULL DEFAULT 'pending'::text
webhook_inbox.attempts integer NOT NULL DEFAULT 0
webhook_inbox.available_at timestamp with time zone NOT NULL DEFAULT now()
webhook_inbox.claimed_at timestamp with time zone
webhook_inbox.completed_at timestamp with time zone
webhook_inbox.last_error text NOT NULL DEFAULT ''::text
webhook_inbox.created_at timestamp with time zone NOT NULL DEFAULT now()
webhook_inbox.updated_at timestamp with time zone NOT NULL DEFAULT now()
webhook_inbox.ordering_partition text
webhook_inbox.traceparent text
webhook_inbox.resolved_at timestamp with time zone
webhook_inbox.resolved_by text
webhook_inbox.resolution_disposition text
== constraints ==
admin_ai_observations.admin_ai_observations_cache_write_tokens_check CHECK ((cache_write_tokens >= 0))
admin_ai_observations.admin_ai_observations_check CHECK (((cached_input_tokens >= 0) AND (cached_input_tokens <= input_tokens)))
admin_ai_observations.admin_ai_observations_check1 CHECK (((reasoning_output_tokens >= 0) AND (reasoning_output_tokens <= output_tokens)))
admin_ai_observations.admin_ai_observations_check2 CHECK (((NOT cost_complete) OR (estimated_cost_nanousd IS NOT NULL)))
admin_ai_observations.admin_ai_observations_duration_ms_check CHECK (((duration_ms >= 0) AND (duration_ms <= 86400000)))
admin_ai_observations.admin_ai_observations_estimated_cost_nanousd_check CHECK ((estimated_cost_nanousd >= 0))
admin_ai_observations.admin_ai_observations_input_tokens_check CHECK ((input_tokens >= 0))
admin_ai_observations.admin_ai_observations_model_check CHECK (((length(model) >= 1) AND (length(model) <= 128)))
admin_ai_observations.admin_ai_observations_operation_check CHECK (((length(operation) >= 1) AND (length(operation) <= 128)))
admin_ai_observations.admin_ai_observations_outcome_check CHECK ((outcome = ANY (ARRAY['succeeded'::text, 'failed'::text, 'canceled'::text, 'unknown'::text])))
admin_ai_observations.admin_ai_observations_output_tokens_check CHECK ((output_tokens >= 0))
admin_ai_observations.admin_ai_observations_pkey PRIMARY KEY (id)
admin_ai_observations.admin_ai_observations_provider_check CHECK (((length(provider) >= 1) AND (length(provider) <= 128)))
admin_ai_observations.admin_ai_observations_search_requests_check CHECK ((search_requests >= 0))
ai_usage_ledger.ai_usage_ledger_message_id_not_blank CHECK ((btrim(canonical_message_id) <> ''::text))
ai_usage_ledger.ai_usage_ledger_pkey PRIMARY KEY (canonical_message_id)
ai_usage_ledger.ai_usage_ledger_state_valid CHECK ((state = ANY (ARRAY['pending'::text, 'delivered'::text])))
ai_usage_ledger.ai_usage_ledger_token_count_positive CHECK ((token_count > 0))
ai_usage_ledger.ai_usage_ledger_user_id_not_blank CHECK ((btrim(user_id) <> ''::text))
chat_summary_cursors.chat_summary_cursors_pkey PRIMARY KEY (room_id, user_id, thread_id)
chatbot_webhook_inbox_metadata.chatbot_inbox_resolution_consistent CHECK ((((resolved_at IS NULL) AND (resolved_by IS NULL) AND (resolution_disposition IS NULL)) OR ((resolved_at IS NOT NULL) AND (resolved_by IS NOT NULL) AND (resolution_disposition IS NOT NULL) AND (resolved_by = btrim(resolved_by, ' \t\n\r\f\v'::text)) AND ((length(resolved_by) >= 1) AND (length(resolved_by) <= 128)) AND (resolution_disposition = 'closed_without_replay'::text))))
chatbot_webhook_inbox_metadata.chatbot_webhook_inbox_metadata_inbox_id_fkey FOREIGN KEY (inbox_id) REFERENCES iris_webhook_inbox(id) ON DELETE CASCADE
chatbot_webhook_inbox_metadata.chatbot_webhook_inbox_metadata_pkey PRIMARY KEY (inbox_id)
chatbotgo_observed_rooms.chatbotgo_observed_rooms_pkey PRIMARY KEY (room_id)
image_quota_usage.image_quota_usage_pkey PRIMARY KEY (user_id, used_date)
iris_webhook_inbox.chatbot_inbox_scope CHECK ((scope = 'chatbotgo'::text))
iris_webhook_inbox.chatbot_inbox_terminal_payload CHECK (((status <> ALL (ARRAY['completed'::text, 'manual_review'::text])) OR (payload = '{}'::jsonb)))
iris_webhook_inbox.chk_iris_webhook_inbox_attempts CHECK ((attempts >= 0))
iris_webhook_inbox.chk_iris_webhook_inbox_lease CHECK ((((status = 'pending'::text) AND (claim_token IS NULL) AND (lease_until IS NULL) AND (terminal_at IS NULL)) OR ((status = 'processing'::text) AND (claim_token IS NOT NULL) AND (lease_until IS NOT NULL) AND (terminal_at IS NULL)) OR ((status = ANY (ARRAY['completed'::text, 'manual_review'::text])) AND (claim_token IS NULL) AND (lease_until IS NULL) AND (terminal_at IS NOT NULL))))
iris_webhook_inbox.chk_iris_webhook_inbox_message_id CHECK ((length(btrim(message_id)) > 0))
iris_webhook_inbox.chk_iris_webhook_inbox_ordering_key CHECK ((length(btrim(ordering_key)) > 0))
iris_webhook_inbox.chk_iris_webhook_inbox_payload CHECK ((jsonb_typeof(payload) = 'object'::text))
iris_webhook_inbox.chk_iris_webhook_inbox_status CHECK ((status = ANY (ARRAY['pending'::text, 'processing'::text, 'completed'::text, 'manual_review'::text])))
iris_webhook_inbox.chk_iris_webhook_inbox_terminal_reason CHECK ((((status = 'manual_review'::text) AND (length(btrim(COALESCE(terminal_reason, ''::text))) > 0)) OR ((status = 'completed'::text) AND ((terminal_reason IS NULL) OR (length(btrim(terminal_reason)) > 0))) OR ((status <> ALL (ARRAY['manual_review'::text, 'completed'::text])) AND (terminal_reason IS NULL))))
iris_webhook_inbox.iris_webhook_inbox_pkey PRIMARY KEY (id)
iris_webhook_inbox.uq_iris_webhook_inbox_identity UNIQUE (scope, message_id)
mention_digest_claims.mention_digest_claims_attempts_nonnegative CHECK ((attempts >= 0))
mention_digest_claims.mention_digest_claims_body_hash_valid CHECK (((body_sha256 IS NULL) OR (body_sha256 ~ '^[0-9a-f]{64}$'::text)))
mention_digest_claims.mention_digest_claims_body_size CHECK (((markdown_body IS NULL) OR (char_length(markdown_body) <= 15000)))
mention_digest_claims.mention_digest_claims_id_sha256 CHECK ((id ~ '^[0-9a-f]{64}$'::text))
mention_digest_claims.mention_digest_claims_pkey PRIMARY KEY (id)
mention_digest_claims.mention_digest_claims_remaining_count_nonnegative CHECK ((remaining_count >= 0))
mention_digest_claims.mention_digest_claims_reply_thread_id_numeric CHECK ((reply_thread_id ~ '^[1-9][0-9]*$'::text))
mention_digest_claims.mention_digest_claims_reply_thread_scope_valid CHECK ((reply_thread_scope = 2))
mention_digest_claims.mention_digest_claims_return_message_id_numeric CHECK ((return_message_id ~ '^[1-9][0-9]*$'::text))
mention_digest_claims.mention_digest_claims_return_unique UNIQUE (room_id, target_user_id, return_message_id)
mention_digest_claims.mention_digest_claims_room_id_numeric CHECK ((room_id ~ '^[1-9][0-9]*$'::text))
mention_digest_claims.mention_digest_claims_state_consistent CHECK ((((state = 'preparing'::text) AND (markdown_body IS NULL) AND (body_sha256 IS NULL) AND (completed_at IS NULL)) OR ((state = 'ready'::text) AND (markdown_body IS NOT NULL) AND (body_sha256 IS NOT NULL) AND (completed_at IS NULL)) OR ((state = 'delivered'::text) AND (markdown_body IS NOT NULL) AND (body_sha256 IS NOT NULL) AND (completed_at IS NOT NULL)) OR ((state = 'failed'::text) AND (completed_at IS NOT NULL) AND (((markdown_body IS NULL) AND (body_sha256 IS NULL)) OR ((markdown_body IS NOT NULL) AND (body_sha256 IS NOT NULL))))))
mention_digest_claims.mention_digest_claims_state_valid CHECK ((state = ANY (ARRAY['preparing'::text, 'ready'::text, 'delivered'::text, 'failed'::text])))
mention_digest_claims.mention_digest_claims_target_user_id_not_blank CHECK ((btrim(target_user_id) <> ''::text))
mention_inbox_items.mention_inbox_items_claim_id_fkey FOREIGN KEY (claim_id) REFERENCES mention_digest_claims(id) ON DELETE RESTRICT
mention_inbox_items.mention_inbox_items_pkey PRIMARY KEY (id)
mention_inbox_items.mention_inbox_items_resolution_reason_valid CHECK ((resolution_reason = ANY (ARRAY[''::text, 'recent_return'::text, 'expired'::text, 'delivered'::text, 'permanent_failure'::text])))
mention_inbox_items.mention_inbox_items_room_id_numeric CHECK ((room_id ~ '^[1-9][0-9]*$'::text))
mention_inbox_items.mention_inbox_items_sender_name_snapshot_size CHECK ((char_length(sender_name_snapshot) <= 80))
mention_inbox_items.mention_inbox_items_sender_user_id_not_blank CHECK ((btrim(sender_user_id) <> ''::text))
mention_inbox_items.mention_inbox_items_source_message_id_numeric CHECK ((source_message_id ~ '^[1-9][0-9]*$'::text))
mention_inbox_items.mention_inbox_items_source_thread_context_valid CHECK (((((source_thread_scope = 0) OR (source_thread_scope = 1)) AND (source_thread_id IS NULL)) OR ((source_thread_scope >= 2) AND (source_thread_id ~ '^[1-9][0-9]*$'::text))))
mention_inbox_items.mention_inbox_items_source_thread_scope_valid CHECK ((source_thread_scope >= 0))
mention_inbox_items.mention_inbox_items_source_unique UNIQUE (room_id, target_user_id, source_message_id)
mention_inbox_items.mention_inbox_items_state_consistent CHECK ((((state = 'pending'::text) AND (claim_id IS NULL) AND (consumed_at IS NULL) AND (resolution_reason = ''::text)) OR ((state = 'claimed'::text) AND (claim_id IS NOT NULL) AND (consumed_at IS NULL) AND (resolution_reason = ''::text)) OR ((state = 'delivered'::text) AND (claim_id IS NOT NULL) AND (consumed_at IS NOT NULL) AND (resolution_reason = 'delivered'::text)) OR ((state = 'ignored'::text) AND (claim_id IS NULL) AND (consumed_at IS NOT NULL) AND (resolution_reason = ANY (ARRAY['recent_return'::text, 'expired'::text, 'permanent_failure'::text])))))
mention_inbox_items.mention_inbox_items_state_valid CHECK ((state = ANY (ARRAY['pending'::text, 'claimed'::text, 'delivered'::text, 'ignored'::text])))
mention_inbox_items.mention_inbox_items_target_user_id_not_blank CHECK ((btrim(target_user_id) <> ''::text))
nickname_projection_events.nickname_projection_events_pkey PRIMARY KEY (room_id, user_id, source_log_id)
nickname_projection_negative_queries.nickname_projection_negative_queries_pkey PRIMARY KEY (room_id, query)
nickname_projection_sync_state.nickname_projection_sync_state_pkey PRIMARY KEY (room_id)
question_reply_outbox.question_reply_outbox_artifact_consistent CHECK ((((artifact_format = ''::text) AND (artifact_file_name = ''::text) AND (artifact_content_type = ''::text) AND (octet_length(artifact_content) = 0)) OR ((artifact_format = ANY (ARRAY['html'::text, 'txt'::text, 'csv'::text, 'code'::text])) AND (btrim(artifact_file_name) <> ''::text) AND (btrim(artifact_content_type) <> ''::text) AND ((octet_length(artifact_content) >= 1) AND (octet_length(artifact_content) <= 262144)))))
question_reply_outbox.question_reply_outbox_client_request_id_not_blank CHECK ((btrim(client_request_id) <> ''::text))
question_reply_outbox.question_reply_outbox_delivery_time_consistent CHECK ((((state = ANY (ARRAY['staged'::text, 'blocked'::text, 'canceled'::text])) AND (delivered_at IS NULL)) OR ((state = ANY (ARRAY['delivered'::text, 'finalized'::text])) AND (delivered_at IS NOT NULL))))
question_reply_outbox.question_reply_outbox_kind_valid CHECK ((reply_kind = ANY (ARRAY['answer'::text, 'notice'::text])))
question_reply_outbox.question_reply_outbox_message_id_not_blank CHECK ((btrim(canonical_message_id) <> ''::text))
question_reply_outbox.question_reply_outbox_notice_no_effects CHECK (((reply_kind <> 'notice'::text) OR ((storage_text = ''::text) AND (artifact_format = ''::text) AND (artifact_file_name = ''::text) AND (artifact_content_type = ''::text) AND (octet_length(artifact_content) = 0) AND (input_tokens = 0) AND (output_tokens = 0) AND (total_tokens = 0) AND (cached_input_tokens = 0) AND (reasoning_output_tokens = 0) AND (model = ''::text) AND (active_session_id = ''::text) AND (session_thread_id = ''::text))))
question_reply_outbox.question_reply_outbox_pkey PRIMARY KEY (canonical_message_id)
question_reply_outbox.question_reply_outbox_reply_not_blank CHECK ((btrim(reply_text) <> ''::text))
question_reply_outbox.question_reply_outbox_room_id_not_blank CHECK ((btrim(room_id) <> ''::text))
question_reply_outbox.question_reply_outbox_state_valid CHECK ((state = ANY (ARRAY['staged'::text, 'delivered'::text, 'blocked'::text, 'finalized'::text, 'canceled'::text])))
question_reply_outbox.question_reply_outbox_terminal_time_consistent CHECK ((((state = ANY (ARRAY['staged'::text, 'delivered'::text])) AND (terminal_at IS NULL)) OR ((state = ANY (ARRAY['blocked'::text, 'finalized'::text, 'canceled'::text])) AND (terminal_at IS NOT NULL))))
question_reply_outbox.question_reply_outbox_thread_scope_nonnegative CHECK ((thread_scope >= 0))
question_reply_outbox.question_reply_outbox_tokens_nonnegative CHECK (((input_tokens >= 0) AND (output_tokens >= 0) AND (total_tokens >= 0) AND (cached_input_tokens >= 0) AND (reasoning_output_tokens >= 0)))
question_reply_outbox.question_reply_outbox_user_id_not_blank CHECK ((btrim(user_id) <> ''::text))
schema_migrations.schema_migrations_pkey PRIMARY KEY (filename)
session_deletion_tombstones.session_deletion_tombstones_pkey PRIMARY KEY (session_id)
session_deletion_tombstones.session_deletion_tombstones_session_id_not_blank CHECK ((btrim(session_id) <> ''::text))
session_deletion_tombstones.session_deletion_tombstones_state_valid CHECK ((state = ANY (ARRAY['deleting'::text, 'deleted'::text])))
session_metadata.session_metadata_owner_session_key UNIQUE (room_id, user_id, session_id)
session_metadata.session_metadata_pkey PRIMARY KEY (session_id)
session_metadata.session_metadata_room_id_user_id_seq_key UNIQUE (room_id, user_id, seq)
session_sequence_counters.session_sequence_counters_pkey PRIMARY KEY (room_id, user_id)
session_thread_bindings.session_thread_bindings_kind_valid CHECK ((binding_kind = ANY (ARRAY['implicit_reply'::text, 'explicit_load'::text])))
session_thread_bindings.session_thread_bindings_owner_fkey FOREIGN KEY (room_id, user_id, session_id) REFERENCES session_metadata(room_id, user_id, session_id) ON DELETE CASCADE
session_thread_bindings.session_thread_bindings_pkey PRIMARY KEY (room_id, user_id, thread_id)
session_thread_bindings.session_thread_bindings_room_not_blank CHECK ((btrim(room_id) <> ''::text))
session_thread_bindings.session_thread_bindings_session_not_blank CHECK ((btrim(session_id) <> ''::text))
session_thread_bindings.session_thread_bindings_thread_not_blank CHECK ((btrim(thread_id) <> ''::text))
session_thread_bindings.session_thread_bindings_user_not_blank CHECK ((btrim(user_id) <> ''::text))
session_turn_applications.session_turn_applications_message_id_not_blank CHECK ((btrim(canonical_message_id) <> ''::text))
session_turn_applications.session_turn_applications_pkey PRIMARY KEY (canonical_message_id)
session_turn_applications.session_turn_applications_session_id_fkey FOREIGN KEY (session_id) REFERENCES session_metadata(session_id) ON DELETE CASCADE
session_turn_applications.session_turn_applications_session_id_not_blank CHECK ((btrim(session_id) <> ''::text))
user_preferences.user_preferences_pkey PRIMARY KEY (user_id)
webhook_inbox.webhook_inbox_attempts_nonnegative CHECK ((attempts >= 0))
webhook_inbox.webhook_inbox_message_id_not_blank CHECK ((btrim(message_id) <> ''::text))
webhook_inbox.webhook_inbox_message_id_unique UNIQUE (message_id)
webhook_inbox.webhook_inbox_ordering_key_not_blank CHECK ((btrim(ordering_key) <> ''::text))
webhook_inbox.webhook_inbox_ordering_partition_not_blank CHECK (((ordering_partition IS NULL) OR (btrim(ordering_partition) <> ''::text)))
webhook_inbox.webhook_inbox_payload_object CHECK ((jsonb_typeof(payload) = 'object'::text))
webhook_inbox.webhook_inbox_pkey PRIMARY KEY (id)
webhook_inbox.webhook_inbox_resolution_consistent CHECK ((((resolved_at IS NULL) AND (resolved_by IS NULL) AND (resolution_disposition IS NULL)) OR ((status = 'dead'::text) AND (resolved_at IS NOT NULL) AND (resolved_by IS NOT NULL) AND (resolution_disposition IS NOT NULL) AND (resolved_by = btrim(resolved_by, ' \t\n\r\f\v'::text)) AND (length(resolved_by) > 0) AND (length(resolved_by) <= 128) AND (resolution_disposition = 'closed_without_replay'::text))))
webhook_inbox.webhook_inbox_status_valid CHECK ((status = ANY (ARRAY['pending'::text, 'processing'::text, 'retry'::text, 'succeeded'::text, 'dead'::text, 'stale'::text])))
== indexes ==
admin_ai_observations.admin_ai_observations_pkey :: CREATE UNIQUE INDEX admin_ai_observations_pkey ON public.admin_ai_observations USING btree (id)
admin_ai_observations.idx_admin_ai_observations_started :: CREATE INDEX idx_admin_ai_observations_started ON public.admin_ai_observations USING btree (started_at)
ai_usage_ledger.ai_usage_ledger_pkey :: CREATE UNIQUE INDEX ai_usage_ledger_pkey ON public.ai_usage_ledger USING btree (canonical_message_id)
ai_usage_ledger.idx_ai_usage_ledger_retention :: CREATE INDEX idx_ai_usage_ledger_retention ON public.ai_usage_ledger USING btree (used_date, canonical_message_id)
ai_usage_ledger.idx_ai_usage_ledger_user_date :: CREATE INDEX idx_ai_usage_ledger_user_date ON public.ai_usage_ledger USING btree (user_id, used_date) INCLUDE (token_count)
chat_summary_cursors.chat_summary_cursors_pkey :: CREATE UNIQUE INDEX chat_summary_cursors_pkey ON public.chat_summary_cursors USING btree (room_id, user_id, thread_id)
chatbot_webhook_inbox_metadata.chatbot_webhook_inbox_metadata_pkey :: CREATE UNIQUE INDEX chatbot_webhook_inbox_metadata_pkey ON public.chatbot_webhook_inbox_metadata USING btree (inbox_id)
chatbot_webhook_inbox_metadata.idx_chatbot_inbox_retry :: CREATE INDEX idx_chatbot_inbox_retry ON public.chatbot_webhook_inbox_metadata USING btree (inbox_id) WHERE retry_scheduled
chatbotgo_observed_rooms.chatbotgo_observed_rooms_pkey :: CREATE UNIQUE INDEX chatbotgo_observed_rooms_pkey ON public.chatbotgo_observed_rooms USING btree (room_id)
image_quota_usage.image_quota_usage_pkey :: CREATE UNIQUE INDEX image_quota_usage_pkey ON public.image_quota_usage USING btree (user_id, used_date)
iris_webhook_inbox.idx_chatbot_inbox_backlog :: CREATE INDEX idx_chatbot_inbox_backlog ON public.iris_webhook_inbox USING btree (scope, status, created_at) INCLUDE (terminal_at, attempts, id) WHERE (status = ANY (ARRAY['pending'::text, 'processing'::text, 'manual_review'::text]))
iris_webhook_inbox.idx_iris_webhook_inbox_claim :: CREATE INDEX idx_iris_webhook_inbox_claim ON public.iris_webhook_inbox USING btree (scope, available_at, created_at, id) WHERE (status = ANY (ARRAY['pending'::text, 'processing'::text]))
iris_webhook_inbox.idx_iris_webhook_inbox_head :: CREATE INDEX idx_iris_webhook_inbox_head ON public.iris_webhook_inbox USING btree (scope, ordering_key, created_at, id) WHERE (status = ANY (ARRAY['pending'::text, 'processing'::text]))
iris_webhook_inbox.idx_iris_webhook_inbox_lease :: CREATE INDEX idx_iris_webhook_inbox_lease ON public.iris_webhook_inbox USING btree (scope, lease_until, id) WHERE (status = 'processing'::text)
iris_webhook_inbox.idx_iris_webhook_inbox_pending_age :: CREATE INDEX idx_iris_webhook_inbox_pending_age ON public.iris_webhook_inbox USING btree (scope, created_at, id) WHERE (status = 'pending'::text)
iris_webhook_inbox.idx_iris_webhook_inbox_prune :: CREATE INDEX idx_iris_webhook_inbox_prune ON public.iris_webhook_inbox USING btree (scope, terminal_at, id) WHERE (status = 'completed'::text)
iris_webhook_inbox.idx_iris_webhook_inbox_prune_manual_review :: CREATE INDEX idx_iris_webhook_inbox_prune_manual_review ON public.iris_webhook_inbox USING btree (scope, terminal_at, id) WHERE (status = 'manual_review'::text)
iris_webhook_inbox.iris_webhook_inbox_pkey :: CREATE UNIQUE INDEX iris_webhook_inbox_pkey ON public.iris_webhook_inbox USING btree (id)
iris_webhook_inbox.uq_iris_webhook_inbox_identity :: CREATE UNIQUE INDEX uq_iris_webhook_inbox_identity ON public.iris_webhook_inbox USING btree (scope, message_id)
mention_digest_claims.idx_mention_digest_claims_active_return :: CREATE INDEX idx_mention_digest_claims_active_return ON public.mention_digest_claims USING btree (return_message_id, state)
mention_digest_claims.idx_mention_digest_claims_completed :: CREATE INDEX idx_mention_digest_claims_completed ON public.mention_digest_claims USING btree (completed_at, id) WHERE (completed_at IS NOT NULL)
mention_digest_claims.idx_mention_digest_claims_one_active :: CREATE UNIQUE INDEX idx_mention_digest_claims_one_active ON public.mention_digest_claims USING btree (room_id, target_user_id) WHERE (state = ANY (ARRAY['preparing'::text, 'ready'::text]))
mention_digest_claims.mention_digest_claims_pkey :: CREATE UNIQUE INDEX mention_digest_claims_pkey ON public.mention_digest_claims USING btree (id)
mention_digest_claims.mention_digest_claims_return_unique :: CREATE UNIQUE INDEX mention_digest_claims_return_unique ON public.mention_digest_claims USING btree (room_id, target_user_id, return_message_id)
mention_inbox_items.idx_mention_inbox_items_claim :: CREATE INDEX idx_mention_inbox_items_claim ON public.mention_inbox_items USING btree (claim_id, mentioned_at, id) WHERE (claim_id IS NOT NULL)
mention_inbox_items.idx_mention_inbox_items_consumed :: CREATE INDEX idx_mention_inbox_items_consumed ON public.mention_inbox_items USING btree (consumed_at, id) WHERE (consumed_at IS NOT NULL)
mention_inbox_items.idx_mention_inbox_items_pending :: CREATE INDEX idx_mention_inbox_items_pending ON public.mention_inbox_items USING btree (room_id, target_user_id, mentioned_at, id) WHERE (state = 'pending'::text)
mention_inbox_items.mention_inbox_items_pkey :: CREATE UNIQUE INDEX mention_inbox_items_pkey ON public.mention_inbox_items USING btree (id)
mention_inbox_items.mention_inbox_items_source_unique :: CREATE UNIQUE INDEX mention_inbox_items_source_unique ON public.mention_inbox_items USING btree (room_id, target_user_id, source_message_id)
nickname_projection_events.idx_nickname_projection_current :: CREATE INDEX idx_nickname_projection_current ON public.nickname_projection_events USING btree (room_id, current_display_name, source_log_id DESC)
nickname_projection_events.idx_nickname_projection_previous :: CREATE INDEX idx_nickname_projection_previous ON public.nickname_projection_events USING btree (room_id, previous_display_name, source_log_id DESC)
nickname_projection_events.idx_nickname_projection_user_history :: CREATE INDEX idx_nickname_projection_user_history ON public.nickname_projection_events USING btree (room_id, user_id, created_at_ms DESC, source_log_id DESC)
nickname_projection_events.nickname_projection_events_pkey :: CREATE UNIQUE INDEX nickname_projection_events_pkey ON public.nickname_projection_events USING btree (room_id, user_id, source_log_id)
nickname_projection_negative_queries.nickname_projection_negative_queries_pkey :: CREATE UNIQUE INDEX nickname_projection_negative_queries_pkey ON public.nickname_projection_negative_queries USING btree (room_id, query)
nickname_projection_sync_state.nickname_projection_sync_state_pkey :: CREATE UNIQUE INDEX nickname_projection_sync_state_pkey ON public.nickname_projection_sync_state USING btree (room_id)
question_reply_outbox.idx_question_reply_outbox_active_retention :: CREATE INDEX idx_question_reply_outbox_active_retention ON public.question_reply_outbox USING btree (created_at, canonical_message_id) WHERE (state = ANY (ARRAY['staged'::text, 'delivered'::text]))
question_reply_outbox.idx_question_reply_outbox_retention :: CREATE INDEX idx_question_reply_outbox_retention ON public.question_reply_outbox USING btree (created_at, canonical_message_id)
question_reply_outbox.idx_question_reply_outbox_terminal_retention :: CREATE INDEX idx_question_reply_outbox_terminal_retention ON public.question_reply_outbox USING btree (terminal_at, canonical_message_id) WHERE (terminal_at IS NOT NULL)
question_reply_outbox.question_reply_outbox_pkey :: CREATE UNIQUE INDEX question_reply_outbox_pkey ON public.question_reply_outbox USING btree (canonical_message_id)
schema_migrations.schema_migrations_pkey :: CREATE UNIQUE INDEX schema_migrations_pkey ON public.schema_migrations USING btree (filename)
session_deletion_tombstones.idx_session_deletion_tombstones_retention :: CREATE INDEX idx_session_deletion_tombstones_retention ON public.session_deletion_tombstones USING btree (deleted_at, session_id)
session_deletion_tombstones.session_deletion_tombstones_pkey :: CREATE UNIQUE INDEX session_deletion_tombstones_pkey ON public.session_deletion_tombstones USING btree (session_id)
session_metadata.idx_session_meta_pinned :: CREATE INDEX idx_session_meta_pinned ON public.session_metadata USING btree (room_id, user_id) WHERE (pinned = true)
session_metadata.idx_session_meta_thread :: CREATE INDEX idx_session_meta_thread ON public.session_metadata USING btree (room_id, user_id, thread_id)
session_metadata.idx_session_meta_user :: CREATE INDEX idx_session_meta_user ON public.session_metadata USING btree (room_id, user_id, updated_at DESC)
session_metadata.session_metadata_owner_session_key :: CREATE UNIQUE INDEX session_metadata_owner_session_key ON public.session_metadata USING btree (room_id, user_id, session_id)
session_metadata.session_metadata_pkey :: CREATE UNIQUE INDEX session_metadata_pkey ON public.session_metadata USING btree (session_id)
session_metadata.session_metadata_room_id_user_id_seq_key :: CREATE UNIQUE INDEX session_metadata_room_id_user_id_seq_key ON public.session_metadata USING btree (room_id, user_id, seq)
session_sequence_counters.session_sequence_counters_pkey :: CREATE UNIQUE INDEX session_sequence_counters_pkey ON public.session_sequence_counters USING btree (room_id, user_id)
session_thread_bindings.session_thread_bindings_pkey :: CREATE UNIQUE INDEX session_thread_bindings_pkey ON public.session_thread_bindings USING btree (room_id, user_id, thread_id)
session_turn_applications.idx_session_turn_applications_retention :: CREATE INDEX idx_session_turn_applications_retention ON public.session_turn_applications USING btree (applied_at, canonical_message_id)
session_turn_applications.idx_session_turn_applications_session_id :: CREATE INDEX idx_session_turn_applications_session_id ON public.session_turn_applications USING btree (session_id)
session_turn_applications.session_turn_applications_pkey :: CREATE UNIQUE INDEX session_turn_applications_pkey ON public.session_turn_applications USING btree (canonical_message_id)
user_preferences.user_preferences_pkey :: CREATE UNIQUE INDEX user_preferences_pkey ON public.user_preferences USING btree (user_id)
webhook_inbox.idx_webhook_inbox_backlog_snapshot :: CREATE INDEX idx_webhook_inbox_backlog_snapshot ON public.webhook_inbox USING btree (status, created_at) INCLUDE (completed_at, id) WHERE (status = ANY (ARRAY['pending'::text, 'retry'::text, 'processing'::text, 'dead'::text]))
webhook_inbox.idx_webhook_inbox_claim :: CREATE INDEX idx_webhook_inbox_claim ON public.webhook_inbox USING btree (available_at, id) WHERE (status = ANY (ARRAY['pending'::text, 'retry'::text]))
webhook_inbox.idx_webhook_inbox_ordering :: CREATE INDEX idx_webhook_inbox_ordering ON public.webhook_inbox USING btree (ordering_key, id) WHERE (status = ANY (ARRAY['pending'::text, 'processing'::text, 'retry'::text]))
webhook_inbox.idx_webhook_inbox_ordering_partition :: CREATE INDEX idx_webhook_inbox_ordering_partition ON public.webhook_inbox USING btree (ordering_key, ordering_partition, id) WHERE (status = ANY (ARRAY['pending'::text, 'processing'::text, 'retry'::text]))
webhook_inbox.idx_webhook_inbox_processing_lease :: CREATE INDEX idx_webhook_inbox_processing_lease ON public.webhook_inbox USING btree (claimed_at, id) WHERE (status = 'processing'::text)
webhook_inbox.idx_webhook_inbox_terminal_retention :: CREATE INDEX idx_webhook_inbox_terminal_retention ON public.webhook_inbox USING btree (completed_at, id) WHERE ((status = ANY (ARRAY['succeeded'::text, 'dead'::text, 'stale'::text])) AND (completed_at IS NOT NULL))
webhook_inbox.webhook_inbox_message_id_unique :: CREATE UNIQUE INDEX webhook_inbox_message_id_unique ON public.webhook_inbox USING btree (message_id)
webhook_inbox.webhook_inbox_pkey :: CREATE UNIQUE INDEX webhook_inbox_pkey ON public.webhook_inbox USING btree (id)
== triggers ==
chatbot_webhook_inbox_metadata.chatbot_inbox_resolution_guard enabled=O :: CREATE TRIGGER chatbot_inbox_resolution_guard BEFORE INSERT OR UPDATE ON public.chatbot_webhook_inbox_metadata FOR EACH ROW EXECUTE FUNCTION check_chatbot_inbox_resolution()
iris_webhook_inbox.chatbot_inbox_resolved_state_guard enabled=O :: CREATE TRIGGER chatbot_inbox_resolved_state_guard BEFORE UPDATE ON public.iris_webhook_inbox FOR EACH ROW EXECUTE FUNCTION check_chatbot_inbox_resolved_state()
mention_digest_claims.trg_mention_digest_first_attempt_at enabled=O :: CREATE TRIGGER trg_mention_digest_first_attempt_at BEFORE INSERT OR UPDATE ON public.mention_digest_claims FOR EACH ROW EXECUTE FUNCTION set_mention_digest_first_attempt_at()
question_reply_outbox.question_reply_outbox_thread_binding enabled=O :: CREATE TRIGGER question_reply_outbox_thread_binding AFTER INSERT ON public.question_reply_outbox FOR EACH ROW EXECUTE FUNCTION bind_question_reply_thread()
session_metadata.session_metadata_thread_guard enabled=O :: CREATE TRIGGER session_metadata_thread_guard BEFORE INSERT OR UPDATE OF thread_id ON public.session_metadata FOR EACH ROW EXECUTE FUNCTION guard_session_metadata_thread()
webhook_inbox.webhook_inbox_retired_write_guard enabled=O :: CREATE TRIGGER webhook_inbox_retired_write_guard BEFORE INSERT OR DELETE OR UPDATE OR TRUNCATE ON public.webhook_inbox FOR EACH STATEMENT EXECUTE FUNCTION reject_retired_webhook_inbox_write()
== functions ==
bind_explicit_session_thread(requested_room_id text, requested_user_id text, requested_thread_id text, requested_session_id text) kind=f md5=1156d7c859d53cf0f0da214de9428c6c
bind_question_reply_thread() kind=f md5=c28236b2a2208c91a8a2ed6b90cd9710
bind_session_thread(requested_room_id text, requested_user_id text, requested_thread_id text, requested_session_id text) kind=f md5=a0d8d4e5a55399bdc60bb47ec35a8910
bind_session_thread_internal(requested_room_id text, requested_user_id text, requested_thread_id text, requested_session_id text, lock_session boolean, requested_bound_at timestamp with time zone) kind=f md5=442a48dac791d3bffe85ac6af4b371af
check_chatbot_inbox_resolution() kind=f md5=ef4c82232aeb3cd73693b02936d85195
check_chatbot_inbox_resolved_state() kind=f md5=e6f1f178357ebd6689bd5582a3d94fd7
guard_session_metadata_thread() kind=f md5=3f75d1e8407b9142fab1fc2b281c6290
reject_retired_webhook_inbox_write() kind=f md5=49bf95ab3a103ab53c55788aad681c11
set_mention_digest_first_attempt_at() kind=f md5=f663756162d98cb9286550c714e487e0
