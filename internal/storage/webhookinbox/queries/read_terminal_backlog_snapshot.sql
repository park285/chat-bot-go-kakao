SELECT COUNT(webhook_inbox.id),
       COALESCE(EXTRACT(EPOCH FROM (NOW() - MIN(COALESCE(completed_at, created_at)))), 0),
       -- 기존 집계는 covering index를 유지하고 종결 메타데이터만 별도로 조회한다.
       (SELECT COUNT(id) FROM webhook_inbox WHERE status = 'dead' AND resolved_at IS NULL)
FROM webhook_inbox
WHERE status = 'dead'
