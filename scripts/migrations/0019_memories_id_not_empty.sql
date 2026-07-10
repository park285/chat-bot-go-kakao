-- 빈 id upsert가 전부 단일 행으로 붕괴하는 것을 DB 계약으로 차단한다. NOT VALID 후 VALIDATE라
-- 기존 행 전체 잠금 없이 적용되며, 빈 id 행이 이미 존재하면 VALIDATE가 실패해 수동 정리를 요구한다.
DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_constraint
        WHERE conname = 'memories_id_not_empty'
          AND conrelid = 'public.memories'::regclass
    ) THEN
        ALTER TABLE memories
            ADD CONSTRAINT memories_id_not_empty CHECK (id <> '') NOT VALID;
    END IF;
END $$;

ALTER TABLE memories VALIDATE CONSTRAINT memories_id_not_empty;
