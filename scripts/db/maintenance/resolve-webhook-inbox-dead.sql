DO $$
DECLARE
    raw_ids TEXT := current_setting('chatbotgo.dead_resolution_ids', true);
    operator_name TEXT := btrim(current_setting('chatbotgo.dead_resolution_operator', true), E' \t\n\r\f\013');
    target_ids BIGINT[];
    target_count INTEGER;
    unresolved_count INTEGER;
    staged_count INTEGER;
    changed_count INTEGER;
    resolution_time TIMESTAMPTZ := now();
    expected_inbox JSONB;
    expected_outbox JSONB;
    actual_inbox JSONB;
    actual_outbox JSONB;
BEGIN
    IF raw_ids IS NULL OR length(raw_ids) > 161
       OR raw_ids !~ '^\{[1-9][0-9]{0,18}(,[1-9][0-9]{0,18}){0,7}\}$' THEN
        RAISE EXCEPTION 'dead resolution requires 1..8 positive bigint IDs in {id,...} form';
    END IF;

    target_ids := raw_ids::BIGINT[];
    target_count := cardinality(target_ids);
    IF (SELECT count(DISTINCT id) FROM unnest(target_ids) AS id) <> target_count THEN
        RAISE EXCEPTION 'dead resolution IDs must be unique';
    END IF;
    IF operator_name IS NULL OR length(operator_name) NOT BETWEEN 1 AND 128 THEN
        RAISE EXCEPTION 'dead resolution operator must contain 1..128 trimmed characters';
    END IF;

    PERFORM id FROM public.iris_webhook_inbox
    WHERE id = ANY(target_ids) ORDER BY id FOR UPDATE;
    IF (SELECT count(id) FROM public.iris_webhook_inbox WHERE id = ANY(target_ids)) <> target_count THEN
        RAISE EXCEPTION 'dead resolution requires every inbox row to exist';
    END IF;

    PERFORM inbox_id FROM public.chatbot_webhook_inbox_metadata
    WHERE inbox_id = ANY(target_ids) ORDER BY inbox_id FOR UPDATE;
    IF (SELECT count(inbox_id) FROM public.chatbot_webhook_inbox_metadata WHERE inbox_id = ANY(target_ids)) <> target_count THEN
        RAISE EXCEPTION 'dead resolution requires every inbox metadata row to exist';
    END IF;

    PERFORM canonical_message_id FROM public.question_reply_outbox
    WHERE canonical_message_id IN (
        SELECT message_id FROM public.iris_webhook_inbox WHERE id = ANY(target_ids)
    ) ORDER BY canonical_message_id FOR UPDATE;

    IF EXISTS (
        SELECT 1 FROM public.iris_webhook_inbox AS inbox
        JOIN public.chatbot_webhook_inbox_metadata AS metadata ON metadata.inbox_id = inbox.id
        LEFT JOIN public.question_reply_outbox AS outbox ON outbox.canonical_message_id = inbox.message_id
        WHERE inbox.id = ANY(target_ids) AND (
            inbox.status <> 'manual_review'
            OR outbox.canonical_message_id IS NULL
            OR outbox.state NOT IN ('staged', 'blocked')
            OR outbox.delivered_at IS NOT NULL
            OR (outbox.state = 'blocked' AND outbox.terminal_at IS NULL)
            OR outbox.artifact_format IS DISTINCT FROM '' OR outbox.artifact_file_name IS DISTINCT FROM ''
            OR outbox.artifact_content_type IS DISTINCT FROM '' OR octet_length(outbox.artifact_content) IS DISTINCT FROM 0
            OR NOT (
                (metadata.resolved_at IS NULL AND metadata.resolved_by IS NULL AND metadata.resolution_disposition IS NULL)
                OR (metadata.resolved_at IS NOT NULL AND metadata.resolved_by IS NOT NULL
                    AND metadata.resolution_disposition IS NOT NULL
                    AND metadata.resolved_by = operator_name
                    AND metadata.resolution_disposition = 'closed_without_replay'
                    AND outbox.state = 'blocked')
            )
        )
    ) THEN
        RAISE EXCEPTION 'dead resolution preconditions failed: require dead inbox, text-only staged/blocked outbox and matching or absent resolution';
    END IF;

    SELECT count(inbox.id) FILTER (WHERE resolved_at IS NULL),
           jsonb_agg(to_jsonb(inbox) || to_jsonb(metadata) || CASE WHEN resolved_at IS NULL THEN jsonb_build_object(
               'resolved_at', resolution_time, 'resolved_by', operator_name,
               'resolution_disposition', 'closed_without_replay'
           ) ELSE '{}'::JSONB END ORDER BY id)
    INTO unresolved_count, expected_inbox
    FROM public.iris_webhook_inbox AS inbox
    JOIN public.chatbot_webhook_inbox_metadata AS metadata ON metadata.inbox_id = inbox.id
    WHERE id = ANY(target_ids);

    SELECT count(outbox.canonical_message_id) FILTER (WHERE state = 'staged'),
           jsonb_agg(to_jsonb(outbox) || CASE WHEN state = 'staged' THEN jsonb_build_object(
               'state', 'blocked', 'terminal_at', COALESCE(terminal_at, resolution_time)
           ) ELSE '{}'::JSONB END ORDER BY canonical_message_id)
    INTO staged_count, expected_outbox
    FROM public.question_reply_outbox AS outbox
    WHERE canonical_message_id IN (
        SELECT message_id FROM public.iris_webhook_inbox WHERE id = ANY(target_ids)
    );

    UPDATE public.question_reply_outbox
    SET state = 'blocked', terminal_at = COALESCE(terminal_at, resolution_time)
    WHERE canonical_message_id IN (
        SELECT message_id FROM public.iris_webhook_inbox WHERE id = ANY(target_ids)
    ) AND state = 'staged';
    GET DIAGNOSTICS changed_count = ROW_COUNT;
    IF changed_count <> staged_count THEN
        RAISE EXCEPTION 'dead resolution outbox update count mismatch';
    END IF;

    UPDATE public.chatbot_webhook_inbox_metadata
    SET resolved_at = resolution_time, resolved_by = operator_name,
        resolution_disposition = 'closed_without_replay'
    WHERE inbox_id = ANY(target_ids) AND resolved_at IS NULL AND resolved_by IS NULL AND resolution_disposition IS NULL;
    GET DIAGNOSTICS changed_count = ROW_COUNT;
    IF changed_count <> unresolved_count THEN
        RAISE EXCEPTION 'dead resolution inbox update count mismatch';
    END IF;

    SELECT jsonb_agg(to_jsonb(inbox) || to_jsonb(metadata) ORDER BY id) INTO actual_inbox
    FROM public.iris_webhook_inbox AS inbox
    JOIN public.chatbot_webhook_inbox_metadata AS metadata ON metadata.inbox_id = inbox.id
    WHERE id = ANY(target_ids);
    SELECT jsonb_agg(to_jsonb(outbox) ORDER BY canonical_message_id) INTO actual_outbox
    FROM public.question_reply_outbox AS outbox
    WHERE canonical_message_id IN (
        SELECT message_id FROM public.iris_webhook_inbox WHERE id = ANY(target_ids)
    );
    IF actual_inbox IS DISTINCT FROM expected_inbox OR actual_outbox IS DISTINCT FROM expected_outbox THEN
        RAISE EXCEPTION 'dead resolution postconditions failed';
    END IF;

    RAISE NOTICE 'dead resolution checked: target_rows=%, newly_resolved_rows=%, newly_blocked_rows=%',
        target_count, unresolved_count, staged_count;
END
$$;
