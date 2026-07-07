-- per-column bare trigram GIN 3종은 recall 술어가 coalesce(col,'') % $2 표현식이라
-- 구조적으로 매칭되지 않는다. 동일 expression 기반 GIN은 maintenance CONCURRENTLY 경로로 대체한다.
-- idx_memories_scope는 0013 idx_memories_scope_room_updated에 흡수된 잉여다.
DROP INDEX IF EXISTS idx_memories_body_trgm;
DROP INDEX IF EXISTS idx_memories_title_trgm;
DROP INDEX IF EXISTS idx_memories_summary_trgm;
DROP INDEX IF EXISTS idx_memories_scope;
