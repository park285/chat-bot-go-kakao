SELECT EXISTS (
    SELECT 1
    FROM memory_capture_runs
    WHERE capture_id = $1
)
