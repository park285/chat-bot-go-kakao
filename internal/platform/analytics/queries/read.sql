WITH prices AS (
    SELECT model, since, lead(since) OVER (PARTITION BY model ORDER BY since) AS until,
           input, cached_input, cache_write, output, long_context_above, version
    FROM jsonb_to_recordset($4::jsonb) AS price(
        model text, since timestamptz, input bigint, cached_input bigint, cache_write bigint,
        output bigint, long_context_above bigint, version text
    )
), scoped AS (
    SELECT o.id, o.provider, o.model, o.operation, o.duration_ms, o.outcome, o.usage_reported,
           o.input_tokens, o.output_tokens, o.cached_input_tokens, o.cache_write_tokens,
           o.reasoning_output_tokens,
           coalesce(o.estimated_cost_nanousd,
                    CASE WHEN estimate.cost <= 9223372036854775807 THEN estimate.cost END) AS estimated_cost_nanousd,
           o.cost_complete OR coalesce(estimate.cost <= 9223372036854775807 AND o.search_requests = 0, false) AS cost_complete,
           o.search_requests,
           CASE WHEN o.operation = 'request' THEN 'requests' ELSE 'calls' END AS kind,
           date_bin(make_interval(secs => $3::double precision), o.started_at, '2000-01-01 UTC'::timestamptz) AS bucket
    FROM admin_ai_observations o
    -- 저장된 가격은 보존하고 기존 미계산 텍스트 호출만 조회 시 계산합니다.
    LEFT JOIN prices p ON o.provider = 'openai' AND o.model = p.model AND o.started_at >= p.since
        AND (p.until IS NULL OR o.started_at < p.until)
        AND o.estimated_cost_nanousd IS NULL AND o.price_version = 'unpriced'
        AND o.usage_reported AND o.cache_write_tokens <= o.input_tokens - o.cached_input_tokens
        -- generation_stream은 생성 경로 통일 전 행이며 30일 보존 동안 계속 집계합니다.
        AND o.operation IN ('generation', 'generation_stream', 'grounding', 'context_memory')
    LEFT JOIN LATERAL (
        SELECT ((o.input_tokens - o.cached_input_tokens - o.cache_write_tokens)::numeric * p.input
                + o.cached_input_tokens::numeric * p.cached_input
                + o.cache_write_tokens::numeric * p.cache_write)
                   * CASE WHEN o.input_tokens > p.long_context_above THEN 2 ELSE 1 END
               + o.output_tokens::numeric * p.output
                   * CASE WHEN o.input_tokens > p.long_context_above THEN 1.5 ELSE 1 END AS cost
    ) estimate ON true
    WHERE o.started_at >= $1 AND o.started_at < $2
), aggregates AS (
    SELECT kind, bucket, provider, model, operation,
           CASE WHEN grouping(bucket) = 0 THEN 'series'
                WHEN grouping(provider) = 0 THEN 'groups' ELSE 'summary' END AS level,
           jsonb_build_object(
               'count', count(id),
               'succeeded', count(id) FILTER (WHERE outcome = 'succeeded'),
               'failed', count(id) FILTER (WHERE outcome = 'failed'),
               'canceled', count(id) FILTER (WHERE outcome = 'canceled'),
               'unknown', count(id) FILTER (WHERE outcome = 'unknown'),
               'averageMs', round(avg(duration_ms), 2),
               'p95Ms', percentile_cont(0.95) WITHIN GROUP (ORDER BY duration_ms),
               'inputTokens', coalesce(sum(input_tokens) FILTER (WHERE usage_reported), 0),
               'outputTokens', coalesce(sum(output_tokens) FILTER (WHERE usage_reported), 0),
               'cachedInputTokens', coalesce(sum(cached_input_tokens) FILTER (WHERE usage_reported), 0),
               'cacheWriteTokens', coalesce(sum(cache_write_tokens) FILTER (WHERE usage_reported), 0),
               'reasoningOutputTokens', coalesce(sum(reasoning_output_tokens) FILTER (WHERE usage_reported), 0),
               'usageReported', count(id) FILTER (WHERE usage_reported),
               'estimatedCostUsd', (sum(estimated_cost_nanousd) / 1000000000)::text,
               'costComplete', count(id) FILTER (WHERE cost_complete),
               'searchRequests', sum(search_requests)
           ) AS metrics
    FROM scoped
    GROUP BY GROUPING SETS ((kind), (kind, bucket), (kind, provider, model, operation))
), empty_metrics AS (
    SELECT '{"count":0,"succeeded":0,"failed":0,"canceled":0,"unknown":0,"averageMs":null,"p95Ms":null,"inputTokens":0,"outputTokens":0,"cachedInputTokens":0,"cacheWriteTokens":0,"reasoningOutputTokens":0,"usageReported":0,"estimatedCostUsd":null,"costComplete":0,"searchRequests":0}'::jsonb AS value
), groups AS (
    SELECT provider, model, operation, metrics FROM aggregates
    WHERE level = 'groups' AND kind = 'calls'
    ORDER BY provider, model, operation
    LIMIT 65
)
SELECT jsonb_build_object(
    'availableSince', (SELECT (extract(epoch FROM min(started_at))*1000)::bigint FROM admin_ai_observations),
    'calls', coalesce((SELECT metrics FROM aggregates WHERE level = 'summary' AND kind = 'calls'), (SELECT value FROM empty_metrics)),
    'requests', coalesce((SELECT metrics FROM aggregates WHERE level = 'summary' AND kind = 'requests'), (SELECT value FROM empty_metrics)),
    'series', coalesce((SELECT jsonb_agg(jsonb_build_object('at', (extract(epoch FROM bucket)*1000)::bigint, 'metrics', metrics) ORDER BY bucket)
                       FROM aggregates WHERE level = 'series' AND kind = 'calls'), '[]'::jsonb),
    'requestSeries', coalesce((SELECT jsonb_agg(jsonb_build_object('at', (extract(epoch FROM bucket)*1000)::bigint, 'metrics', metrics) ORDER BY bucket)
                              FROM aggregates WHERE level = 'series' AND kind = 'requests'), '[]'::jsonb),
    'groups', coalesce((SELECT jsonb_agg(jsonb_build_object('provider', provider, 'model', model, 'operation', operation, 'metrics', metrics)
                                       ORDER BY provider, model, operation) FROM groups), '[]'::jsonb)
)
