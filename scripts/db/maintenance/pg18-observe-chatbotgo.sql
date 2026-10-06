-- 주요 쿼리 지연·블록·임시 공간 사용량
SELECT
  calls,
  round(mean_exec_time::numeric, 3) AS mean_ms,
  round(max_exec_time::numeric, 3) AS max_ms,
  rows,
  shared_blks_hit,
  shared_blks_read,
  temp_blks_read,
  temp_blks_written,
  left(regexp_replace(query, '\s+', ' ', 'g'), 180) AS query
FROM pg_stat_statements
ORDER BY total_exec_time DESC
LIMIT 30;

-- 객체·컨텍스트별 클러스터 I/O
SELECT
  backend_type,
  object,
  context,
  reads,
  read_time,
  writes,
  write_time,
  fsyncs,
  fsync_time,
  read_bytes,
  write_bytes
FROM pg_stat_io
ORDER BY object, backend_type, context;

-- 연결 한도
SELECT usename, application_name, state, count(pid)
FROM pg_stat_activity
WHERE datname = current_database()
GROUP BY usename, application_name, state
ORDER BY count(pid) DESC;

-- ChatBotGo 테이블의 인덱스 사용량
SELECT
  relname,
  indexrelname,
  idx_scan,
  idx_tup_read,
  idx_tup_fetch
FROM pg_stat_user_indexes
WHERE relname IN (
  'session_metadata',
  'image_quota_usage',
  'memories',
  'chatbotgo_observed_rooms'
)
ORDER BY relname, idx_scan DESC;

-- 테이블의 vacuum·analyze 상태
SELECT
  relname,
  n_live_tup,
  n_dead_tup,
  last_autovacuum,
  last_autoanalyze,
  vacuum_count,
  autovacuum_count,
  analyze_count,
  autoanalyze_count
FROM pg_stat_user_tables
WHERE relname IN (
  'session_metadata',
  'image_quota_usage',
  'memories',
  'chatbotgo_observed_rooms'
)
ORDER BY relname;
