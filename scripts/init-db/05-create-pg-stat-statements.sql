-- shared_preload_libraries=pg_stat_statements 선행이 전제조건이다.
-- fresh pgdata 볼륨 초기화 시에만 자동 실행된다 — 기존 볼륨은 1회 수동 생성(워크닥 Phase 3).
CREATE EXTENSION IF NOT EXISTS pg_stat_statements;
