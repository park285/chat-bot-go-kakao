-- 0041 전환 뒤 보존한 구 webhook_inbox와 전용 쓰기 거부 함수를 함께 제거한다.
-- 새 설치의 빈 구 테이블은 바로 제거하고, 기존 행은 0041 적용과 마지막 종단에서
-- 각각 7일이 지난 경우에만 제거한다. 운영 적용 전 실측 행 수와 백업은 runbook에서 확인한다.
DO $retire$
DECLARE
    cutover_applied_at timestamptz;
    old_row_count bigint;
    terminal_row_count bigint;
    latest_completed_at timestamptz;
BEGIN
    SELECT applied_at INTO cutover_applied_at
    FROM public.schema_migrations WHERE filename = '0041_irisdurable_inbox.sql';
    IF cutover_applied_at IS NULL THEN
        RAISE EXCEPTION 'retired webhook_inbox drop requires the 0041 pgstore cutover receipt';
    END IF;
    IF to_regclass('public.iris_webhook_inbox') IS NULL
       OR to_regclass('public.chatbot_webhook_inbox_metadata') IS NULL THEN
        RAISE EXCEPTION 'retired webhook_inbox drop requires the replacement inbox and metadata';
    END IF;
    IF to_regclass('public.webhook_inbox') IS NULL THEN
        IF to_regprocedure('public.reject_retired_webhook_inbox_write()') IS NOT NULL THEN
            RAISE EXCEPTION 'retired webhook_inbox is missing but its write guard remains';
        END IF;
        IF NOT EXISTS (SELECT 1 FROM public.schema_migrations
                       WHERE filename = '0043_drop_retired_webhook_inbox.sql') THEN
            RAISE EXCEPTION 'retired webhook_inbox is missing without the 0043 drop receipt';
        END IF;
        RETURN;
    END IF;

    LOCK TABLE public.webhook_inbox IN ACCESS EXCLUSIVE MODE;
    SELECT count(id),
           count(id) FILTER (WHERE status IN ('succeeded', 'dead', 'stale')
                             AND completed_at IS NOT NULL AND payload = '{}'::jsonb),
           max(completed_at)
    INTO old_row_count, terminal_row_count, latest_completed_at
    FROM public.webhook_inbox;
    IF old_row_count <> terminal_row_count THEN
        RAISE EXCEPTION 'retired webhook_inbox drop requires all rows terminal and scrubbed (% of %)',
            terminal_row_count, old_row_count;
    END IF;
    IF old_row_count > 0 AND
       (cutover_applied_at > now() - interval '7 days'
        OR latest_completed_at > now() - interval '7 days') THEN
        RAISE EXCEPTION 'retired webhook_inbox drop requires the 7-day receipt retention to elapse';
    END IF;

    -- CASCADE 없이 외부 DB 객체 의존을 거절한다. 실패하면 함수 삭제와 ledger도 함께 rollback된다.
    DROP TABLE public.webhook_inbox;
    DROP FUNCTION public.reject_retired_webhook_inbox_write();
    INSERT INTO public.schema_migrations (filename)
    VALUES ('0043_drop_retired_webhook_inbox.sql') ON CONFLICT (filename) DO NOTHING;
END
$retire$;
