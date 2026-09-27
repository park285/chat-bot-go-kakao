-- 잠금 CTE는 한 번만 실행되어 nested-loop 재스캔이 다음 배치를 끌어오지 않습니다.
WITH selected AS MATERIALIZED (
    SELECT id
    FROM admin_ai_observations
    WHERE started_at < now() - interval '30 days'
    ORDER BY started_at, id
    LIMIT 1000
    FOR UPDATE SKIP LOCKED
)
DELETE FROM admin_ai_observations AS observation
USING selected
WHERE observation.id = selected.id;
