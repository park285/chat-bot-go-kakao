-- per-column trigram GIN 3종은 recall 술어가 coalesce(col,'') % $2 표현식이라 bare-column GIN과
-- 구조적으로 매칭 불가(미사용). idx_memories_scope는 0013 idx_memories_scope_room_updated에 흡수된 잉여.
-- 재적용 전량 실행 구조라 0007의 해당 CREATE 삭제와 반드시 쌍.
DROP INDEX IF EXISTS idx_memories_body_trgm;
DROP INDEX IF EXISTS idx_memories_title_trgm;
DROP INDEX IF EXISTS idx_memories_summary_trgm;
DROP INDEX IF EXISTS idx_memories_scope;
