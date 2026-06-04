-- Top query latency / block / temp usage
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

-- Cluster I/O by object/context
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

-- Connection budget
SELECT usename, application_name, state, count(*)
FROM pg_stat_activity
WHERE datname = current_database()
GROUP BY usename, application_name, state
ORDER BY count(*) DESC;

-- Index usage for chatbotgo tables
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
  'nickname_history',
  'memories',
  'chatbotgo_observed_rooms'
)
ORDER BY relname, idx_scan DESC;

-- Table vacuum/analyze state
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
  'nickname_history',
  'memories',
  'chatbotgo_observed_rooms'
)
ORDER BY relname;
